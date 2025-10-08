package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class xk extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zk f105222d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xk(zk zkVar) {
        super(0);
        this.f105222d = zkVar;
    }

    @Override // di5.a
    public Object invoke() {
        zk zkVar = this.f105222d;
        c75.s0 s0Var = new c75.s0(zkVar.f105435d.findViewById(R.id.m7g));
        ((com.tencent.mm.plugin.finder.convert.lm) ((oh5.n) zkVar.f105442n).getValue()).M1(s0Var);
        return s0Var;
    }
}
