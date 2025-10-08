package com.tencent.mm.plugin.finder.feed;

/* loaded from: classes.dex */
public final class pl extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ql f102888d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pl(ql qlVar) {
        super(0);
        this.f102888d = qlVar;
    }

    @Override // di5.a
    public Object invoke() {
        return Long.valueOf(com.tencent.mm.sdk.platformtools.z2.a("FinderStreamMoreLikeDividerFeed_" + this.f102888d.f102990d.getLong(3)).hashCode());
    }
}
