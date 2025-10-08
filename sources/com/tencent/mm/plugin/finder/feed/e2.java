package com.tencent.mm.plugin.finder.feed;

/* loaded from: classes2.dex */
public final class e2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l2 f100755d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(l2 l2Var) {
        super(1);
        this.f100755d = l2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        if (iIntValue == -6) {
            return new com.tencent.mm.plugin.finder.convert.hj(new d2(this.f100755d));
        }
        j42.k.a("Finder.FinderCampaginFeedUIContract.TopicFeedPresenter", iIntValue);
        return new com.tencent.mm.plugin.finder.convert.l2();
    }
}
