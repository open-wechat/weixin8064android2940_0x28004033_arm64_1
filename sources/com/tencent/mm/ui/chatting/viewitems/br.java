package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class br implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ nr f190678d;

    /* renamed from: e */
    public final /* synthetic */ nx4.c f190679e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.storage.i8 f190680f;

    public br(fr frVar, nr nrVar, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        this.f190678d = nrVar;
        this.f190679e = cVar;
        this.f190680f = i8Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/ChattingItemVoice$ChattingItemVoiceFrom$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        or.b(view, this.f190678d, this.f190679e, this.f190680f);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemVoice$ChattingItemVoiceFrom$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
