package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class ci implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ nh f190722d;

    public ci(yh yhVar, nh nhVar) {
        this.f190722d = nhVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$ChattingItemBizFrom$13", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f190722d.f191884a.performClick();
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$ChattingItemBizFrom$13", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
