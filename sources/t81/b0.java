package t81;

import c71.b2;
import com.tencent.mm.plugin.appbrand.jsapi.m5;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import java.math.BigDecimal;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class b0 implements kf.e {

    /* renamed from: a */
    public p003if.f f362272a;

    /* renamed from: b */
    public com.tencent.mm.plugin.appbrand.extendplugin.b f362273b;

    /* renamed from: c */
    public double f362274c;

    /* renamed from: d */
    public int f362275d;

    /* renamed from: e */
    public e4 f362276e;

    /* renamed from: f */
    public String f362277f;

    /* renamed from: g */
    public volatile boolean f362278g = false;

    /* renamed from: h */
    public p003if.b f362279h = null;

    /* renamed from: i */
    public af.m0 f362280i = null;

    public final void a(m5 m5Var, JSONObject jSONObject) {
        com.tencent.mm.plugin.appbrand.jsapi.l lVarL;
        if (m5Var != null) {
            if (!(m5Var instanceof n0) && !(m5Var instanceof l0)) {
                m2.j("MicroMsg.SameLayer.AppBrandVideoEventHandler", "dispatch event:%s, data:%s", m5Var.k(), jSONObject.toString());
            }
            m5 m5VarR = m5Var.r(jSONObject.toString());
            com.tencent.mm.plugin.appbrand.extendplugin.b bVar = this.f362273b;
            if (bVar == null || (lVarL = bVar.l()) == null) {
                return;
            }
            if (!(lVarL instanceof t8)) {
                if (lVarL instanceof p5) {
                    ((p5) lVarL).j(m5VarR, null);
                    return;
                } else {
                    lVarL.j(m5VarR, null);
                    return;
                }
            }
            t8 t8Var = (t8) lVarL;
            t8Var.j(m5VarR, null);
            p5 p5VarL0 = t8Var.l0();
            if (p5VarL0 != null) {
                p5VarL0.j(m5VarR, null);
            }
        }
    }

    public final JSONObject b() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("data", this.f362277f);
        return jSONObject;
    }

    public final void c(boolean z16) {
        com.tencent.mm.plugin.appbrand.extendplugin.b bVar;
        if (this.f362272a == null || (bVar = this.f362273b) == null) {
            m2.s("MicroMsg.SameLayer.AppBrandVideoEventHandler", "markVideoPlayPauseOrStop, pluginHandler or invokeContext is null", null);
            return;
        }
        h81.f fVarA = af.k.a(bVar);
        if (fVarA == null) {
            m2.s("MicroMsg.SameLayer.AppBrandVideoEventHandler", "markVideoPlayPauseOrStop, audioOfVideoBackgroundPlayManager is null", null);
        } else {
            fVarA.m(this.f362272a, z16);
        }
    }

    public void d(boolean z16) {
        try {
            JSONObject jSONObjectB = b();
            jSONObjectB.put("playInBackground", z16);
            a(new e0(null), jSONObjectB);
        } catch (JSONException e16) {
            m2.e("MicroMsg.SameLayer.AppBrandVideoEventHandler", "onXWebVideoBackgroundPlaybackChange fail", e16);
        }
    }

    public void e(int i16, int i17, int i18) throws JSONException {
        try {
            JSONObject jSONObjectB = b();
            jSONObjectB.put("width", i16);
            jSONObjectB.put("height", i17);
            double d16 = (i18 * 1.0d) / 1000.0d;
            this.f362274c = d16;
            jSONObjectB.put("duration", d16);
            a(new h0(null), jSONObjectB);
        } catch (JSONException e16) {
            m2.e("MicroMsg.SameLayer.AppBrandVideoEventHandler", "onXWebVideoLoadedMetaData fail", e16);
        }
    }

    public void f(boolean z16) {
        try {
            a(new i0(null), b());
        } catch (JSONException e16) {
            m2.e("MicroMsg.SameLayer.AppBrandVideoEventHandler", "OnXWebVideoPause fail", e16);
        }
        k();
        x3.h(new d0(this));
        c(false);
        af.m0 m0Var = this.f362280i;
        if (m0Var != null) {
            if (z16) {
                m0Var.onStop();
            } else {
                m0Var.onPause();
            }
        }
    }

    public void g(boolean z16) {
        com.tencent.mm.plugin.appbrand.extendplugin.b bVar;
        this.f362278g = false;
        try {
            this.f362275d = 0;
            JSONObject jSONObjectB = b();
            jSONObjectB.put("timeStamp", System.currentTimeMillis());
            a(new j0(null), jSONObjectB);
            j();
            x3.h(new c0(this));
        } catch (JSONException e16) {
            m2.e("MicroMsg.SameLayer.AppBrandVideoEventHandler", "OnXWebVideoPlay fail", e16);
        }
        if (this.f362272a == null || (bVar = this.f362273b) == null) {
            m2.s("MicroMsg.SameLayer.AppBrandVideoEventHandler", "markVideoPlayStart, mPluginHandler or mInvokeContext is null", null);
        } else {
            h81.f fVarA = af.k.a(bVar);
            if (fVarA == null) {
                m2.s("MicroMsg.SameLayer.AppBrandVideoEventHandler", "markVideoPlayStart, audioOfVideoBackgroundPlayManager is null", null);
            } else {
                fVarA.n(this.f362272a);
            }
        }
        af.m0 m0Var = this.f362280i;
        if (m0Var != null) {
            m0Var.d(z16);
        }
    }

    public void h(int i16, int i17) throws JSONException {
        if (this.f362278g) {
            return;
        }
        try {
            if (Math.abs(i16 - this.f362275d) < 250) {
                return;
            }
            p003if.b bVar = this.f362279h;
            if (bVar != null) {
                ((y0) bVar).a(i16, i17);
            }
            this.f362275d = i16;
            double dDoubleValue = new BigDecimal((i16 * 1.0d) / 1000.0d).setScale(3, 4).doubleValue();
            JSONObject jSONObjectB = b();
            jSONObjectB.put("position", dDoubleValue);
            jSONObjectB.put("duration", (i17 * 1.0d) / 1000.0d);
            a(new n0(null), jSONObjectB);
        } catch (JSONException e16) {
            m2.e("MicroMsg.SameLayer.AppBrandVideoEventHandler", "OnXWebVideoTimeUpdate fail", e16);
        }
    }

    public void i() {
        this.f362278g = true;
        try {
            JSONObject jSONObjectB = b();
            jSONObjectB.put("timeStamp", System.currentTimeMillis());
            a(new p0(null), jSONObjectB);
        } catch (JSONException e16) {
            m2.e("MicroMsg.SameLayer.AppBrandVideoEventHandler", "OnXWebVideoWaiting fail", e16);
        }
        af.m0 m0Var = this.f362280i;
        if (m0Var != null) {
            m0Var.i();
        }
    }

    public final void j() {
        m2.j("MicroMsg.SameLayer.AppBrandVideoEventHandler", "start video update timer", null);
        if (this.f362276e == null) {
            m2.j("MicroMsg.SameLayer.AppBrandVideoEventHandler", "start video update timer, create new timer", null);
            this.f362276e = new e4("AppBrandVideoEventHandler_HandlerThread#" + hashCode(), new d4() { // from class: t81.b0$$a
                @Override // com.tencent.mm.sdk.platformtools.d4
                public final boolean onTimerExpired() throws JSONException {
                    b0 b0Var = this.f362281d;
                    p003if.f fVar = b0Var.f362272a;
                    if (fVar == null) {
                        return true;
                    }
                    m71.e eVar = fVar.f269646h;
                    b0Var.h(eVar != null ? eVar.getCurrentPosition() : 0, (int) (b0Var.f362274c * 1000.0d));
                    return true;
                }
            }, true);
        }
        e4 e4Var = this.f362276e;
        if (e4Var != null) {
            e4Var.c(0L, 250L);
        }
        com.tencent.mm.plugin.appbrand.extendplugin.b bVar = this.f362273b;
        if (bVar != null) {
            b2.a(bVar.f73602e);
        }
    }

    public final void k() {
        m2.j("MicroMsg.SameLayer.AppBrandVideoEventHandler", "stop video update timer", null);
        e4 e4Var = this.f362276e;
        if (e4Var != null) {
            e4Var.d();
        }
    }
}
