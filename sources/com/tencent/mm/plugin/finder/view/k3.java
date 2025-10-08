package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.view.View;

/* loaded from: classes2.dex */
public final class k3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f124471d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderCollapsibleTextView f124472e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ CharSequence f124473f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.l f124474g;

    public k3(View view, FinderCollapsibleTextView finderCollapsibleTextView, CharSequence charSequence, di5.l lVar) {
        this.f124471d = view;
        this.f124472e = finderCollapsibleTextView;
        this.f124473f = charSequence;
        this.f124474g = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int width = this.f124471d.getWidth();
        FinderCollapsibleTextView finderCollapsibleTextView = this.f124472e;
        if (width > 0) {
            finderCollapsibleTextView.getContentTextView().setLineEndExtraWidths(new float[]{width});
        }
        finderCollapsibleTextView.setText(this.f124473f);
        this.f124474g.invoke(Boolean.valueOf(finderCollapsibleTextView.getContentTextView().f201801e));
        fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
        Context context = finderCollapsibleTextView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        f3Var.He(context, true, 0, finderCollapsibleTextView.isCollapse, finderCollapsibleTextView.isTopicExpand);
    }
}
