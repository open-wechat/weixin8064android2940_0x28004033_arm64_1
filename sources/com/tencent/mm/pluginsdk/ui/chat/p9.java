package com.tencent.mm.pluginsdk.ui.chat;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class p9 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t9 f180178d;

    public p9(t9 t9Var) {
        this.f180178d = t9Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/chat/VoiceInputPanel$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        t9 t9Var = this.f180178d;
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(t9Var.getContext());
        n9 n9Var = new n9(this, r1Var);
        r1Var.t(t9Var.getContext().getString(R.string.k97));
        r1Var.s(t9Var.S, n9Var, t9Var.R);
        r1Var.a(true);
        r1Var.i(new o9(this));
        r1Var.o();
        t9Var.l(3);
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/chat/VoiceInputPanel$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
