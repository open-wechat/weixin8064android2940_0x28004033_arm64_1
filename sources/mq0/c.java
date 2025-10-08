package mq0;

import android.graphics.Rect;
import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.model.time.MJTimeRange;
import com.tencent.maas.moviecomposing.layout.OffsetRange;
import com.tencent.maas.moviecomposing.layout.SegmentSequenceTimeOffsetMapper;
import com.tencent.maas.moviecomposing.layout.SegmentTimeOffsetMapper;
import com.tencent.mm.mj_publisher.finder.widgets.timelineview.BaseTimelineView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.SortedSet;
import java.util.TreeSet;
import js4.m;
import kotlin.jvm.internal.o;
import ph5.z;
import pq0.r;
import pq0.v;

/* loaded from: classes12.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final BaseTimelineView f306181a;

    /* renamed from: b, reason: collision with root package name */
    public final Rect f306182b;

    /* renamed from: c, reason: collision with root package name */
    public final int f306183c;

    /* renamed from: d, reason: collision with root package name */
    public final SegmentSequenceTimeOffsetMapper f306184d;

    /* renamed from: e, reason: collision with root package name */
    public final SortedSet f306185e;

    /* renamed from: f, reason: collision with root package name */
    public final pq0.f f306186f;

    /* renamed from: g, reason: collision with root package name */
    public final SegmentTimeOffsetMapper f306187g;

    /* renamed from: h, reason: collision with root package name */
    public final int f306188h;

    /* renamed from: i, reason: collision with root package name */
    public final OffsetRange f306189i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f306190j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f306191k;

    public c(BaseTimelineView timelineView, v storylineVM, pq0.f segmentVM, Rect originSegmentFrame, int i16, SegmentSequenceTimeOffsetMapper timeOffsetMapper, SegmentTimeOffsetMapper segmentTimeOffsetMapper, List list) {
        o.g(timelineView, "timelineView");
        o.g(storylineVM, "storylineVM");
        o.g(segmentVM, "segmentVM");
        o.g(originSegmentFrame, "originSegmentFrame");
        o.g(timeOffsetMapper, "timeOffsetMapper");
        o.g(segmentTimeOffsetMapper, "segmentTimeOffsetMapper");
        this.f306181a = timelineView;
        this.f306182b = originSegmentFrame;
        this.f306183c = i16;
        this.f306184d = timeOffsetMapper;
        TreeSet treeSet = new TreeSet(new a());
        z.p0(new MJTime[0], treeSet);
        this.f306185e = treeSet;
        this.f306186f = segmentVM;
        this.f306187g = segmentTimeOffsetMapper;
        this.f306188h = (int) (m.a(a3.f181960a).getDisplayMetrics().density * 5);
        OffsetRange offsetRangePixelOffsetRangeForTimeRange = timeOffsetMapper.pixelOffsetRangeForTimeRange(segmentVM.i());
        o.f(offsetRangePixelOffsetRangeForTimeRange, "pixelOffsetRangeForTimeRange(...)");
        this.f306189i = offsetRangePixelOffsetRangeForTimeRange;
        Iterator it = ((ArrayList) storylineVM.f329857e).iterator();
        while (it.hasNext()) {
            MJTimeRange mJTimeRangeI = ((r) it.next()).i();
            ((TreeSet) this.f306185e).add(mJTimeRangeI.getStartTime());
            ((TreeSet) this.f306185e).add(mJTimeRangeI.getEndTime());
        }
        if (list != null) {
            ((TreeSet) this.f306185e).addAll(list);
        }
        this.f306187g.rebuildWithTimeRange(segmentTimeOffsetMapper.getTimeRange(), segmentTimeOffsetMapper.getPixelOffsetRange());
    }

    public final MJTime a(double d16) {
        Object next;
        SegmentSequenceTimeOffsetMapper segmentSequenceTimeOffsetMapper = this.f306184d;
        MJTime mJTimeTimeForPixelOffset = segmentSequenceTimeOffsetMapper.timeForPixelOffset(d16);
        TreeSet treeSet = (TreeSet) this.f306185e;
        Iterator it = treeSet.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            MJTime mJTime = (MJTime) next;
            o.d(mJTime);
            o.d(mJTimeTimeForPixelOffset);
            if (mJTime.compare(mJTimeTimeForPixelOffset) >= 0) {
                break;
            }
        }
        MJTime mJTime2 = (MJTime) next;
        if (mJTime2 == null) {
            mJTime2 = MJTime.InvalidTime;
        }
        Object obj = null;
        for (Object obj2 : treeSet) {
            MJTime mJTime3 = (MJTime) obj2;
            o.d(mJTime3);
            o.d(mJTimeTimeForPixelOffset);
            if (mJTime3.compare(mJTimeTimeForPixelOffset) <= 0) {
                obj = obj2;
            }
        }
        MJTime mJTime4 = (MJTime) obj;
        if (mJTime4 == null) {
            mJTime4 = MJTime.InvalidTime;
        }
        if (!mJTime2.isValid() || !mJTime4.isValid()) {
            m2.s("SegmentTrimContext", "find snap point. x = " + d16 + ", invalid time", null);
            this.f306190j = false;
            return mJTime2;
        }
        double dPixelOffsetForTime = segmentSequenceTimeOffsetMapper.pixelOffsetForTime(mJTime2);
        double dPixelOffsetForTime2 = segmentSequenceTimeOffsetMapper.pixelOffsetForTime(mJTime4);
        double d17 = dPixelOffsetForTime - d16;
        double d18 = d16 - dPixelOffsetForTime2;
        StringBuilder sb6 = new StringBuilder("try to find a snap point. range = [");
        sb6.append(dPixelOffsetForTime2);
        sb6.append(", ");
        sb6.append(dPixelOffsetForTime);
        sb6.append("], target = ");
        sb6.append(d16);
        sb6.append(", threshold = ");
        int i16 = this.f306188h;
        sb6.append(i16);
        m2.j("SegmentTrimContext", sb6.toString(), null);
        double d19 = i16;
        BaseTimelineView baseTimelineView = this.f306181a;
        if (d17 < d19) {
            if (this.f306190j) {
                return mJTime2;
            }
            o.g(baseTimelineView, "<this>");
            baseTimelineView.performHapticFeedback(0, 2);
            this.f306190j = true;
            return mJTime2;
        }
        if (d18 >= d19) {
            this.f306190j = false;
            MJTime mJTime5 = MJTime.InvalidTime;
            o.d(mJTime5);
            return mJTime5;
        }
        if (!this.f306190j) {
            o.g(baseTimelineView, "<this>");
            baseTimelineView.performHapticFeedback(0, 2);
            this.f306190j = true;
        }
        return mJTime4;
    }
}
