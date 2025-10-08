package com.tencent.mm.plugin.account.ui;

import android.content.Intent;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class r6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LoginUI f69795d;

    public r6(LoginUI loginUI) {
        this.f69795d = loginUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        LoginUI loginUI = this.f69795d;
        w5 w5Var = loginUI.f69121q;
        if (w5Var.f69913c.length() <= 2) {
            String str = w5Var.f69912b;
            boolean z16 = false;
            if ((str.startsWith(":") || str.matches("^(\uff1a|@|//).*")) && str.replaceAll("^(\uff1a|@|//)", ":").equalsIgnoreCase(":airup")) {
                try {
                    Intent intent = new Intent(loginUI, Class.forName(loginUI.getPackageName() + ".recovery.ui.RecoveryToolsUI"));
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(intent);
                    Collections.reverse(arrayList);
                    ie0.a.d(loginUI, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/LoginUI", "handleDebugCommand", "(Ljava/lang/String;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    loginUI.startActivity((Intent) arrayList.get(0));
                    ie0.a.f(loginUI, "com/tencent/mm/plugin/account/ui/LoginUI", "handleDebugCommand", "(Ljava/lang/String;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                } catch (ClassNotFoundException unused) {
                    co.a.makeText(loginUI, R.string.nyd, 1).show();
                }
                z16 = true;
            }
            if (z16) {
                return;
            }
        }
        rg0.j1.d().a(252, loginUI);
        rg0.j1.d().a(701, loginUI);
        com.tencent.mm.modelsimple.v0 v0Var = new com.tencent.mm.modelsimple.v0(w5Var.f69912b, w5Var.f69913c, loginUI.f69117m, 2);
        rg0.j1.d().g(v0Var);
        loginUI.f69116i = tw4.e1.P(loginUI, loginUI.getString(R.string.f46545yv), loginUI.getString(R.string.gic), true, true, new s6(loginUI, v0Var));
    }
}
