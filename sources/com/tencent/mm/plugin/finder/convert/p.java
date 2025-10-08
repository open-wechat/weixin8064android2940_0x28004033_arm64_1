package com.tencent.mm.plugin.finder.convert;

/* loaded from: classes2.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f98522d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(q qVar) {
        super(0);
        this.f98522d = qVar;
    }

    @Override // di5.a
    public Object invoke() {
        q qVar = this.f98522d;
        return Integer.valueOf((((Number) ((oh5.n) qVar.f98603h).getValue()).intValue() - (((Number) ((oh5.n) qVar.f98604i).getValue()).intValue() * 6)) / 2);
    }
}
