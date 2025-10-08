package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class hp implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ cq f191434d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ nx4.c f191435e;

    public hp(cq cqVar, nx4.c cVar) {
        this.f191434d = cqVar;
        this.f191435e = cVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/ChattingItemTextBase$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        i1.l((com.tencent.mm.storage.i8) view.getTag(), this.f191434d, this.f191435e, 1);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemTextBase$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
