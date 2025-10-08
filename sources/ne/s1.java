package ne;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Build;
import android.view.Choreographer;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.ui.nk;
import com.tencent.skyline.SkylineLogic;
import io.flutter.embedding.android.FlutterView;
import io.flutter.embedding.engine.renderer.FlutterRenderer;
import io.flutter.plugin.platform.SkylineTextureLogic;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes8.dex */
public final class s1 extends r implements ze.g, db1.f {

    /* renamed from: n */
    public static final nf.c f310635n;

    /* renamed from: o */
    public static final HashMap f310636o = new HashMap();

    /* renamed from: e */
    public final w f310637e;

    /* renamed from: f */
    public final MutableContextWrapper f310638f;

    /* renamed from: g */
    public final t0 f310639g;

    /* renamed from: h */
    public final ke.v0 f310640h;

    /* renamed from: i */
    public final ke.z1 f310641i;

    /* renamed from: m */
    public boolean f310642m;

    static {
        nf.c cVarCreateClientProxy = nf.d.getInstance().createClientProxy();
        f310635n = cVarCreateClientProxy;
        kotlin.jvm.internal.o.d(cVarCreateClientProxy);
        nf.a aVar = (nf.a) cVarCreateClientProxy;
        aVar.f310820c = new h1();
        aVar.f310818a = lf.c.getInstance();
        SkylineTextureLogic.initSkylineTextureHandler(new i1());
    }

    public s1(w skylineRenderer, Context context) {
        kotlin.jvm.internal.o.g(skylineRenderer, "skylineRenderer");
        kotlin.jvm.internal.o.g(context, "context");
        this.f310637e = skylineRenderer;
        MutableContextWrapper mutableContextWrapper = new MutableContextWrapper(context);
        this.f310638f = mutableContextWrapper;
        int i16 = t0.f310648p;
        t0 s0Var = Build.VERSION.SDK_INT >= 29 ? new s0(mutableContextWrapper) : new t0(mutableContextWrapper);
        o1 o1Var = new o1(s0Var, this);
        s0Var.addOnAttachStateChangeListener(new l1(this));
        s0Var.setNoInterceptOnApplyWindowInsetsListener(new m1(o1Var));
        s0Var.addOnLayoutChangeListener(new n1(o1Var));
        this.f310639g = s0Var;
        ke.v0 v0Var = new ke.v0();
        v0Var.f288709b = new p1(this);
        this.f310640h = v0Var;
        this.f310641i = new ke.z1();
    }

