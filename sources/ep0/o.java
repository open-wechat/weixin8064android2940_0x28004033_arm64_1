package ep0;

import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.moviecomposing.segments.ClipSegment;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.clip.crop.CropMaterialTimelineView;

/* loaded from: classes6.dex */
public final class o implements qr0.b {

    /* renamed from: a */
    public final MJTime f222613a = MJTime.ZeroTime;

    /* renamed from: b */
    public final MJTime f222614b;

    /* renamed from: c */
    public final MJTime f222615c;

    /* renamed from: d */
    public final /* synthetic */ ClipSegment f222616d;

    /* renamed from: e */
    public final /* synthetic */ g0 f222617e;

    /* renamed from: f */
    public final /* synthetic */ pq0.a0 f222618f;

    /* renamed from: g */
    public final /* synthetic */ CropMaterialTimelineView f222619g;

    public o(ClipSegment clipSegment, g0 g0Var, pq0.a0 a0Var, CropMaterialTimelineView cropMaterialTimelineView) {
        this.f222616d = clipSegment;
        this.f222617e = g0Var;
        this.f222618f = a0Var;
        this.f222619g = cropMaterialTimelineView;
        this.f222614b = clipSegment.z().sub(new MJTime(1L));
        this.f222615c = clipSegment.B().getEndTime().sub(new MJTime(1L));
    }

    @Override // qr0.b
    public void a(double d16, qr0.s source) {
        kotlin.jvm.internal.o.g(source, "source");
        if (m.f222605a[source.ordinal()] != 1) {
            kotlinx.coroutines.l.d(this.f222617e.getMainScope(), null, null, new n(this.f222617e, d16, this.f222618f, this.f222619g, this, this.f222616d, null), 3, null);
        }
    }
}
