package com.tencent.mm.plugin.finder.feed;

/* loaded from: classes2.dex */
public final class os extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ qs f102810d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public os(qs qsVar) {
        super(1);
        this.f102810d = qsVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (((Number) obj).intValue() == -1) {
            qs qsVar = this.f102810d;
            return new com.tencent.mm.plugin.finder.convert.n7(new ms(qsVar), new ns(qsVar), null, false, 12, null);
        }
        kotlin.jvm.internal.o.d(null);
        throw new oh5.d();
    }
}
