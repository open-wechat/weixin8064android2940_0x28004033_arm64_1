package r62;

import qb2.w4;

/* loaded from: classes3.dex */
public final class l extends zd2.e {

    /* renamed from: f */
    public final String f342839f;

    /* renamed from: g */
    public final i f342840g;

    /* renamed from: h */
    public final oh5.g f342841h;

    /* renamed from: i */
    public int f342842i;

    /* renamed from: m */
    public final a f342843m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f342839f = "FinderLiveCommentItemService";
        this.f342840g = new i();
        this.f342841h = oh5.h.a(k.f342838d);
        this.f342842i = -1;
        this.f342843m = new j(liveContext, this);
    }

    public final w4 A3() {
        return (w4) ((oh5.n) this.f342841h).getValue();
    }

    public final void B3() {
        this.f342840g.g(this.f342843m);
    }

    @Override // androidx.lifecycle.c1
    public void onCleared() {
        this.f342840g.h();
    }
}
