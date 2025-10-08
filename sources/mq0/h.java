package mq0;

import android.graphics.Rect;
import com.tencent.maas.base.MJID;
import com.tencent.maas.model.time.MJTime;
import com.tencent.mm.mj_publisher.finder.widgets.timelineview.BaseTimelineView;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.concurrent.ConcurrentHashMap;
import js4.m;
import kotlin.jvm.internal.o;
import ph5.n0;
import pq0.a0;
import pq0.r;
import pq0.v;

/* loaded from: classes12.dex */
public final class h implements d {

    /* renamed from: a */
    public final BaseTimelineView f306219a;

    /* renamed from: b */
    public final a0 f306220b;

    /* renamed from: c */
    public final i f306221c;

    /* renamed from: d */
    public final f f306222d;

    /* renamed from: e */
    public final ConcurrentHashMap f306223e;

    /* renamed from: f */
    public double f306224f;

    /* renamed from: g */
    public int f306225g;

    /* renamed from: h */
    public final int f306226h;

    /* renamed from: i */
    public final int f306227i;

    /* renamed from: j */
    public final Rect f306228j;

    /* renamed from: k */
    public int f306229k;

    /* renamed from: l */
    public int f306230l;

    /* renamed from: m */
    public int f306231m;

    /* renamed from: n */
    public int f306232n;

    public h(BaseTimelineView timelineView, a0 timelineVM, j uiStyle, i layoutType, boolean z16) {
        o.g(timelineView, "timelineView");
        o.g(timelineVM, "timelineVM");
        o.g(uiStyle, "uiStyle");
        o.g(layoutType, "layoutType");
        this.f306219a = timelineView;
        this.f306220b = timelineVM;
        this.f306221c = layoutType;
        f fVar = new f(timelineVM.f329772b, this, false, uiStyle, layoutType, z16);
        this.f306222d = fVar;
        this.f306223e = new ConcurrentHashMap();
        this.f306225g = (int) (m.a(a3.f181960a).getDisplayMetrics().density * 16);
        this.f306226h = (int) (m.a(a3.f181960a).getDisplayMetrics().density * 36);
        this.f306227i = (int) (m.a(a3.f181960a).getDisplayMetrics().density * 14);
        this.f306228j = new Rect();
        x3.d insets = timelineView.getInsets();
        o.g(insets, "<set-?>");
        fVar.f306211r = insets;
        timelineVM.f329795y.observeForever(new g(this));
    }

    public static /* synthetic */ Rect c(h hVar, MJID mjid, boolean z16, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            z16 = false;
        }
        return hVar.b(mjid, z16);
    }

    public final void a() {
        f fVar = this.f306222d;
        fVar.f306210q = true;
        fVar.f306212s.markSequenceMapperDirty();
        fVar.b();
    }

    public final Rect b(MJID segmentID, boolean z16) {
        o.g(segmentID, "segmentID");
        f fVar = this.f306222d;
        Rect rectD = fVar.d(segmentID);
        if (!z16) {
            return rectD;
        }
        int iMax = Math.max(fVar.f306211r.f419668a, rectD.left);
        int i16 = rectD.top;
        int iMin = Math.min(e() - fVar.f306211r.f419670c, rectD.right);
        int i17 = rectD.bottom;
        Rect rect = this.f306228j;
        rect.set(iMax, i16, iMin, i17);
        return rect;
    }

    public final Rect d(MJID segmentID, boolean z16) {
        o.g(segmentID, "segmentID");
        Rect rectB = b(segmentID, z16);
        int iOrdinal = this.f306221c.ordinal();
        if (iOrdinal != 0 && iOrdinal != 1) {
            if (iOrdinal == 2) {
                int i16 = rectB.left;
                int i17 = rectB.top;
                int i18 = this.f306222d.f306213t;
                int i19 = this.f306227i;
                rectB.set(i16, i17 + i18 + i19, rectB.right, i17 + i18 + this.f306226h + i19);
            } else if (iOrdinal != 3 && iOrdinal != 4 && iOrdinal != 5) {
                throw new oh5.j();
            }
        }
        return rectB;
    }

    public final int e() {
        MJTime endTime;
        v vVar = this.f306220b.f329777g;
        r rVar = (r) n0.i0(vVar.f329857e);
        if (rVar == null || (endTime = rVar.i().getEndTime()) == null) {
            endTime = MJTime.ZeroTime;
        }
        MJTime mJTimeSub = vVar.c().sub(endTime);
        o.f(mJTimeSub, "sub(...)");
        double seconds = mJTimeSub.toSeconds() * r0.s(this.f306219a.getTimelineLayoutType());
        f fVar = this.f306222d;
        double d16 = fVar.f306212s.getPixelOffsetRangeBoundary().f29957b;
        x3.d dVar = fVar.f306211r;
        return (int) (((int) (d16 + dVar.f419668a + dVar.f419670c)) + seconds);
    }

    public Rect f() {
        BaseTimelineView baseTimelineView = this.f306219a;
        float x16 = baseTimelineView.getX();
        float y16 = baseTimelineView.getY();
        return new Rect((int) x16, (int) y16, (int) (x16 + baseTimelineView.getWidth()), (int) (y16 + baseTimelineView.getHeight()));
    }

    public final void g(MJID segmentID) {
        o.g(segmentID, "segmentID");
        this.f306232n = b(segmentID, false).left;
        this.f306231m = b(segmentID, false).width();
    }
}
