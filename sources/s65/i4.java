package s65;

import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes9.dex */
public final class i4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RefreshLoadMoreLayout f352512d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f352513e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i4(RefreshLoadMoreLayout refreshLoadMoreLayout, int i16) {
        super(0);
        this.f352512d = refreshLoadMoreLayout;
        this.f352513e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RLMoreLayout", "[onFinishRefresh]", null);
        RefreshLoadMoreLayout refreshLoadMoreLayout = this.f352512d;
        refreshLoadMoreLayout.setRefreshing(false);
        refreshLoadMoreLayout.t(new com.tencent.mm.view.d(refreshLoadMoreLayout, this.f352513e));
        return oh5.f0.f319900a;
    }
}
