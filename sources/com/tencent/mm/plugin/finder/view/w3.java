package com.tencent.mm.plugin.finder.view;

import android.view.ViewGroup;
import android.widget.RelativeLayout;

/* loaded from: classes2.dex */
public final class w3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderCollapsibleTextView f125234d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f125235e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f125236f;

    public w3(FinderCollapsibleTextView finderCollapsibleTextView, float f16, float f17) {
        this.f125234d = finderCollapsibleTextView;
        this.f125235e = f16;
        this.f125236f = f17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderCollapsibleTextView finderCollapsibleTextView = this.f125234d;
        finderCollapsibleTextView.setCollapseTextViewRight(this.f125236f - ((finderCollapsibleTextView.getContentTextView().getLayout().f(finderCollapsibleTextView.getContentTextView().getLayout().g(finderCollapsibleTextView.getLimitLine() - 1, Float.MAX_VALUE)) + this.f125235e) + finderCollapsibleTextView.getCollapseTextView().getPaint().measureText("\u2026")));
        float collapseTextViewRight = finderCollapsibleTextView.getCollapseTextViewRight();
        if (0.0f >= collapseTextViewRight) {
            collapseTextViewRight = 0.0f;
        }
        finderCollapsibleTextView.setCollapseTextViewRight(collapseTextViewRight);
        ViewGroup.LayoutParams layoutParams = finderCollapsibleTextView.getCollapseTextView().getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        layoutParams2.setMarginEnd((int) finderCollapsibleTextView.getCollapseTextViewRight());
        finderCollapsibleTextView.getCollapseTextView().setLayoutParams(layoutParams2);
        finderCollapsibleTextView.d();
    }
}
