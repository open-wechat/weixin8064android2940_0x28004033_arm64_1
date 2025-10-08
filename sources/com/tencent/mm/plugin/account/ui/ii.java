package com.tencent.mm.plugin.account.ui;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ii implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ VoicePhoneLanguageTipsUI f69621d;

    public ii(VoicePhoneLanguageTipsUI voicePhoneLanguageTipsUI) {
        this.f69621d = voicePhoneLanguageTipsUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/ui/VoicePhoneLanguageTipsUI$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        VoicePhoneLanguageTipsUI voicePhoneLanguageTipsUI = this.f69621d;
        voicePhoneLanguageTipsUI.getClass();
        Intent intent = new Intent();
        d05.j0.a(intent, s2.class);
        intent.putExtra("INTENT_KEY_INDEX", vz0.z.f387276a.a());
        j15.c cVar = new j15.c();
        cVar.f276078a.f276079a = voicePhoneLanguageTipsUI.getContext();
        cVar.d(intent);
        cVar.e(true);
        cVar.a("com.tencent.mm.plugin.account.ui.ChooseLanguageUI");
        cVar.b(EnterAnimationHalfScreen.class);
        cVar.h(new mi(voicePhoneLanguageTipsUI));
        ie0.a.h(this, "com/tencent/mm/plugin/account/ui/VoicePhoneLanguageTipsUI$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
