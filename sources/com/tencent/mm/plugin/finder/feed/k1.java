package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes2.dex */
public final class k1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n1 f101303d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(n1 n1Var) {
        super(0);
        this.f101303d = n1Var;
    }

    @Override // di5.a
    public Object invoke() {
        int iX;
        b2 b2Var = this.f101303d.f102685f;
        if (b2Var != null) {
            WxRecyclerAdapter wxRecyclerAdapter = b2Var.f100462h;
            if (wxRecyclerAdapter == null) {
                kotlin.jvm.internal.o.o("adapter");
                throw null;
            }
            iX = wxRecyclerAdapter.X();
        } else {
            iX = 0;
        }
        return Integer.valueOf(iX);
    }
}
