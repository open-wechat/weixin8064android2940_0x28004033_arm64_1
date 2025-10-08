package com.tencent.mm.plugin.appbrand.menu.devtools;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.i6;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.report.s0;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class p implements ba1.b {
    @Override // ba1.b
    public void a(Context context, p5 p5Var, String str) {
        h7 h7Var = (h7) p5Var;
        com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.i iVar = new com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.i();
        com.tencent.mm.plugin.appbrand.service.c0 c0VarC1 = h7Var.c1();
        new JSONObject();
        c0VarC1.getRuntime().O();
        iVar.o("ok");
        s0.e(str, h7Var.e1(), 10, "", x8.i1(), 1, 0);
    }

    @Override // ba1.b
    public String b(Context context, p5 p5Var, String str) {
        return context.getString(R.string.f46042k0);
    }

    @Override // ba1.b
    public boolean c(Context context, p5 p5Var, String str) {
        if (!vs4.c.a()) {
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            if (!i6.a(str).f73919o) {
                return false;
            }
        }
        return true;
    }
}
