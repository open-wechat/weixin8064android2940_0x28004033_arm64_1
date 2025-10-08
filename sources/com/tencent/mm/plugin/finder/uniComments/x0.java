package com.tencent.mm.plugin.finder.uniComments;

import android.view.View;
import android.widget.ImageView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class x0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ TextStatusCommentFooter f122672d;

    public x0(TextStatusCommentFooter textStatusCommentFooter) {
        this.f122672d = textStatusCommentFooter;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/uniComments/TextStatusCommentFooter$onFinishInflate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type android.widget.ImageView");
        kotlin.jvm.internal.o.e(((ImageView) view).getTag(), "null cannot be cast to non-null type kotlin.Boolean");
        TextStatusCommentFooter.c(this.f122672d, !((Boolean) r7).booleanValue());
        ie0.a.h(this, "com/tencent/mm/plugin/finder/uniComments/TextStatusCommentFooter$onFinishInflate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
