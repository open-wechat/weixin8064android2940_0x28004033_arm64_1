package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class zh0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gi0 f109298d;

    public zh0(gi0 gi0Var) {
        this.f109298d = gi0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorShopMsgPlugin$newCommentTipsView$2$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        gi0 gi0Var = this.f109298d;
        WxRecyclerView wxRecyclerViewT1 = gi0Var.t1();
        int itemCount = gi0Var.s1().getItemCount() - 1;
        if (itemCount < 0) {
            itemCount = 0;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(Integer.valueOf(itemCount));
        Collections.reverse(arrayList2);
        ie0.a.d(wxRecyclerViewT1, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorShopMsgPlugin$newCommentTipsView$2$1$1", "onClick", "(Landroid/view/View;)V", "Undefined", "scrollToPosition", "(I)V");
        wxRecyclerViewT1.Z0(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(wxRecyclerViewT1, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorShopMsgPlugin$newCommentTipsView$2$1$1", "onClick", "(Landroid/view/View;)V", "Undefined", "scrollToPosition", "(I)V");
        gi0Var.f106755q = gi0Var.s1().getItemCount() - 1;
        gi0Var.f106761w = 0;
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorShopMsgPlugin$newCommentTipsView$2$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
