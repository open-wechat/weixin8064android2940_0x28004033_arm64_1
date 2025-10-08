package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class g90 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h90 f106725d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g90(h90 h90Var) {
        super(0);
        this.f106725d = h90Var;
    }

    @Override // di5.a
    public Object invoke() {
        h90 h90Var = this.f106725d;
        boolean z16 = ((zd2.f) ((zd2.w) h90Var.P0(zd2.w.class)).f444284o.getValue()) == zd2.f.f443758e;
        StringBuilder sb6 = new StringBuilder("switchInLiveRoom: isDetachInvokeFun:");
        boolean z17 = !z16;
        sb6.append(z17);
        com.tencent.mm.sdk.platformtools.m2.j(h90Var.f106848q, sb6.toString(), null);
        return Boolean.valueOf(z17);
    }
}
