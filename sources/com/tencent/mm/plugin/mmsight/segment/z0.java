package com.tencent.mm.plugin.mmsight.segment;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public final class z0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SegmentClipRecyclerThumbBarView f140314d;

    public z0(SegmentClipRecyclerThumbBarView segmentClipRecyclerThumbBarView) {
        this.f140314d = segmentClipRecyclerThumbBarView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z16;
        boolean z17;
        SegmentClipRecyclerThumbBarView segmentClipRecyclerThumbBarView = this.f140314d;
        RecyclerView recyclerView = segmentClipRecyclerThumbBarView.f140114p;
        kotlin.jvm.internal.o.d(recyclerView);
        int iComputeHorizontalScrollRange = recyclerView.computeHorizontalScrollRange();
        Double dValueOf = segmentClipRecyclerThumbBarView.getMediaItemStartTimeMsPositionMap().get(segmentClipRecyclerThumbBarView.f140107f);
        if (dValueOf == null) {
            dValueOf = Double.valueOf(0.0d);
        }
        double dDoubleValue = dValueOf.doubleValue();
        double d16 = dDoubleValue / segmentClipRecyclerThumbBarView.f140109h;
        double d17 = iComputeHorizontalScrollRange > 0 ? d16 * iComputeHorizontalScrollRange : 0.0d;
        RecyclerView recyclerView2 = segmentClipRecyclerThumbBarView.f140114p;
        RecyclerView.LayoutManager layoutManager = recyclerView2 != null ? recyclerView2.getLayoutManager() : null;
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(-((int) d17)));
            arrayList.add(0);
            Collections.reverse(arrayList);
            z16 = false;
            ie0.a.d(linearLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/mmsight/segment/SegmentClipRecyclerThumbBarView$refreshUIAfterDurationUpdate$1", "run", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            linearLayoutManager.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
            LinearLayoutManager linearLayoutManager2 = linearLayoutManager;
            z17 = true;
            ie0.a.f(linearLayoutManager2, "com/tencent/mm/plugin/mmsight/segment/SegmentClipRecyclerThumbBarView$refreshUIAfterDurationUpdate$1", "run", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        } else {
            z16 = false;
            z17 = true;
        }
        if (segmentClipRecyclerThumbBarView.a() > segmentClipRecyclerThumbBarView.f140105d ? z17 : z16) {
            segmentClipRecyclerThumbBarView.d(z16, "", segmentClipRecyclerThumbBarView.f140119u);
        } else {
            String strR = is4.a.r(segmentClipRecyclerThumbBarView.getContext(), R.string.lrs);
            kotlin.jvm.internal.o.f(strR, "getString(...)");
            segmentClipRecyclerThumbBarView.d(z17, strR, segmentClipRecyclerThumbBarView.f140119u);
        }
        m2.j("MicroMsg.SegmentClip.RecyclerThumbBarView", "startLoad: ScrollOffset=" + d17 + ", scrollRange=" + iComputeHorizontalScrollRange + ", startTimeMsOfSegment=" + dDoubleValue + ", startTimeScrollPercent=" + d16, null);
    }
}
