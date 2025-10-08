package cp0;

import com.tencent.maas.base.MJID;
import com.tencent.maas.model.time.MJTimeRange;
import com.tencent.maas.moviecomposing.segments.MusicSegment;
import com.tencent.mm.mj_publisher.finder.movie_composing.widgets.MJWaveformView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import rq0.pb;

/* loaded from: classes6.dex */
public final class e3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f204780d;

    /* renamed from: e, reason: collision with root package name */
    public int f204781e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i1 f204782f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MusicSegment f204783g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ f f204784h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e3(i1 i1Var, MusicSegment musicSegment, f fVar, Continuation continuation) {
        super(2, continuation);
        this.f204782f = i1Var;
        this.f204783g = musicSegment;
        this.f204784h = fVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e3(this.f204782f, this.f204783g, this.f204784h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        f fVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f204781e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            pb pbVarL3 = this.f204782f.L3();
            MJID mjid = this.f204783g.f29972a;
            kotlin.jvm.internal.o.f(mjid, "getSegmentID(...)");
            pq0.o oVarG4 = pbVarL3.g4(mjid);
            if (oVarG4 != null) {
                f fVar2 = this.f204784h;
                this.f204780d = fVar2;
                this.f204781e = 1;
                obj = oVarG4.D(this);
                if (obj == aVar) {
                    return aVar;
                }
                fVar = fVar2;
            }
            return oh5.f0.f319900a;
        }
        if (i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        fVar = (f) this.f204780d;
        ResultKt.throwOnFailure(obj);
        float[] fArr = (float[]) obj;
        if (fArr != null) {
            fVar.getClass();
            MJWaveformView mJWaveformView = fVar.L;
            if (mJWaveformView == null) {
                kotlin.jvm.internal.o.o("wave");
                throw null;
            }
            MJTimeRange mJTimeRange = fVar.M;
            if (mJTimeRange == null) {
                kotlin.jvm.internal.o.o("presentationTimeRange");
                throw null;
            }
            long milliseconds = (long) mJTimeRange.getDuration().toMilliseconds();
            long milliseconds2 = (long) fVar.N.toMilliseconds();
            if (milliseconds > 0) {
                mJWaveformView.f65329m = fArr;
                mJWaveformView.f65331o = 50;
                mJWaveformView.f65325f = milliseconds;
                mJWaveformView.f65326g = milliseconds;
                mJWaveformView.f65327h = (long) (((fArr.length * 1.0f) / 50) * 1000);
                mJWaveformView.f65328i = milliseconds2;
                if (mJWaveformView.f65333q > 0) {
                    mJWaveformView.a(mJWaveformView.b());
                }
                mJWaveformView.postInvalidate();
            }
        }
        return oh5.f0.f319900a;
    }
}
