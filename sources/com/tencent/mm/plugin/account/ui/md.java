package com.tencent.mm.plugin.account.ui;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class md implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ RegAffiliateAccountUI f69702d;

    public md(RegAffiliateAccountUI regAffiliateAccountUI) {
        this.f69702d = regAffiliateAccountUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/ui/RegAffiliateAccountUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        RegAffiliateAccountUI regAffiliateAccountUI = this.f69702d;
        regAffiliateAccountUI.hideVKB();
        Intent intent = new Intent(regAffiliateAccountUI, (Class<?>) RegAffiliateAccountUI.class);
        intent.putExtra("RegScene", regAffiliateAccountUI.f69250p);
        intent.putExtra("RegTicket", regAffiliateAccountUI.f69251q);
        intent.putExtra("sessionID", regAffiliateAccountUI.f69252r);
        intent.putExtra("NickName", regAffiliateAccountUI.f69253s);
        intent.putExtra("AvatarFileID", regAffiliateAccountUI.f69254t);
        intent.putExtra("AvatarAESKey", regAffiliateAccountUI.f69255u);
        intent.putExtra("STEP_ONE", false);
        regAffiliateAccountUI.startActivityForResult(intent, 702);
        ie0.a.h(this, "com/tencent/mm/plugin/account/ui/RegAffiliateAccountUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
