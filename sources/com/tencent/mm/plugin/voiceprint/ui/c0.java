package com.tencent.mm.plugin.voiceprint.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class c0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ VoicePrintCreateFinishUI f166182d;

    public c0(VoicePrintCreateFinishUI voicePrintCreateFinishUI) {
        this.f166182d = voicePrintCreateFinishUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/voiceprint/ui/VoicePrintCreateFinishUI$initPageView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = VoicePrintCreateFinishUI.f166143g;
        VoicePrintCreateFinishUI voicePrintCreateFinishUI = this.f166182d;
        voicePrintCreateFinishUI.getClass();
        m2.j("MicroMsg.VoicePrintCreateFinishUI", "checkLock() called", null);
        Intent intent = new Intent(voicePrintCreateFinishUI, (Class<?>) VoiceUnLockUI.class);
        intent.putExtra("kscene_type", 73);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(voicePrintCreateFinishUI, arrayList2.toArray(), "com/tencent/mm/plugin/voiceprint/ui/VoicePrintCreateFinishUI", "checkLock", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        voicePrintCreateFinishUI.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(voicePrintCreateFinishUI, "com/tencent/mm/plugin/voiceprint/ui/VoicePrintCreateFinishUI", "checkLock", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        voicePrintCreateFinishUI.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/voiceprint/ui/VoicePrintCreateFinishUI$initPageView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
