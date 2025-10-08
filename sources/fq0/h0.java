package fq0;

import com.tencent.maas.moviecomposing.segments.MovieTitleSegment;

/* loaded from: classes6.dex */
public final class h0 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f232736d;

    public h0(c1 c1Var) {
        this.f232736d = c1Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        nq0.c cVar = (nq0.c) obj;
        c1 c1Var = this.f232736d;
        MovieTitleSegment movieTitleSegmentE4 = c1Var.L3().e4();
        if (cVar.a() && (!cVar.f313312b.isEmpty()) && movieTitleSegmentE4 == null) {
            c1Var.k4("");
        }
    }
}
