package com.tencent.mm.plugin.finder.live.ui.at;

/* loaded from: classes.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ o f109363d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(o oVar) {
        super(0);
        this.f109363d = oVar;
    }

    @Override // di5.a
    public Object invoke() {
        FinderLiveAtSomeoneSearchDataSource finderLiveAtSomeoneSearchDataSource = new FinderLiveAtSomeoneSearchDataSource();
        this.f109363d.getLifecycle().a(finderLiveAtSomeoneSearchDataSource);
        return finderLiveAtSomeoneSearchDataSource;
    }
}
