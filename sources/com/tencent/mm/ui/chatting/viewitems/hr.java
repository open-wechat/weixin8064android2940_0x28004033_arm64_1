package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class hr implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ nr f191437d;

    /* renamed from: e */
    public final /* synthetic */ nx4.c f191438e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.storage.i8 f191439f;

    public hr(jr jrVar, nr nrVar, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        this.f191437d = nrVar;
        this.f191438e = cVar;
        this.f191439f = i8Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/ChattingItemVoice$ChattingItemVoiceTo$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        or.b(view, this.f191437d, this.f191438e, this.f191439f);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemVoice$ChattingItemVoiceTo$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
