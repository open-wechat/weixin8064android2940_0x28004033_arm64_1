package jm2;

import com.tencent.mm.autogen.events.FeedUpdateEvent;

/* loaded from: classes2.dex */
public final class t1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v1 f281189d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f281190e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(v1 v1Var, int i16) {
        super(0);
        this.f281189d = v1Var;
        this.f281190e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        m1 m1Var = m1.f281151h;
        v1 v1Var = this.f281189d;
        m1Var.n(v1Var, this.f281190e);
        FeedUpdateEvent feedUpdateEvent = new FeedUpdateEvent();
        feedUpdateEvent.f51600g.f213389a = v1Var.f281210d;
        feedUpdateEvent.e();
        return oh5.f0.f319900a;
    }
}
