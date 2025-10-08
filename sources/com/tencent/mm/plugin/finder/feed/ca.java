package com.tencent.mm.plugin.finder.feed;

/* loaded from: classes2.dex */
public final class ca extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ la f100600d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ca(la laVar) {
        super(1);
        this.f100600d = laVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        if (iIntValue == -1) {
            return new com.tencent.mm.plugin.finder.convert.n7(new ba(this.f100600d), null, null, true, 6, null);
        }
        j42.k.a("FinderFollowFeedUIContract", iIntValue);
        return new com.tencent.mm.plugin.finder.convert.l2();
    }
}
