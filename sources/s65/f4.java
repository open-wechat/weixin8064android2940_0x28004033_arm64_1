package s65;

import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes9.dex */
public final class f4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RefreshLoadMoreLayout f352436d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f352437e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f4(RefreshLoadMoreLayout refreshLoadMoreLayout, int i16) {
        super(0);
        this.f352436d = refreshLoadMoreLayout;
        this.f352437e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RLMoreLayout", "[onFinishLoadMore]", null);
        this.f352436d.setLoadingMore(false);
        RefreshLoadMoreLayout refreshLoadMoreLayout = this.f352436d;
        RefreshLoadMoreLayout.r(refreshLoadMoreLayout, false, null, new e4(refreshLoadMoreLayout, this.f352437e), 3, null);
        return oh5.f0.f319900a;
    }
}
