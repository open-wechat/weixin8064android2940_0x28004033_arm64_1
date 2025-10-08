package cp0;

import android.widget.TextView;
import com.tencent.maas.model.MJMusicInfo;
import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.model.time.MJTimeRange;
import com.tencent.maas.moviecomposing.segments.MusicSegment;

/* loaded from: classes6.dex */
public final class f3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f204795d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f204796e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MJTime f204797f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MusicSegment f204798g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ MJTimeRange f204799h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ MJTime f204800i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f3(i1 i1Var, f fVar, MJTime mJTime, MusicSegment musicSegment, MJTimeRange mJTimeRange, MJTime mJTime2) {
        super(0);
        this.f204795d = i1Var;
        this.f204796e = fVar;
        this.f204797f = mJTime;
        this.f204798g = musicSegment;
        this.f204799h = mJTimeRange;
        this.f204800i = mJTime2;
    }

    @Override // di5.a
    public Object invoke() {
        i1 i1Var = this.f204795d;
        androidx.lifecycle.g0 g0Var = i1Var.I3().f347884f;
        androidx.lifecycle.y yVarQ3 = i1Var.Q3();
        f fVar = this.f204796e;
        g0Var.observe(yVarQ3, new d3(fVar));
        fVar.setMusicFullDuration(this.f204797f);
        MusicSegment musicSegment = this.f204798g;
        MJMusicInfo mJMusicInfoN1 = musicSegment.N1();
        if (mJMusicInfoN1 != null) {
            MJTimeRange mJTimeRangeCalcIntersection = musicSegment.B().calcIntersection(this.f204799h);
            kotlin.jvm.internal.o.f(mJTimeRangeCalcIntersection, "calcIntersection(...)");
            MJTime mJTime = this.f204800i;
            kotlin.jvm.internal.o.d(mJTime);
            fVar.M = mJTimeRangeCalcIntersection;
            fVar.N = mJTime;
            TextView textView = fVar.K;
            if (textView == null) {
                kotlin.jvm.internal.o.o("songNameTv");
                throw null;
            }
            textView.setText(mJMusicInfoN1.getSongName());
        }
        kotlinx.coroutines.l.d(i1Var.getMainScope(), null, null, new e3(i1Var, musicSegment, fVar, null), 3, null);
        return oh5.f0.f319900a;
    }
}
