package com.tencent.mm.pluginsdk.ui;

import android.view.View;
import com.tencent.mm.plugin.report.kvdata.VoiceInputBehavior;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class l4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VoiceInputUI f180478d;

    public l4(VoiceInputUI voiceInputUI) {
        this.f180478d = voiceInputUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws IllegalAccessException, IllegalArgumentException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/VoiceInputUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        VoiceInputBehavior voiceInputBehavior = new VoiceInputBehavior();
        voiceInputBehavior.send = 3;
        int i16 = VoiceInputUI.f179579y;
        VoiceInputUI voiceInputUI = this.f180478d;
        voiceInputUI.L6(voiceInputBehavior);
        voiceInputUI.K6(7);
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/VoiceInputUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
