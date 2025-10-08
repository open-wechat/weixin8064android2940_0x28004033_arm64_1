package s65;

import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes9.dex */
public final class h4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q3 f352494d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RefreshLoadMoreLayout f352495e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h4(q3 q3Var, RefreshLoadMoreLayout refreshLoadMoreLayout) {
        super(0);
        this.f352494d = q3Var;
        this.f352495e = refreshLoadMoreLayout;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("[onFinishLoadMore2] reason=");
        q3 q3Var = this.f352494d;
        sb6.append(q3Var);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RLMoreLayout", sb6.toString(), null);
        this.f352495e.setLoadingMore(false);
        RefreshLoadMoreLayout refreshLoadMoreLayout = this.f352495e;
        RefreshLoadMoreLayout.r(refreshLoadMoreLayout, false, null, new g4(refreshLoadMoreLayout, q3Var), 3, null);
        return oh5.f0.f319900a;
    }
}
