package qr0;

import bv4.n0;
import com.tencent.mm.mj_publisher.finder.widgets.timelineview.BaseTimelineView;
import js0.m7;
import js0.y3;
import zj0.l0;

/* loaded from: classes12.dex */
public final class e implements o {

    /* renamed from: a, reason: collision with root package name */
    public float f339190a = 1.0f;

    /* renamed from: b, reason: collision with root package name */
    public float f339191b = 1.0f;

    /* renamed from: c, reason: collision with root package name */
    public float f339192c = 1.0f;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseTimelineView f339193d;

    public e(BaseTimelineView baseTimelineView) {
        this.f339193d = baseTimelineView;
    }

    public void a(p detector) {
        kotlin.jvm.internal.o.g(detector, "detector");
        BaseTimelineView baseTimelineView = this.f339193d;
        if (baseTimelineView.getEnableScale()) {
            baseTimelineView.getThumbnailProviderManager().f321406h = false;
            d dVar = baseTimelineView.f65628q;
            if (dVar != null) {
                dVar.a();
            }
            l0 l0Var = (l0) n0.c(l0.class);
            m7 m7Var = (m7) l0Var;
            kotlinx.coroutines.l.d(m7Var.ga(), null, null, new y3(m7Var, baseTimelineView.getTimelineScale(), null), 3, null);
        }
    }
}
