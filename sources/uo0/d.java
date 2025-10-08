package uo0;

import com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.duration.DurationModifyTimelineView;

/* loaded from: classes6.dex */
public final class d implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ f0 f374565d;

    public d(f0 f0Var) {
        this.f374565d = f0Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        nq0.c cVar = (nq0.c) obj;
        DurationModifyTimelineView durationModifyTimelineViewE4 = this.f374565d.e4();
        kotlin.jvm.internal.o.d(cVar);
        durationModifyTimelineViewE4.n(cVar);
    }
}
