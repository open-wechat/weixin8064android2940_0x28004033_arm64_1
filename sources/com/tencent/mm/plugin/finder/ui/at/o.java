package com.tencent.mm.plugin.finder.ui.at;

/* loaded from: classes.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ p f121231d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(p pVar) {
        super(0);
        this.f121231d = pVar;
    }

    @Override // di5.a
    public Object invoke() {
        FinderAtSomeoneSearchDataSource finderAtSomeoneSearchDataSource = new FinderAtSomeoneSearchDataSource();
        this.f121231d.getLifecycle().a(finderAtSomeoneSearchDataSource);
        return finderAtSomeoneSearchDataSource;
    }
}
