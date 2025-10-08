package com.tencent.mm.plugin.finder.view;

import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class u3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderCollapsibleTextView f125112d;

    public u3(FinderCollapsibleTextView finderCollapsibleTextView) {
        this.f125112d = finderCollapsibleTextView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderCollapsibleTextView finderCollapsibleTextView = this.f125112d;
        try {
            boolean z16 = true;
            float f16 = finderCollapsibleTextView.getContentTextView().getLayout().f(finderCollapsibleTextView.getContentTextView().getLayout().g(finderCollapsibleTextView.getLimitLine() - 1, Float.MAX_VALUE));
            int width = finderCollapsibleTextView.getContentTextView().getWidth();
            if (finderCollapsibleTextView.f123119s != 0.0f) {
                z16 = false;
            }
            if (z16) {
                finderCollapsibleTextView.f123119s = finderCollapsibleTextView.getCollapseTextView().getPaint().measureText(finderCollapsibleTextView.getContext().getResources().getString(R.string.f47206cl4));
            }
            float f17 = finderCollapsibleTextView.f123119s + 3;
            if (!finderCollapsibleTextView.getFadeCollapseStyle()) {
                FinderCollapsibleTextView.b(finderCollapsibleTextView, f16, width, f17);
            } else {
                finderCollapsibleTextView.getClass();
                finderCollapsibleTextView.post(new v3(finderCollapsibleTextView, width, f17));
            }
        } catch (Exception e16) {
            String str = "#2:Exception:" + e16.getMessage();
            i3 i3Var = FinderCollapsibleTextView.f123105x;
            finderCollapsibleTextView.c(str);
        }
    }
}
