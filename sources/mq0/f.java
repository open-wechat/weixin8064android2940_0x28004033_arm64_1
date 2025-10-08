package mq0;

import android.content.res.Resources;
import android.graphics.Rect;
import ao0.v;
import bg.l;
import bg.m;
import bv4.n0;
import com.tencent.maas.base.MJID;
import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.model.time.MJTimeRange;
import com.tencent.maas.moviecomposing.Storyline;
import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.layout.OffsetRange;
import com.tencent.maas.moviecomposing.layout.SegmentSequenceTimeOffsetMapper;
import com.tencent.maas.moviecomposing.segments.ClipSegment;
import com.tencent.maas.moviecomposing.segments.ElementSegment;
import com.tencent.maas.moviecomposing.segments.Segment;
import com.tencent.maas.moviecomposing.segments.TransitionDesc;
import com.tencent.maas.moviecomposing.segments.TransitionSegment;
import com.tencent.mm.repairer.config.mjpublisher.movie_composing.RepairerConfigMovieComposingTransitionEnable;
import com.tencent.mm.sdk.platformtools.z;
import iw1.e0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import js0.m0;
import kotlin.jvm.internal.o;
import zj0.h0;

/* loaded from: classes12.dex */
public final class f implements ag.a {

    /* renamed from: a */
    public final Timeline f306194a;

    /* renamed from: b */
    public final d f306195b;

    /* renamed from: c */
    public final i f306196c;

    /* renamed from: d */
    public final boolean f306197d;

    /* renamed from: e */
    public final float f306198e;

    /* renamed from: f */
    public final double f306199f;

    /* renamed from: g */
    public OffsetRange f306200g;

    /* renamed from: h */
    public OffsetRange f306201h;

    /* renamed from: i */
    public OffsetRange f306202i;

    /* renamed from: j */
    public OffsetRange f306203j;

    /* renamed from: k */
    public OffsetRange f306204k;

    /* renamed from: l */
    public final Map f306205l;

    /* renamed from: m */
    public final Map f306206m;

    /* renamed from: n */
    public final Map f306207n;

    /* renamed from: o */
    public final Map f306208o;

    /* renamed from: p */
    public final Map f306209p;

    /* renamed from: q */
    public boolean f306210q;

    /* renamed from: r */
    public x3.d f306211r;

    /* renamed from: s */
    public final SegmentSequenceTimeOffsetMapper f306212s;

    /* renamed from: t */
    public final int f306213t;

    /* renamed from: u */
    public final float f306214u;

    /* renamed from: v */
    public final float f306215v;

    /* renamed from: w */
    public final boolean f306216w;

    /* renamed from: x */
    public final e f306217x;

    public f(Timeline timeline, d dataSource, boolean z16, j uiStyle, i layoutType, boolean z17) {
        o.g(timeline, "timeline");
        o.g(dataSource, "dataSource");
        o.g(uiStyle, "uiStyle");
        o.g(layoutType, "layoutType");
        this.f306194a = timeline;
        this.f306195b = dataSource;
        this.f306196c = layoutType;
        this.f306197d = z17;
        this.f306198e = 1.0f;
        double d16 = Resources.getSystem().getDisplayMetrics().density;
        this.f306199f = d16;
        OffsetRange.c();
        this.f306200g = OffsetRange.c();
        this.f306201h = OffsetRange.c();
        OffsetRange.c();
        this.f306202i = OffsetRange.c();
        this.f306203j = OffsetRange.c();
        this.f306204k = OffsetRange.c();
        this.f306205l = new LinkedHashMap();
        this.f306206m = new LinkedHashMap();
        this.f306207n = new LinkedHashMap();
        this.f306208o = new LinkedHashMap();
        this.f306209p = new LinkedHashMap();
        this.f306210q = true;
        this.f306211r = x3.d.f419667e;
        SegmentSequenceTimeOffsetMapper segmentSequenceTimeOffsetMapper = new SegmentSequenceTimeOffsetMapper();
        segmentSequenceTimeOffsetMapper.setDataSource(this);
        this.f306212s = segmentSequenceTimeOffsetMapper;
        this.f306213t = z16 ? (int) (50.0f * d16) : uiStyle.f306241b;
        float f16 = (int) d16;
        this.f306214u = 24.0f * f16;
        this.f306215v = f16 * 22.0f;
        ((m0) ((h0) n0.c(h0.class))).getClass();
        this.f306216w = ((oy1.e) ((e0) n0.c(e0.class))).Ta(new RepairerConfigMovieComposingTransitionEnable()) == 1;
        this.f306217x = e.f306192d;
    }

