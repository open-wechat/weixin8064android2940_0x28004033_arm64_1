package com.tencent.mm.media.camera.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.Surface;
import android.view.View;
import android.view.ViewStub;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.lifecycle.l0;
import androidx.lifecycle.m;
import com.tencent.mm.R;
import com.tencent.mm.media.camera.lifecycle.CameraLifecycleProxy;
import com.tencent.mm.media.camera.view.control.CameraFocusAndMeteringView;
import com.tencent.mm.sdk.platformtools.m2;
import em0.c;
import em0.d;
import em0.e;
import em0.h;
import em0.i;
import fm0.a;
import fm0.b;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.flow.e3;
import kotlinx.coroutines.l;
import oh5.f0;
import oh5.g;
import oh5.n;
import ql0.d0;
import ql0.x;
import sl0.a0;
import sl0.b0;
import sl0.c0;
import sl0.j0;
import sl0.r;
import sl0.s;
import sl0.t;
import sl0.u;
import sl0.v;
import sl0.w;
import sl0.z;
import v55.c1;
import v55.y;
import vl0.f;

@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u001b\u0012\u0006\u0010*\u001a\u00020)\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010+\u00a2\u0006\u0004\b-\u0010.J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016J\u001c\u0010\u0010\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\r0\fH\u0016J\u0012\u0010\u0013\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016J\u000e\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0014J\u0006\u0010\u0017\u001a\u00020\u0005J\u0010\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0018H\u0016J\u0011\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016\u00a2\u0006\u0004\b\u001c\u0010\u001dR!\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001b\u0010(\u001a\u00020\u001f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b%\u0010!\u001a\u0004\b&\u0010'\u00a8\u0006/"}, d2 = {"Lcom/tencent/mm/media/camera/view/CameraKitView;", "Landroid/widget/RelativeLayout;", "Lfm0/b;", "Lfm0/a;", "Lem0/h;", "", "orientation", "Loh5/f0;", "setCurrentOrientation", "", "torchOn", "setLightTorch", "Lkotlinx/coroutines/flow/e3;", "Loh5/l;", "Lem0/g;", "Landroid/os/Bundle;", "getCameraState", "Lql0/c;", "render", "setCustomRender", "Lem0/e;", "callback", "setDoubleClickCallback", "getCurrentExpo", "Lem0/f;", "ratio", "setCameraViewRatio", "", "getHorizontalViewAngle", "()Ljava/lang/Float;", "Lbm0/e;", "Lsl0/c;", "e", "Loh5/g;", "getCameraKitModel", "()Lbm0/e;", "cameraKitModel", "f", "getCameraKit", "()Lsl0/c;", "cameraKit", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-camera_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class CameraKitView extends RelativeLayout implements b, a, h {

    /* renamed from: d */
    public final ul0.b f64865d;

    /* renamed from: e, reason: from kotlin metadata */
    public final g cameraKitModel;

    /* renamed from: f, reason: from kotlin metadata */
    public final g cameraKit;

    /* renamed from: g */
    public final i f64868g;

    /* renamed from: h */
    public float f64869h;

    /* renamed from: i */
    public e f64870i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CameraKitView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        LayoutInflater.from(context).inflate(R.layout.ob, this);
        int i16 = R.id.cih;
        CameraFocusAndMeteringView cameraFocusAndMeteringView = (CameraFocusAndMeteringView) q5.b.a(this, R.id.cih);
        if (cameraFocusAndMeteringView != null) {
            i16 = R.id.cr_;
            ViewStub viewStub = (ViewStub) q5.b.a(this, R.id.cr_);
            if (viewStub != null) {
                i16 = R.id.nsl;
                ViewStub viewStub2 = (ViewStub) q5.b.a(this, R.id.nsl);
                if (viewStub2 != null) {
                    i16 = R.id.o5m;
                    ViewStub viewStub3 = (ViewStub) q5.b.a(this, R.id.o5m);
                    if (viewStub3 != null) {
                        this.f64865d = new ul0.b(this, cameraFocusAndMeteringView, viewStub, viewStub2, viewStub3);
                        this.cameraKitModel = oh5.h.a(d.f222057d);
                        this.cameraKit = oh5.h.a(new c(this));
                        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d0.f337923a);
                        o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
                        int i17 = typedArrayObtainStyledAttributes.getInt(1, 0);
                        Object objInflate = (i17 == 0 || i17 != 1) ? viewStub2.inflate() : viewStub3.inflate();
                        o.e(objInflate, "null cannot be cast to non-null type com.tencent.mm.media.camera.view.ICameraKitView");
                        i iVar = (i) objInflate;
                        this.f64868g = iVar;
                        boolean z16 = typedArrayObtainStyledAttributes.getInt(0, 0) == 0;
                        int i18 = typedArrayObtainStyledAttributes.getInt(4, 0);
                        int i19 = typedArrayObtainStyledAttributes.getInt(3, 0);
                        if (i19 > 0 && i18 > 0) {
                            this.f64869h = (i19 * 1.0f) / i18;
                        }
                        float dimension = typedArrayObtainStyledAttributes.getDimension(2, 0.0f);
                        m2.j("MicroMsg.Camera.CameraKitView", "cameraView instance:" + iVar.getClass().getName() + " backCamera:" + z16 + " ratio:" + this.f64869h + " [w:" + i18 + " h:" + i19 + ']', null);
                        iVar.setCornerRadius(dimension);
                        iVar.setCameraKitEnv(getCameraKit());
                        cameraFocusAndMeteringView.setTouchCallback(this);
                        cameraFocusAndMeteringView.setExpoDataCallback(this);
                        rl0.c cVar = rl0.c.f346827a;
                        tl0.a aVar = tl0.a.f365394a;
                        Object objD = c1.f378898a.d(y.RepairerConfig_Camera_Debug_Int, 0);
                        o.e(objD, "null cannot be cast to non-null type kotlin.Int");
                        boolean z17 = ((Integer) objD).intValue() == 1;
                        rl0.c.f346831e = z17;
                        if (z17) {
                            rl0.c.f346829c = (TextView) viewStub.inflate().findViewById(R.id.cr7);
                            rl0.c.f346833g = aVar.d(true) ? "\u7eb9\u7406\u9884\u89c8" : "buffer\u9884\u89c8";
                            rl0.c.f346835i = aVar.b() == 1 ? "camera1" : "camerax";
                            rl0.c.f346834h = (aVar.b() != 1 && aVar.a() == 2) ? "imageCapture" : "readPixel";
                            return;
                        }
                        return;
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(getResources().getResourceName(i16)));
    }

    private final sl0.c getCameraKit() {
        return (sl0.c) ((n) this.cameraKit).getValue();
    }

    public final bm0.e getCameraKitModel() {
        return (bm0.e) ((n) this.cameraKitModel).getValue();
    }

    @Override // em0.j
    public Object E0(Continuation continuation) {
        vl0.i iVar = getCameraKit().f357097e;
        if (iVar == null) {
            return null;
        }
        f fVar = (f) iVar;
        x xVar = fVar.f384194h;
        ql0.y yVar = fVar.f384193g;
        if (xVar == null || yVar == null) {
            return null;
        }
        return xVar.m("getCurrentFrame", new ql0.i(xVar, null), continuation);
    }

    @Override // em0.j
    public void a() {
        m2.o("MicroMsg.Camera.CameraKitView", "onZoomOut", new Object[0]);
        sl0.c cameraKit = getCameraKit();
        cameraKit.getClass();
        cameraKit.l("onZoomOut", new w(cameraKit, null));
    }

    @Override // em0.j
    public Object a0(boolean z16, Continuation continuation) {
        sl0.c cameraKit = getCameraKit();
        Object objG = l.g(yk5.e.b(cameraKit.f357162o, null, 1, null), new c0(z16, cameraKit, null), continuation);
        uh5.a aVar = uh5.a.f373049d;
        f0 f0Var = f0.f319900a;
        if (objG != aVar) {
            objG = f0Var;
        }
        return objG == aVar ? objG : f0Var;
    }

    @Override // em0.j
    public void b() {
        m2.o("MicroMsg.Camera.CameraKitView", "onZoomIn", new Object[0]);
        sl0.c cameraKit = getCameraKit();
        cameraKit.getClass();
        cameraKit.l("onZoomIn", new v(cameraKit, null));
    }

    @Override // em0.j
    public int c(int i16) {
        vl0.i iVar = getCameraKit().f357097e;
        if (iVar != null) {
            return iVar.c(i16);
        }
        return 3;
    }

    @Override // em0.h
    public void d() {
        sl0.c cameraKit = getCameraKit();
        cameraKit.getClass();
        cameraKit.m("unbindSurface", new j0(cameraKit, null));
        this.f64868g.setCameraKitEnv(getCameraKit());
    }

    @Override // em0.j
    public void e(boolean z16) {
        sl0.c cameraKit = getCameraKit();
        cameraKit.getClass();
        cameraKit.l("switchFlash", new b0(cameraKit, z16, null));
    }

    @Override // em0.j
    public Object f(int i16, Continuation continuation) {
        sl0.c cameraKit = getCameraKit();
        cameraKit.getClass();
        return sl0.f0.q(cameraKit, i16, continuation);
    }

    @Override // em0.j
    public boolean g(float f16) {
        vl0.i iVar = getCameraKit().f357097e;
        if (iVar != null) {
            return iVar.g(f16);
        }
        return false;
    }

    @Override // em0.j
    public e3 getCameraState() {
        return kotlinx.coroutines.flow.l.b(getCameraKit().f357103u);
    }

    public final int getCurrentExpo() {
        return this.f64865d.f373978b.getF64884r();
    }

    @Override // em0.j
    public Float getHorizontalViewAngle() {
        vl0.i iVar = getCameraKit().f357097e;
        if (iVar != null) {
            return iVar.getHorizontalViewAngle();
        }
        return null;
    }

    @Override // em0.j
    public void h(float f16, float f17) {
        sl0.c cameraKit = getCameraKit();
        cameraKit.getClass();
        cameraKit.l("focusOn", new r(cameraKit, f16, f17, null));
    }

    public Object j(Continuation continuation) {
        sl0.c cameraKit = getCameraKit();
        cameraKit.getClass();
        th5.n nVar = new th5.n(uh5.f.b(continuation));
        cameraKit.l("getExpoData", new s(cameraKit, nVar, null));
        Object objA = nVar.a();
        uh5.a aVar = uh5.a.f373049d;
        return objA;
    }

    public void k(int i16) {
        m2.o("MicroMsg.Camera.CameraKitView", "onLargeExpo >> multi: " + i16, new Object[0]);
        sl0.c cameraKit = getCameraKit();
        cameraKit.getClass();
        cameraKit.l("onLargeExpo", new t(cameraKit, i16, null));
    }

    public void l(int i16) {
        m2.o("MicroMsg.Camera.CameraKitView", "onReduceExpo >> multi: " + i16, new Object[0]);
        sl0.c cameraKit = getCameraKit();
        cameraKit.getClass();
        cameraKit.l("onReduceExpo", new u(cameraKit, i16, null));
    }

    public void m(float f16, float f17) {
        sl0.c cameraKit = getCameraKit();
        cameraKit.getClass();
        cameraKit.l("focusOn", new r(cameraKit, f16, f17, null));
    }

    @Override // em0.j
    public void m0(final androidx.lifecycle.y owner) {
        o.g(owner, "owner");
        m2.j("MicroMsg.Camera.CameraKitView", "bindLifeCycleOwner " + owner, null);
        sl0.c cameraKit = getCameraKit();
        cameraKit.getClass();
        CameraLifecycleProxy cameraLifecycleProxy = cameraKit.f357171s;
        cameraLifecycleProxy.getClass();
        m2.j("MicroMsg.Camera.CameraLifecycleProxy", "attachLifeCycleOwner:" + owner.getLifecycle().b(), null);
        owner.getLifecycle().a(cameraLifecycleProxy);
        cameraLifecycleProxy.f64855e.i(owner.getLifecycle().b());
        owner.getLifecycle().a(new androidx.lifecycle.x() { // from class: com.tencent.mm.media.camera.view.CameraKitView$bindLifeCycleOwner$1
            @l0(m.ON_DESTROY)
            public final void onDestroy() {
                bm0.e cameraKitModel = this.f64871d.getCameraKitModel();
                bm0.f fVar = bm0.f.f16981f;
                cameraKitModel.getClass();
                cameraKitModel.f16978b = fVar;
                owner.getLifecycle().c(this);
            }
        });
    }

    @Override // em0.j
    public void n(Context context, am0.h setting) {
        o.g(context, "context");
        o.g(setting, "setting");
        m2.j("MicroMsg.Camera.CameraKitView", "setUpCamera:" + setting, null);
        sl0.c cameraKit = getCameraKit();
        cameraKit.getClass();
        cameraKit.m("setUpCamera", new sl0.b(setting, cameraKit, context, null));
        ul0.b bVar = this.f64865d;
        bVar.f373978b.setCameraAbilitySetting(setting.f4310d);
        bVar.f373978b.setCameraUISetting(setting.f4307a);
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        if (this.f64869h > 0.0f) {
            int size = View.MeasureSpec.getSize(i17);
            int size2 = View.MeasureSpec.getSize(i16);
            if (size > 0 && size2 > 0) {
                float f16 = size;
                float f17 = size2;
                float f18 = (1.0f * f16) / f17;
                float f19 = this.f64869h;
                if (f18 > f19) {
                    size = (int) (f17 * f19);
                } else {
                    size2 = (int) (f16 / f19);
                }
                m2.j("MicroMsg.Camera.CameraKitView", "onMeasure >> height: " + size + ", width: " + size2, null);
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(size2, 1073741824), View.MeasureSpec.makeMeasureSpec(size, 1073741824));
                return;
            }
        }
        super.onMeasure(i16, i17);
    }

    @Override // em0.j
    public void setCameraViewRatio(em0.f ratio) {
        o.g(ratio, "ratio");
        int iOrdinal = ratio.ordinal();
        if (iOrdinal == 0) {
            this.f64869h = 1.7777778f;
        } else if (iOrdinal == 1) {
            this.f64869h = 1.3333334f;
        } else if (iOrdinal == 2) {
            this.f64869h = 1.0f;
        }
        sl0.c cameraKit = getCameraKit();
        cameraKit.getClass();
        cameraKit.l("setCameraViewRatio", new sl0.x(cameraKit, ratio, null));
    }

    public final void setCurrentOrientation(int i16) {
        this.f64865d.f373978b.setCurrentOrientation(i16);
    }

    @Override // ql0.b0
    public void setCustomRender(ql0.c cVar) {
        getCameraKit().setCustomRender(cVar);
    }

    public final void setDoubleClickCallback(e callback) {
        o.g(callback, "callback");
        this.f64870i = callback;
    }

    @Override // em0.j
    public void setLightTorch(boolean z16) {
        sl0.c cameraKit = getCameraKit();
        cameraKit.getClass();
        cameraKit.l("setLightTorch", new z(cameraKit, z16, null));
    }

    @Override // em0.j
    public void switchCamera() {
        sl0.c cameraKit = getCameraKit();
        cameraKit.getClass();
        cameraKit.m("switchCamera", new a0(cameraKit, null));
    }

    @Override // em0.j
    public Object v(int i16, int i17, int i18, String str, boolean z16, Continuation continuation) {
        CameraFocusAndMeteringView cameraFocusAndMeteringView = this.f64865d.f373978b;
        cameraFocusAndMeteringView.getClass();
        ah0.v.V(new fm0.d(cameraFocusAndMeteringView));
        sl0.c cameraKit = getCameraKit();
        cameraKit.getClass();
        return sl0.f0.r(cameraKit, i16, i17, i18, str, z16, continuation);
    }

    @Override // em0.j
    public Object x(int i16, int i17, int i18, boolean z16, Continuation continuation) {
        CameraFocusAndMeteringView cameraFocusAndMeteringView = this.f64865d.f373978b;
        cameraFocusAndMeteringView.getClass();
        ah0.v.V(new fm0.d(cameraFocusAndMeteringView));
        sl0.c cameraKit = getCameraKit();
        cameraKit.getClass();
        return sl0.f0.s(cameraKit, i16, i17, i18, z16, continuation);
    }

    @Override // em0.h
    public void z(Surface surface, Integer num, Integer num2) {
        o.g(surface, "surface");
        m2.j("MicroMsg.Camera.CameraKitView", "setCustomRenderTarget width:" + num + " height:" + num2, null);
        this.f64868g.setCameraKitEnv(null);
        sl0.c cameraKit = getCameraKit();
        cameraKit.getClass();
        cameraKit.m("unbindSurface", new j0(cameraKit, null));
        getCameraKit().p(surface, num, num2);
    }
}
