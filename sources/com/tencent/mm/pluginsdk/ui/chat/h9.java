package com.tencent.mm.pluginsdk.ui.chat;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class h9 implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t9 f180041d;

    public h9(t9 t9Var) {
        this.f180041d = t9Var;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/chat/VoiceInputPanel$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        t9 t9Var = this.f180041d;
        if (t9Var.f180259z) {
            t9Var.f180257y = true;
        }
        ie0.a.i(true, this, "com/tencent/mm/pluginsdk/ui/chat/VoiceInputPanel$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
