package com.tencent.mm.ui;

import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.tencent.mm.R;

/* loaded from: classes4.dex */
public final class u3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ EndMaskView f197702d;

    public u3(EndMaskView endMaskView) {
        this.f197702d = endMaskView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EndMaskView endMaskView = this.f197702d;
        ViewGroup.LayoutParams layoutParams = endMaskView.f185050e.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        layoutParams2.topMargin = endMaskView.f185049d.getHeight() + is4.a.f(endMaskView.getContext(), R.dimen.dv);
        endMaskView.f185050e.setLayoutParams(layoutParams2);
        endMaskView.f185050e.setVisibility(0);
    }
}
