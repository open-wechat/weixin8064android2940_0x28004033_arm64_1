package com.tencent.mm.plugin.account.ui;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class bi implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ VerifyPwdUI f69443d;

    public bi(VerifyPwdUI verifyPwdUI) {
        this.f69443d = verifyPwdUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/ui/VerifyPwdUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = VerifyPwdUI.f69366p;
        VerifyPwdUI verifyPwdUI = this.f69443d;
        verifyPwdUI.K6("");
        rg0.j1.d().g(new com.tencent.mm.modelsimple.m1(1, verifyPwdUI.f69370h.getText().toString(), "", "", "", false, verifyPwdUI.f69374o));
        verifyPwdUI.f69373n = tw4.e1.P(verifyPwdUI, verifyPwdUI.getString(R.string.yv), verifyPwdUI.getString(R.string.yb), true, false, null);
        ie0.a.h(this, "com/tencent/mm/plugin/account/ui/VerifyPwdUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
