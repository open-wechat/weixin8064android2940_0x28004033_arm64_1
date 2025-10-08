package com.tencent.luggage.sdk.jsapi.component;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.jsapi.e0;
import com.tencent.mm.plugin.appbrand.jsapi.h0;
import com.tencent.mm.plugin.appbrand.jsapi.m5;
import com.tencent.mm.plugin.appbrand.jsapi.v;
import com.tencent.mm.plugin.appbrand.jsapi.x;
import com.tencent.mm.plugin.appbrand.jsapi.z;
import com.tencent.mm.plugin.appbrand.page.ee;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.page.pc;
import com.tencent.mm.plugin.appbrand.page.qd;
import com.tencent.mm.plugin.appbrand.page.w;
import com.tencent.mm.plugin.appbrand.report.q2;
import com.tencent.mm.plugin.appbrand.report.quality.m0;
import com.tencent.mm.plugin.appbrand.report.s2;
import com.tencent.mm.plugin.appbrand.report.t2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import e65.q;
import e65.u;
import j61.f1;
import java.util.HashMap;
import java.util.Locale;
import java.util.Objects;
import org.json.JSONObject;
import ue.a0;

/* loaded from: classes8.dex */
public abstract class b extends p5 implements o {
    public m0 A1;
    public final com.tencent.mm.plugin.appbrand.report.model.h B1;
    public final Runnable C1;
    public w D1;
    public q3 E1;

