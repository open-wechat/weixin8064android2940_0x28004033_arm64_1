package com.tencent.mm.plugin.recharge.ui;

import android.content.Intent;
import android.provider.ContactsContract;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class a1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RechargeUI f145926d;

    public a1(RechargeUI rechargeUI) {
        this.f145926d = rechargeUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recharge/ui/RechargeUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        RechargeUI rechargeUI = this.f145926d;
        MallEditText mallEditText = rechargeUI.f145915r;
        if (mallEditText.f145872i) {
            mallEditText.setInput(null);
        } else {
            rechargeUI.startActivityForResult(new Intent("android.intent.action.PICK", ContactsContract.Contacts.CONTENT_URI), 1);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/recharge/ui/RechargeUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
