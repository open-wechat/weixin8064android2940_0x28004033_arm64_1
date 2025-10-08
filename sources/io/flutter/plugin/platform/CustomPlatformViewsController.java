package io.flutter.plugin.platform;

import android.content.Context;
import android.content.MutableContextWrapper;
import android.os.Build;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import ie0.a;
import io.flutter.Log;
import io.flutter.embedding.android.AndroidTouchProcessor;
import io.flutter.embedding.android.FlutterView;
import io.flutter.embedding.android.MotionEventTracker;
import io.flutter.embedding.engine.FlutterOverlaySurface;
import io.flutter.embedding.engine.dart.DartExecutor;
import io.flutter.embedding.engine.mutatorsstack.FlutterMutatorView;
import io.flutter.embedding.engine.mutatorsstack.FlutterMutatorsStack;
import io.flutter.embedding.engine.renderer.FlutterRenderer;
import io.flutter.embedding.engine.systemchannels.PlatformViewsChannel;
import io.flutter.plugin.editing.TextInputPlugin;
import io.flutter.util.ViewUtils;
import io.flutter.view.AccessibilityBridge;
import io.flutter.view.TextureRegistry;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import je0.c;

/* loaded from: classes12.dex */
public class CustomPlatformViewsController extends PlatformViewsController {
    private static final String TAG = "CustomPlatformViewsController";
    private static Class[] VIEW_TYPES_REQUIRE_VIRTUAL_DISPLAY = {SurfaceView.class};
    private static boolean enableImageRenderTarget = true;
    private static boolean enableSurfaceProducerRenderTarget = true;
    private byte _hellAccFlag_;
    private AndroidTouchProcessor androidTouchProcessor;
    protected Context context;
    private FlutterView flutterView;
    protected PlatformViewsChannel platformViewsChannel;
    private TextInputPlugin textInputPlugin;
    protected TextureRegistry textureRegistry;
    private int nextOverlayLayerId = 0;
    private boolean flutterViewConvertedToImageView = false;
    private boolean synchronizeToNativeViewHierarchy = true;
    private boolean usesSoftwareRendering = false;
    protected final PlatformViewsChannel.PlatformViewsHandler channelHandler = new AnonymousClass1();
    private final PlatformViewRegistryImpl registry = new PlatformViewRegistryImpl();
    final HashMap<Integer, VirtualDisplayController> vdControllers = new HashMap<>();
    private final AccessibilityEventsDelegate accessibilityEventsDelegate = new AccessibilityEventsDelegate();
    final HashMap<Context, View> contextToEmbeddedView = new HashMap<>();
    private final SparseArray<PlatformOverlayView> overlayLayerViews = new SparseArray<>();
    private final HashSet<Integer> currentFrameUsedOverlayLayerIds = new HashSet<>();
    private final HashSet<Integer> currentFrameUsedPlatformViewIds = new HashSet<>();
    private final SparseArray<PlatformViewWrapper> viewWrappers = new SparseArray<>();
    private final SparseArray<PlatformView> platformViews = new SparseArray<>();
    private final SparseArray<FlutterMutatorView> platformViewParent = new SparseArray<>();
    private final MotionEventTracker motionEventTracker = MotionEventTracker.getInstance();

    /* renamed from: io.flutter.plugin.platform.CustomPlatformViewsController$1, reason: invalid class name */
    public class AnonymousClass1 implements PlatformViewsChannel.PlatformViewsHandler {
        public AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$resize$0(VirtualDisplayController virtualDisplayController, float f16, PlatformViewsChannel.PlatformViewBufferResized platformViewBufferResized) {
            CustomPlatformViewsController.this.unlockInputConnection(virtualDisplayController);
            CustomPlatformViewsController customPlatformViewsController = CustomPlatformViewsController.this;
            if (customPlatformViewsController.context != null) {
                f16 = customPlatformViewsController.getDisplayDensity();
            }
            platformViewBufferResized.run(new PlatformViewsChannel.PlatformViewBufferSize(CustomPlatformViewsController.this.toLogicalPixels(virtualDisplayController.getRenderTargetWidth(), f16), CustomPlatformViewsController.this.toLogicalPixels(virtualDisplayController.getRenderTargetHeight(), f16)));
        }

        @Override // io.flutter.embedding.engine.systemchannels.PlatformViewsChannel.PlatformViewsHandler
        public void clearFocus(int i16) {
            View view;
            if (CustomPlatformViewsController.this.usesVirtualDisplay(i16)) {
                view = CustomPlatformViewsController.this.vdControllers.get(Integer.valueOf(i16)).getView();
            } else {
                PlatformView platformView = (PlatformView) CustomPlatformViewsController.this.platformViews.get(i16);
                if (platformView == null) {
                    Log.e(CustomPlatformViewsController.TAG, "Clearing focus on an unknown view with id: " + i16);
                    return;
                }
                view = platformView.getView();
            }
            if (view != null) {
                view.clearFocus();
                return;
            }
            Log.e(CustomPlatformViewsController.TAG, "Clearing focus on a null view with id: " + i16);
        }

        @Override // io.flutter.embedding.engine.systemchannels.PlatformViewsChannel.PlatformViewsHandler
        public void createForPlatformViewLayer(PlatformViewsChannel.PlatformViewCreationRequest platformViewCreationRequest) {
            CustomPlatformViewsController.this.enforceMinimumAndroidApiVersion(19);
            CustomPlatformViewsController.this.ensureValidRequest(platformViewCreationRequest);
            CustomPlatformViewsController.this.configureForHybridComposition(CustomPlatformViewsController.this.createPlatformView(platformViewCreationRequest, false), platformViewCreationRequest);
        }

