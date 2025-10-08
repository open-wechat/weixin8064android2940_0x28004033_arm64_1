package com.tencent.mm.plugin.textstatus.ui;

import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class i1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t1 f164056d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(t1 t1Var) {
        super(0);
        this.f164056d = t1Var;
    }

    @Override // di5.a
    public Object invoke() {
        t1 t1Var = this.f164056d;
        return com.tencent.mm.ui.ad.b(t1Var.getContext()).inflate(R.layout.dx8, t1Var);
    }
}
