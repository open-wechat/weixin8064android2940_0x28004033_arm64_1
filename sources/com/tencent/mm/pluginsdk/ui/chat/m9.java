package com.tencent.mm.pluginsdk.ui.chat;

import android.view.View;
import com.tencent.mm.plugin.report.kvdata.VoiceInputBehavior;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class m9 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t9 f180112d;

    public m9(t9 t9Var) {
        this.f180112d = t9Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws IllegalAccessException, IllegalArgumentException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/chat/VoiceInputPanel$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        t9 t9Var = this.f180112d;
        t9Var.n();
        VoiceInputBehavior voiceInputBehavior = new VoiceInputBehavior();
        voiceInputBehavior.clear = 1;
        t9Var.i(voiceInputBehavior);
        t9Var.l(4);
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/chat/VoiceInputPanel$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
