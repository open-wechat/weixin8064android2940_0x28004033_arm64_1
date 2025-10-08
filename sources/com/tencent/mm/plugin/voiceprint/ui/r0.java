package com.tencent.mm.plugin.voiceprint.ui;

import android.content.Context;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.i1;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class r0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ VoicePrintStateSettingUI f166216d;

    public r0(VoicePrintStateSettingUI voicePrintStateSettingUI) {
        this.f166216d = voicePrintStateSettingUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/voiceprint/ui/VoicePrintStateSettingUI$showSwitchView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.VoicePrintStateSettingUI", "showSwitchView: reset layout click", null);
        int i16 = VoicePrintStateSettingUI.f166146g;
        VoicePrintStateSettingUI voicePrintStateSettingUI = this.f166216d;
        voicePrintStateSettingUI.getClass();
        i1 i1Var = new i1((Context) voicePrintStateSettingUI, false, 1);
        i1Var.f198461i = new n0(voicePrintStateSettingUI);
        i1Var.f198469q = new o0(voicePrintStateSettingUI);
        i1Var.u();
        ie0.a.h(this, "com/tencent/mm/plugin/voiceprint/ui/VoicePrintStateSettingUI$showSwitchView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
