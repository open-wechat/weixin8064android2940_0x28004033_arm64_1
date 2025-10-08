package cp0;

import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.segments.ClipSegment;

/* loaded from: classes6.dex */
public final class k1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ip0.g f204876d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ClipSegment f204877e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i1 f204878f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(ip0.g gVar, ClipSegment clipSegment, i1 i1Var) {
        super(2);
        this.f204876d = gVar;
        this.f204877e = clipSegment;
        this.f204878f = i1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ip0.b type = (ip0.b) obj;
        float fFloatValue = ((Number) obj2).floatValue();
        kotlin.jvm.internal.o.g(type, "type");
        this.f204876d.J();
        int iOrdinal = type.ordinal();
        ClipSegment clipSegment = this.f204877e;
        if (iOrdinal == 0) {
            clipSegment.getClass();
            Timeline timelineD = clipSegment.D();
            if (timelineD != null) {
                ClipSegment.O0(clipSegment, fFloatValue, timelineD);
            }
        } else if (iOrdinal == 1) {
            clipSegment.getClass();
            Timeline timelineD2 = clipSegment.D();
            if (timelineD2 != null) {
                ClipSegment.R0(clipSegment, fFloatValue, timelineD2);
            }
        } else if (iOrdinal == 2) {
            clipSegment.getClass();
            Timeline timelineD3 = clipSegment.D();
            if (timelineD3 != null) {
                ClipSegment.S0(clipSegment, fFloatValue, timelineD3);
            }
        } else if (iOrdinal == 3) {
            clipSegment.getClass();
            Timeline timelineD4 = clipSegment.D();
            if (timelineD4 != null) {
                ClipSegment.j1(clipSegment, fFloatValue, timelineD4);
            }
        } else if (iOrdinal == 4) {
            clipSegment.getClass();
            Timeline timelineD5 = clipSegment.D();
            if (timelineD5 != null) {
                ClipSegment.l1(clipSegment, fFloatValue, timelineD5);
            }
        } else if (iOrdinal == 5) {
            clipSegment.getClass();
            Timeline timelineD6 = clipSegment.D();
            if (timelineD6 != null) {
                ClipSegment.N0(clipSegment, fFloatValue, timelineD6);
            }
        }
        this.f204878f.G3().S3();
        return oh5.f0.f319900a;
    }
}
