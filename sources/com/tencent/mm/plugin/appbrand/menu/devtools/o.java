package com.tencent.mm.plugin.appbrand.menu.devtools;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.ui.AppBrandUI;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import h21.s0;

/* loaded from: classes6.dex */
public class o implements ba1.b {
    @Override // ba1.b
    public void a(Context context, p5 p5Var, String str) {
        String string;
        r4 r4Var = s0.f258367a;
        if (x8.K0(r4Var.getString("V8DebugFlags", ""))) {
            r4Var.putString("V8DebugFlags", "--prof_cpp");
            string = context.getString(R.string.f46067kp);
        } else {
            r4Var.remove("V8DebugFlags");
            string = context.getString(R.string.f46066ko);
        }
        com.tencent.mm.plugin.appbrand.app.l0.b((AppBrandUI) context, string);
    }

    @Override // ba1.b
    public String b(Context context, p5 p5Var, String str) {
        return (x8.K0(s0.f258367a.getString("V8DebugFlags", "")) ? context.getString(R.string.f46088lb) : context.getString(R.string.f46086l9)).toString();
    }

    @Override // ba1.b
    public /* bridge */ /* synthetic */ boolean c(Context context, p5 p5Var, String str) {
        return false;
    }
}
