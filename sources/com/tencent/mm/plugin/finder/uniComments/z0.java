package com.tencent.mm.plugin.finder.uniComments;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class z0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ TextStatusCommentFooter f122692d;

    public z0(TextStatusCommentFooter textStatusCommentFooter) {
        this.f122692d = textStatusCommentFooter;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/uniComments/TextStatusCommentFooter$onFinishInflate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        TextStatusCommentFooter textStatusCommentFooter = this.f122692d;
        Context context = textStatusCommentFooter.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        Boolean bool = Boolean.FALSE;
        com.tencent.mm.storage.y2 y2Var = TextStatusCommentFooter.N;
        new com.tencent.mm.plugin.finder.ui.at.p(context, bool, TextStatusCommentFooter.N, new y0(textStatusCommentFooter)).show();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/uniComments/TextStatusCommentFooter$onFinishInflate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
