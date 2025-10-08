package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class cr implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ fr f190770d;

    public cr(fr frVar) {
        this.f190770d = frVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/ChattingItemVoice$ChattingItemVoiceFrom$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        iq iqVar = (iq) ((ChattingItemTranslate) view).getContentView().getTag();
        fr frVar = this.f190770d;
        if (((com.tencent.mm.ui.chatting.component.bj) ((hx4.y1) frVar.f191061s.f315255c.a(hx4.y1.class))).p0(iqVar.f180291a.getMsgId()) == kq.Transforming) {
            ((com.tencent.mm.ui.chatting.component.bj) ((hx4.y1) frVar.f191061s.f315255c.a(hx4.y1.class))).l0(iqVar.f180291a, true, iqVar.c(), 1);
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemVoice$ChattingItemVoiceFrom$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
