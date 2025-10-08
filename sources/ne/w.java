package ne;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.tencent.luggage.skyline.wxa.AppServiceSkylineExtensionImpl;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.page.hb;
import com.tencent.mm.plugin.appbrand.page.pc;
import com.tencent.mm.plugin.appbrand.page.pd;
import com.tencent.mm.plugin.appbrand.page.qd;
import com.tencent.mm.plugin.appbrand.page.u2;
import com.tencent.mm.plugin.appbrand.page.wc;
import com.tencent.mm.plugin.appbrand.page.za;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.skyline.IRouteBackCallback;
import com.tencent.skyline.ISkylineScrollViewChange;
import com.tencent.skyline.SkylineRuntime;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes8.dex */
public class w extends pc implements db1.b {
    public ke.f1 F;
    public final IRouteBackCallback G;
    public final Set H;
    public final ISkylineScrollViewChange I;

    public w(com.tencent.luggage.sdk.jsapi.component.b bVar) {
        super(bVar);
        this.G = new y(this);
        this.H = Collections.synchronizedSet(new HashSet());
        this.I = new c0(this);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.a, com.tencent.mm.plugin.appbrand.page.w6
    public void A(View view) {
        super.A(view);
        view.addOnAttachStateChangeListener(new x(this, view));
    }

    @Override // yd.a, com.tencent.mm.plugin.appbrand.page.w6
    public void D(nb1.g gVar) {
        if (i0() != null) {
            i0().u(gVar);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.page.pc, com.tencent.mm.plugin.appbrand.page.a
    public za U(Context context) {
        return new s1(this, context);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.a
    public com.tencent.mm.plugin.appbrand.page.i V() {
        return new z0();
    }

    @Override // com.tencent.mm.plugin.appbrand.page.a
    public hb W() {
        return new a1();
    }

    @Override // com.tencent.mm.plugin.appbrand.page.a, db1.d
    public boolean a(int i16, String str) {
        if (F() == null || !((com.tencent.luggage.sdk.jsapi.component.b) F()).isRunning()) {
            return true;
        }
        ((h7) ((com.tencent.luggage.sdk.jsapi.component.b) F())).c1().a(i16, str);
        return true;
    }

    @Override // yd.a, com.tencent.mm.plugin.appbrand.page.w6
    public boolean b() {
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.a
    public boolean c0() {
        return false;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.pc, com.tencent.mm.plugin.appbrand.page.a, db1.d
    public boolean d(String str, String str2, int[] iArr) throws Throwable {
        if (F() != null && ((com.tencent.luggage.sdk.jsapi.component.b) F()).isRunning()) {
            boolean z16 = false;
            ((h7) ((com.tencent.luggage.sdk.jsapi.component.b) F())).c1().i0(str, str2, O(), 0);
            if (!TextUtils.isEmpty(str) && pd.f81916a.contains(str)) {
                z16 = true;
            }
            if (z16) {
                e(str, str2, O());
            }
        }
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.pc, com.tencent.mm.plugin.appbrand.page.a, db1.d
    public boolean e(String str, String str2, int i16) throws Throwable {
        if (F() == null || ((h7) ((com.tencent.luggage.sdk.jsapi.component.b) F())).c1() == null || !((h7) ((com.tencent.luggage.sdk.jsapi.component.b) F())).c1().isRunning()) {
            return true;
        }
        ((h7) ((com.tencent.luggage.sdk.jsapi.component.b) F())).c1().i0(str, str2, i16, O());
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.pc
    /* renamed from: e0 */
    public wc U(Context context) {
        return new s1(this, context);
    }

    public SkylineRuntime j0() {
        if (F() == null) {
            m2.j("Luggage.MPPageRendererSkylineImpl", "getSkylineRuntime fail, component is null", null);
            return null;
        }
        if (((h7) ((com.tencent.luggage.sdk.jsapi.component.b) F())).c1() == null) {
            m2.j("Luggage.MPPageRendererSkylineImpl", "getService fail, component is null", null);
            return null;
        }
        AppServiceSkylineExtensionImpl appServiceSkylineExtensionImpl = (AppServiceSkylineExtensionImpl) ((h7) ((com.tencent.luggage.sdk.jsapi.component.b) F())).c1().H0(AppServiceSkylineExtensionImpl.class);
        if (appServiceSkylineExtensionImpl != null) {
            return appServiceSkylineExtensionImpl.f29222d;
        }
        m2.j("Luggage.MPPageRendererSkylineImpl", "getService fail, extension is null", null);
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.pc, com.tencent.mm.plugin.appbrand.page.a, com.tencent.mm.plugin.appbrand.page.w6
    public boolean k(String str, qd qdVar) {
        IRouteBackCallback iRouteBackCallback = this.G;
        try {
            k0();
            boolean zK = super.k(str, qdVar);
            ke.z1 z1Var = i0().f310641i;
            kotlin.jvm.internal.o.d(z1Var);
            z1Var.u(((com.tencent.luggage.sdk.jsapi.component.b) F()).Z);
            ke.f1 f1VarA = ke.f1.a(j0());
            this.F = f1VarA;
            if (f1VarA != null && iRouteBackCallback != null) {
                if (!f1VarA.f288601c.getAndSet(true)) {
                    f1VarA.f288599a.waitForBack(f1VarA.f288600b);
                }
                f1VarA.f288602d.add(iRouteBackCallback);
            }
            return zK;
        } catch (Throwable th6) {
            ke.z1 z1Var2 = i0().f310641i;
            kotlin.jvm.internal.o.d(z1Var2);
            z1Var2.u(((com.tencent.luggage.sdk.jsapi.component.b) F()).Z);
            ke.f1 f1VarA2 = ke.f1.a(j0());
            this.F = f1VarA2;
            if (f1VarA2 != null && iRouteBackCallback != null) {
                if (!f1VarA2.f288601c.getAndSet(true)) {
                    f1VarA2.f288599a.waitForBack(f1VarA2.f288600b);
                }
                f1VarA2.f288602d.add(iRouteBackCallback);
            }
            throw th6;
        }
    }

    public final void k0() {
        boolean zF = J().P().f();
        u2 u2VarN = N();
        j0().updatePlatformBrightnessConfig(((u2VarN != null ? u2VarN.getContext() : J().f70463d).getResources().getConfiguration().uiMode & 48) == 32 ? 2 : 1, zF);
        j0().updateAccessibilityEnable(ke.h.f288618i);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.pc
    /* renamed from: l0, reason: merged with bridge method [inline-methods] */
    public final s1 i0() {
        return (s1) ((wc) this.f81318g);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.a, yd.a, com.tencent.mm.plugin.appbrand.page.w6
    public void n() {
        IRouteBackCallback iRouteBackCallback = this.G;
        try {
            super.n();
            ke.f1 f1Var = this.F;
            if (f1Var == null || iRouteBackCallback == null) {
                return;
            }
            f1Var.f288602d.remove(iRouteBackCallback);
        } catch (Throwable th6) {
            if (this.F != null) {
                ke.f1 f1Var2 = this.F;
                if (iRouteBackCallback == null) {
                    f1Var2.getClass();
                } else {
                    f1Var2.f288602d.remove(iRouteBackCallback);
                }
            }
            throw th6;
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.page.pc, yd.a, com.tencent.mm.plugin.appbrand.page.w6
    public void w(Map map, qd qdVar) {
        super.w(map, qdVar);
        map.put("renderer", "skyline");
    }
}
