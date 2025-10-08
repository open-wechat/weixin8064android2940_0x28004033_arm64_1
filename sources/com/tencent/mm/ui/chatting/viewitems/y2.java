package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class y2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a2 f193079d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ nx4.c f193080e;

    public y2(t2 t2Var, a2 a2Var, nx4.c cVar) {
        this.f193079d = a2Var;
        this.f193080e = cVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsg$ChattingItemAppMsgTo$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        i1.l((com.tencent.mm.storage.i8) view.getTag(), this.f193079d, this.f193080e, 0);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsg$ChattingItemAppMsgTo$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
