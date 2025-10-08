package fq0;

import com.tencent.maas.base.MJID;
import com.tencent.maas.moviecomposing.segments.MovieTitleSegment;

/* loaded from: classes6.dex */
public final class i0 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f232741d;

    public i0(c1 c1Var) {
        this.f232741d = c1Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        MJID mjid;
        c1 c1Var = this.f232741d;
        if (c1Var.G3().d4()) {
            return;
        }
        MovieTitleSegment movieTitleSegmentE4 = c1Var.L3().e4();
        if (movieTitleSegmentE4 == null || (mjid = movieTitleSegmentE4.f29972a) == null) {
            c1Var.C3().R3(false);
        } else {
            rq0.u0.c4(c1Var.C3(), mjid, false, false, 4, null);
        }
    }
}
