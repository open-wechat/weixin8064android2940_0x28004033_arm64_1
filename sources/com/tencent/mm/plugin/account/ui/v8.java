package com.tencent.mm.plugin.account.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class v8 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ MMLoginVerifyPwdUI f69889d;

    public v8(MMLoginVerifyPwdUI mMLoginVerifyPwdUI) {
        this.f69889d = mMLoginVerifyPwdUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/ui/MMLoginVerifyPwdUI$getBottomContentView$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        MMLoginVerifyPwdUI.Q6(this.f69889d);
        ie0.a.h(this, "com/tencent/mm/plugin/account/ui/MMLoginVerifyPwdUI$getBottomContentView$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
