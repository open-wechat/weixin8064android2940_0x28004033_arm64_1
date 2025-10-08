package com.tencent.mm.plugin.finder.feed;

/* loaded from: classes2.dex */
public final class ku extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ ou f101359d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ku(ou ouVar) {
        super(1);
        this.f101359d = ouVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        ou ouVar = this.f101359d;
        if (iIntValue == -6) {
            return new com.tencent.mm.plugin.finder.convert.hj(ouVar);
        }
        j42.k.a(ouVar.f102815h, iIntValue);
        return new com.tencent.mm.plugin.finder.convert.l2();
    }
}
