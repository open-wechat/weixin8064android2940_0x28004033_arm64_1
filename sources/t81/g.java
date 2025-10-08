package t81;

import bf.f2;
import bf.g2;
import com.tencent.mm.plugin.appbrand.jsapi.m5;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class g implements kf.a {

    /* renamed from: a, reason: collision with root package name */
    public int f362295a;

    /* renamed from: b, reason: collision with root package name */
    public String f362296b = "";

    /* renamed from: c, reason: collision with root package name */
    public com.tencent.mm.plugin.appbrand.extendplugin.b f362297c;

    public final void a(m5 m5Var, JSONObject jSONObject) {
        if (m5Var != null) {
            if (!(m5Var instanceof e) && !(m5Var instanceof d)) {
                m2.j("MicroMsg.SameLayer.AppBrandVideoCastEventHandler", "dispatch event:%s, data:%s", m5Var.k(), jSONObject.toString());
            }
            m5 m5VarR = m5Var.r(jSONObject.toString());
            com.tencent.mm.plugin.appbrand.extendplugin.b bVar = this.f362297c;
            if (bVar != null) {
                kotlin.jvm.internal.o.d(bVar);
                com.tencent.mm.plugin.appbrand.jsapi.l lVarL = bVar.l();
                if (lVarL != null) {
                    if (!(lVarL instanceof t8)) {
                        if (!(lVarL instanceof p5)) {
                            lVarL.j(m5VarR, null);
                            return;
                        } else {
                            kotlin.jvm.internal.o.d(m5VarR);
                            ((p5) lVarL).j(m5VarR, null);
                            return;
                        }
                    }
                    t8 t8Var = (t8) lVarL;
                    kotlin.jvm.internal.o.d(m5VarR);
                    t8Var.j(m5VarR, null);
                    p5 p5VarL0 = t8Var.l0();
                    if (p5VarL0 != null) {
                        p5VarL0.j(m5VarR, null);
                    }
                }
            }
        }
    }

    public final JSONObject b() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("data", this.f362296b);
        return jSONObject;
    }

    public void c() {
        try {
            JSONObject jSONObjectB = b();
            jSONObjectB.put("timeStamp", System.currentTimeMillis());
            jSONObjectB.put("type", "DLNA");
            a(new f(), jSONObjectB);
        } catch (JSONException e16) {
            m2.e("MicroMsg.SameLayer.AppBrandVideoCastEventHandler", "OnXWebVideoWaiting fail", e16);
        }
    }

    public void d(boolean z16) throws JSONException {
        m2.j("MicroMsg.SameLayer.AppBrandVideoCastEventHandler", "onXWebCastingUserSelect: ", null);
        try {
            JSONObject jSONObjectB = b();
            jSONObjectB.put("type", "DLNA");
            jSONObjectB.put("state", z16 ? oa.b.SUCCESS : "fail");
            a(new f2(), jSONObjectB);
        } catch (JSONException e16) {
            m2.e("MicroMsg.SameLayer.AppBrandVideoCastEventHandler", "OnXWebCastingUserSelect fail", e16);
        }
    }

    public void e(boolean z16) {
        String str = z16 ? oa.b.SUCCESS : "fail";
        m2.j("MicroMsg.SameLayer.AppBrandVideoCastEventHandler", "onXWebDLNACastingStateChange: status = ".concat(str), null);
        try {
            JSONObject jSONObjectB = b();
            jSONObjectB.put("status", str);
            a(new g2(), jSONObjectB);
        } catch (JSONException e16) {
            m2.e("MicroMsg.SameLayer.AppBrandVideoCastEventHandler", "onXWebDLNACastingStateChange fail", e16);
        }
    }
}
