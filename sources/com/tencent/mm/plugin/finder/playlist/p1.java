package com.tencent.mm.plugin.finder.playlist;

/* loaded from: classes2.dex */
public final class p1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t1 f115491d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(t1 t1Var) {
        super(0);
        this.f115491d = t1Var;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f115491d.i().getIntExtra("key_reuqest_scene", 3));
    }
}
