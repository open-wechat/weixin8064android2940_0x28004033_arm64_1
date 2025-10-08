package com.tencent.mm.pluginsdk.ui.chat;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class k7 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n7 f180076d;

    public k7(n7 n7Var) {
        this.f180076d = n7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/chat/FullScreenEditHelper$voiceInputRecording$2$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("ChatFooterKt", "voiceInputRecording clicked", null);
        int i16 = n7.C;
        n7 n7Var = this.f180076d;
        n7Var.k().setVisibility(0);
        n7Var.m();
        if (n7Var.f180120b.getChattingContext() != null) {
            ((com.tencent.mm.ui.chatting.component.y6) ((hx4.c0) n7Var.e().f315255c.a(hx4.c0.class))).s0(2);
        }
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/chat/FullScreenEditHelper$voiceInputRecording$2$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