    public final void a(Storyline storyline) {
        ArrayList arrayList;
        o.g(storyline, "<this>");
        l lVar = new l();
        int iP = storyline.p();
        int i16 = 0;
        while (true) {
            arrayList = lVar.f15177a;
            if (i16 >= iP) {
                break;
            }
            Segment segmentO = storyline.o(i16);
            if (segmentO != null && segmentO.C() == m.Caption) {
                arrayList.add(segmentO);
            }
            i16++;
        }
        if (!(!arrayList.isEmpty())) {
            lVar = null;
        }
        if (lVar == null || this.f306203j.a()) {
            return;
        }
        OffsetRange offsetRange = this.f306203j;
        double d16 = offsetRange.f29956a;
        double d17 = offsetRange.f29957b;
        Iterator it = lVar.f15177a.iterator();
        while (it.hasNext()) {
            Segment segment = (Segment) it.next();
            OffsetRange offsetRangeB = this.f306212s.pixelOffsetRangeForTimeRange(segment.B()).b();
            Rect rectA = b.a(offsetRangeB.f29956a, d16, offsetRangeB.f29957b, d17);
            Map map = this.f306207n;
            MJID mjid = segment.f29972a;
            o.f(mjid, "getSegmentID(...)");
            map.put(mjid, rectA);
        }
    }

