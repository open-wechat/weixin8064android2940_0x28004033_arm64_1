package cp0;

import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.segments.ClipSegment;

/* loaded from: classes6.dex */
public final class v2 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f7 f205074d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ pq0.r f205075e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i1 f205076f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ pq0.a0 f205077g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v2(f7 f7Var, pq0.r rVar, i1 i1Var, pq0.a0 a0Var) {
        super(2);
        this.f205074d = f7Var;
        this.f205075e = rVar;
        this.f205076f = i1Var;
        this.f205077g = a0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        float fFloatValue = ((Number) obj).floatValue();
        if (((Boolean) obj2).booleanValue()) {
            this.f205074d.J();
            pq0.r rVar = this.f205075e;
            pq0.c cVar = rVar instanceof pq0.c ? (pq0.c) rVar : null;
            if (cVar != null) {
                cVar.B(fFloatValue);
                boolean z16 = fFloatValue == 0.0f;
                ClipSegment clipSegment = cVar.f329799p;
                clipSegment.getClass();
                Timeline timelineD = clipSegment.D();
                if (timelineD != null) {
                    ClipSegment.I0(clipSegment, z16, timelineD);
                }
                pq0.a0 a0Var = this.f205077g;
                i1 i1Var = this.f205076f;
                v3.a(a0Var, i1Var);
                i1Var.G3().S3();
            }
        }
        return oh5.f0.f319900a;
    }
}
