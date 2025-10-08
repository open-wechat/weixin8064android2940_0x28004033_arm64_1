package com.tencent.mm.ui.conversation;

import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class v3 implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r3 f195252d;

    public v3(r3 r3Var) {
        this.f195252d = r3Var;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/conversation/ConversationWithCacheAdapter$5", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        r3 r3Var = this.f195252d;
        ListView listView = r3Var.L;
        if (listView == null || listView.getOnItemLongClickListener() == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ConversationWithCacheAdapter", "[onClick] pass this click", null);
            ie0.a.i(false, this, "com/tencent/mm/ui/conversation/ConversationWithCacheAdapter$5", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
            return false;
        }
        if (view.getTag() == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ConversationWithCacheAdapter", "[onClick] getTag is null", null);
            ie0.a.i(false, this, "com/tencent/mm/ui/conversation/ConversationWithCacheAdapter$5", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
            return false;
        }
        if (!r3Var.I) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ConversationWithCacheAdapter", "[onClick] unResume", null);
            ie0.a.i(false, this, "com/tencent/mm/ui/conversation/ConversationWithCacheAdapter$5", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
            return false;
        }
        int headerViewsCount = ((b4) view.getTag()).f194568p + r3Var.L.getHeaderViewsCount();
        AdapterView.OnItemLongClickListener onItemLongClickListener = r3Var.L.getOnItemLongClickListener();
        ListView listView2 = r3Var.L;
        r3Var.getClass();
        boolean zOnItemLongClick = onItemLongClickListener.onItemLongClick(listView2, view, headerViewsCount, 0L);
        ie0.a.i(zOnItemLongClick, this, "com/tencent/mm/ui/conversation/ConversationWithCacheAdapter$5", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return zOnItemLongClick;
    }
}
