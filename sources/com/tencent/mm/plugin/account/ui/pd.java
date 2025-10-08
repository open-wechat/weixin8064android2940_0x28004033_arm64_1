package com.tencent.mm.plugin.account.ui;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class pd implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ RegAffiliateAccountUI f69763d;

    public pd(RegAffiliateAccountUI regAffiliateAccountUI) {
        this.f69763d = regAffiliateAccountUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/ui/RegAffiliateAccountUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Object[] objArr = {com.tencent.mm.sdk.platformtools.k2.d(), cv0.b.c("CN")};
        RegAffiliateAccountUI regAffiliateAccountUI = this.f69763d;
        c01.b.c(regAffiliateAccountUI, regAffiliateAccountUI.getString(R.string.k4f, objArr), 0, false);
        ie0.a.h(this, "com/tencent/mm/plugin/account/ui/RegAffiliateAccountUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
