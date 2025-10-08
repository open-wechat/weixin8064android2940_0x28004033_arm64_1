package cp0;

import com.tencent.maas.base.MJID;
import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.model.time.MJTimeRange;
import com.tencent.maas.moviecomposing.segments.MusicSegment;
import java.util.EnumSet;
import rq0.pb;

/* loaded from: classes6.dex */
public final class i3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f204848d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i1 f204849e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MusicSegment f204850f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MJTime f204851g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ MJTime f204852h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ pq0.a0 f204853i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i3(f fVar, i1 i1Var, MusicSegment musicSegment, MJTime mJTime, MJTime mJTime2, pq0.a0 a0Var) {
        super(1);
        this.f204848d = fVar;
        this.f204849e = i1Var;
        this.f204850f = musicSegment;
        this.f204851g = mJTime;
        this.f204852h = mJTime2;
        this.f204853i = a0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MJTime newStartTimeInMedia = (MJTime) obj;
        kotlin.jvm.internal.o.g(newStartTimeInMedia, "newStartTimeInMedia");
        this.f204848d.J();
        i1 i1Var = this.f204849e;
        pb pbVarL3 = i1Var.L3();
        MJID mjid = this.f204850f.f29972a;
        kotlin.jvm.internal.o.f(mjid, "getSegmentID(...)");
        pq0.o oVarG4 = pbVarL3.g4(mjid);
        if (oVarG4 != null) {
            MJTime mJTimeAdd = oVarG4.f().add(newStartTimeInMedia);
            MJTime mJTime = this.f204851g;
            if (mJTimeAdd.bigThan(mJTime)) {
                MJTime mJTimeSub = mJTime.sub(newStartTimeInMedia);
                kotlin.jvm.internal.o.f(mJTimeSub, "sub(...)");
                oVarG4.v(mJTimeSub);
            }
            oVarG4.f329810f.u0(newStartTimeInMedia);
            MJTime mJTimeF = oVarG4.f();
            MJTime musicOriginDuration = this.f204852h;
            if (!mJTimeF.equalsTo(musicOriginDuration)) {
                kotlin.jvm.internal.o.f(musicOriginDuration, "$musicOriginDuration");
                oVarG4.v(musicOriginDuration);
            }
            newStartTimeInMedia.toSeconds();
            oVarG4.f().toSeconds();
            oVarG4.g().toSeconds();
            MJTimeRange mJTimeRangeJ = oVarG4.j();
            if (mJTimeRangeJ != null) {
                oq0.o.c(mJTimeRangeJ);
            }
            oq0.o.c(oVarG4.i());
            EnumSet enumSetOf = EnumSet.of(nq0.d.f313320e, nq0.d.f313321f);
            kotlin.jvm.internal.o.f(enumSetOf, "of(...)");
            this.f204853i.J(enumSetOf, null);
            kotlinx.coroutines.l.d(i1Var.getMainScope(), null, null, new h3(i1Var, oVarG4, null), 3, null);
        }
        return oh5.f0.f319900a;
    }
}
