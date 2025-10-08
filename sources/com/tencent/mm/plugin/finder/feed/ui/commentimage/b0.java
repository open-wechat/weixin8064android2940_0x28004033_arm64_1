package com.tencent.mm.plugin.finder.feed.ui.commentimage;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class b0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderCommentImageFlowUI f104053d;

    public b0(FinderCommentImageFlowUI finderCommentImageFlowUI) {
        this.f104053d = finderCommentImageFlowUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/commentimage/FinderCommentImageFlowUI$initCommentFooter$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = FinderCommentImageFlowUI.R;
        this.f104053d.T6();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/commentimage/FinderCommentImageFlowUI$initCommentFooter$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
