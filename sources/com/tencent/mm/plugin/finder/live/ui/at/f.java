package com.tencent.mm.plugin.finder.live.ui.at;

/* loaded from: classes.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ g f109354d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar) {
        super(0);
        this.f109354d = gVar;
    }

    @Override // di5.a
    public Object invoke() {
        g gVar = this.f109354d;
        FinderLiveAtGroupSearchDataSource finderLiveAtGroupSearchDataSource = new FinderLiveAtGroupSearchDataSource(gVar.D);
        gVar.getLifecycle().a(finderLiveAtGroupSearchDataSource);
        return finderLiveAtGroupSearchDataSource;
    }
}
