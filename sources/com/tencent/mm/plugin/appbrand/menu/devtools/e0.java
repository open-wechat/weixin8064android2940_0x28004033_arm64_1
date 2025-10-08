package com.tencent.mm.plugin.appbrand.menu.devtools;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.debugger.y1;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.page.p5;

/* loaded from: classes6.dex */
public class e0 implements ba1.b {
    @Override // ba1.b
    public void a(Context context, p5 p5Var, String str) {
        if (y1.d()) {
            y1.g(false);
            co.a.makeText(context, "Disable success, please restart WeChat to take effect.", 1).show();
        } else {
            y1.g(true);
            co.a.makeText(context, "Enable success, please restart WeChat to take effect.", 1).show();
        }
    }

    @Override // ba1.b
    public String b(Context context, p5 p5Var, String str) {
        return y1.d() ? "Disable Preload" : "Enable Preload";
    }

    @Override // ba1.b
    public boolean c(Context context, p5 p5Var, String str) {
        h7 h7Var = (h7) p5Var;
        if (h7Var.T1() instanceof k6) {
            k6 k6VarT1 = h7Var.T1();
            if (k6VarT1.L1() && k6VarT1.N1()) {
                return true;
            }
        }
        return false;
    }
}
