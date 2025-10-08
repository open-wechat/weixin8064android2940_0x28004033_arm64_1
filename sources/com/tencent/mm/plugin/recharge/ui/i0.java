package com.tencent.mm.plugin.recharge.ui;

import android.content.Intent;
import android.provider.ContactsContract;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class i0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ PhoneRechargeUI f145974d;

    public i0(PhoneRechargeUI phoneRechargeUI) {
        this.f145974d = phoneRechargeUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recharge/ui/PhoneRechargeUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        PhoneRechargeUI phoneRechargeUI = this.f145974d;
        AppCompatActivity context = phoneRechargeUI.getContext();
        ((g70.f) jVar).getClass();
        if (pp4.u.a(context, "android.permission.READ_CONTACTS", 48, null, null)) {
            Intent intent = new Intent("android.intent.action.PICK", ContactsContract.Contacts.CONTENT_URI);
            if (x8.I0(phoneRechargeUI, intent, true, false)) {
                try {
                    phoneRechargeUI.startActivityForResult(intent, 1);
                } catch (Exception e16) {
                    m2.n("MicroMsg.PhoneRechargeUI", e16, "", new Object[0]);
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/recharge/ui/PhoneRechargeUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
