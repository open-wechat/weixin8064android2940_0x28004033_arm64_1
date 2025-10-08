package com.tencent.mm.plugin.account.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ki implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ VoicePhoneLanguageTipsUI f69669d;

    public ki(VoicePhoneLanguageTipsUI voicePhoneLanguageTipsUI) {
        this.f69669d = voicePhoneLanguageTipsUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/ui/VoicePhoneLanguageTipsUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        VoicePhoneLanguageTipsUI voicePhoneLanguageTipsUI = this.f69669d;
        voicePhoneLanguageTipsUI.setResult(0);
        voicePhoneLanguageTipsUI.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/account/ui/VoicePhoneLanguageTipsUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
