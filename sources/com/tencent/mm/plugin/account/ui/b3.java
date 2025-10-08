package com.tencent.mm.plugin.account.ui;

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class b3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ LoginByMobileSendSmsUI f69425d;

    public b3(LoginByMobileSendSmsUI loginByMobileSendSmsUI) {
        this.f69425d = loginByMobileSendSmsUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/ui/LoginByMobileSendSmsUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        intent.setAction("android.intent.action.SENDTO");
        StringBuilder sb6 = new StringBuilder("smsto:");
        LoginByMobileSendSmsUI loginByMobileSendSmsUI = this.f69425d;
        sb6.append(loginByMobileSendSmsUI.f69050g);
        intent.setData(Uri.parse(sb6.toString()));
        intent.putExtra("sms_body", loginByMobileSendSmsUI.f69049f);
        try {
            LoginByMobileSendSmsUI loginByMobileSendSmsUI2 = this.f69425d;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.d(loginByMobileSendSmsUI2, arrayList2.toArray(), "com/tencent/mm/plugin/account/ui/LoginByMobileSendSmsUI$3", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            loginByMobileSendSmsUI2.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(loginByMobileSendSmsUI2, "com/tencent/mm/plugin/account/ui/LoginByMobileSendSmsUI$3", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            loginByMobileSendSmsUI.overridePendingTransition(R.anim.ea, R.anim.e6);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LoginByMobileSendSmsUI", e16.getMessage(), null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/account/ui/LoginByMobileSendSmsUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
