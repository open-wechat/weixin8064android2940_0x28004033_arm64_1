package com.tencent.mm.plugin.finder.view;

import android.content.res.Resources;
import android.view.View;
import android.widget.ImageView;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class h6 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderCommentFooter f124302d;

    public h6(FinderCommentFooter finderCommentFooter) {
        this.f124302d = finderCommentFooter;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderCommentFooter$onFinishInflate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type android.widget.ImageView");
        kotlin.jvm.internal.o.e(((ImageView) view).getTag(), "null cannot be cast to non-null type kotlin.Boolean");
        FinderCommentFooter.e(this.f124302d, !((Boolean) r7).booleanValue());
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderCommentFooter$onFinishInflate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
