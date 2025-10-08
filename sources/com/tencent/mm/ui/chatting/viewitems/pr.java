package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class pr implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f192113d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.chatting.adapter.q f192114e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ wr f192115f;

    public pr(wr wrVar, com.tencent.mm.storage.i8 i8Var, com.tencent.mm.ui.chatting.adapter.q qVar) {
        this.f192115f = wrVar;
        this.f192113d = i8Var;
        this.f192114e = qVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/ChattingItemVoiceRemindConfirm$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.storage.i8 i8Var = this.f192113d;
        if (yy0.t1.b(i8Var.I0())) {
            ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemVoiceRemindConfirm$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        } else {
            ((com.tencent.mm.ui.chatting.component.vk) ((hx4.e2) this.f192115f.f192999s.f315255c.a(hx4.e2.class))).l0().i(this.f192114e.getAdapterPosition(), i8Var);
            ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemVoiceRemindConfirm$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }
}
