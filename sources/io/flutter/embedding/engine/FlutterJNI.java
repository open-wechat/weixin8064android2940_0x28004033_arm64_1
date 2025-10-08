package io.flutter.embedding.engine;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.os.Build;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.util.Size;
import android.util.TypedValue;
import android.view.Surface;
import ie0.a;
import io.flutter.Log;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.embedding.engine.dart.PlatformMessageHandler;
import io.flutter.embedding.engine.deferredcomponents.DeferredComponentManager;
import io.flutter.embedding.engine.mutatorsstack.FlutterMutatorsStack;
import io.flutter.embedding.engine.renderer.FlutterNextFrameDisplayListener;
import io.flutter.embedding.engine.renderer.FlutterUiDisplayListener;
import io.flutter.embedding.engine.renderer.SurfaceTextureWrapper;
import io.flutter.embedding.engine.systemchannels.SettingsChannel;
import io.flutter.plugin.common.StandardMessageCodec;
import io.flutter.plugin.localization.LocalizationPlugin;
import io.flutter.plugin.platform.PlatformViewsController;
import io.flutter.util.ImmediateExecutor;
import io.flutter.util.Preconditions;
import io.flutter.view.AccessibilityBridge;
import io.flutter.view.FlutterCallbackInformation;
import io.flutter.view.TextureRegistry;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes12.dex */
public class FlutterJNI {
    private static final String TAG = "FlutterJNI";
    private static AsyncWaitForVsyncDelegate asyncWaitForVsyncDelegate = null;
    private static float displayDensity = -1.0f;
    private static float displayHeight = -1.0f;
    private static float displayWidth = -1.0f;
    private static boolean initCalled = false;
    private static boolean loadLibraryCalled = false;
    private static boolean prefetchDefaultFontManagerCalled = false;
    private static float refreshRateFPS = 60.0f;
    private static String vmServiceUri;
    private byte _hellAccFlag_;
    private AccessibilityDelegate accessibilityDelegate;
    private DeferredComponentManager deferredComponentManager;
    private String isolateGroupName;
    private LocalizationPlugin localizationPlugin;
    private TaskRunnerJNI mUITaskRunnerJNI;
    private Long nativeShellHolderId;
    private PlatformMessageHandler platformMessageHandler;
    private PlatformViewsController platformViewsController;
    private ReentrantReadWriteLock shellHolderLock = new ReentrantReadWriteLock();
    private boolean operateSurfaceOnBackground = true;
    private final Set<FlutterEngine.EngineLifecycleListener> engineLifecycleListeners = new CopyOnWriteArraySet();
    private final Set<FlutterUiDisplayListener> flutterUiDisplayListeners = new CopyOnWriteArraySet();
    private Executor backgroundExecutor = new ImmediateExecutor();
    private final Set<FlutterNextFrameDisplayListener> flutterNextFrameDisplayListeners = new CopyOnWriteArraySet();
    private final Set<EngineDataReportListener> dataReportListeners = new CopyOnWriteArraySet();
    private final Looper mainLooper = Looper.getMainLooper();

    /* renamed from: io.flutter.embedding.engine.FlutterJNI$1 */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ Long val$localNativeShellHolderId;

        public AnonymousClass1(Long l16) {
            l = l16;
        }

