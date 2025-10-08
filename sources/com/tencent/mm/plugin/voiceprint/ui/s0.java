package com.tencent.mm.plugin.voiceprint.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class s0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ VoicePrintStateSettingUI f166218d;

    public s0(VoicePrintStateSettingUI voicePrintStateSettingUI) {
        this.f166218d = voicePrintStateSettingUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/voiceprint/ui/VoicePrintStateSettingUI$showSwitchView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.VoicePrintStateSettingUI", "showSwitchView: check layout click", null);
        VoicePrintStateSettingUI voicePrintStateSettingUI = this.f166218d;
        Intent intent = new Intent(voicePrintStateSettingUI, (Class<?>) VoiceUnLockUI.class);
        intent.putExtra("kscene_type", 73);
        intent.putExtra("trans_out_anim", R.anim.dd);
        VoicePrintStateSettingUI voicePrintStateSettingUI2 = this.f166218d;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(voicePrintStateSettingUI2, arrayList2.toArray(), "com/tencent/mm/plugin/voiceprint/ui/VoicePrintStateSettingUI$showSwitchView$3", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        voicePrintStateSettingUI2.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(voicePrintStateSettingUI2, "com/tencent/mm/plugin/voiceprint/ui/VoicePrintStateSettingUI$showSwitchView$3", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        voicePrintStateSettingUI.overridePendingTransition(R.anim.df, R.anim.p);
        ie0.a.h(this, "com/tencent/mm/plugin/voiceprint/ui/VoicePrintStateSettingUI$showSwitchView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
