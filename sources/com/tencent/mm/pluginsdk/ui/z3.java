package com.tencent.mm.pluginsdk.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class z3 implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ VoiceInputLayoutImpl f181646d;

    public z3(VoiceInputLayoutImpl voiceInputLayoutImpl) {
        this.f181646d = voiceInputLayoutImpl;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/VoiceInputLayoutImpl$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        VoiceInputLayoutImpl voiceInputLayoutImpl = this.f181646d;
        int i16 = voiceInputLayoutImpl.f179565g;
        voiceInputLayoutImpl.f179575t = true;
        k3 k3Var = voiceInputLayoutImpl.f179574s;
        k3Var.f180471s = 7;
        k3Var.f180472t.cancel();
        k3Var.invalidateSelf();
        ie0.a.i(true, this, "com/tencent/mm/pluginsdk/ui/VoiceInputLayoutImpl$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