        @Override // java.lang.Runnable
        public void run() {
            Log.i(FlutterJNI.TAG, "nativeDestroy started");
            long jCurrentTimeMillis = System.currentTimeMillis();
            FlutterJNI.this.nativeDestroy(l.longValue());
            Log.i(FlutterJNI.TAG, "nativeDestroy completed: " + (System.currentTimeMillis() - jCurrentTimeMillis));
        }
    }

    /* renamed from: io.flutter.embedding.engine.FlutterJNI$2 */
    public class AnonymousClass2 implements Runnable {
        final /* synthetic */ Surface val$localSurface;
        final /* synthetic */ long val$shellHolderId;

        public AnonymousClass2(long j16, Surface surface) {
            j = j16;
            surface = surface;
        }

        @Override // java.lang.Runnable
        public void run() {
            Log.i(FlutterJNI.TAG, "nativeSurfaceCreated start: " + j);
            FlutterJNI.this.nativeSurfaceCreated(j, surface);
            Log.i(FlutterJNI.TAG, "nativeSurfaceCreated end: " + j);
        }
    }

    /* renamed from: io.flutter.embedding.engine.FlutterJNI$3 */
    public class AnonymousClass3 implements Runnable {
        final /* synthetic */ int val$localHeight;
        final /* synthetic */ int val$localWidth;
        final /* synthetic */ long val$shellHolderId;

        public AnonymousClass3(long j16, int i16, int i17) {
            j = j16;
            i = i16;
            i = i17;
        }

        @Override // java.lang.Runnable
        public void run() {
            Log.i(FlutterJNI.TAG, "nativeSurfaceChanged start: " + j);
            FlutterJNI.this.nativeSurfaceChanged(j, i, i);
            Log.i(FlutterJNI.TAG, "nativeSurfaceChanged end: " + j);
        }
    }

    /* renamed from: io.flutter.embedding.engine.FlutterJNI$4 */
    public class AnonymousClass4 implements Runnable {
        final /* synthetic */ long val$shellHolderId;

        public AnonymousClass4(long j16) {
            j = j16;
        }

        @Override // java.lang.Runnable
        public void run() {
            Log.i(FlutterJNI.TAG, "nativeSurfaceDestroyed start: " + j);
            FlutterJNI.this.nativeSurfaceDestroyed(j);
            Log.i(FlutterJNI.TAG, "nativeSurfaceDestroyed end: " + j);
        }
    }

    public interface AccessibilityDelegate {
        void updateCustomAccessibilityActions(ByteBuffer byteBuffer, String[] strArr);

        void updateSemantics(ByteBuffer byteBuffer, String[] strArr, ByteBuffer[] byteBufferArr);
    }

    /* loaded from: classes11.dex */
    public enum AppForegroundState {
        UNKNOWN,
        BACKGROUND,
        FLOAT_WINDOW_FOREGROUND,
        FOREGROUND
    }

    public interface AsyncWaitForVsyncDelegate {
        void asyncWaitForVsync(long j16);
    }

    /* loaded from: classes11.dex */
    public static class Factory {
        public FlutterJNI provideFlutterJNI() {
            return new FlutterJNI();
        }
    }

    private static void asyncWaitForVsync(long j16) {
        AsyncWaitForVsyncDelegate asyncWaitForVsyncDelegate2 = asyncWaitForVsyncDelegate;
        if (asyncWaitForVsyncDelegate2 == null) {
            throw new IllegalStateException("An AsyncWaitForVsyncDelegate must be registered with FlutterJNI before asyncWaitForVsync() is invoked.");
        }
        asyncWaitForVsyncDelegate2.asyncWaitForVsync(j16);
    }

    public static Bitmap decodeImage(ByteBuffer byteBuffer, final long j16) {
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                return ImageDecoder.decodeBitmap(ImageDecoder.createSource(byteBuffer), new ImageDecoder.OnHeaderDecodedListener() { // from class: io.flutter.embedding.engine.FlutterJNI$$a
                    @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
                    public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
                        FlutterJNI.lambda$decodeImage$0(j16, imageDecoder, imageInfo, source);
                    }
                });
            } catch (IOException e16) {
                Log.e(TAG, "Failed to decode image", e16);
            }
        }
        return null;
    }

    private void ensureAttachedToNative() {
        if (this.nativeShellHolderId == null) {
            throw new RuntimeException("Cannot execute operation because FlutterJNI is not attached to native.");
        }
    }

    private void ensureNotAttachedToNative() {
        if (this.nativeShellHolderId != null) {
            throw new RuntimeException("Cannot execute operation because FlutterJNI is attached to native.");
        }
    }

    private void ensureRunningOnMainThread() {
        if (Looper.myLooper() == this.mainLooper) {
            return;
        }
        throw new RuntimeException("Methods marked with @UiThread must be executed on the main thread. Current thread: " + Thread.currentThread().getName());
    }

    @Deprecated
    public static String getObservatoryUri() {
        return vmServiceUri;
    }

    public static String getVMServiceUri() {
        return vmServiceUri;
    }

    private void handlePlatformMessageResponse(int i16, ByteBuffer byteBuffer) {
        PlatformMessageHandler platformMessageHandler = this.platformMessageHandler;
        if (platformMessageHandler != null) {
            platformMessageHandler.handlePlatformMessageResponse(i16, byteBuffer);
        }
    }

    public static /* synthetic */ void lambda$decodeImage$0(long j16, ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
        imageDecoder.setTargetColorSpace(ColorSpace.get(ColorSpace.Named.SRGB));
        imageDecoder.setAllocator(1);
        Size size = imageInfo.getSize();
        nativeImageHeaderCallback(j16, size.getWidth(), size.getHeight());
    }

    public static native void nativeAfterInit();

    private native long nativeAttach(FlutterJNI flutterJNI, long j16, String str);

    private native long nativeAttachNotInMainThread(FlutterJNI flutterJNI, long j16, String str);

    private native void nativeCleanupMessageData(long j16);

    private native void nativeClearCurrentSurface(long j16);

    private native void nativeDeferredComponentInstallFailure(int i16, String str, boolean z16);

    public native void nativeDestroy(long j16);

    private native void nativeDispatchEmptyPlatformMessage(long j16, String str, int i16);

    private native void nativeDispatchPlatformMessage(long j16, String str, ByteBuffer byteBuffer, int i16, int i17);

    private native void nativeDispatchPointerDataPacket(long j16, ByteBuffer byteBuffer, int i16);

    private native void nativeDispatchSemanticsAction(long j16, int i16, int i17, ByteBuffer byteBuffer, int i18);

    private native void nativeDumpGPUMemoryStatistics(long j16, boolean z16);

    private native boolean nativeFlutterTextUtilsIsEmoji(int i16);

    private native boolean nativeFlutterTextUtilsIsEmojiModifier(int i16);

    private native boolean nativeFlutterTextUtilsIsEmojiModifierBase(int i16);

    private native boolean nativeFlutterTextUtilsIsRegionalIndicator(int i16);

    private native boolean nativeFlutterTextUtilsIsVariationSelector(int i16);

    private native Bitmap nativeGetBitmap(long j16);

    private native long nativeGetGPUMemoryUsageInBytes(long j16);

    private native boolean nativeGetIsSoftwareRenderingEnabled();

    public static native void nativeImageHeaderCallback(long j16, int i16, int i17);

    private static native void nativeInit(Context context, String[] strArr, String str, String str2, String str3, long j16, boolean z16);

    private static native void nativeInitNotInMainThread(Context context, String[] strArr, String str, String str2, String str3, long j16);

    private native void nativeInstallNextFrameCallback(long j16);

    private native void nativeInvokePlatformMessageEmptyResponseCallback(long j16, int i16);

    private native void nativeInvokePlatformMessageResponseCallback(long j16, int i16, ByteBuffer byteBuffer, int i17);

    private native void nativeLoadDartDeferredLibrary(long j16, int i16, String[] strArr);

    @Deprecated
    public static native FlutterCallbackInformation nativeLookupCallbackInformation(long j16);

    private native void nativeMarkFlutterViewDraw(long j16);

    private native void nativeMarkTextureFrameAvailable(long j16, long j17);

    private native void nativeNotifyLowMemoryWarning(long j16);

    private native void nativeOnVsync(long j16, long j17, long j18);

    private native void nativePauseScheduleFrame(long j16);

    private native void nativePreCreateThreadMerger(long j16, boolean z16);

    private static native void nativePrefetchDefaultFontManager(String str);

    private native void nativeRegisterImageTexture(long j16, long j17, WeakReference<TextureRegistry.ImageConsumer> weakReference);

    private native void nativeRegisterTexture(long j16, long j17, WeakReference<SurfaceTextureWrapper> weakReference);

    private native void nativeReleaseGPUResource(long j16, boolean z16);

    private native void nativeRequestDrawLastFrame(long j16);

    private native void nativeResumeScheduleFrame(long j16);

    private native void nativeRunBundleAndSnapshotFromLibrary(long j16, String str, String str2, String str3, AssetManager assetManager, List<String> list);

    private native void nativeScheduleFrame(long j16);

    private native void nativeSetAccessibilityFeatures(long j16, int i16);

    private static native void nativeSetLogHandler(long j16);

    private native void nativeSetSemanticsEnabled(long j16, boolean z16);

    private native void nativeSetViewportMetrics(long j16, float f16, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29, int i36, int i37, int i38, int i39, int i46, int i47, int i48, int[] iArr, int[] iArr2, int[] iArr3, int i49);

    private native FlutterJNI nativeSpawn(long j16, String str, String str2, String str3, List<String> list, boolean z16, boolean z17, boolean z18);

    public native void nativeSurfaceChanged(long j16, int i16, int i17);

    public native void nativeSurfaceCreated(long j16, Surface surface);

    public native void nativeSurfaceDestroyed(long j16);

    private native void nativeSurfaceWindowChanged(long j16, Surface surface);

    private native void nativeSwapMemoryFile(long j16, String str, boolean z16, boolean z17, boolean z18);

    private native void nativeUnregisterTexture(long j16, long j17);

    private static native void nativeUpdateAppForegroundState(int i16);

    private native void nativeUpdateDisplayMetrics(long j16);

    private native void nativeUpdateJavaAssetManager(long j16, AssetManager assetManager, String str);

    private native void nativeUpdateRefreshRate(float f16);

    private void onDataReportJSON(byte[] bArr) {
        Iterator it = new CopyOnWriteArraySet(this.dataReportListeners).iterator();
        while (it.hasNext()) {
            ((EngineDataReportListener) it.next()).onReportJSON(bArr);
        }
    }

    private void onPreEngineRestart() {
        Iterator it = new CopyOnWriteArraySet(this.engineLifecycleListeners).iterator();
        while (it.hasNext()) {
            ((FlutterEngine.EngineLifecycleListener) it.next()).onPreEngineRestart();
        }
    }

    public static void setLogHandler(long j16) {
        nativeSetLogHandler(j16);
    }

    public static void updateAppForegroundState(AppForegroundState appForegroundState) {
        nativeUpdateAppForegroundState(appForegroundState.ordinal());
    }

    private void updateCustomAccessibilityActions(ByteBuffer byteBuffer, String[] strArr) {
        ensureRunningOnMainThread();
        AccessibilityDelegate accessibilityDelegate = this.accessibilityDelegate;
        if (accessibilityDelegate != null) {
            accessibilityDelegate.updateCustomAccessibilityActions(byteBuffer, strArr);
        }
    }

    private void updateSemantics(ByteBuffer byteBuffer, String[] strArr, ByteBuffer[] byteBufferArr) {
        ensureRunningOnMainThread();
        AccessibilityDelegate accessibilityDelegate = this.accessibilityDelegate;
        if (accessibilityDelegate != null) {
            accessibilityDelegate.updateSemantics(byteBuffer, strArr, byteBufferArr);
        }
    }

    public void addDataReportListener(EngineDataReportListener engineDataReportListener) {
        this.dataReportListeners.add(engineDataReportListener);
    }

    public void addDisplayNextFrameListener(FlutterNextFrameDisplayListener flutterNextFrameDisplayListener) {
        if (this.nativeShellHolderId == null) {
            Log.e(TAG, "addDisplayNextFrameListener error nativeShellHolderId is null");
            return;
        }
        ensureRunningOnMainThread();
        this.flutterNextFrameDisplayListeners.add(flutterNextFrameDisplayListener);
        nativeInstallNextFrameCallback(this.nativeShellHolderId.longValue());
    }

    public void addEngineLifecycleListener(FlutterEngine.EngineLifecycleListener engineLifecycleListener) {
        ensureRunningOnMainThread();
        this.engineLifecycleListeners.add(engineLifecycleListener);
    }

    public void addEngineLifecycleListenerNotInMainThread(FlutterEngine.EngineLifecycleListener engineLifecycleListener) {
        synchronized (this.engineLifecycleListeners) {
            this.engineLifecycleListeners.add(engineLifecycleListener);
        }
    }

    public void addIsDisplayingFlutterUiListener(FlutterUiDisplayListener flutterUiDisplayListener) {
        ensureRunningOnMainThread();
        this.flutterUiDisplayListeners.add(flutterUiDisplayListener);
    }

    public void addIsDisplayingFlutterUiListenerNotInMainThread(FlutterUiDisplayListener flutterUiDisplayListener) {
        synchronized (this.flutterUiDisplayListeners) {
            this.flutterUiDisplayListeners.add(flutterUiDisplayListener);
        }
    }

    public void afterInitNotInMainThread() {
        nativeAfterInit();
    }

    public void attachNotInMainThread() {
        ensureNotAttachedToNative();
        this.shellHolderLock.writeLock().lock();
        try {
            this.nativeShellHolderId = Long.valueOf(performNativeAttachNotInMainThread(this));
        } finally {
            this.shellHolderLock.writeLock().unlock();
        }
    }

    public void attachToNative() {
        ensureRunningOnMainThread();
        ensureNotAttachedToNative();
        this.shellHolderLock.writeLock().lock();
        try {
            this.nativeShellHolderId = Long.valueOf(performNativeAttach(this));
        } finally {
            this.shellHolderLock.writeLock().unlock();
        }
    }

    public void attachUITaskRunner(TaskRunnerJNI taskRunnerJNI) {
        this.mUITaskRunnerJNI = taskRunnerJNI;
    }

    public void cleanupMessageData(long j16) {
        nativeCleanupMessageData(j16);
    }

    public void clearCurrentRenderSurface() {
        if (this.nativeShellHolderId == null) {
            Log.e(TAG, "clearCurrentRenderSurface error nativeShellHolderId is null");
            return;
        }
        Log.i(TAG, "clearCurrentRenderSurface");
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        long jLongValue = this.nativeShellHolderId.longValue();
        Log.i(TAG, "clearCurrentRenderSurface start: " + jLongValue);
        nativeClearCurrentSurface(jLongValue);
        Log.i(TAG, "clearCurrentRenderSurface end: " + jLongValue);
    }

    public void clearDisplayNextFrameListener() {
        ensureRunningOnMainThread();
        this.flutterNextFrameDisplayListeners.clear();
    }

    public String[] computePlatformResolvedLocale(String[] strArr) {
        if (this.localizationPlugin == null) {
            return new String[0];
        }
        ArrayList arrayList = new ArrayList();
        for (int i16 = 0; i16 < strArr.length; i16 += 3) {
            String str = strArr[i16 + 0];
            String str2 = strArr[i16 + 1];
            String str3 = strArr[i16 + 2];
            Locale.Builder builder = new Locale.Builder();
            if (!str.isEmpty()) {
                builder.setLanguage(str);
            }
            if (!str2.isEmpty()) {
                builder.setRegion(str2);
            }
            if (!str3.isEmpty()) {
                builder.setScript(str3);
            }
            arrayList.add(builder.build());
        }
        Locale localeResolveNativeLocale = this.localizationPlugin.resolveNativeLocale(arrayList);
        return localeResolveNativeLocale == null ? new String[0] : new String[]{localeResolveNativeLocale.getLanguage(), localeResolveNativeLocale.getCountry(), localeResolveNativeLocale.getScript()};
    }

    public FlutterOverlaySurface createOverlaySurface() {
        ensureRunningOnMainThread();
        PlatformViewsController platformViewsController = this.platformViewsController;
        if (platformViewsController != null) {
            return platformViewsController.createOverlaySurface();
        }
        throw new RuntimeException("platformViewsController must be set before attempting to position an overlay surface");
    }

    public void deferredComponentInstallFailure(int i16, String str, boolean z16) {
        ensureRunningOnMainThread();
        nativeDeferredComponentInstallFailure(i16, str, z16);
    }

    public void destroyOverlaySurfaces() {
        ensureRunningOnMainThread();
        PlatformViewsController platformViewsController = this.platformViewsController;
        if (platformViewsController == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to destroy an overlay surface");
        }
        platformViewsController.destroyOverlaySurfaces();
    }

    public void detachFromNativeAndReleaseResources() {
        Log.i(TAG, "detachFromNativeAndReleaseResources " + this.nativeShellHolderId);
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        Long l16 = this.nativeShellHolderId;
        this.shellHolderLock.writeLock().lock();
        try {
            this.nativeShellHolderId = null;
            this.shellHolderLock.writeLock().unlock();
            Log.i(TAG, "detachFromNativeAndReleaseResources lock end");
            this.backgroundExecutor.execute(new Runnable() { // from class: io.flutter.embedding.engine.FlutterJNI.1
                final /* synthetic */ Long val$localNativeShellHolderId;

                public AnonymousClass1(Long l162) {
                    l = l162;
                }

                @Override // java.lang.Runnable
                public void run() {
                    Log.i(FlutterJNI.TAG, "nativeDestroy started");
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    FlutterJNI.this.nativeDestroy(l.longValue());
                    Log.i(FlutterJNI.TAG, "nativeDestroy completed: " + (System.currentTimeMillis() - jCurrentTimeMillis));
                }
            });
        } catch (Throwable th6) {
            this.shellHolderLock.writeLock().unlock();
            Log.i(TAG, "detachFromNativeAndReleaseResources lock end");
            throw th6;
        }
    }

    public void detachFromNativeAndReleaseResourcesNotInMainThread() {
        Log.i(TAG, "detachFromNativeAndReleaseResourcesNotInMainThread " + this.nativeShellHolderId);
        ensureAttachedToNative();
        Long l16 = this.nativeShellHolderId;
        this.shellHolderLock.writeLock().lock();
        try {
            this.nativeShellHolderId = null;
            this.shellHolderLock.writeLock().unlock();
            Log.i(TAG, "nativeDestroy started");
            long jCurrentTimeMillis = System.currentTimeMillis();
            nativeDestroy(l16.longValue());
            Log.i(TAG, "nativeDestroy completed: " + (System.currentTimeMillis() - jCurrentTimeMillis));
        } catch (Throwable th6) {
            this.shellHolderLock.writeLock().unlock();
            throw th6;
        }
    }

    public void dispatchEmptyPlatformMessage(String str, int i16) {
        ensureRunningOnMainThread();
        if (isAttached()) {
            nativeDispatchEmptyPlatformMessage(this.nativeShellHolderId.longValue(), str, i16);
            return;
        }
        Log.w(TAG, "Tried to send a platform message to Flutter, but FlutterJNI was detached from native C++. Could not send. Channel: " + str + ". Response ID: " + i16);
    }

    public void dispatchPlatformMessage(String str, ByteBuffer byteBuffer, int i16, int i17) {
        ensureRunningOnMainThread();
        if (isAttached()) {
            nativeDispatchPlatformMessage(this.nativeShellHolderId.longValue(), str, byteBuffer, i16, i17);
            return;
        }
        Log.w(TAG, "Tried to send a platform message to Flutter, but FlutterJNI was detached from native C++. Could not send. Channel: " + str + ". Response ID: " + i17);
    }

    public void dispatchPointerDataPacket(ByteBuffer byteBuffer, int i16) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeDispatchPointerDataPacket(this.nativeShellHolderId.longValue(), byteBuffer, i16);
    }

    public void dispatchSemanticsAction(int i16, AccessibilityBridge.Action action) {
        dispatchSemanticsAction(i16, action, null);
    }

    public void dumpGPUMemoryStatistics(boolean z16) {
        Long l16 = this.nativeShellHolderId;
        if (l16 == null) {
            Log.e(TAG, "dumpGPUMemoryStatistics error nativeShellHolderId is null");
        } else {
            nativeDumpGPUMemoryStatistics(l16.longValue(), z16);
        }
    }

    public Bitmap getBitmap() {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        return nativeGetBitmap(this.nativeShellHolderId.longValue());
    }

    public long getGPUMemoryUsageInBytes() {
        Long l16 = this.nativeShellHolderId;
        if (l16 != null) {
            return nativeGetGPUMemoryUsageInBytes(l16.longValue());
        }
        Log.e(TAG, "getGPUMemoryUsageInBytes error nativeShellHolderId is null");
        return 0L;
    }

    public boolean getIsSoftwareRenderingEnabled() {
        return nativeGetIsSoftwareRenderingEnabled();
    }

    public float getScaledFontSize(float f16, int i16) {
        DisplayMetrics pastDisplayMetrics = SettingsChannel.getPastDisplayMetrics(i16);
        if (pastDisplayMetrics != null) {
            return TypedValue.applyDimension(2, f16, pastDisplayMetrics) / pastDisplayMetrics.density;
        }
        Log.e(TAG, "getScaledFontSize called with configurationId " + String.valueOf(i16) + ", which can't be found.");
        return -1.0f;
    }

    public void handlePlatformMessage(String str, ByteBuffer byteBuffer, int i16, long j16) {
        PlatformMessageHandler platformMessageHandler = this.platformMessageHandler;
        if (platformMessageHandler != null) {
            platformMessageHandler.handleMessageFromDart(str, byteBuffer, i16, j16);
        } else {
            nativeCleanupMessageData(j16);
        }
    }

    public void init(Context context, String[] strArr, String str, String str2, String str3, long j16) {
        if (initCalled) {
            Log.w(TAG, "FlutterJNI.init called more than once");
        }
        nativeInit(context, strArr, str, str2, str3, j16, true);
        initCalled = true;
    }

    public void initNotInMainThread(Context context, String[] strArr, String str, String str2, String str3, long j16) {
        if (initCalled) {
            Log.w(TAG, "FlutterJNI.init called more than once");
        }
        nativeInitNotInMainThread(context, strArr, str, str2, str3, j16);
        initCalled = true;
    }

    public void invokePlatformMessageEmptyResponseCallback(int i16) {
        this.shellHolderLock.readLock().lock();
        try {
            if (isAttached()) {
                nativeInvokePlatformMessageEmptyResponseCallback(this.nativeShellHolderId.longValue(), i16);
            } else {
                Log.w(TAG, "Tried to send a platform message response, but FlutterJNI was detached from native C++. Could not send. Response ID: " + i16);
            }
        } finally {
            this.shellHolderLock.readLock().unlock();
        }
    }

    public void invokePlatformMessageResponseCallback(int i16, ByteBuffer byteBuffer, int i17) {
        if (!byteBuffer.isDirect()) {
            throw new IllegalArgumentException("Expected a direct ByteBuffer.");
        }
        this.shellHolderLock.readLock().lock();
        try {
            if (isAttached()) {
                nativeInvokePlatformMessageResponseCallback(this.nativeShellHolderId.longValue(), i16, byteBuffer, i17);
            } else {
                Log.w(TAG, "Tried to send a platform message response, but FlutterJNI was detached from native C++. Could not send. Response ID: " + i16);
            }
        } finally {
            this.shellHolderLock.readLock().unlock();
        }
    }

    public boolean isAttached() {
        return this.nativeShellHolderId != null;
    }

    public boolean isCodePointEmoji(int i16) {
        return nativeFlutterTextUtilsIsEmoji(i16);
    }

    public boolean isCodePointEmojiModifier(int i16) {
        return nativeFlutterTextUtilsIsEmojiModifier(i16);
    }

    public boolean isCodePointEmojiModifierBase(int i16) {
        return nativeFlutterTextUtilsIsEmojiModifierBase(i16);
    }

    public boolean isCodePointRegionalIndicator(int i16) {
        return nativeFlutterTextUtilsIsRegionalIndicator(i16);
    }

    public boolean isCodePointVariantSelector(int i16) {
        return nativeFlutterTextUtilsIsVariationSelector(i16);
    }

    public void loadDartDeferredLibrary(int i16, String[] strArr) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeLoadDartDeferredLibrary(this.nativeShellHolderId.longValue(), i16, strArr);
    }

    public void loadLibrary() {
        if (loadLibraryCalled) {
            Log.w(TAG, "FlutterJNI.loadLibrary called more than once");
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add("flutter");
        Object obj = new Object();
        Collections.reverse(arrayList);
        a.d(obj, arrayList.toArray(), "io/flutter/embedding/engine/FlutterJNI", "loadLibrary", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        System.loadLibrary((String) arrayList.get(0));
        a.f(obj, "io/flutter/embedding/engine/FlutterJNI", "loadLibrary", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        loadLibraryCalled = true;
    }

    public void markFlutterViewDraw() {
        nativeMarkFlutterViewDraw(this.nativeShellHolderId.longValue());
    }

    public void markTextureFrameAvailable(long j16) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeMarkTextureFrameAvailable(this.nativeShellHolderId.longValue(), j16);
    }

    public void notifyLowMemoryWarning() {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeNotifyLowMemoryWarning(this.nativeShellHolderId.longValue());
    }

    public void onBeginFrame() {
        ensureRunningOnMainThread();
        PlatformViewsController platformViewsController = this.platformViewsController;
        if (platformViewsController == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to begin the frame");
        }
        platformViewsController.onBeginFrame();
    }

    public void onDisplayOverlaySurface(int i16, int i17, int i18, int i19, int i26) {
        ensureRunningOnMainThread();
        PlatformViewsController platformViewsController = this.platformViewsController;
        if (platformViewsController == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to position an overlay surface");
        }
        platformViewsController.onDisplayOverlaySurface(i16, i17, i18, i19, i26);
    }

    public void onDisplayPlatformView(int i16, int i17, int i18, int i19, int i26, int i27, int i28, FlutterMutatorsStack flutterMutatorsStack) {
        ensureRunningOnMainThread();
        PlatformViewsController platformViewsController = this.platformViewsController;
        if (platformViewsController == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to position a platform view");
        }
        platformViewsController.onDisplayPlatformView(i16, i17, i18, i19, i26, i27, i28, flutterMutatorsStack);
    }

    public void onEndFrame() {
        ensureRunningOnMainThread();
        PlatformViewsController platformViewsController = this.platformViewsController;
        if (platformViewsController == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to end the frame");
        }
        platformViewsController.onEndFrame();
    }

    public void onFirstFrame() {
        ensureRunningOnMainThread();
        Iterator<FlutterUiDisplayListener> it = this.flutterUiDisplayListeners.iterator();
        while (it.hasNext()) {
            it.next().onFlutterUiDisplayed();
        }
    }

    public void onNextFrame() {
        ensureRunningOnMainThread();
        Iterator<FlutterNextFrameDisplayListener> it = this.flutterNextFrameDisplayListeners.iterator();
        while (it.hasNext()) {
            it.next().onFlutterDisplayNextFrame();
        }
        this.flutterNextFrameDisplayListeners.clear();
    }

    public void onRenderingStopped() {
        ensureRunningOnMainThread();
        Iterator<FlutterUiDisplayListener> it = this.flutterUiDisplayListeners.iterator();
        while (it.hasNext()) {
            it.next().onFlutterUiNoLongerDisplayed();
        }
    }

    public void onSurfaceChanged(int i16, int i17) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        AnonymousClass3 anonymousClass3 = new Runnable() { // from class: io.flutter.embedding.engine.FlutterJNI.3
            final /* synthetic */ int val$localHeight;
            final /* synthetic */ int val$localWidth;
            final /* synthetic */ long val$shellHolderId;

            public AnonymousClass3(long j16, int i162, int i172) {
                j = j16;
                i = i162;
                i = i172;
            }

            @Override // java.lang.Runnable
            public void run() {
                Log.i(FlutterJNI.TAG, "nativeSurfaceChanged start: " + j);
                FlutterJNI.this.nativeSurfaceChanged(j, i, i);
                Log.i(FlutterJNI.TAG, "nativeSurfaceChanged end: " + j);
            }
        };
        if (this.operateSurfaceOnBackground) {
            this.backgroundExecutor.execute(anonymousClass3);
        } else {
            anonymousClass3.run();
        }
    }

    public void onSurfaceCreated(Surface surface) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        AnonymousClass2 anonymousClass2 = new Runnable() { // from class: io.flutter.embedding.engine.FlutterJNI.2
            final /* synthetic */ Surface val$localSurface;
            final /* synthetic */ long val$shellHolderId;

            public AnonymousClass2(long j16, Surface surface2) {
                j = j16;
                surface = surface2;
            }

            @Override // java.lang.Runnable
            public void run() {
                Log.i(FlutterJNI.TAG, "nativeSurfaceCreated start: " + j);
                FlutterJNI.this.nativeSurfaceCreated(j, surface);
                Log.i(FlutterJNI.TAG, "nativeSurfaceCreated end: " + j);
            }
        };
        if (this.operateSurfaceOnBackground) {
            this.backgroundExecutor.execute(anonymousClass2);
        } else {
            anonymousClass2.run();
        }
    }

    public void onSurfaceDestroyed() {
        if (this.nativeShellHolderId == null) {
            Log.e(TAG, "onSurfaceDestroyed error nativeShellHolderId is null");
            return;
        }
        Log.i(TAG, "onSurfaceDestroyed");
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        onRenderingStopped();
        AnonymousClass4 anonymousClass4 = new Runnable() { // from class: io.flutter.embedding.engine.FlutterJNI.4
            final /* synthetic */ long val$shellHolderId;

            public AnonymousClass4(long j16) {
                j = j16;
            }

            @Override // java.lang.Runnable
            public void run() {
                Log.i(FlutterJNI.TAG, "nativeSurfaceDestroyed start: " + j);
                FlutterJNI.this.nativeSurfaceDestroyed(j);
                Log.i(FlutterJNI.TAG, "nativeSurfaceDestroyed end: " + j);
            }
        };
        if (this.operateSurfaceOnBackground) {
            this.backgroundExecutor.execute(anonymousClass4);
        } else {
            anonymousClass4.run();
        }
    }

    public void onSurfaceWindowChanged(Surface surface) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeSurfaceWindowChanged(this.nativeShellHolderId.longValue(), surface);
    }

    public void onVsync(long j16, long j17, long j18) {
        nativeOnVsync(j16, j17, j18);
    }

    public void pauseScheduleFrame() {
        Long l16 = this.nativeShellHolderId;
        if (l16 == null) {
            Log.e(TAG, "stopFrame error nativeShellHolderId is null");
        } else {
            nativePauseScheduleFrame(l16.longValue());
        }
    }

    public long performNativeAttach(FlutterJNI flutterJNI) {
        TaskRunnerJNI taskRunnerJNI = this.mUITaskRunnerJNI;
        return nativeAttach(flutterJNI, taskRunnerJNI != null ? taskRunnerJNI.getAddress() : 0L, this.isolateGroupName);
    }

    public long performNativeAttachNotInMainThread(FlutterJNI flutterJNI) {
        TaskRunnerJNI taskRunnerJNI = this.mUITaskRunnerJNI;
        return nativeAttachNotInMainThread(flutterJNI, taskRunnerJNI != null ? taskRunnerJNI.getAddress() : 0L, this.isolateGroupName);
    }

    public void preCreateThreadMerger(boolean z16) {
        nativePreCreateThreadMerger(this.nativeShellHolderId.longValue(), z16);
    }

    public void prefetchDefaultFontManager(String str) {
        if (prefetchDefaultFontManagerCalled) {
            Log.w(TAG, "FlutterJNI.prefetchDefaultFontManager called more than once");
        }
        nativePrefetchDefaultFontManager(str);
        prefetchDefaultFontManagerCalled = true;
    }

    public void registerImageTexture(long j16, TextureRegistry.ImageConsumer imageConsumer) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeRegisterImageTexture(this.nativeShellHolderId.longValue(), j16, new WeakReference<>(imageConsumer));
    }

    public void registerTexture(long j16, SurfaceTextureWrapper surfaceTextureWrapper) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeRegisterTexture(this.nativeShellHolderId.longValue(), j16, new WeakReference<>(surfaceTextureWrapper));
    }

    public void releaseGPUResource(boolean z16) {
        Long l16 = this.nativeShellHolderId;
        if (l16 == null) {
            Log.e(TAG, "releaseGPUResource error nativeShellHolderId is null");
        } else {
            nativeReleaseGPUResource(l16.longValue(), z16);
        }
    }

    public void removeDataReportListener(EngineDataReportListener engineDataReportListener) {
        this.dataReportListeners.remove(engineDataReportListener);
    }

    public void removeDisplayNextFrameListener(FlutterNextFrameDisplayListener flutterNextFrameDisplayListener) {
        ensureRunningOnMainThread();
        this.flutterNextFrameDisplayListeners.remove(flutterNextFrameDisplayListener);
    }

    public void removeEngineLifecycleListener(FlutterEngine.EngineLifecycleListener engineLifecycleListener) {
        ensureRunningOnMainThread();
        this.engineLifecycleListeners.remove(engineLifecycleListener);
    }

    public void removeEngineLifecycleListenerNotInMainThread(FlutterEngine.EngineLifecycleListener engineLifecycleListener) {
        synchronized (this.engineLifecycleListeners) {
            this.engineLifecycleListeners.remove(engineLifecycleListener);
        }
    }

    public void removeIsDisplayingFlutterUiListener(FlutterUiDisplayListener flutterUiDisplayListener) {
        ensureRunningOnMainThread();
        this.flutterUiDisplayListeners.remove(flutterUiDisplayListener);
    }

    public void removeIsDisplayingFlutterUiListenerNotInMainThread(FlutterUiDisplayListener flutterUiDisplayListener) {
        synchronized (this.flutterUiDisplayListeners) {
            this.flutterUiDisplayListeners.remove(flutterUiDisplayListener);
        }
    }

    public void requestDartDeferredLibrary(int i16) {
        DeferredComponentManager deferredComponentManager = this.deferredComponentManager;
        if (deferredComponentManager != null) {
            deferredComponentManager.installDeferredComponent(i16, null);
        } else {
            Log.e(TAG, "No DeferredComponentManager found. Android setup must be completed before using split AOT deferred components.");
        }
    }

    public void requestDrawLastFrame() {
        Long l16 = this.nativeShellHolderId;
        if (l16 == null) {
            Log.e(TAG, "requestDrawLastFrame error nativeShellHolderId is null");
        } else {
            nativeRequestDrawLastFrame(l16.longValue());
        }
    }

    public void resumeScheduleFrame() {
        Long l16 = this.nativeShellHolderId;
        if (l16 == null) {
            Log.e(TAG, "startFrame error nativeShellHolderId is null");
        } else {
            nativeResumeScheduleFrame(l16.longValue());
        }
    }

    public void runBundleAndSnapshotFromLibrary(String str, String str2, String str3, AssetManager assetManager, List<String> list) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeRunBundleAndSnapshotFromLibrary(this.nativeShellHolderId.longValue(), str, str2, str3, assetManager, list);
    }

    public void scheduleFrame() {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeScheduleFrame(this.nativeShellHolderId.longValue());
    }

    public void setAccessibilityDelegate(AccessibilityDelegate accessibilityDelegate) {
        ensureRunningOnMainThread();
        this.accessibilityDelegate = accessibilityDelegate;
    }

    public void setAccessibilityFeatures(int i16) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeSetAccessibilityFeatures(this.nativeShellHolderId.longValue(), i16);
    }

    public void setAsyncWaitForVsyncDelegate(AsyncWaitForVsyncDelegate asyncWaitForVsyncDelegate2) {
        asyncWaitForVsyncDelegate = asyncWaitForVsyncDelegate2;
    }

    public void setBackgroundExecutor(Executor executor, boolean z16) {
        this.backgroundExecutor = executor;
        this.operateSurfaceOnBackground = z16;
    }

    public void setDeferredComponentManager(DeferredComponentManager deferredComponentManager) {
        ensureRunningOnMainThread();
        this.deferredComponentManager = deferredComponentManager;
        if (deferredComponentManager != null) {
            deferredComponentManager.setJNI(this);
        }
    }

    public synchronized void setDeferredComponentManagerNotInMainThread(DeferredComponentManager deferredComponentManager) {
        this.deferredComponentManager = deferredComponentManager;
        if (deferredComponentManager != null) {
            deferredComponentManager.setJNI(this);
        }
    }

    public void setIsolateGroupName(String str) {
        this.isolateGroupName = str;
    }

    public void setLocalizationPlugin(LocalizationPlugin localizationPlugin) {
        ensureRunningOnMainThread();
        this.localizationPlugin = localizationPlugin;
    }

    public synchronized void setLocalizationPluginNotInMainThread(LocalizationPlugin localizationPlugin) {
        this.localizationPlugin = localizationPlugin;
    }

    public void setPlatformMessageHandler(PlatformMessageHandler platformMessageHandler) {
        ensureRunningOnMainThread();
        this.platformMessageHandler = platformMessageHandler;
    }

    public synchronized void setPlatformMessageHandlerNotInMainThread(PlatformMessageHandler platformMessageHandler) {
        this.platformMessageHandler = platformMessageHandler;
    }

    public void setPlatformViewsController(PlatformViewsController platformViewsController) {
        ensureRunningOnMainThread();
        this.platformViewsController = platformViewsController;
    }

    public synchronized void setPlatformViewsControllerNotInMainThread(PlatformViewsController platformViewsController) {
        this.platformViewsController = platformViewsController;
    }

    public void setRefreshRateFPS(float f16) {
        refreshRateFPS = f16;
        updateRefreshRate();
    }

    public void setSemanticsEnabled(boolean z16) {
        ensureRunningOnMainThread();
        if (isAttached()) {
            nativeSetSemanticsEnabled(this.nativeShellHolderId.longValue(), z16);
            return;
        }
        Log.e(TAG, "FlutterJNI was detached from native C++. setSemantics " + z16);
    }

    public void setViewportMetrics(float f16, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29, int i36, int i37, int i38, int i39, int i46, int i47, int i48, int[] iArr, int[] iArr2, int[] iArr3, int i49) {
        if (this.nativeShellHolderId == null) {
            Log.e(TAG, "setViewportMetrics error nativeShellHolderId is null");
            return;
        }
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeSetViewportMetrics(this.nativeShellHolderId.longValue(), f16, i16, i17, i18, i19, i26, i27, i28, i29, i36, i37, i38, i39, i46, i47, i48, iArr, iArr2, iArr3, i49);
    }

    public FlutterJNI spawn(String str, String str2, String str3, List<String> list) {
        return spawn(str, str2, str3, list, false, true, false);
    }

    public FlutterJNI spawnNotInMainThread(String str, String str2, String str3, List<String> list, boolean z16, boolean z17, boolean z18) {
        ensureAttachedToNative();
        FlutterJNI flutterJNINativeSpawn = nativeSpawn(this.nativeShellHolderId.longValue(), str, str2, str3, list, z16, z17, z18);
        Long l16 = flutterJNINativeSpawn.nativeShellHolderId;
        Preconditions.checkState((l16 == null || l16.longValue() == 0) ? false : true, "Failed to spawn new JNI connected shell from existing shell.");
        return flutterJNINativeSpawn;
    }

    public void swapMemoryToFile(String str, boolean z16, boolean z17, boolean z18) {
        Long l16 = this.nativeShellHolderId;
        if (l16 == null) {
            Log.e(TAG, "swapMemoryToFile error nativeShellHolderId is null");
        } else {
            nativeSwapMemoryFile(l16.longValue(), str, z16, z17, z18);
        }
    }

    public void unregisterTexture(long j16) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeUnregisterTexture(this.nativeShellHolderId.longValue(), j16);
    }

    public void updateDisplayMetrics(int i16, float f16, float f17, float f18) {
        displayWidth = f16;
        displayHeight = f17;
        displayDensity = f18;
        if (loadLibraryCalled) {
            nativeUpdateDisplayMetrics(this.nativeShellHolderId.longValue());
        }
    }

    public void updateJavaAssetManager(AssetManager assetManager, String str) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeUpdateJavaAssetManager(this.nativeShellHolderId.longValue(), assetManager, str);
    }

    public void updateRefreshRate() {
        if (loadLibraryCalled) {
            nativeUpdateRefreshRate(refreshRateFPS);
        }
    }

    public void dispatchSemanticsAction(int i16, AccessibilityBridge.Action action, Object obj) {
        ByteBuffer byteBufferEncodeMessage;
        int iPosition;
        ensureAttachedToNative();
        if (obj != null) {
            byteBufferEncodeMessage = StandardMessageCodec.INSTANCE.encodeMessage(obj);
            iPosition = byteBufferEncodeMessage.position();
        } else {
            byteBufferEncodeMessage = null;
            iPosition = 0;
        }
        dispatchSemanticsAction(i16, action.value, byteBufferEncodeMessage, iPosition);
    }

    public FlutterJNI spawn(String str, String str2, String str3, List<String> list, boolean z16) {
        return spawn(str, str2, str3, list, false, true, z16);
    }

    public FlutterJNI spawn(String str, String str2, String str3, List<String> list, boolean z16, boolean z17, boolean z18) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        FlutterJNI flutterJNINativeSpawn = nativeSpawn(this.nativeShellHolderId.longValue(), str, str2, str3, list, z16, z17, z18);
        Long l16 = flutterJNINativeSpawn.nativeShellHolderId;
        Preconditions.checkState((l16 == null || l16.longValue() == 0) ? false : true, "Failed to spawn new JNI connected shell from existing shell.");
        return flutterJNINativeSpawn;
    }

    public void dispatchSemanticsAction(int i16, int i17, ByteBuffer byteBuffer, int i18) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeDispatchSemanticsAction(this.nativeShellHolderId.longValue(), i16, i17, byteBuffer, i18);
    }
}
