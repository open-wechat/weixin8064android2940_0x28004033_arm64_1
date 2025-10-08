package com.tencent.mm.plugin.fts;

/* loaded from: classes9.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f129548d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(t tVar) {
        super(0);
        this.f129548d = tVar;
    }

    @Override // di5.a
    public Object invoke() {
        return ((Boolean) ((oh5.n) this.f129548d.f129550a).getValue()).booleanValue() ? new b0() : new m0();
    }
}
