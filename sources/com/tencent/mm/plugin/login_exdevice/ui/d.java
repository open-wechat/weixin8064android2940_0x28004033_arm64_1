package com.tencent.mm.plugin.login_exdevice.ui;

import android.content.Intent;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.app.p7;
import com.tencent.mm.plugin.report.service.g0;
import java.util.ArrayList;
import java.util.Collections;
import vr.v1;

/* loaded from: classes.dex */
public class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ LoginAsExDeviceUI f136327d;

    public d(LoginAsExDeviceUI loginAsExDeviceUI) {
        this.f136327d = loginAsExDeviceUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        p7 p7Var = ((ur.d) ((v1) n0.c(v1.class))).f375172d;
        LoginAsExDeviceUI loginAsExDeviceUI = this.f136327d;
        Intent intentB = p7Var.b(loginAsExDeviceUI);
        intentB.addFlags(67108864);
        LoginAsExDeviceUI loginAsExDeviceUI2 = this.f136327d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intentB);
        Collections.reverse(arrayList);
        ie0.a.d(loginAsExDeviceUI2, arrayList.toArray(), "com/tencent/mm/plugin/login_exdevice/ui/LoginAsExDeviceUI$13", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        loginAsExDeviceUI2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(loginAsExDeviceUI2, "com/tencent/mm/plugin/login_exdevice/ui/LoginAsExDeviceUI$13", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        loginAsExDeviceUI.finish();
        loginAsExDeviceUI.overridePendingTransition(R.anim.p, R.anim.p);
        g0.INSTANCE.I(1570L, 7L);
    }
}
