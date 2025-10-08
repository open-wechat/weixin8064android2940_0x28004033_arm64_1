package com.tencent.mm.plugin.account.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class bd implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MobileVerifyUI f69437d;

    public bd(MobileVerifyUI mobileVerifyUI) {
        this.f69437d = mobileVerifyUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/ui/MobileVerifyUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        MobileVerifyUI mobileVerifyUI = this.f69437d;
        if (mobileVerifyUI.f69228q) {
            mobileVerifyUI.K6();
        } else {
            mobileVerifyUI.f69219e.a();
            mobileVerifyUI.f69233v.a(id.DoSend);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/account/ui/MobileVerifyUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
