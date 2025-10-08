package com.tencent.mm.ui.conversation;

import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class u3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r3 f195234d;

    public u3(r3 r3Var) {
        this.f195234d = r3Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/conversation/ConversationWithCacheAdapter$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        r3 r3Var = this.f195234d;
        ListView listView = r3Var.L;
        if (listView == null || listView.getOnItemClickListener() == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ConversationWithCacheAdapter", "[onClick] pass this click", null);
            ie0.a.h(this, "com/tencent/mm/ui/conversation/ConversationWithCacheAdapter$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (view.getTag() == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ConversationWithCacheAdapter", "[onClick] getTag is null", null);
            ie0.a.h(this, "com/tencent/mm/ui/conversation/ConversationWithCacheAdapter$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (!r3Var.I && !oj.y()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ConversationWithCacheAdapter", "[onClick] unResume", null);
            ie0.a.h(this, "com/tencent/mm/ui/conversation/ConversationWithCacheAdapter$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        int headerViewsCount = ((b4) view.getTag()).f194568p + r3Var.L.getHeaderViewsCount();
        AdapterView.OnItemClickListener onItemClickListener = r3Var.L.getOnItemClickListener();
        ListView listView2 = r3Var.L;
        r3Var.getClass();
        onItemClickListener.onItemClick(listView2, view, headerViewsCount, 0L);
        ie0.a.h(this, "com/tencent/mm/ui/conversation/ConversationWithCacheAdapter$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