        @Override // io.flutter.embedding.engine.systemchannels.PlatformViewsChannel.PlatformViewsHandler
        public long createForTextureLayer(PlatformViewsChannel.PlatformViewCreationRequest platformViewCreationRequest) {
            CustomPlatformViewsController.this.ensureValidRequest(platformViewCreationRequest);
            int i16 = platformViewCreationRequest.viewId;
            if (CustomPlatformViewsController.this.viewWrappers.get(i16) != null) {
                throw new IllegalStateException("Trying to create an already created platform view, view id: " + i16);
            }
            CustomPlatformViewsController customPlatformViewsController = CustomPlatformViewsController.this;
            if (customPlatformViewsController.textureRegistry == null) {
                throw new IllegalStateException("Texture registry is null. This means that platform views controller was detached, view id: " + i16);
            }
            if (customPlatformViewsController.flutterView == null) {
                throw new IllegalStateException("Flutter view is null. This means the platform views controller doesn't have an attached view, view id: " + i16);
            }
            PlatformView platformViewCreatePlatformView = CustomPlatformViewsController.this.createPlatformView(platformViewCreationRequest, true);
            View view = platformViewCreatePlatformView.getView();
            if (view.getParent() != null) {
                throw new IllegalStateException("The Android view returned from PlatformView#getView() was already added to a parent view.");
            }
            if (!(ViewUtils.hasChildViewOfType(view, CustomPlatformViewsController.VIEW_TYPES_REQUIRE_VIRTUAL_DISPLAY) ? false : true)) {
                if (platformViewCreationRequest.displayMode == PlatformViewsChannel.PlatformViewCreationRequest.RequestedDisplayMode.TEXTURE_WITH_HYBRID_FALLBACK) {
                    CustomPlatformViewsController.this.configureForHybridComposition(platformViewCreatePlatformView, platformViewCreationRequest);
                    return -2L;
                }
                if (!CustomPlatformViewsController.this.usesSoftwareRendering) {
                    return CustomPlatformViewsController.this.configureForVirtualDisplay(platformViewCreatePlatformView, platformViewCreationRequest);
                }
            }
            return CustomPlatformViewsController.this.configureForTextureLayerComposition(platformViewCreatePlatformView, platformViewCreationRequest);
        }

        @Override // io.flutter.embedding.engine.systemchannels.PlatformViewsChannel.PlatformViewsHandler
        public void dispose(int i16) {
            PlatformView platformView = (PlatformView) CustomPlatformViewsController.this.platformViews.get(i16);
            if (platformView == null) {
                Log.e(CustomPlatformViewsController.TAG, "Disposing unknown platform view with id: " + i16);
                return;
            }
            if (platformView.getView() != null) {
                View view = platformView.getView();
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(view);
                }
            }
            CustomPlatformViewsController.this.platformViews.remove(i16);
            try {
                platformView.dispose();
            } catch (RuntimeException e16) {
                Log.e(CustomPlatformViewsController.TAG, "Disposing platform view threw an exception", e16);
            }
            if (CustomPlatformViewsController.this.usesVirtualDisplay(i16)) {
                VirtualDisplayController virtualDisplayController = CustomPlatformViewsController.this.vdControllers.get(Integer.valueOf(i16));
                View view2 = virtualDisplayController.getView();
                if (view2 != null) {
                    CustomPlatformViewsController.this.contextToEmbeddedView.remove(view2.getContext());
                }
                virtualDisplayController.dispose();
                CustomPlatformViewsController.this.vdControllers.remove(Integer.valueOf(i16));
                return;
            }
            PlatformViewWrapper platformViewWrapper = (PlatformViewWrapper) CustomPlatformViewsController.this.viewWrappers.get(i16);
            if (platformViewWrapper != null) {
                platformViewWrapper.removeAllViews();
                platformViewWrapper.release();
                platformViewWrapper.unsetOnDescendantFocusChangeListener();
                ViewGroup viewGroup2 = (ViewGroup) platformViewWrapper.getParent();
                if (viewGroup2 != null) {
                    viewGroup2.removeView(platformViewWrapper);
                }
                CustomPlatformViewsController.this.viewWrappers.remove(i16);
                return;
            }
            FlutterMutatorView flutterMutatorView = (FlutterMutatorView) CustomPlatformViewsController.this.platformViewParent.get(i16);
            if (flutterMutatorView != null) {
                flutterMutatorView.removeAllViews();
                flutterMutatorView.unsetOnDescendantFocusChangeListener();
                ViewGroup viewGroup3 = (ViewGroup) flutterMutatorView.getParent();
                if (viewGroup3 != null) {
                    viewGroup3.removeView(flutterMutatorView);
                }
                CustomPlatformViewsController.this.platformViewParent.remove(i16);
            }
        }

