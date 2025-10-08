package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderLiveOnliveWidget;
import wq4.cu2;

/* loaded from: classes3.dex */
public final class u4 implements zk2.p0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v4 f115027a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ cu2 f115028b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f115029c;

    public u4(v4 v4Var, cu2 cu2Var, c75.s0 s0Var) {
        this.f115027a = v4Var;
        this.f115028b = cu2Var;
        this.f115029c = s0Var;
    }

    @Override // zk2.p0
    public void a() {
        StringBuilder sb6 = new StringBuilder("selling anim view anim end, promoting, productId: ");
        cu2 cu2Var = this.f115028b;
        sb6.append(cu2Var.getLong(0));
        String string = sb6.toString();
        v4 v4Var = this.f115027a;
        v4Var.p(string);
        boolean z16 = cu2Var.getInteger(10) == 1;
        v4Var.getClass();
        c75.s0 s0Var = this.f115029c;
        FinderLiveOnliveWidget finderLiveOnliveWidget = (FinderLiveOnliveWidget) s0Var.itemView.findViewById(R.id.lcc);
        v4Var.p("setPromotingViewVisible visible: " + z16 + " anim: true");
        if (z16) {
            v4.o(v4Var, s0Var, true, true, null, 8, null);
            if (finderLiveOnliveWidget != null) {
                finderLiveOnliveWidget.c();
                return;
            }
            return;
        }
        v4.o(v4Var, s0Var, false, true, null, 8, null);
        if (finderLiveOnliveWidget != null) {
            finderLiveOnliveWidget.e();
        }
    }
}
