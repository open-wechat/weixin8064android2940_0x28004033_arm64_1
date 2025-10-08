package h21;

import com.tencent.mm.plugin.appbrand.app.h9;

@cv4.b
/* loaded from: classes8.dex */
public final class m3 extends bv4.w implements com.tencent.mm.plugin.appbrand.service.z4 {
    public b5 aa(String str) {
        return h9.Pa().v1(str, new String[0]);
    }

    public b5 da(String str) {
        return h9.Pa().G1(str, new String[0]);
    }

    public void fa(String str, com.tencent.mm.plugin.appbrand.service.y4 y4Var) {
        com.tencent.mm.plugin.appbrand.config.p.j(str, false, new h3(this, y4Var), null);
    }

    public void ga(String str, com.tencent.mm.plugin.appbrand.service.y4 y4Var) {
        ((rd5.t0) rd5.t0.f344539d).g(new i3(this, str, y4Var));
    }

    public void ma(String str, com.tencent.mm.plugin.appbrand.service.y4 y4Var) {
        com.tencent.mm.plugin.appbrand.config.p.j(str, true, new l3(this, y4Var), null);
    }
}
