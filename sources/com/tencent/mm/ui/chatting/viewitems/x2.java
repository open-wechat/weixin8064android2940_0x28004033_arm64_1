package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class x2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a2 f193009d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ nx4.c f193010e;

    public x2(t2 t2Var, a2 a2Var, nx4.c cVar) {
        this.f193009d = a2Var;
        this.f193010e = cVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsg$ChattingItemAppMsgTo$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        i1.l((com.tencent.mm.storage.i8) view.getTag(), this.f193009d, this.f193010e, 0);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsg$ChattingItemAppMsgTo$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
