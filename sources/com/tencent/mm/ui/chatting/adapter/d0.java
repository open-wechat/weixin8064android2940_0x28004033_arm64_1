package com.tencent.mm.ui.chatting.adapter;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class d0 implements View.OnLongClickListener {
    public d0(e0 e0Var) {
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/adapter/MediaHistoryListAdapter$BaseHolder$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        if (l0.f186795f != null) {
            int iIntValue = ((Integer) view.getTag()).intValue();
            l0.f186795f.b(view, iIntValue, ((com.tencent.mm.ui.chatting.presenter.s) l0.f186796g).i(iIntValue));
        }
        ie0.a.i(true, this, "com/tencent/mm/ui/chatting/adapter/MediaHistoryListAdapter$BaseHolder$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
