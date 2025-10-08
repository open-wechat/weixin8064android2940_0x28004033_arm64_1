package com.tencent.mm.plugin.account.ui;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ji implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ VoicePhoneLanguageTipsUI f69643d;

    public ji(VoicePhoneLanguageTipsUI voicePhoneLanguageTipsUI) {
        this.f69643d = voicePhoneLanguageTipsUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/ui/VoicePhoneLanguageTipsUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StringBuilder sb6 = new StringBuilder("btnOk:OnClickListener language:");
        VoicePhoneLanguageTipsUI voicePhoneLanguageTipsUI = this.f69643d;
        sb6.append(voicePhoneLanguageTipsUI.f69381m);
        sb6.append(' ');
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoicePhoneLanguageTipsUI", sb6.toString(), null);
        Intent intent = new Intent();
        intent.putExtra("INTENT_KEY_LANGUAGE_CODE", voicePhoneLanguageTipsUI.f69381m);
        voicePhoneLanguageTipsUI.setResult(-1, intent);
        voicePhoneLanguageTipsUI.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/account/ui/VoicePhoneLanguageTipsUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
