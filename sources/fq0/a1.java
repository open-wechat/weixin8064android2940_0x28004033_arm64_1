package fq0;

import com.tencent.maas.moviecomposing.segments.MovieTitleSegment;

/* loaded from: classes6.dex */
public final class a1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f232700d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MovieTitleSegment f232701e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(c1 c1Var, MovieTitleSegment movieTitleSegment) {
        super(0);
        this.f232700d = c1Var;
        this.f232701e = movieTitleSegment;
    }

    @Override // di5.a
    public Object invoke() {
        c1 c1Var = this.f232700d;
        c1Var.getClass();
        d05.e.launchUI$default(c1Var, null, null, new v0(c1Var, this.f232701e, null), 3, null);
        return oh5.f0.f319900a;
    }
}
