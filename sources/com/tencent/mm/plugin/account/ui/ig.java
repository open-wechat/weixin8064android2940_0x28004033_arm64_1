package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;
import android.content.Intent;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class ig implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RegSetInfoUI f69620d;

    public ig(RegSetInfoUI regSetInfoUI) {
        this.f69620d = regSetInfoUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        Intent intent;
        RegSetInfoUI regSetInfoUI = this.f69620d;
        if (regSetInfoUI.P == 2) {
            intent = new Intent(regSetInfoUI, (Class<?>) MobileInputUI.class);
            intent.putExtra("mobile_input_purpose", 2);
        } else {
            intent = new Intent(regSetInfoUI, (Class<?>) RegByMobileRegAIOUI.class);
        }
        intent.addFlags(67108864);
        RegSetInfoUI regSetInfoUI2 = this.f69620d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(regSetInfoUI2, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/RegSetInfoUI$25", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        regSetInfoUI2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(regSetInfoUI2, "com/tencent/mm/plugin/account/ui/RegSetInfoUI$25", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        regSetInfoUI.finish();
    }
}