    public final void b() {
        Map map;
        LinkedHashMap linkedHashMap;
        m mVar;
        SegmentSequenceTimeOffsetMapper segmentSequenceTimeOffsetMapper;
        f fVar;
        ArrayList arrayList;
        ArrayList arrayList2;
        Segment[] segmentArr;
        boolean z16;
        i iVar;
        String str;
        int i16;
        MJTimeRange mJTimeRangeB;
        OffsetRange offsetRangePixelOffsetRangeForTimeRange;
        Segment segment;
        Segment segment2;
        boolean z17;
        MJTime mJTimeQ;
        MJTime mJTimeB0;
        TransitionDesc transitionDescI;
        TransitionDesc transitionDescI2;
        f fVar2 = this;
        if (fVar2.f306210q) {
            OffsetRange.c();
            fVar2.f306200g = OffsetRange.c();
            fVar2.f306201h = OffsetRange.c();
            OffsetRange.c();
            fVar2.f306202i = OffsetRange.c();
            fVar2.f306203j = OffsetRange.c();
            ((LinkedHashMap) fVar2.f306205l).clear();
            ((LinkedHashMap) fVar2.f306206m).clear();
            Map map2 = fVar2.f306207n;
            LinkedHashMap linkedHashMap2 = (LinkedHashMap) map2;
            linkedHashMap2.clear();
            Map map3 = fVar2.f306208o;
            LinkedHashMap linkedHashMap3 = (LinkedHashMap) map3;
            linkedHashMap3.clear();
            boolean zE = e();
            i iVar2 = fVar2.f306196c;
            if (zE) {
                e();
                map = map3;
                linkedHashMap = linkedHashMap3;
            } else {
                int i17 = fVar2.f306211r.f419669b;
                int iHeight = ((h) fVar2.f306195b).f().height();
                x3.d dVar = fVar2.f306211r;
                OffsetRange offsetRange = new OffsetRange(i17, (iHeight - dVar.f419669b) - dVar.f419671d);
                double d16 = fVar2.f306213t;
                double d17 = offsetRange.f29956a;
                OffsetRange offsetRange2 = new OffsetRange(d17, d16);
                fVar2.f306200g = offsetRange2;
                map = map3;
                linkedHashMap = linkedHashMap3;
                double d18 = offsetRange2.f29956a + offsetRange2.f29957b;
                int iOrdinal = iVar2.ordinal();
                double d19 = fVar2.f306199f;
                if (iOrdinal == 0) {
                    fVar2.f306201h = new OffsetRange(d18 + (6.0f * d19), 30.0f * d19);
                } else if (iOrdinal == 2) {
                    fVar2.f306202i = new OffsetRange(d17, d16);
                    fVar2.f306203j = new OffsetRange(d17, d16);
                    fVar2.f306204k = new OffsetRange(d17, d16);
                } else if (iOrdinal == 3) {
                    fVar2.f306202i = new OffsetRange(d18 + (6.0f * d19), 48.0f * d19);
                } else if (iOrdinal == 4) {
                    fVar2.f306203j = new OffsetRange(d18 + (6.0f * d19), 48.0f * d19);
                }
            }
            if (e()) {
                String str2 = z.f182616a;
                fVar = fVar2;
            } else {
                Storyline storyline = fVar2.f306194a.f29855a;
                o.f(storyline, "getStoryline(...)");
                linkedHashMap2.clear();
                linkedHashMap.clear();
                boolean z18 = fVar2.f306197d && fVar2.f306216w;
                OffsetRange offsetRange3 = fVar2.f306200g;
                double d26 = offsetRange3.f29956a;
                double d27 = offsetRange3.f29957b;
                Segment[] segmentArrL = storyline.l();
                String str3 = "getAllStorySegments(...)";
                o.f(segmentArrL, "getAllStorySegments(...)");
                int length = segmentArrL.length;
                int i18 = 0;
                while (true) {
                    mVar = m.Transition;
                    segmentSequenceTimeOffsetMapper = fVar2.f306212s;
                    if (i18 >= length) {
                        break;
                    }
                    int i19 = length;
                    Segment segment3 = segmentArrL[i18];
                    if (z18) {
                        offsetRangePixelOffsetRangeForTimeRange = segmentSequenceTimeOffsetMapper.pixelOffsetRangeForTimeRange(segment3.B());
                        z16 = z18;
                        segmentArr = segmentArrL;
                    } else {
                        o.d(segment3);
                        segmentArr = segmentArrL;
                        if (segment3.C() == mVar) {
                            offsetRangePixelOffsetRangeForTimeRange = segmentSequenceTimeOffsetMapper.pixelOffsetRangeForTimeRange(new MJTimeRange(segment3.A(), MJTime.ZeroTime));
                            z16 = z18;
                        } else if (iVar2 == i.f306234e) {
                            if (segment3.C() == m.ImageClip) {
                                offsetRangePixelOffsetRangeForTimeRange = segmentSequenceTimeOffsetMapper.pixelOffsetRangeForTimeRange(new MJTimeRange(MJTime.ZeroTime, segment3.B().getDuration()));
                                z16 = z18;
                            } else {
                                MJTime mJTime = MJTime.ZeroTime;
                                ClipSegment clipSegment = segment3 instanceof ClipSegment ? (ClipSegment) segment3 : null;
                                if (clipSegment != null) {
                                    MJTimeRange mJTimeRangeT0 = MJTimeRange.InvalidTimeRange;
                                    z16 = z18;
                                    Timeline timelineD = clipSegment.D();
                                    if (timelineD != null) {
                                        mJTimeRangeT0 = ClipSegment.T0(clipSegment, timelineD);
                                    }
                                    if (mJTimeRangeT0 == null || (duration = mJTimeRangeT0.getDuration()) == null) {
                                    }
                                    offsetRangePixelOffsetRangeForTimeRange = segmentSequenceTimeOffsetMapper.pixelOffsetRangeForTimeRange(new MJTimeRange(mJTime, duration));
                                } else {
                                    z16 = z18;
                                }
                                MJTime duration = segment3.B().getDuration();
                                offsetRangePixelOffsetRangeForTimeRange = segmentSequenceTimeOffsetMapper.pixelOffsetRangeForTimeRange(new MJTimeRange(mJTime, duration));
                            }
                            o.d(offsetRangePixelOffsetRangeForTimeRange);
                        } else {
                            z16 = z18;
                            if (iVar2 == i.f306238i) {
                                offsetRangePixelOffsetRangeForTimeRange = segmentSequenceTimeOffsetMapper.pixelOffsetRangeForTimeRange(new MJTimeRange(MJTime.ZeroTime, segment3.B().getDuration()));
                                o.d(offsetRangePixelOffsetRangeForTimeRange);
                            } else {
                                ElementSegment elementSegment = segment3 instanceof ElementSegment ? (ElementSegment) segment3 : null;
                                if (elementSegment != null) {
                                    Segment[] segmentArrL2 = storyline.l();
                                    o.f(segmentArrL2, str3);
                                    int length2 = segmentArrL2.length;
                                    iVar = iVar2;
                                    int i26 = 0;
                                    while (true) {
                                        if (i26 >= length2) {
                                            segment = null;
                                            break;
                                        }
                                        Segment segment4 = segmentArrL2[i26];
                                        Segment[] segmentArr2 = segmentArrL2;
                                        int i27 = length2;
                                        if (segment4.B().getEndTime().equalsTo(elementSegment.A()) && segment4.C() == mVar) {
                                            segment = segment4;
                                            break;
                                        } else {
                                            i26++;
                                            length2 = i27;
                                            segmentArrL2 = segmentArr2;
                                        }
                                    }
                                    TransitionSegment transitionSegment = segment instanceof TransitionSegment ? (TransitionSegment) segment : null;
                                    boolean z19 = (transitionSegment == null || (transitionDescI2 = transitionSegment.I()) == null) ? false : transitionDescI2.f29975b;
                                    Segment[] segmentArrL3 = storyline.l();
                                    o.f(segmentArrL3, str3);
                                    int length3 = segmentArrL3.length;
                                    str = str3;
                                    int i28 = 0;
                                    while (true) {
                                        if (i28 >= length3) {
                                            segment2 = null;
                                            break;
                                        }
                                        Segment segment5 = segmentArrL3[i28];
                                        Segment[] segmentArr3 = segmentArrL3;
                                        int i29 = length3;
                                        if (segment5.B().getStartTime().equalsTo(elementSegment.B().getEndTime()) && segment5.C() == mVar) {
                                            segment2 = segment5;
                                            break;
                                        } else {
                                            i28++;
                                            segmentArrL3 = segmentArr3;
                                            length3 = i29;
                                        }
                                    }
                                    TransitionSegment transitionSegment2 = segment2 instanceof TransitionSegment ? (TransitionSegment) segment2 : null;
                                    if (transitionSegment2 == null || (transitionDescI = transitionSegment2.I()) == null) {
                                        i16 = i18;
                                        z17 = false;
                                    } else {
                                        z17 = transitionDescI.f29975b;
                                        i16 = i18;
                                    }
                                    if (z19) {
                                        MJTime mJTimeQ2 = MJTime.ZeroTime;
                                        Timeline timelineD2 = elementSegment.D();
                                        if (timelineD2 != null) {
                                            mJTimeQ2 = ElementSegment.Q(elementSegment, timelineD2);
                                        }
                                        mJTimeQ = mJTimeQ2.divide(2L);
                                    } else {
                                        mJTimeQ = MJTime.ZeroTime;
                                        Timeline timelineD3 = elementSegment.D();
                                        if (timelineD3 != null) {
                                            mJTimeQ = ElementSegment.Q(elementSegment, timelineD3);
                                        }
                                    }
                                    if (z17) {
                                        MJTime mJTimeB02 = MJTime.ZeroTime;
                                        Timeline timelineD4 = elementSegment.D();
                                        if (timelineD4 != null) {
                                            mJTimeB02 = ElementSegment.b0(elementSegment, timelineD4);
                                        }
                                        mJTimeB0 = mJTimeB02.divide(2L);
                                    } else {
                                        mJTimeB0 = MJTime.ZeroTime;
                                        Timeline timelineD5 = elementSegment.D();
                                        if (timelineD5 != null) {
                                            mJTimeB0 = ElementSegment.b0(elementSegment, timelineD5);
                                        }
                                    }
                                    mJTimeRangeB = MJTimeRange.fromStartEnd(elementSegment.B().getStartTime().sub(mJTimeQ), elementSegment.B().getEndTime().add(mJTimeB0));
                                } else {
                                    iVar = iVar2;
                                    str = str3;
                                    i16 = i18;
                                    mJTimeRangeB = segment3.B();
                                }
                                offsetRangePixelOffsetRangeForTimeRange = segmentSequenceTimeOffsetMapper.pixelOffsetRangeForTimeRange(mJTimeRangeB);
                                o.d(offsetRangePixelOffsetRangeForTimeRange);
                                OffsetRange offsetRangeB = offsetRangePixelOffsetRangeForTimeRange.b();
                                double d28 = offsetRangeB.f29956a;
                                double d29 = offsetRangeB.f29957b;
                                Objects.toString(segment3.f29972a);
                                Rect rectA = b.a(d28, d26, d29, d27);
                                MJID mjid = segment3.f29972a;
                                o.f(mjid, "getSegmentID(...)");
                                map2.put(mjid, rectA);
                                i18 = i16 + 1;
                                fVar2 = this;
                                length = i19;
                                segmentArrL = segmentArr;
                                z18 = z16;
                                iVar2 = iVar;
                                str3 = str;
                            }
                        }
                    }
                    iVar = iVar2;
                    str = str3;
                    i16 = i18;
                    OffsetRange offsetRangeB2 = offsetRangePixelOffsetRangeForTimeRange.b();
                    double d282 = offsetRangeB2.f29956a;
                    double d292 = offsetRangeB2.f29957b;
                    Objects.toString(segment3.f29972a);
                    Rect rectA2 = b.a(d282, d26, d292, d27);
                    MJID mjid2 = segment3.f29972a;
                    o.f(mjid2, "getSegmentID(...)");
                    map2.put(mjid2, rectA2);
                    i18 = i16 + 1;
                    fVar2 = this;
                    length = i19;
                    segmentArrL = segmentArr;
                    z18 = z16;
                    iVar2 = iVar;
                    str3 = str;
                }
                i iVar3 = iVar2;
                if (z18) {
                    ArrayList arrayList3 = new ArrayList();
                    int iP = storyline.p();
                    for (int i36 = 0; i36 < iP; i36++) {
                        Segment segmentO = storyline.o(i36);
                        if (segmentO != null && segmentO.C() == mVar) {
                            arrayList3.add(segmentO);
                        }
                    }
                    fVar = this;
                    if (!fVar.f306200g.a() && (!arrayList3.isEmpty())) {
                        OffsetRange offsetRange4 = fVar.f306200g;
                        double d36 = 2.0d;
                        double d37 = offsetRange4.f29956a + (offsetRange4.f29957b / 2.0d);
                        Iterator it = arrayList3.iterator();
                        while (it.hasNext()) {
                            Segment segment6 = (Segment) it.next();
                            OffsetRange offsetRangePixelOffsetRangeForTimeRange2 = segmentSequenceTimeOffsetMapper.pixelOffsetRangeForTimeRange(segment6.B());
                            double d38 = offsetRangePixelOffsetRangeForTimeRange2.f29956a + (offsetRangePixelOffsetRangeForTimeRange2.f29957b / d36);
                            double d39 = fVar.f306214u;
                            double d46 = d38 - d39;
                            double d47 = fVar.f306215v;
                            double d48 = d37 - d47;
                            double d49 = d37;
                            double d56 = 2;
                            Rect rectA3 = b.a(d46, d48, d39 * d56, d47 * d56);
                            MJID mjid3 = segment6.f29972a;
                            o.f(mjid3, "getSegmentID(...)");
                            map.put(mjid3, rectA3);
                            d37 = d49;
                            d36 = 2.0d;
                        }
                    }
                } else {
                    fVar = this;
                }
                int iOrdinal2 = iVar3.ordinal();
                if (iOrdinal2 == 0) {
                    l lVar = new l();
                    int iP2 = storyline.p();
                    int i37 = 0;
                    while (true) {
                        arrayList = lVar.f15177a;
                        if (i37 >= iP2) {
                            break;
                        }
                        Segment segmentO2 = storyline.o(i37);
                        if (segmentO2 != null && segmentO2.C() == m.Music) {
                            arrayList.add(segmentO2);
                        }
                        i37++;
                    }
                    if (!(!arrayList.isEmpty())) {
                        lVar = null;
                    }
                    if (lVar != null && !fVar.f306201h.a()) {
                        OffsetRange offsetRange5 = fVar.f306201h;
                        double d57 = offsetRange5.f29956a;
                        double d58 = offsetRange5.f29957b;
                        Iterator it5 = lVar.f15177a.iterator();
                        while (it5.hasNext()) {
                            Segment segment7 = (Segment) it5.next();
                            OffsetRange offsetRangeB3 = segmentSequenceTimeOffsetMapper.pixelOffsetRangeForTimeRange(segment7.B()).b();
                            double d59 = d58;
                            Rect rectA4 = b.a(offsetRangeB3.f29956a, d57, offsetRangeB3.f29957b, d59);
                            MJID mjid4 = segment7.f29972a;
                            o.f(mjid4, "getSegmentID(...)");
                            map2.put(mjid4, rectA4);
                            d58 = d59;
                        }
                    }
                } else if (iOrdinal2 == 2) {
                    l lVar2 = new l();
                    int iP3 = storyline.p();
                    int i38 = 0;
                    while (true) {
                        arrayList2 = lVar2.f15177a;
                        if (i38 >= iP3) {
                            break;
                        }
                        Segment segmentO3 = storyline.o(i38);
                        if (segmentO3 != null) {
                            m[] mVarArr = {m.MovieTitle, m.ContentDesc, m.WhenWhere, m.FancyText, m.Emoticon};
                            m mVarC = segmentO3.C();
                            o.f(mVarC, "getSegmentType(...)");
                            if (ph5.z.E(mVarArr, mVarC)) {
                                arrayList2.add(segmentO3);
                            }
                        }
                        i38++;
                    }
                    if (!(!arrayList2.isEmpty())) {
                        lVar2 = null;
                    }
                    if (lVar2 != null && !fVar.f306204k.a()) {
                        OffsetRange offsetRange6 = fVar.f306204k;
                        double d66 = offsetRange6.f29956a;
                        double d67 = offsetRange6.f29957b;
                        Iterator it6 = lVar2.f15177a.iterator();
                        while (it6.hasNext()) {
                            Segment segment8 = (Segment) it6.next();
                            OffsetRange offsetRangeB4 = segmentSequenceTimeOffsetMapper.pixelOffsetRangeForTimeRange(segment8.B()).b();
                            double d68 = d67;
                            Rect rectA5 = b.a(offsetRangeB4.f29956a, d66, offsetRangeB4.f29957b, d68);
                            MJID mjid5 = segment8.f29972a;
                            o.f(mjid5, "getSegmentID(...)");
                            map2.put(mjid5, rectA5);
                            segmentSequenceTimeOffsetMapper = segmentSequenceTimeOffsetMapper;
                            d67 = d68;
                            d66 = d66;
                        }
                    }
                    fVar.a(storyline);
                    fVar.c(storyline);
                } else if (iOrdinal2 == 3) {
                    fVar.c(storyline);
                } else if (iOrdinal2 == 4) {
                    fVar.a(storyline);
                }
            }
            fVar.f306210q = false;
        }
    }

