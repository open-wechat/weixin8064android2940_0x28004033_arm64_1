package com.tencent.mm.plugin.account.ui;

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class x8 implements View.OnKeyListener {

    /* renamed from: d */
    public final /* synthetic */ MMLoginVerifyPwdUI f69949d;

    public x8(MMLoginVerifyPwdUI mMLoginVerifyPwdUI) {
        this.f69949d = mMLoginVerifyPwdUI;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i16, KeyEvent keyEvent) {
        boolean z16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(keyEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/ui/MMLoginVerifyPwdUI$initMyViews$2", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z", this, array);
        if (i16 == 66 && keyEvent.getAction() == 0) {
            MMLoginVerifyPwdUI.Q6(this.f69949d);
            z16 = true;
        } else {
            z16 = false;
        }
        ie0.a.i(z16, this, "com/tencent/mm/plugin/account/ui/MMLoginVerifyPwdUI$initMyViews$2", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z");
        return z16;
    }
}
