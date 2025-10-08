package com.tencent.mm.plugin.finder.account.component;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.account.api.component.FinderAccountSwitchDrawer;
import com.tencent.mm.ui.ad;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import f60.v;

/* loaded from: classes2.dex */
public final class e extends l12.d {

    /* renamed from: h, reason: collision with root package name */
    public final boolean f95996h;

    public e(boolean z16) {
        this.f95996h = z16;
    }

    @Override // l12.d, l12.a
    public void g(Context context, FrameLayout headerLayout) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(headerLayout, "headerLayout");
        ((v) n0.c(v.class)).getClass();
        View viewInflate = ad.b(context).inflate(R.layout.adk, headerLayout);
        kotlin.jvm.internal.o.d(viewInflate);
        this.f295092f = viewInflate;
    }

    @Override // l12.d, l12.a
    public void h(Context context, RefreshLoadMoreLayout rlLayout) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(rlLayout, "rlLayout");
        kotlin.jvm.internal.o.g(rlLayout.getRecyclerView(), "<set-?>");
        Object parent = rlLayout.getParent();
        View view = parent instanceof View ? (View) parent : null;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 != null) {
                layoutParams2.bottomMargin = context.getResources().getDimensionPixelSize(R.dimen.f36488c7);
                view.setLayoutParams(layoutParams2);
                view.requestLayout();
            }
        }
    }

    @Override // l12.d, l12.a
    public FinderAccountSwitchDrawer k(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        return new f(context, null, this.f95996h, 2, null);
    }

    @Override // l12.d, l12.a
    public void l(Context context, FrameLayout footerLayout) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(footerLayout, "footerLayout");
        View viewInflate = ad.b(context).inflate(R.layout.adi, footerLayout);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.f295093g = viewInflate;
        viewInflate.findViewById(R.id.b0n).setOnClickListener(new d(this));
    }
}
