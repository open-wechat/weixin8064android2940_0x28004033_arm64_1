package ke;

import android.content.Context;
import android.content.MutableContextWrapper;
import android.content.res.Resources;
import android.os.Build;
import android.view.View;
import android.view.ViewStructure;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import io.flutter.embedding.android.FlutterImageView;
import io.flutter.embedding.android.FlutterSurfaceView;
import io.flutter.embedding.android.FlutterTextureView;
import io.flutter.embedding.android.FlutterView;
import io.flutter.embedding.android.FlutterViewUtils;
import io.flutter.embedding.android.RenderMode;
import io.flutter.embedding.android.SwapSurfaceViewRenderSurface;
import io.flutter.embedding.android.SwapTextureViewRenderSurface;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.embedding.engine.renderer.FlutterRenderer;
import io.flutter.embedding.engine.renderer.RenderSurface;
import io.flutter.embedding.engine.renderer.SwapRenderSurface;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Result;

/* loaded from: classes12.dex */
public final class w extends FlutterView {

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f288711n = 0;

    /* renamed from: d, reason: collision with root package name */
    public final RenderMode f288712d;

    /* renamed from: e, reason: collision with root package name */
    public RenderSurface f288713e;

    /* renamed from: f, reason: collision with root package name */
    public RenderSurface f288714f;

    /* renamed from: g, reason: collision with root package name */
    public SwapRenderSurface f288715g;

    /* renamed from: h, reason: collision with root package name */
    public FlutterImageView f288716h;

    /* renamed from: i, reason: collision with root package name */
    public final CopyOnWriteArraySet f288717i;

    /* renamed from: m, reason: collision with root package name */
    public di5.l f288718m;

