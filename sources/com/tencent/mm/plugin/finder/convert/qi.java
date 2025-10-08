package com.tencent.mm.plugin.finder.convert;

/* loaded from: classes2.dex */
public final class qi extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ri f98662d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qi(ri riVar) {
        super(0);
        this.f98662d = riVar;
    }

    @Override // di5.a
    public Object invoke() {
        ri riVar = this.f98662d;
        return Integer.valueOf((((Number) ((oh5.n) riVar.f98759i).getValue()).intValue() - (((Number) ((oh5.n) riVar.f98760m).getValue()).intValue() * 6)) / 2);
    }
}
