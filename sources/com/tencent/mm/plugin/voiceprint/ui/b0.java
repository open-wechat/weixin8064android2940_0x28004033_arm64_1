package com.tencent.mm.plugin.voiceprint.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class b0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ VoicePrintCreateFinishUI f166177d;

    public b0(VoicePrintCreateFinishUI voicePrintCreateFinishUI) {
        this.f166177d = voicePrintCreateFinishUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/voiceprint/ui/VoicePrintCreateFinishUI$initPageView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.VoicePrintCreateFinishUI", "iknown button clicked", null);
        int i16 = VoicePrintCreateFinishUI.f166143g;
        VoicePrintCreateFinishUI voicePrintCreateFinishUI = this.f166177d;
        if (((Number) ((oh5.n) voicePrintCreateFinishUI.f166145f).getValue()).intValue() == 75) {
            m2.j("MicroMsg.VoicePrintCreateFinishUI", "create", null);
            Intent intent = new Intent(voicePrintCreateFinishUI, (Class<?>) VoiceCreateUI.class);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.d(voicePrintCreateFinishUI, arrayList2.toArray(), "com/tencent/mm/plugin/voiceprint/ui/VoicePrintCreateFinishUI", "create", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            voicePrintCreateFinishUI.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(voicePrintCreateFinishUI, "com/tencent/mm/plugin/voiceprint/ui/VoicePrintCreateFinishUI", "create", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            voicePrintCreateFinishUI.overridePendingTransition(R.anim.df, R.anim.p);
        }
        voicePrintCreateFinishUI.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/voiceprint/ui/VoicePrintCreateFinishUI$initPageView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