    public b(Class cls, m mVar) {
        super(cls);
        this.A1 = m0.CreateOnRuntimeInit;
        this.C1 = new Runnable() { // from class: com.tencent.luggage.sdk.jsapi.component.b$$a
            @Override // java.lang.Runnable
            public final void run() {
                this.f28862d.Z1();
            }
        };
        final com.tencent.mm.plugin.appbrand.report.model.h hVarA = (mVar == null ? new c(this) : mVar).a(this);
        Objects.requireNonNull(hVarA);
        A(new x() { // from class: com.tencent.luggage.sdk.jsapi.component.m$$a
            @Override // com.tencent.mm.plugin.appbrand.jsapi.x
            public final void b() {
                hVarA.d();
            }
        });
        x(new v() { // from class: com.tencent.luggage.sdk.jsapi.component.m$$b
            @Override // com.tencent.mm.plugin.appbrand.jsapi.v
            public final void c() {
                hVarA.c();
            }
        });
        f(new com.tencent.mm.plugin.appbrand.jsapi.w() { // from class: com.tencent.luggage.sdk.jsapi.component.m$$c
            @Override // com.tencent.mm.plugin.appbrand.jsapi.w
            public final void onDestroy() {
                com.tencent.mm.plugin.appbrand.report.model.h hVar = hVarA;
                t2 t2Var = hVar.f82887a;
                if (t2Var.f83312a.getAndSet(2) != 2) {
                    t2Var.f83313b.b();
                    q2 q2Var = t2Var.f83315d;
                    t2Var.f83313b = q2Var;
                    q2Var.getClass();
                    boolean z16 = x8.f182599a;
                    q2Var.f83040a = System.currentTimeMillis();
                }
                t2 t2Var2 = hVar.f82887a;
                t2Var2.f83312a.set(-1);
                t2Var2.f83313b = new s2(t2Var2, null);
            }
        });
        h0(new z() { // from class: com.tencent.luggage.sdk.jsapi.component.m$$d
            @Override // com.tencent.mm.plugin.appbrand.jsapi.z
            public final void onReady() {
                com.tencent.mm.plugin.appbrand.report.model.h hVar = hVarA;
                hVar.getClass();
                boolean z16 = x8.f182599a;
                hVar.f82892f = System.currentTimeMillis() - hVar.f82891e;
            }
        });
        this.B1 = hVarA;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.p5
    public void A1() {
        super.A1();
        R1(false);
        q3 q3Var = this.E1;
        if (q3Var != null) {
            q3Var.removeCallbacksAndMessages(null);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.m
    public final h0 H() {
        return new d(this, this);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.p5
    public void I1(boolean z16, rd1.h0 h0Var) {
        boolean zA;
        ib1.g gVar = getRuntime().O1;
        int iOrdinal = h0Var.ordinal();
        if (iOrdinal != 0) {
            zA = false;
            if (iOrdinal == 1 ? gVar.a(((h7) this).c1(), f1.class) || gVar.a(this, f1.class) : iOrdinal == 2 || iOrdinal == 3) {
                zA = true;
            }
        } else {
            zA = gVar.a(this, k.class);
        }
        if (!zA) {
            z16 = true;
        }
        super.I1(z16, h0Var);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.p5
    public void N1(boolean z16) {
        super.N1(z16);
        if (z16) {
            return;
        }
        R1(false);
    }

    public final void R1(boolean z16) {
        ViewGroup viewGroup;
        q3 q3Var = this.E1;
        Runnable runnable = this.C1;
        if (q3Var != null && runnable != null) {
            q3Var.removeCallbacks(runnable);
        }
        if (runnable != null && (viewGroup = this.F) != null) {
            viewGroup.removeCallbacks(runnable);
        }
        v0(new Runnable() { // from class: com.tencent.luggage.sdk.jsapi.component.b$$b
            @Override // java.lang.Runnable
            public final void run() {
                w wVar;
                b bVar = this.f28863d;
                FrameLayout frameLayout = bVar.I;
                if (frameLayout == null || (wVar = bVar.D1) == null) {
                    return;
                }
                frameLayout.removeView(wVar);
                bVar.D1 = null;
            }
        });
        if (z16) {
            v1("cancelShowErrorPageViewRunnable");
        }
    }

    public JSONObject S1() {
        JSONObject jSONObject = new JSONObject();
        W(jSONObject);
        b0(jSONObject, "preload", Boolean.TRUE);
        nh5.a.e(this.A1, m0.CreateOnRuntimeInit);
        b0(jSONObject, "envPreloadType", Integer.valueOf(this.A1.ordinal()));
        return jSONObject;
    }

    /* renamed from: T1 */
    public ge.n getRuntime() {
        return (ge.n) super.getRuntime();
    }

    public e65.d U1() {
        return ((q) u.d()).s(new h(this));
    }

    public com.tencent.luggage.sdk.jsapi.component.service.x V1() {
        return (com.tencent.luggage.sdk.jsapi.component.service.x) super.c1();
    }

    public abstract void W1();

    public final void X1(m0 m0Var) {
        this.A1 = m0Var;
        N();
        this.Q = true;
        if (Y0() != null) {
            db1.i iVar = (db1.i) Y0().s(db1.i.class);
            if (iVar == null) {
                throw new IllegalAccessError(String.format(Locale.US, "Renderer[%s] impl not supports preload", Y0().getClass().getName()));
            }
            pc pcVar = (pc) iVar;
            ((b) pcVar.F()).N();
            pcVar.i0().A();
            ((b) pcVar.F()).M();
        }
        e0 e0Var = this.f76012v;
        e0Var.getClass();
        e0Var.f76026a = System.currentTimeMillis();
    }

    public abstract void Y1();

    public final void Z1() {
        db1.h hVar;
        if (!isRunning()) {
            m2.s("MicroMsg.AppBrandPageViewLU", "showErrorPageView but not running, appId[%s] url[%s]", getAppId(), e1());
            return;
        }
        m2.j("MicroMsg.AppBrandPageViewLU", "showErrorPageView appId:%s, url:%s", getAppId(), e1());
        if (Y0() != null && (hVar = (db1.h) Y0().s(db1.h.class)) != null) {
            hVar.f(false);
        }
        w wVar = new w(getF139119d(), getRuntime());
        FrameLayout frameLayout = this.I;
        this.D1 = wVar;
        frameLayout.addView(wVar);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.p5
    public Bitmap a1(boolean z16) {
        w wVar;
        Bitmap bitmapA1 = super.a1(z16);
        if (bitmapA1 != null && !z16 && (wVar = this.D1) != null) {
            ee.a(wVar, wVar, new Canvas(bitmapA1));
        }
        return bitmapA1;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.m, com.tencent.mm.plugin.appbrand.jsapi.l
    public void j(m5 m5Var, int[] iArr) {
        if (m5Var instanceof l) {
            m2.j("MicroMsg.AppBrandPageViewLU", "publish onPageNotFound, appId:%s, webviewId:%d, data:%s", getAppId(), Integer.valueOf(getComponentId()), m5Var.o());
        }
        super.j(m5Var, iArr);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.p5
    public void j1(Context context, AppBrandRuntime appBrandRuntime) {
        super.j1(context, appBrandRuntime);
        this.B1.e(appBrandRuntime);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.p5
    public boolean k1() {
        db1.j jVar = (db1.j) P0(db1.j.class);
        return jVar != null && jVar.e();
    }

    @Override // com.tencent.mm.plugin.appbrand.page.p5
    public boolean n1(long j16, String str, qd qdVar) {
        boolean zN1 = super.n1(j16, str, qdVar);
        com.tencent.mm.plugin.appbrand.report.model.h hVar = this.B1;
        hVar.getClass();
        boolean z16 = x8.f182599a;
        hVar.f82891e = System.currentTimeMillis();
        hVar.f82888b = str;
        if (zN1) {
            int i16 = 0;
            R1(false);
            while (true) {
                if (i16 >= this.I.getChildCount()) {
                    break;
                }
                View childAt = this.I.getChildAt(i16);
                if (childAt instanceof w) {
                    this.I.removeView(childAt);
                    break;
                }
                i16++;
            }
        }
        return zN1;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.r
    public final void q0(Runnable runnable) {
        if (getRuntime() == null || !getRuntime().x1()) {
            super.q0(runnable);
        } else if (runnable != null) {
            if (this.E1 == null) {
                this.E1 = new q3(Looper.getMainLooper());
            }
            this.E1.post(runnable);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.page.p5
    public void y1(String str) {
        ViewGroup viewGroup;
        super.N1(true);
        boolean zA = getRuntime().O1.a(this, l.class);
        m2.j("MicroMsg.AppBrandPageViewLU", "publishPageNotFound appId:%s, hasPermission:%b, url:%s", getAppId(), Boolean.valueOf(zA), str);
        if (!zA) {
            Z1();
            return;
        }
        HashMap map = new HashMap();
        map.put(ConstantsKinda.INTENT_LITEAPP_PATH, a0.a(str));
        map.put("query", a0.c(str));
        map.put("rawPath", str);
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        map.put("isEntryPage", Boolean.valueOf(str.equals(getRuntime().X())));
        m5 lVar = new l(null);
        lVar.t(map);
        j(lVar, null);
        Runnable runnable = this.C1;
        if (getRuntime() == null || !getRuntime().x1()) {
            if (runnable == null || (viewGroup = this.F) == null) {
                return;
            }
            viewGroup.postDelayed(runnable, 2000L);
            return;
        }
        if (runnable != null) {
            if (this.E1 == null) {
                this.E1 = new q3(Looper.getMainLooper());
            }
            this.E1.postDelayed(runnable, 2000L);
        }
    }
}