        @Override // io.flutter.embedding.engine.systemchannels.PlatformViewsChannel.PlatformViewsHandler
        public void offset(int i16, double d16, double d17) {
            if (CustomPlatformViewsController.this.usesVirtualDisplay(i16)) {
                return;
            }
            PlatformViewWrapper platformViewWrapper = (PlatformViewWrapper) CustomPlatformViewsController.this.viewWrappers.get(i16);
            if (platformViewWrapper == null) {
                Log.e(CustomPlatformViewsController.TAG, "Setting offset for unknown platform view with id: " + i16);
            } else {
                int physicalPixels = CustomPlatformViewsController.this.toPhysicalPixels(d16);
                int physicalPixels2 = CustomPlatformViewsController.this.toPhysicalPixels(d17);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) platformViewWrapper.getLayoutParams();
                layoutParams.topMargin = physicalPixels;
                layoutParams.leftMargin = physicalPixels2;
                platformViewWrapper.setLayoutParams(layoutParams);
            }
        }

        @Override // io.flutter.embedding.engine.systemchannels.PlatformViewsChannel.PlatformViewsHandler
        public void onTouch(PlatformViewsChannel.PlatformViewTouch platformViewTouch) {
            int i16 = platformViewTouch.viewId;
            float f16 = CustomPlatformViewsController.this.context.getResources().getDisplayMetrics().density;
            if (CustomPlatformViewsController.this.usesVirtualDisplay(i16)) {
                CustomPlatformViewsController.this.vdControllers.get(Integer.valueOf(i16)).dispatchTouchEvent(CustomPlatformViewsController.this.toMotionEvent(f16, platformViewTouch, true));
                return;
            }
            PlatformView platformView = (PlatformView) CustomPlatformViewsController.this.platformViews.get(i16);
            if (platformView == null) {
                Log.e(CustomPlatformViewsController.TAG, "Sending touch to an unknown view with id: " + i16);
                return;
            }
            View view = platformView.getView();
            if (view != null) {
                view.dispatchTouchEvent(CustomPlatformViewsController.this.toMotionEvent(f16, platformViewTouch, false));
                return;
            }
            Log.e(CustomPlatformViewsController.TAG, "Sending touch to a null view with id: " + i16);
        }

        @Override // io.flutter.embedding.engine.systemchannels.PlatformViewsChannel.PlatformViewsHandler
        public void resize(PlatformViewsChannel.PlatformViewResizeRequest platformViewResizeRequest, final PlatformViewsChannel.PlatformViewBufferResized platformViewBufferResized) {
            int physicalPixels = CustomPlatformViewsController.this.toPhysicalPixels(platformViewResizeRequest.newLogicalWidth);
            int physicalPixels2 = CustomPlatformViewsController.this.toPhysicalPixels(platformViewResizeRequest.newLogicalHeight);
            int i16 = platformViewResizeRequest.viewId;
            if (CustomPlatformViewsController.this.usesVirtualDisplay(i16)) {
                final float displayDensity = CustomPlatformViewsController.this.getDisplayDensity();
                final VirtualDisplayController virtualDisplayController = CustomPlatformViewsController.this.vdControllers.get(Integer.valueOf(i16));
                CustomPlatformViewsController.this.lockInputConnection(virtualDisplayController);
                virtualDisplayController.resize(physicalPixels, physicalPixels2, new Runnable() { // from class: io.flutter.plugin.platform.CustomPlatformViewsController$1$$a
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f271316d.lambda$resize$0(virtualDisplayController, displayDensity, platformViewBufferResized);
                    }
                });
                return;
            }
            PlatformView platformView = (PlatformView) CustomPlatformViewsController.this.platformViews.get(i16);
            PlatformViewWrapper platformViewWrapper = (PlatformViewWrapper) CustomPlatformViewsController.this.viewWrappers.get(i16);
            if (platformView == null || platformViewWrapper == null) {
                Log.e(CustomPlatformViewsController.TAG, "Resizing unknown platform view with id: " + i16);
                return;
            }
            if (physicalPixels > platformViewWrapper.getRenderTargetWidth() || physicalPixels2 > platformViewWrapper.getRenderTargetHeight()) {
                platformViewWrapper.resizeRenderTarget(physicalPixels, physicalPixels2);
            }
            ViewGroup.LayoutParams layoutParams = platformViewWrapper.getLayoutParams();
            layoutParams.width = physicalPixels;
            layoutParams.height = physicalPixels2;
            platformViewWrapper.setLayoutParams(layoutParams);
            View view = platformView.getView();
            if (view != null) {
                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                layoutParams2.width = physicalPixels;
                layoutParams2.height = physicalPixels2;
                view.setLayoutParams(layoutParams2);
            }
            platformViewBufferResized.run(new PlatformViewsChannel.PlatformViewBufferSize(CustomPlatformViewsController.this.toLogicalPixels(platformViewWrapper.getRenderTargetWidth()), CustomPlatformViewsController.this.toLogicalPixels(platformViewWrapper.getRenderTargetHeight())));
        }

        @Override // io.flutter.embedding.engine.systemchannels.PlatformViewsChannel.PlatformViewsHandler
        public void setDirection(int i16, int i17) {
            View view;
            if (!CustomPlatformViewsController.validateDirection(i17)) {
                throw new IllegalStateException("Trying to set unknown direction value: " + i17 + "(view id: " + i16 + ")");
            }
            if (CustomPlatformViewsController.this.usesVirtualDisplay(i16)) {
                view = CustomPlatformViewsController.this.vdControllers.get(Integer.valueOf(i16)).getView();
            } else {
                PlatformView platformView = (PlatformView) CustomPlatformViewsController.this.platformViews.get(i16);
                if (platformView == null) {
                    Log.e(CustomPlatformViewsController.TAG, "Setting direction to an unknown view with id: " + i16);
                    return;
                }
                view = platformView.getView();
            }
            if (view != null) {
                view.setLayoutDirection(i17);
                return;
            }
            Log.e(CustomPlatformViewsController.TAG, "Setting direction to a null view with id: " + i16);
        }

        @Override // io.flutter.embedding.engine.systemchannels.PlatformViewsChannel.PlatformViewsHandler
        public void synchronizeToNativeViewHierarchy(boolean z16) {
            CustomPlatformViewsController.this.synchronizeToNativeViewHierarchy = z16;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void configureForHybridComposition(PlatformView platformView, PlatformViewsChannel.PlatformViewCreationRequest platformViewCreationRequest) {
        enforceMinimumAndroidApiVersion(19);
        Log.i(TAG, "Using hybrid composition for platform view: " + platformViewCreationRequest.viewId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long configureForVirtualDisplay(PlatformView platformView, final PlatformViewsChannel.PlatformViewCreationRequest platformViewCreationRequest) {
        enforceMinimumAndroidApiVersion(20);
        Log.i(TAG, "Hosting view in a virtual display for platform view: " + platformViewCreationRequest.viewId);
        PlatformViewRenderTarget platformViewRenderTargetMakePlatformViewRenderTarget = makePlatformViewRenderTarget(this.textureRegistry);
        VirtualDisplayController virtualDisplayControllerCreate = VirtualDisplayController.create(this.context, this.accessibilityEventsDelegate, platformView, platformViewRenderTargetMakePlatformViewRenderTarget, toPhysicalPixels(platformViewCreationRequest.logicalWidth), toPhysicalPixels(platformViewCreationRequest.logicalHeight), platformViewCreationRequest.viewId, null, new View.OnFocusChangeListener() { // from class: io.flutter.plugin.platform.CustomPlatformViewsController$$d
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z16) {
                this.f271314d.lambda$configureForVirtualDisplay$0(platformViewCreationRequest, view, z16);
            }
        });
        if (virtualDisplayControllerCreate != null) {
            this.vdControllers.put(Integer.valueOf(platformViewCreationRequest.viewId), virtualDisplayControllerCreate);
            View view = platformView.getView();
            this.contextToEmbeddedView.put(view.getContext(), view);
            return platformViewRenderTargetMakePlatformViewRenderTarget.getId();
        }
        throw new IllegalStateException("Failed creating virtual display for a " + platformViewCreationRequest.viewType + " with id: " + platformViewCreationRequest.viewId);
    }

    private void diposeAllViews() {
        while (this.platformViews.size() > 0) {
            this.channelHandler.dispose(this.platformViews.keyAt(0));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void enforceMinimumAndroidApiVersion(int i16) {
        int i17 = Build.VERSION.SDK_INT;
        if (i17 >= i16) {
            return;
        }
        throw new IllegalStateException("Trying to use platform views with API " + i17 + ", required API level is: " + i16);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ensureValidRequest(PlatformViewsChannel.PlatformViewCreationRequest platformViewCreationRequest) {
        if (validateDirection(platformViewCreationRequest.direction)) {
            return;
        }
        throw new IllegalStateException("Trying to create a view with unknown direction value: " + platformViewCreationRequest.direction + "(view id: " + platformViewCreationRequest.viewId + ")");
    }

    private void finishFrame(boolean z16) {
        for (int i16 = 0; i16 < this.overlayLayerViews.size(); i16++) {
            int iKeyAt = this.overlayLayerViews.keyAt(i16);
            PlatformOverlayView platformOverlayViewValueAt = this.overlayLayerViews.valueAt(i16);
            if (this.currentFrameUsedOverlayLayerIds.contains(Integer.valueOf(iKeyAt))) {
                this.flutterView.attachOverlaySurfaceToRender(platformOverlayViewValueAt);
                z16 &= platformOverlayViewValueAt.acquireLatestImage();
            } else {
                if (!this.flutterViewConvertedToImageView) {
                    platformOverlayViewValueAt.detachFromRenderer();
                }
                platformOverlayViewValueAt.setVisibility(8);
                this.flutterView.removeView(platformOverlayViewValueAt);
            }
        }
        for (int i17 = 0; i17 < this.platformViewParent.size(); i17++) {
            int iKeyAt2 = this.platformViewParent.keyAt(i17);
            FlutterMutatorView flutterMutatorView = this.platformViewParent.get(iKeyAt2);
            if (!this.currentFrameUsedPlatformViewIds.contains(Integer.valueOf(iKeyAt2)) || (!z16 && this.synchronizeToNativeViewHierarchy)) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                a.d(flutterMutatorView, arrayList.toArray(), "io/flutter/plugin/platform/CustomPlatformViewsController", "finishFrame", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                flutterMutatorView.setVisibility(((Integer) arrayList.get(0)).intValue());
                a.f(flutterMutatorView, "io/flutter/plugin/platform/CustomPlatformViewsController", "finishFrame", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                a.d(flutterMutatorView, arrayList2.toArray(), "io/flutter/plugin/platform/CustomPlatformViewsController", "finishFrame", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                flutterMutatorView.setVisibility(((Integer) arrayList2.get(0)).intValue());
                a.f(flutterMutatorView, "io/flutter/plugin/platform/CustomPlatformViewsController", "finishFrame", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getDisplayDensity() {
        return this.context.getResources().getDisplayMetrics().density;
    }

    private void initializeRootImageViewIfNeeded() {
        if (!this.synchronizeToNativeViewHierarchy || this.flutterViewConvertedToImageView) {
            return;
        }
        this.flutterView.convertToImageView();
        this.flutterViewConvertedToImageView = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$configureForTextureLayerComposition$1(PlatformViewsChannel.PlatformViewCreationRequest platformViewCreationRequest, View view, boolean z16) {
        if (z16) {
            this.platformViewsChannel.invokeViewFocused(platformViewCreationRequest.viewId);
            return;
        }
        TextInputPlugin textInputPlugin = this.textInputPlugin;
        if (textInputPlugin != null) {
            textInputPlugin.clearPlatformViewClient(platformViewCreationRequest.viewId);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$configureForVirtualDisplay$0(PlatformViewsChannel.PlatformViewCreationRequest platformViewCreationRequest, View view, boolean z16) {
        if (z16) {
            this.platformViewsChannel.invokeViewFocused(platformViewCreationRequest.viewId);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initializePlatformViewIfNeeded$2(int i16, View view, boolean z16) {
        if (z16) {
            this.platformViewsChannel.invokeViewFocused(i16);
            return;
        }
        TextInputPlugin textInputPlugin = this.textInputPlugin;
        if (textInputPlugin != null) {
            textInputPlugin.clearPlatformViewClient(i16);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onEndFrame$3() {
        finishFrame(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lockInputConnection(VirtualDisplayController virtualDisplayController) {
        TextInputPlugin textInputPlugin = this.textInputPlugin;
        if (textInputPlugin == null) {
            return;
        }
        textInputPlugin.lockPlatformViewInputConnection();
        virtualDisplayController.onInputConnectionLocked();
    }

    private static PlatformViewRenderTarget makePlatformViewRenderTarget(TextureRegistry textureRegistry) {
        if (enableSurfaceProducerRenderTarget && Build.VERSION.SDK_INT >= 29) {
            TextureRegistry.SurfaceProducer surfaceProducerCreateSurfaceProducer = textureRegistry.createSurfaceProducer();
            Log.i(TAG, "PlatformView is using SurfaceProducer backend");
            return new SurfaceProducerPlatformViewRenderTarget(surfaceProducerCreateSurfaceProducer);
        }
        if (!enableImageRenderTarget || Build.VERSION.SDK_INT < 29) {
            TextureRegistry.SurfaceTextureEntry surfaceTextureEntryCreateSurfaceTexture = textureRegistry.createSurfaceTexture();
            Log.i(TAG, "PlatformView is using SurfaceTexture backend");
            return new SurfaceTexturePlatformViewRenderTarget(surfaceTextureEntryCreateSurfaceTexture);
        }
        TextureRegistry.ImageTextureEntry imageTextureEntryCreateImageTexture = textureRegistry.createImageTexture();
        Log.i(TAG, "PlatformView is using ImageReader backend");
        return new ImageReaderPlatformViewRenderTarget(imageTextureEntryCreateImageTexture);
    }

    private void maybeInvokeOnFlutterViewAttached(PlatformView platformView) {
        FlutterView flutterView = this.flutterView;
        if (flutterView == null) {
            Log.i(TAG, "null flutterView");
        } else {
            platformView.onFlutterViewAttached(flutterView);
        }
    }

    private static MotionEvent.PointerCoords parsePointerCoords(Object obj, float f16) {
        List list = (List) obj;
        MotionEvent.PointerCoords pointerCoords = new MotionEvent.PointerCoords();
        pointerCoords.orientation = (float) ((Double) list.get(0)).doubleValue();
        pointerCoords.pressure = (float) ((Double) list.get(1)).doubleValue();
        pointerCoords.size = (float) ((Double) list.get(2)).doubleValue();
        double d16 = f16;
        pointerCoords.toolMajor = (float) (((Double) list.get(3)).doubleValue() * d16);
        pointerCoords.toolMinor = (float) (((Double) list.get(4)).doubleValue() * d16);
        pointerCoords.touchMajor = (float) (((Double) list.get(5)).doubleValue() * d16);
        pointerCoords.touchMinor = (float) (((Double) list.get(6)).doubleValue() * d16);
        pointerCoords.x = (float) (((Double) list.get(7)).doubleValue() * d16);
        pointerCoords.y = (float) (((Double) list.get(8)).doubleValue() * d16);
        return pointerCoords;
    }

    private static List<MotionEvent.PointerCoords> parsePointerCoordsList(Object obj, float f16) {
        ArrayList arrayList = new ArrayList();
        Iterator it = ((List) obj).iterator();
        while (it.hasNext()) {
            arrayList.add(parsePointerCoords(it.next(), f16));
        }
        return arrayList;
    }

    private static MotionEvent.PointerProperties parsePointerProperties(Object obj) {
        List list = (List) obj;
        MotionEvent.PointerProperties pointerProperties = new MotionEvent.PointerProperties();
        pointerProperties.id = ((Integer) list.get(0)).intValue();
        pointerProperties.toolType = ((Integer) list.get(1)).intValue();
        return pointerProperties;
    }

    private static List<MotionEvent.PointerProperties> parsePointerPropertiesList(Object obj) {
        ArrayList arrayList = new ArrayList();
        Iterator it = ((List) obj).iterator();
        while (it.hasNext()) {
            arrayList.add(parsePointerProperties(it.next()));
        }
        return arrayList;
    }

    private void removeOverlaySurfaces() {
        if (this.flutterView == null) {
            Log.e(TAG, "removeOverlaySurfaces called while flutter view is null");
            return;
        }
        for (int i16 = 0; i16 < this.overlayLayerViews.size(); i16++) {
            this.flutterView.removeView(this.overlayLayerViews.valueAt(i16));
        }
        this.overlayLayerViews.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int toLogicalPixels(double d16, float f16) {
        return (int) Math.round(d16 / f16);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void unlockInputConnection(VirtualDisplayController virtualDisplayController) {
        TextInputPlugin textInputPlugin = this.textInputPlugin;
        if (textInputPlugin == null) {
            return;
        }
        textInputPlugin.unlockPlatformViewInputConnection();
        virtualDisplayController.onInputConnectionUnlocked();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean validateDirection(int i16) {
        return i16 == 0 || i16 == 1;
    }

    @Override // io.flutter.plugin.platform.PlatformViewsController
    public void attach(Context context, TextureRegistry textureRegistry, DartExecutor dartExecutor) {
        if (this.context != null) {
            throw new AssertionError("A PlatformViewsController can only be attached to a single output target.\nattach was called while the PlatformViewsController was already attached.");
        }
        this.context = context;
        this.textureRegistry = textureRegistry;
        PlatformViewsChannel platformViewsChannel = new PlatformViewsChannel(dartExecutor);
        this.platformViewsChannel = platformViewsChannel;
        platformViewsChannel.setPlatformViewsHandler(this.channelHandler);
    }

    @Override // io.flutter.plugin.platform.PlatformViewsController, io.flutter.plugin.platform.PlatformViewsAccessibilityDelegate
    public void attachAccessibilityBridge(AccessibilityBridge accessibilityBridge) {
        this.accessibilityEventsDelegate.setAccessibilityBridge(accessibilityBridge);
    }

    @Override // io.flutter.plugin.platform.PlatformViewsController
    public void attachTextInputPlugin(TextInputPlugin textInputPlugin) {
        this.textInputPlugin = textInputPlugin;
    }

    @Override // io.flutter.plugin.platform.PlatformViewsController
    public void attachToFlutterRenderer(FlutterRenderer flutterRenderer) {
        this.androidTouchProcessor = new AndroidTouchProcessor(flutterRenderer, true);
    }

    @Override // io.flutter.plugin.platform.PlatformViewsController
    public void attachToView(FlutterView flutterView) {
        this.flutterView = flutterView;
        for (int i16 = 0; i16 < this.viewWrappers.size(); i16++) {
            this.flutterView.addView(this.viewWrappers.valueAt(i16));
        }
        for (int i17 = 0; i17 < this.platformViewParent.size(); i17++) {
            this.flutterView.addView(this.platformViewParent.valueAt(i17));
        }
        for (int i18 = 0; i18 < this.platformViews.size(); i18++) {
            this.platformViews.valueAt(i18).onFlutterViewAttached(this.flutterView);
        }
    }

    @Override // io.flutter.plugin.platform.PlatformViewsController
    public boolean checkInputConnectionProxy(View view) {
        if (view == null || !this.contextToEmbeddedView.containsKey(view.getContext())) {
            return false;
        }
        View view2 = this.contextToEmbeddedView.get(view.getContext());
        if (view2 == view) {
            return true;
        }
        return view2.checkInputConnectionProxy(view);
    }

    @Override // io.flutter.plugin.platform.PlatformViewsController
    public long configureForTextureLayerComposition(PlatformView platformView, final PlatformViewsChannel.PlatformViewCreationRequest platformViewCreationRequest) {
        PlatformViewWrapper platformViewWrapper;
        long j16;
        enforceMinimumAndroidApiVersion(23);
        Log.i(TAG, "Hosting view in view hierarchy for platform view: " + platformViewCreationRequest.viewId);
        int physicalPixels = toPhysicalPixels(platformViewCreationRequest.logicalWidth);
        int physicalPixels2 = toPhysicalPixels(platformViewCreationRequest.logicalHeight);
        if (this.usesSoftwareRendering) {
            platformViewWrapper = new PlatformViewWrapper(this.context);
            j16 = -1;
        } else {
            PlatformViewRenderTarget platformViewRenderTargetMakePlatformViewRenderTarget = makePlatformViewRenderTarget(this.textureRegistry);
            PlatformViewWrapper platformViewWrapper2 = new PlatformViewWrapper(this.context, platformViewRenderTargetMakePlatformViewRenderTarget);
            long id6 = platformViewRenderTargetMakePlatformViewRenderTarget.getId();
            platformViewWrapper = platformViewWrapper2;
            j16 = id6;
        }
        platformViewWrapper.setTouchProcessor(this.androidTouchProcessor);
        platformViewWrapper.resizeRenderTarget(physicalPixels, physicalPixels2);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(physicalPixels, physicalPixels2);
        int physicalPixels3 = toPhysicalPixels(platformViewCreationRequest.logicalTop);
        int physicalPixels4 = toPhysicalPixels(platformViewCreationRequest.logicalLeft);
        layoutParams.topMargin = physicalPixels3;
        layoutParams.leftMargin = physicalPixels4;
        platformViewWrapper.setLayoutParams(layoutParams);
        View view = platformView.getView();
        view.setLayoutParams(new FrameLayout.LayoutParams(physicalPixels, physicalPixels2));
        view.setImportantForAccessibility(4);
        platformViewWrapper.addView(view);
        platformViewWrapper.setOnDescendantFocusChangeListener(new View.OnFocusChangeListener() { // from class: io.flutter.plugin.platform.CustomPlatformViewsController$$b
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view2, boolean z16) {
                this.f271310d.lambda$configureForTextureLayerComposition$1(platformViewCreationRequest, view2, z16);
            }
        });
        this.flutterView.addView(platformViewWrapper);
        this.viewWrappers.append(platformViewCreationRequest.viewId, platformViewWrapper);
        maybeInvokeOnFlutterViewAttached(platformView);
        return j16;
    }

    @Override // io.flutter.plugin.platform.PlatformViewsController
    public FlutterOverlaySurface createOverlaySurface(PlatformOverlayView platformOverlayView) {
        int i16 = this.nextOverlayLayerId;
        this.nextOverlayLayerId = i16 + 1;
        this.overlayLayerViews.put(i16, platformOverlayView);
        return new FlutterOverlaySurface(i16, platformOverlayView.getSurface());
    }

    @Override // io.flutter.plugin.platform.PlatformViewsController
    public PlatformView createPlatformView(PlatformViewsChannel.PlatformViewCreationRequest platformViewCreationRequest, boolean z16) {
        PlatformViewFactory factory = this.registry.getFactory(platformViewCreationRequest.viewType);
        if (factory == null) {
            throw new IllegalStateException("Trying to create a platform view of unregistered type: " + platformViewCreationRequest.viewType);
        }
        PlatformView platformViewCreate = factory.create(z16 ? new MutableContextWrapper(this.context) : this.context, platformViewCreationRequest.viewId, platformViewCreationRequest.params != null ? factory.getCreateArgsCodec().decodeMessage(platformViewCreationRequest.params) : null);
        View view = platformViewCreate.getView();
        if (view == null) {
            throw new IllegalStateException("PlatformView#getView() returned null, but an Android view reference was expected.");
        }
        view.setLayoutDirection(platformViewCreationRequest.direction);
        this.platformViews.put(platformViewCreationRequest.viewId, platformViewCreate);
        maybeInvokeOnFlutterViewAttached(platformViewCreate);
        return platformViewCreate;
    }

    @Override // io.flutter.plugin.platform.PlatformViewsController
    public void destroyOverlaySurfaces() {
        Log.i(TAG, "overlayLayerViews size=" + this.overlayLayerViews.size());
        for (int i16 = 0; i16 < this.overlayLayerViews.size(); i16++) {
            PlatformOverlayView platformOverlayViewValueAt = this.overlayLayerViews.valueAt(i16);
            platformOverlayViewValueAt.detachFromRenderer();
            platformOverlayViewValueAt.closeImageReader();
        }
    }

    @Override // io.flutter.plugin.platform.PlatformViewsController
    public void detach() {
        PlatformViewsChannel platformViewsChannel = this.platformViewsChannel;
        if (platformViewsChannel != null) {
            platformViewsChannel.setPlatformViewsHandler(null);
        }
        destroyOverlaySurfaces();
        this.platformViewsChannel = null;
        this.context = null;
        this.textureRegistry = null;
    }

    @Override // io.flutter.plugin.platform.PlatformViewsController, io.flutter.plugin.platform.PlatformViewsAccessibilityDelegate
    public void detachAccessibilityBridge() {
        this.accessibilityEventsDelegate.setAccessibilityBridge(null);
    }

    @Override // io.flutter.plugin.platform.PlatformViewsController
    public void detachFromView() {
        for (int i16 = 0; i16 < this.viewWrappers.size(); i16++) {
            this.flutterView.removeView(this.viewWrappers.valueAt(i16));
        }
        for (int i17 = 0; i17 < this.platformViewParent.size(); i17++) {
            this.flutterView.removeView(this.platformViewParent.valueAt(i17));
        }
        destroyOverlaySurfaces();
        removeOverlaySurfaces();
        this.flutterView = null;
        this.flutterViewConvertedToImageView = false;
        for (int i18 = 0; i18 < this.platformViews.size(); i18++) {
            this.platformViews.valueAt(i18).onFlutterViewDetached();
        }
    }

    @Override // io.flutter.plugin.platform.PlatformViewsController
    public void detachTextInputPlugin() {
        this.textInputPlugin = null;
    }

    @Override // io.flutter.plugin.platform.PlatformViewsController
    public void disposePlatformView(int i16) {
        this.channelHandler.dispose(i16);
    }

    @Override // io.flutter.plugin.platform.PlatformViewsController
    public SparseArray<PlatformOverlayView> getOverlayLayerViews() {
        return this.overlayLayerViews;
    }

    @Override // io.flutter.plugin.platform.PlatformViewsController, io.flutter.plugin.platform.PlatformViewsAccessibilityDelegate
    public View getPlatformViewById(int i16) {
        if (usesVirtualDisplay(i16)) {
            return this.vdControllers.get(Integer.valueOf(i16)).getView();
        }
        PlatformView platformView = this.platformViews.get(i16);
        if (platformView == null) {
            return null;
        }
        return platformView.getView();
    }

    @Override // io.flutter.plugin.platform.PlatformViewsController
    public PlatformViewRegistry getRegistry() {
        return this.registry;
    }

    @Override // io.flutter.plugin.platform.PlatformViewsController
    public void initializePlatformViewIfNeeded(final int i16) {
        PlatformView platformView = this.platformViews.get(i16);
        if (platformView == null) {
            throw new IllegalStateException("Platform view hasn't been initialized from the platform view channel.");
        }
        if (this.platformViewParent.get(i16) != null) {
            return;
        }
        View view = platformView.getView();
        if (view == null) {
            throw new IllegalStateException("PlatformView#getView() returned null, but an Android view reference was expected.");
        }
        if (view.getParent() != null) {
            throw new IllegalStateException("The Android view returned from PlatformView#getView() was already added to a parent view.");
        }
        Context context = this.context;
        FlutterMutatorView flutterMutatorView = new FlutterMutatorView(context, context.getResources().getDisplayMetrics().density, this.androidTouchProcessor);
        flutterMutatorView.setOnDescendantFocusChangeListener(new View.OnFocusChangeListener() { // from class: io.flutter.plugin.platform.CustomPlatformViewsController$$c
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view2, boolean z16) {
                this.f271312d.lambda$initializePlatformViewIfNeeded$2(i16, view2, z16);
            }
        });
        this.platformViewParent.put(i16, flutterMutatorView);
        view.setImportantForAccessibility(4);
        flutterMutatorView.addView(view);
        this.flutterView.addView(flutterMutatorView);
    }

    @Override // io.flutter.plugin.platform.PlatformViewsController
    public void onAttachedToJNI() {
    }

    @Override // io.flutter.plugin.platform.PlatformViewsController
    public void onBeginFrame() {
        this.currentFrameUsedOverlayLayerIds.clear();
        this.currentFrameUsedPlatformViewIds.clear();
    }

    @Override // io.flutter.plugin.platform.PlatformViewsController
    public void onDetachedFromJNI() {
        diposeAllViews();
    }

    @Override // io.flutter.plugin.platform.PlatformViewsController
    public void onDisplayOverlaySurface(int i16, int i17, int i18, int i19, int i26) {
        if (this.overlayLayerViews.get(i16) == null) {
            throw new IllegalStateException("The overlay surface (id:" + i16 + ") doesn't exist");
        }
        initializeRootImageViewIfNeeded();
        PlatformOverlayView platformOverlayView = this.overlayLayerViews.get(i16);
        if (platformOverlayView.getParent() == null) {
            this.flutterView.addView(platformOverlayView);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i19, i26);
        layoutParams.leftMargin = i17;
        layoutParams.topMargin = i18;
        platformOverlayView.setLayoutParams(layoutParams);
        platformOverlayView.setVisibility(0);
        platformOverlayView.bringToFront();
        this.currentFrameUsedOverlayLayerIds.add(Integer.valueOf(i16));
    }

    @Override // io.flutter.plugin.platform.PlatformViewsController
    public void onDisplayPlatformView(int i16, int i17, int i18, int i19, int i26, int i27, int i28, FlutterMutatorsStack flutterMutatorsStack) {
        initializeRootImageViewIfNeeded();
        initializePlatformViewIfNeeded(i16);
        FlutterMutatorView flutterMutatorView = this.platformViewParent.get(i16);
        flutterMutatorView.readyToDisplay(flutterMutatorsStack, i17, i18, i19, i26);
        flutterMutatorView.setVisibility(0);
        flutterMutatorView.bringToFront();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i27, i28);
        View view = this.platformViews.get(i16).getView();
        if (view != null) {
            view.setLayoutParams(layoutParams);
            view.bringToFront();
        }
        this.currentFrameUsedPlatformViewIds.add(Integer.valueOf(i16));
    }

    @Override // io.flutter.plugin.platform.PlatformViewsController
    public void onEndFrame() {
        boolean z16 = false;
        if (this.flutterViewConvertedToImageView && this.currentFrameUsedPlatformViewIds.isEmpty()) {
            this.flutterViewConvertedToImageView = false;
            this.flutterView.revertImageView(new Runnable() { // from class: io.flutter.plugin.platform.CustomPlatformViewsController$$a
                @Override // java.lang.Runnable
                public final void run() {
                    this.f271309d.lambda$onEndFrame$3();
                }
            });
        } else {
            if (this.flutterViewConvertedToImageView && this.flutterView.acquireLatestImageViewFrame()) {
                z16 = true;
            }
            finishFrame(z16);
        }
    }

    @Override // io.flutter.plugin.platform.PlatformViewsController
    public void onPreEngineRestart() {
        diposeAllViews();
    }

    @Override // io.flutter.plugin.platform.PlatformViewsController
    public void onResume() {
        Iterator<VirtualDisplayController> it = this.vdControllers.values().iterator();
        while (it.hasNext()) {
            it.next().resetSurface();
        }
    }

    @Override // io.flutter.plugin.platform.PlatformViewsController
    public void onTrimMemory(int i16) {
        if (i16 < 40) {
            return;
        }
        Iterator<VirtualDisplayController> it = this.vdControllers.values().iterator();
        while (it.hasNext()) {
            it.next().clearSurface();
        }
    }

    @Override // io.flutter.plugin.platform.PlatformViewsController
    public void setSoftwareRendering(boolean z16) {
        this.usesSoftwareRendering = z16;
    }

    @Override // io.flutter.plugin.platform.PlatformViewsController
    public MotionEvent toMotionEvent(float f16, PlatformViewsChannel.PlatformViewTouch platformViewTouch, boolean z16) {
        MotionEvent motionEventPop = this.motionEventTracker.pop(MotionEventTracker.MotionEventId.from(platformViewTouch.motionEventId));
        if (!z16 && motionEventPop != null) {
            return motionEventPop;
        }
        return MotionEvent.obtain(platformViewTouch.downTime.longValue(), platformViewTouch.eventTime.longValue(), platformViewTouch.action, platformViewTouch.pointerCount, (MotionEvent.PointerProperties[]) parsePointerPropertiesList(platformViewTouch.rawPointerPropertiesList).toArray(new MotionEvent.PointerProperties[platformViewTouch.pointerCount]), (MotionEvent.PointerCoords[]) parsePointerCoordsList(platformViewTouch.rawPointerCoords, f16).toArray(new MotionEvent.PointerCoords[platformViewTouch.pointerCount]), platformViewTouch.metaState, platformViewTouch.buttonState, platformViewTouch.xPrecision, platformViewTouch.yPrecision, platformViewTouch.deviceId, platformViewTouch.edgeFlags, platformViewTouch.source, platformViewTouch.flags);
    }

    public int toPhysicalPixels(double d16) {
        return (int) Math.round(d16 * getDisplayDensity());
    }

    @Override // io.flutter.plugin.platform.PlatformViewsController, io.flutter.plugin.platform.PlatformViewsAccessibilityDelegate
    public boolean usesVirtualDisplay(int i16) {
        return this.vdControllers.containsKey(Integer.valueOf(i16));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int toLogicalPixels(double d16) {
        return toLogicalPixels(d16, getDisplayDensity());
    }

    @Override // io.flutter.plugin.platform.PlatformViewsController
    public FlutterOverlaySurface createOverlaySurface() {
        return createOverlaySurface(new PlatformOverlayView(this.flutterView.getContext(), this.flutterView.getWidth(), this.flutterView.getHeight(), this.accessibilityEventsDelegate));
    }
}
