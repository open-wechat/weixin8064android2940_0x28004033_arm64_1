package cp0;

import android.view.View;
import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.moviecomposing.segments.MusicSegment;
import com.tencent.maas.moviecomposing.segments.Segment;

/* loaded from: classes6.dex */
public final class n3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pq0.r f204932d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MJTime f204933e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f f204934f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i1 f204935g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n3(pq0.r rVar, MJTime mJTime, f fVar, i1 i1Var) {
        super(1);
        this.f204932d = rVar;
        this.f204933e = mJTime;
        this.f204934f = fVar;
        this.f204935g = i1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        Segment segment = this.f204932d.f329847a;
        MusicSegment musicSegment = segment instanceof MusicSegment ? (MusicSegment) segment : null;
        if (musicSegment != null) {
            musicSegment.u0(this.f204933e);
        }
        this.f204934f.H();
        i1 i1Var = this.f204935g;
        kotlinx.coroutines.l.d(i1Var.getMainScope(), null, null, new m3(i1Var, null), 3, null);
        return Boolean.TRUE;
    }
}
