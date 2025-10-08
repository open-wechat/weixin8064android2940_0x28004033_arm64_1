package com.tencent.mm.plugin.voiceprint.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class q implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VoiceCreateUI f166213d;

    public q(VoiceCreateUI voiceCreateUI) {
        this.f166213d = voiceCreateUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/voiceprint/ui/VoiceCreateUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        VoiceCreateUI voiceCreateUI = this.f166213d;
        voiceCreateUI.L6();
        g1.b(voiceCreateUI.f166110i, voiceCreateUI, new p(this));
        ie0.a.h(this, "com/tencent/mm/plugin/voiceprint/ui/VoiceCreateUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
