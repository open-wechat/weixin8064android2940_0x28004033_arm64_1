package s65;

import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes2.dex */
public final class b4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RefreshLoadMoreLayout f352361d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.e0 f352362e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.e0 f352363f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b4(RefreshLoadMoreLayout refreshLoadMoreLayout, kotlin.jvm.internal.e0 e0Var, kotlin.jvm.internal.e0 e0Var2) {
        super(0);
        this.f352361d = refreshLoadMoreLayout;
        this.f352362e = e0Var;
        this.f352363f = e0Var2;
    }

    @Override // di5.a
    public Object invoke() {
        this.f352361d.getRecyclerView().scrollBy(0, fi5.d.b(this.f352362e.f292774d - this.f352363f.f292774d));
        return oh5.f0.f319900a;
    }
}
