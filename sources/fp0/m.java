package fp0;

import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.segments.ClipSegment;
import com.tencent.maas.moviecomposing.segments.Segment;
import oh5.f0;

/* loaded from: classes6.dex */
public final class m extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ u f232542d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(u uVar) {
        super(1);
        this.f232542d = uVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Timeline timelineD;
        float fFloatValue = ((Number) obj).floatValue();
        u uVar = this.f232542d;
        uVar.J();
        i iVar = uVar.U;
        if (iVar != null) {
            h hVar = (h) iVar;
            Segment segment = hVar.f232537c.f329847a;
            ClipSegment clipSegment = segment instanceof ClipSegment ? (ClipSegment) segment : null;
            if (clipSegment != null && (timelineD = clipSegment.D()) != null) {
                ClipSegment.G0(clipSegment, fFloatValue, timelineD);
            }
            hVar.f232536b.G3().S3();
        }
        uVar.K = fFloatValue;
        u.O(uVar, fFloatValue);
        return f0.f319900a;
    }
}
