package com.tencent.mm.plugin.account.ui;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class mf implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ RegByMobileVoiceVerifyUI f69704d;

    public mf(RegByMobileVoiceVerifyUI regByMobileVoiceVerifyUI) {
        this.f69704d = regByMobileVoiceVerifyUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/ui/RegByMobileVoiceVerifyUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        RegByMobileVoiceVerifyUI regByMobileVoiceVerifyUI = this.f69704d;
        regByMobileVoiceVerifyUI.startActivityForResult(new Intent(regByMobileVoiceVerifyUI, (Class<?>) RegByMobileVoiceVerifySelectUI.class).putExtra("voice_verify_code", regByMobileVoiceVerifyUI.f69314g), 10000);
        ie0.a.h(this, "com/tencent/mm/plugin/account/ui/RegByMobileVoiceVerifyUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
