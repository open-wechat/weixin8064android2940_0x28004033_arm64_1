package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes6.dex */
public final class dl extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ViewBindUIC f121396d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dl(ViewBindUIC viewBindUIC) {
        super(0);
        this.f121396d = viewBindUIC;
    }

    @Override // di5.a
    public Object invoke() {
        View findViewIdRootView = this.f121396d.getFindViewIdRootView();
        kotlin.jvm.internal.o.d(findViewIdRootView);
        FrameLayout frameLayout = (FrameLayout) findViewIdRootView;
        WxRecyclerView wxRecyclerView = (WxRecyclerView) q5.b.a(findViewIdRootView, R.id.lq8);
        if (wxRecyclerView != null) {
            return new y32.j(frameLayout, frameLayout, wxRecyclerView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(findViewIdRootView.getResources().getResourceName(R.id.lq8)));
    }
}
