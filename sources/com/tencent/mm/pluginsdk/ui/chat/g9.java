package com.tencent.mm.pluginsdk.ui.chat;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class g9 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t9 f180025d;

    public g9(t9 t9Var) {
        this.f180025d = t9Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws IllegalAccessException, IllegalArgumentException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/chat/VoiceInputPanel$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        t9 t9Var = this.f180025d;
        t9Var.p(t9Var.f180243m.getText().length());
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/chat/VoiceInputPanel$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
