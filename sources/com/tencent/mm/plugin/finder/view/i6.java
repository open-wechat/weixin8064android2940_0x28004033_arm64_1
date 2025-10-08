package com.tencent.mm.plugin.finder.view;

import android.content.res.Resources;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class i6 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderCommentFooter f124337d;

    public i6(FinderCommentFooter finderCommentFooter) {
        this.f124337d = finderCommentFooter;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderCommentFooter$onFinishInflate$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderCommentFooter.e(this.f124337d, true);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderCommentFooter$onFinishInflate$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