    static {
        new q(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(Context context, FlutterSurfaceView flutterSurfaceView) {
        super(context, flutterSurfaceView);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(flutterSurfaceView, "flutterSurfaceView");
        this.f288717i = new CopyOnWriteArraySet();
        if (Build.VERSION.SDK_INT >= 26) {
            setImportantForAutofill(8);
        }
        this.f288712d = RenderMode.surface;
        this.f288714f = flutterSurfaceView;
        flutterSurfaceView.getHolder().addCallback(new o(this, flutterSurfaceView));
    }

    public static final void c(w wVar) {
        wVar.getClass();
        Iterator it = new LinkedList(wVar.f288717i).iterator();
        while (it.hasNext()) {
            l0 l0Var = (l0) ((r) it.next());
            kotlinx.coroutines.r rVar = (kotlinx.coroutines.r) l0Var.f288645a;
            if (rVar.m()) {
                Result.Companion companion = Result.INSTANCE;
                rVar.resumeWith(Result.m311constructorimpl(oh5.f0.f319900a));
            }
            l0Var.f288646b.f288717i.remove(l0Var);
        }
    }

    @Override // io.flutter.embedding.android.FlutterView
    public void attachToFlutterEngine(FlutterEngine flutterEngine) {
        kotlin.jvm.internal.o.g(flutterEngine, "flutterEngine");
        super.attachToFlutterEngine(flutterEngine);
        onConfigurationChanged(getContext().getResources().getConfiguration());
    }

    @Override // io.flutter.embedding.android.FlutterView
    public void convertToImageView() {
        super.convertToImageView();
        this.f288713e = this.f288714f;
        FlutterImageView flutterImageView = this.f288716h;
        kotlin.jvm.internal.o.d(flutterImageView);
        this.f288714f = flutterImageView;
    }

    @Override // io.flutter.embedding.android.FlutterView
    public FlutterImageView createImageView() {
        FlutterImageView flutterImageViewCreateImageView = super.createImageView();
        kotlin.jvm.internal.o.f(flutterImageViewCreateImageView, "createImageView(...)");
        this.f288716h = flutterImageViewCreateImageView;
        return flutterImageViewCreateImageView;
    }

    public final void d(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        Context context2 = getContext();
        MutableContextWrapper mutableContextWrapper = context2 instanceof MutableContextWrapper ? (MutableContextWrapper) context2 : null;
        if (mutableContextWrapper == null) {
            return;
        }
        mutableContextWrapper.setBaseContext(context);
    }

    public final void e(RenderMode mode, boolean z16) {
        View view;
        kotlin.jvm.internal.o.g(mode, "mode");
        StringBuilder sb6 = new StringBuilder("switchRenderSurface, this.renderMode:");
        RenderMode renderMode = this.f288712d;
        sb6.append(renderMode);
        sb6.append(", to mode:");
        sb6.append(mode);
        sb6.append(", enforced:");
        sb6.append(z16);
        sb6.append(", isInSwapSurface:");
        sb6.append(isInSwapSurface());
        a1.a("SkylineFlutterView", sb6.toString());
        RenderMode renderMode2 = RenderMode.surface;
        if (mode == renderMode) {
            super.switchSurface(false);
            if (z16) {
                a1.a("SkylineFlutterView", "switchRenderSurface toSwapSurface, do enforced job");
                FlutterViewUtils.toggleHideCurrentRenderSurface(this, false, true);
                FlutterRenderer attachedRenderer = getAttachedRenderer();
                if (attachedRenderer != null) {
                    attachedRenderer.clearNextFrameDisplayedListener();
                }
                Object obj = this.f288715g;
                view = obj instanceof View ? (View) obj : null;
                if (view != null) {
                    view.getLayoutParams().width = 1;
                    view.getLayoutParams().height = 1;
                    view.requestLayout();
                }
                this.f288714f.markSurfaceIsSwapOut(false);
                return;
            }
            return;
        }
        super.switchSurface(true);
        if (z16) {
            Object obj2 = this.f288715g;
            view = obj2 instanceof View ? (View) obj2 : null;
            if (view != null) {
                view.getLayoutParams().width = -1;
                view.getLayoutParams().height = -1;
                view.requestLayout();
            }
            FlutterRenderer attachedRenderer2 = getAttachedRenderer();
            if (attachedRenderer2 != null) {
                attachedRenderer2.clearNextFrameDisplayedListener();
            }
            FlutterViewUtils.toggleHideCurrentRenderSurface(this, true, true);
            Object obj3 = this.f288715g;
            kotlin.jvm.internal.o.e(obj3, "null cannot be cast to non-null type android.view.View");
            ((View) obj3).bringToFront();
            this.f288714f.markSurfaceIsSwapOut(true);
        }
    }

    public final RenderMode getRenderMode() {
        return this.f288712d;
    }

    public final RenderSurface getRenderSurface() {
        return this.f288714f;
    }

    @Override // android.view.View
    public Resources getResources() {
        Resources resources = getContext().getResources();
        kotlin.jvm.internal.o.f(resources, "getResources(...)");
        return resources;
    }

    @Override // io.flutter.embedding.android.FlutterView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo outAttrs) {
        kotlin.jvm.internal.o.g(outAttrs, "outAttrs");
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(outAttrs);
        di5.l lVar = this.f288718m;
        if (lVar != null) {
            lVar.invoke(inputConnectionOnCreateInputConnection);
        }
        return inputConnectionOnCreateInputConnection;
    }

    @Override // io.flutter.embedding.android.FlutterView, android.view.View
    public void onProvideAutofillVirtualStructure(ViewStructure structure, int i16) {
        kotlin.jvm.internal.o.g(structure, "structure");
        try {
            super.onProvideAutofillVirtualStructure(structure, i16);
        } catch (Exception e16) {
            m2.s("SkylineFlutterView", "onProvideAutofillVirtualStructure fail: e:" + e16, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        if (view instanceof SwapRenderSurface) {
            SwapRenderSurface swapRenderSurface = (SwapRenderSurface) view;
            this.f288715g = swapRenderSurface;
            kotlin.jvm.internal.o.d(swapRenderSurface);
            if (swapRenderSurface instanceof SwapTextureViewRenderSurface) {
                x3.h(new t(swapRenderSurface, this));
            } else if (swapRenderSurface instanceof SwapSurfaceViewRenderSurface) {
                ((SwapSurfaceViewRenderSurface) swapRenderSurface).getHolder().addCallback(new v(swapRenderSurface, this));
            }
        }
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if ((view instanceof SwapRenderSurface) && kotlin.jvm.internal.o.b(this.f288715g, view)) {
            this.f288715g = null;
        }
    }

    @Override // io.flutter.embedding.android.FlutterView
    public void revertImageView(Runnable onDone) {
        kotlin.jvm.internal.o.g(onDone, "onDone");
        super.revertImageView(onDone);
        RenderSurface renderSurface = this.f288713e;
        kotlin.jvm.internal.o.d(renderSurface);
        this.f288714f = renderSurface;
        this.f288713e = null;
    }

    public final void setOnCreateInputConnectionListener(di5.l lVar) {
        this.f288718m = lVar;
    }

    public final void setRenderSurface(RenderSurface renderSurface) {
        kotlin.jvm.internal.o.g(renderSurface, "<set-?>");
        this.f288714f = renderSurface;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(Context context, FlutterTextureView flutterTextureView) {
        super(context, flutterTextureView);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(flutterTextureView, "flutterTextureView");
        this.f288717i = new CopyOnWriteArraySet();
        if (Build.VERSION.SDK_INT >= 26) {
            setImportantForAutofill(8);
        }
        this.f288712d = RenderMode.texture;
        this.f288714f = flutterTextureView;
        flutterTextureView.setSurfaceTextureListener(new md0.w(flutterTextureView.getSurfaceTextureListener(), new p(this, flutterTextureView)));
    }
}
