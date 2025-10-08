package com.tencent.mm.plugin.finder.uniComments;

import android.content.res.Resources;
import android.view.View;
import android.widget.ImageView;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class z3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ UniCommentFooter f122695d;

    public z3(UniCommentFooter uniCommentFooter) {
        this.f122695d = uniCommentFooter;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/uniComments/UniCommentFooter$onFinishInflate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type android.widget.ImageView");
        kotlin.jvm.internal.o.e(((ImageView) view).getTag(), "null cannot be cast to non-null type kotlin.Boolean");
        UniCommentFooter.c(this.f122695d, !((Boolean) r7).booleanValue());
        ie0.a.h(this, "com/tencent/mm/plugin/finder/uniComments/UniCommentFooter$onFinishInflate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