    @Override // com.tencent.mm.plugin.appbrand.page.wc
    public void G() {
        nb1.g gVar;
        s(null);
        ke.z0 z0Var = ke.z0.f288735a;
        ke.v0 handler = this.f310640h;
        kotlin.jvm.internal.o.g(handler, "handler");
        if (ke.z0.f288739e == null) {
            le.m mVar = new le.m();
            mVar.f297902a = new ke.y0();
            if (Build.VERSION.SDK_INT < 30) {
                mVar.f297916o = nk.f(a3.f181960a);
            }
            ke.z0.f288739e = mVar;
        }
        ((ArrayList) ke.z0.f288745k).add(handler);
        com.tencent.luggage.sdk.jsapi.component.b bVar = (com.tencent.luggage.sdk.jsapi.component.b) this.f310637e.F();
        if (bVar == null || (gVar = bVar.Y) == null) {
            return;
        }
        u(gVar);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void U(int i16, int i17) {
        ke.z1 z1Var = this.f310641i;
        if (z1Var != null) {
            Resources resources = this.f310638f.getResources();
            kotlin.jvm.internal.o.f(resources, "getResources(...)");
            float f16 = resources.getDisplayMetrics().density;
            float f17 = i16 / f16;
            float f18 = i17 / f16;
            m2.j("SkylineView", "updateViewport, call view size[" + f17 + " x " + f18 + ']', null);
            z1Var.y(new ke.x1(f17, f18, z1Var));
        }
    }

    @Override // db1.f
    public void V() {
        ke.z1 z1Var = this.f310641i;
        if (z1Var != null) {
            z1Var.V();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void b() {
        ke.z1 z1Var = this.f310641i;
        if (z1Var != null) {
            z1Var.resume();
        }
        t0 t0Var = this.f310639g;
        if (t0Var.f310652g) {
            q3 q3Var = t0Var.f310654i;
            q3Var.removeCallbacks(t0Var.f310657o);
            if (t0Var.getForeground() != null) {
                q3Var.postDelayed(t0Var.f310655m, ValueAnimator.getFrameDelay() * 5);
                FlutterView flutterView = (FlutterView) ph5.n0.W(t0Var.f310653h);
                if (flutterView != null) {
                    flutterView.addOnFirstFrameRenderedListener(t0Var.f310656n);
                }
            }
        }
        this.f310640h.f288708a = true;
    }

    @Override // db1.f
    public void b0() {
        ke.z1 z1Var = this.f310641i;
        if (z1Var != null) {
            z1Var.b0();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void c() {
        if (!this.f310642m) {
            this.f310642m = false;
            ke.z1 z1Var = this.f310641i;
            if (z1Var != null) {
                z1Var.pause();
            }
        }
        this.f310640h.f288708a = false;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za, com.tencent.mm.plugin.appbrand.jsruntime.t
    public void destroy() {
        nb1.k kVar = this.f310631d;
        if (kVar != null) {
            kVar.b(null);
            kVar.release();
        }
        this.f310631d = null;
        ke.z1 z1Var = this.f310641i;
        if (z1Var != null) {
            z1Var.m();
        }
        if (z1Var != null && !z1Var.f288754o.getAndSet(true)) {
            m2.j("SkylineView", "id:" + z1Var.f288746d + " release", null);
            z1Var.f288752m.clear();
            Context context = a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            z1Var.f(context);
            ke.z0 z0Var = ke.z0.f288735a;
            kotlin.jvm.internal.m0.a(ke.z0.f288744j).remove(z1Var.f288759t);
            kotlinx.coroutines.x0 x0VarB = kotlinx.coroutines.y0.b();
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.l.d(x0VarB, kotlinx.coroutines.internal.b0.f293133a, null, new ke.u1(z1Var, null), 2, null);
        }
        ke.z0 z0Var2 = ke.z0.f288735a;
        ke.v0 handler = this.f310640h;
        kotlin.jvm.internal.o.g(handler, "handler");
        ((ArrayList) ke.z0.f288745k).remove(handler);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void f(Context context) {
        if (context == null) {
            return;
        }
        this.f310638f.setBaseContext(context);
        ke.z1 z1Var = this.f310641i;
        if (z1Var != null) {
            z1Var.f(context);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public Bitmap g() {
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public View getContentView() {
        return this.f310639g;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public int getHeight() {
        ke.z1 z1Var = this.f310641i;
        if (z1Var == null) {
            return 0;
        }
        ViewGroup viewGroup = z1Var.f288748f;
        if (viewGroup != null) {
            return viewGroup.getMeasuredHeight();
        }
        kotlin.jvm.internal.o.o("mContentView");
        throw null;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public int getWebScrollX() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public int getWebScrollY() {
        return 0;
    }

    @Override // ze.g
    public nf.c getWebViewPluginClientProxy() {
        nf.c cVar = f310635n;
        kotlin.jvm.internal.o.d(cVar);
        return cVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public int getWidth() {
        ke.z1 z1Var = this.f310641i;
        if (z1Var == null) {
            return 0;
        }
        ViewGroup viewGroup = z1Var.f288748f;
        if (viewGroup != null) {
            return viewGroup.getMeasuredWidth();
        }
        kotlin.jvm.internal.o.o("mContentView");
        throw null;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public View getWrapperView() {
        return this.f310639g;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void k0(Runnable runnable) {
        ke.z1 z1Var;
        if (runnable == null || (z1Var = this.f310641i) == null) {
            return;
        }
        FlutterRenderer flutterRendererObtainRenderer = SkylineLogic.obtainRenderer(z1Var.f288746d);
        if (flutterRendererObtainRenderer == null) {
            runnable.run();
        } else if (flutterRendererObtainRenderer.isDisplayingFlutterUi()) {
            Choreographer.getInstance().postFrameCallback(new q1(runnable));
        } else {
            flutterRendererObtainRenderer.addIsDisplayingFlutterUiListener(new r1(flutterRendererObtainRenderer, runnable));
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.t
    public com.tencent.mm.plugin.appbrand.jsruntime.u r0(Class cls) {
        kotlin.jvm.internal.o.d(cls);
        if (cls.isInstance(this)) {
            return (com.tencent.mm.plugin.appbrand.jsruntime.u) cls.cast(this);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:169:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x00e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void s(com.tencent.luggage.skyline.wxa.AppServiceSkylineExtensionImpl r22) {
        /*
            Method dump skipped, instructions count: 631
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ne.s1.s(com.tencent.luggage.skyline.wxa.AppServiceSkylineExtensionImpl):void");
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void setBackgroundColor(int i16) {
        ke.z1 z1Var = this.f310641i;
        if (z1Var == null) {
            return;
        }
        ke.x xVar = z1Var.f288750h;
        if (xVar != null) {
            xVar.setBackgroundColor(i16);
        } else {
            kotlin.jvm.internal.o.o("mFlutterViewWrapper");
            throw null;
        }
    }

    public final void u(nb1.g windowAndroid) {
        kotlin.jvm.internal.o.g(windowAndroid, "windowAndroid");
        m2.j("SkylineViewRenderEngine", "updateWindowAndroid windowAndroid:" + windowAndroid + " context:" + windowAndroid.getContext(), null);
        Activity activityA = mt4.a.a(windowAndroid.getContext());
        ke.z1 z1Var = this.f310641i;
        if (activityA == null) {
            if (z1Var != null) {
                z1Var.m();
            }
        } else if (z1Var != null) {
            z1Var.f288763x = activityA;
            z1Var.y(new ke.p1(z1Var));
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public boolean x() {
        return false;
    }
}
