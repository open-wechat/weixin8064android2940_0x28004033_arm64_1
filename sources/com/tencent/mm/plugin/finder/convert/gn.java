package com.tencent.mm.plugin.finder.convert;

/* loaded from: classes2.dex */
public final class gn extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ hn f97889d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gn(hn hnVar) {
        super(0);
        this.f97889d = hnVar;
    }

    @Override // di5.a
    public Object invoke() {
        hn hnVar = this.f97889d;
        return Integer.valueOf((((Number) ((oh5.n) hnVar.f97960h).getValue()).intValue() - (((Number) ((oh5.n) hnVar.f97961i).getValue()).intValue() * 6)) / 2);
    }
}