    public final void c(Storyline storyline) {
        ArrayList arrayList;
        o.g(storyline, "<this>");
        l lVar = new l();
        int iP = storyline.p();
        int i16 = 0;
        while (true) {
            arrayList = lVar.f15177a;
            if (i16 >= iP) {
                break;
            }
            Segment segmentO = storyline.o(i16);
            if (segmentO != null && segmentO.C() == m.Narration) {
                arrayList.add(segmentO);
            }
            i16++;
        }
        if (!(!arrayList.isEmpty())) {
            lVar = null;
        }
        if (lVar == null || this.f306202i.a()) {
            return;
        }
        OffsetRange offsetRange = this.f306202i;
        double d16 = offsetRange.f29956a;
        double d17 = offsetRange.f29957b;
        Iterator it = lVar.f15177a.iterator();
        while (it.hasNext()) {
            Segment segment = (Segment) it.next();
            MJTime endTime = storyline.n().getEndTime();
            MJTime mJTimeA = segment.A();
            o.f(mJTimeA, "getPresentationStartTime(...)");
            o.d(endTime);
            MJTime mJTimeB = v.b(mJTimeA, endTime);
            MJTime endTime2 = segment.B().getEndTime();
            o.f(endTime2, "getEndTime(...)");
            OffsetRange offsetRangeB = this.f306212s.pixelOffsetRangeForTimeRange(new MJTimeRange(mJTimeB, v.b(endTime2, endTime).sub(mJTimeB))).b();
            Rect rectA = b.a(offsetRangeB.f29956a, d16, offsetRangeB.f29957b, d17);
            Map map = this.f306207n;
            MJID mjid = segment.f29972a;
            o.f(mjid, "getSegmentID(...)");
            map.put(mjid, rectA);
        }
    }

    public final Rect d(MJID segmentID) {
        Rect rect;
        o.g(segmentID, "segmentID");
        Map map = this.f306207n;
        return (map.containsKey(segmentID) && (rect = (Rect) ((LinkedHashMap) map).get(segmentID)) != null) ? rect : new Rect(0, 0, 0, 0);
    }

    public final boolean e() {
        return this.f306194a.f29855a.p() == 0;
    }
}
