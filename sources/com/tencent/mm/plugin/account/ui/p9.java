package com.tencent.mm.plugin.account.ui;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class p9 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ MobileInputUI f69760d;

    public p9(u9 u9Var, MobileInputUI mobileInputUI) {
        this.f69760d = mobileInputUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/ui/MobileInputRegLogic$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        MobileInputUI mobileInputUI = this.f69760d;
        c01.b.c(mobileInputUI, mobileInputUI.getString(R.string.k4f, com.tencent.mm.sdk.platformtools.k2.d(), cv0.b.c(mobileInputUI.E)), 0, false);
        ie0.a.h(this, "com/tencent/mm/plugin/account/ui/MobileInputRegLogic$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
