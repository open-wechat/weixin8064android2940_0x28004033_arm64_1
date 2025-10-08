package com.tencent.mm.plugin.finder.feed.ui.commentimage;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class i0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderCommentImageFlowUI f104088d;

    public i0(FinderCommentImageFlowUI finderCommentImageFlowUI) {
        this.f104088d = finderCommentImageFlowUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/commentimage/FinderCommentImageFlowUI$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f104088d.V6();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/commentimage/FinderCommentImageFlowUI$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
