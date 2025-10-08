package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class ar implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.storage.i8 f190612d;

    /* renamed from: e */
    public final /* synthetic */ nr f190613e;

    /* renamed from: f */
    public final /* synthetic */ nx4.c f190614f;

    /* renamed from: g */
    public final /* synthetic */ hx4.y1 f190615g;

    public ar(fr frVar, com.tencent.mm.storage.i8 i8Var, nr nrVar, nx4.c cVar, hx4.y1 y1Var) {
        this.f190612d = i8Var;
        this.f190613e = nrVar;
        this.f190614f = cVar;
        this.f190615g = y1Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/ChattingItemVoice$ChattingItemVoiceFrom$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.storage.i8 i8Var = this.f190612d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemVoice", "voice fast trans text click, msgId:%s", Long.valueOf(i8Var.getMsgId()));
        or.c(this.f190613e.getAdapterPosition(), this.f190614f, i8Var, this.f190615g, true);
        fr.a0(2, i8Var.getMsgId());
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemVoice$ChattingItemVoiceFrom$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
