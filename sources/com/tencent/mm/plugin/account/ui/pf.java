package com.tencent.mm.plugin.account.ui;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class pf implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ RegByMobileVoiceVerifyUI f69765d;

    public pf(RegByMobileVoiceVerifyUI regByMobileVoiceVerifyUI) {
        this.f69765d = regByMobileVoiceVerifyUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/ui/RegByMobileVoiceVerifyUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        RegByMobileVoiceVerifyUI regByMobileVoiceVerifyUI = this.f69765d;
        int i16 = regByMobileVoiceVerifyUI.f69318n;
        if (i16 == 0 || i16 == 2 || i16 == 3) {
            regByMobileVoiceVerifyUI.f69316i = new qu0.g(regByMobileVoiceVerifyUI.f69312e, i16 != 0 ? i16 != 2 ? 16 : 8 : 14, "", 1, regByMobileVoiceVerifyUI.f69314g);
            rg0.j1.d().g(regByMobileVoiceVerifyUI.f69316i);
            tw4.e1.m(regByMobileVoiceVerifyUI, R.string.ahv, R.string.yv, new nf(this));
        } else if (i16 == 4 || i16 == 1) {
            regByMobileVoiceVerifyUI.f69317m = new rz0.d1(regByMobileVoiceVerifyUI.f69312e, 1, "", 1, regByMobileVoiceVerifyUI.f69314g, "");
            rg0.j1.d().g(regByMobileVoiceVerifyUI.f69317m);
            tw4.e1.m(regByMobileVoiceVerifyUI, R.string.ahv, R.string.yv, new of(this));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/account/ui/RegByMobileVoiceVerifyUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
