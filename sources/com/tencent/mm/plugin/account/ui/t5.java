package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;
import android.content.Intent;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class t5 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ LoginPasswordUI f69833d;

    public t5(LoginPasswordUI loginPasswordUI) {
        this.f69833d = loginPasswordUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        LoginPasswordUI loginPasswordUI = this.f69833d;
        Intent intent = new Intent(loginPasswordUI, (Class<?>) MobileInputUI.class);
        intent.putExtra("mobile_input_purpose", 1);
        LoginPasswordUI loginPasswordUI2 = this.f69833d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(loginPasswordUI2, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/LoginPasswordUI$7", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        loginPasswordUI2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(loginPasswordUI2, "com/tencent/mm/plugin/account/ui/LoginPasswordUI$7", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        loginPasswordUI.finish();
    }
}
