package com.tencent.mm.plugin.finder.ui;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes13.dex */
public final class g6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ i6 f121603d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g6(i6 i6Var) {
        super(0);
        this.f121603d = i6Var;
    }

    @Override // di5.a
    public Object invoke() {
        LinearLayoutManager linearLayoutManager = this.f121603d.f121665h;
        if (linearLayoutManager != null) {
            return new androidx.recyclerview.widget.r1(linearLayoutManager);
        }
        kotlin.jvm.internal.o.o("layoutManager");
        throw null;
    }
}
