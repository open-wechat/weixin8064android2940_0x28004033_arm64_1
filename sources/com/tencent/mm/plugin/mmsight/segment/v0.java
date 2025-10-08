package com.tencent.mm.plugin.mmsight.segment;

import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t2;
import com.tencent.maas.model.time.MJTime;
import com.tencent.mm.R;
import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;
import com.tencent.mm.plugin.vlog.ui.thumb.SegmentClipThumbSeekBarContainer;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import ls0.l7;

/* loaded from: classes6.dex */
public final class v0 extends t2 {

    /* renamed from: d, reason: collision with root package name */
    public boolean f140290d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SegmentClipRecyclerThumbBarView f140291e;

    public v0(SegmentClipRecyclerThumbBarView segmentClipRecyclerThumbBarView) {
        this.f140291e = segmentClipRecyclerThumbBarView;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        SegmentClipThumbSeekBarContainer segmentClipThumbSeekBarContainer;
        jb0.y yVar;
        jb0.x behaviorHolder;
        int iD;
        ms0.h hVar;
        List list;
        SegmentClipThumbSeekBarContainer segmentClipThumbSeekBarContainer2;
        jb0.y yVar2;
        jb0.x behaviorHolder2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mmsight/segment/SegmentClipRecyclerThumbBarView$frameRecyclerScrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        SegmentClipRecyclerThumbBarView segmentClipRecyclerThumbBarView = this.f140291e;
        if (i16 != 0) {
            if (i16 == 1) {
                this.f140290d = true;
                e eVar = segmentClipRecyclerThumbBarView.f140113o;
                if (eVar != null) {
                    boolean z16 = segmentClipRecyclerThumbBarView.a() > segmentClipRecyclerThumbBarView.f140105d;
                    cc4.p0 p0Var = (cc4.p0) eVar;
                    m2.j("MicroMsg.SegmentClip.MediaThumbSeekBarView", "onDown: " + z16, null);
                    if (z16 && (yVar2 = (segmentClipThumbSeekBarContainer2 = p0Var.f22887a).f165995g) != null && (behaviorHolder2 = segmentClipThumbSeekBarContainer2.getBehaviorHolder()) != null) {
                        os0.v vVar = (os0.v) behaviorHolder2;
                        if (vVar.b(yVar2)) {
                            m2.j("MicroMsg.MJSegmentClipBehaviorHolder", "onSegmentClipUpdateReady: stopPlay", null);
                            MaasSdkUIC maasSdkUIC = vVar.f322060g;
                            kotlinx.coroutines.l.d(maasSdkUIC.getMainScope(), null, null, new os0.t(maasSdkUIC, null), 3, null);
                        }
                    }
                }
            }
        } else if (this.f140290d) {
            this.f140290d = false;
            e eVar2 = segmentClipRecyclerThumbBarView.f140113o;
            if (eVar2 != null) {
                boolean z17 = segmentClipRecyclerThumbBarView.a() > segmentClipRecyclerThumbBarView.f140105d;
                cc4.p0 p0Var2 = (cc4.p0) eVar2;
                m2.j("MicroMsg.SegmentClip.MediaThumbSeekBarView", "onUp: " + z17, null);
                if (z17 && (yVar = (segmentClipThumbSeekBarContainer = p0Var2.f22887a).f165995g) != null && (behaviorHolder = segmentClipThumbSeekBarContainer.getBehaviorHolder()) != null) {
                    os0.v vVar2 = (os0.v) behaviorHolder;
                    if (vVar2.b(yVar) && (iD = vVar2.d(yVar)) >= 0 && (hVar = ms0.j.f306504l) != null && (list = hVar.f306490d) != null) {
                        if (!(list.indexOf(Integer.valueOf(iD)) >= 0)) {
                            list.add(Integer.valueOf(iD));
                        }
                    }
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/mmsight/segment/SegmentClipRecyclerThumbBarView$frameRecyclerScrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        SegmentClipThumbSeekBarContainer segmentClipThumbSeekBarContainer;
        jb0.y yVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mmsight/segment/SegmentClipRecyclerThumbBarView$frameRecyclerScrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        if (i16 != 0) {
            SegmentClipRecyclerThumbBarView segmentClipRecyclerThumbBarView = this.f140291e;
            if (segmentClipRecyclerThumbBarView.a() > segmentClipRecyclerThumbBarView.f140105d) {
                int iComputeHorizontalScrollRange = recyclerView.computeHorizontalScrollRange();
                double dComputeHorizontalScrollOffset = iComputeHorizontalScrollRange <= 0 ? 0.0d : recyclerView.computeHorizontalScrollOffset() / iComputeHorizontalScrollRange;
                double d16 = (segmentClipRecyclerThumbBarView.f140109h * dComputeHorizontalScrollOffset) / 1000;
                SegmentClipTimeCursorView segmentClipTimeCursorView = segmentClipRecyclerThumbBarView.f140116r;
                Object obj = null;
                if (segmentClipTimeCursorView != null) {
                    q2 q2Var = segmentClipTimeCursorView.f140125d;
                    if (q2Var != null) {
                        o2.a(q2Var, null, 1, null);
                    }
                    segmentClipTimeCursorView.setVisibility(0);
                    double dPow = Math.pow(10.0d, 1);
                    String str = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(Math.rint(d16 * dPow) / dPow)}, 1));
                    kotlin.jvm.internal.o.f(str, "format(...)");
                    String string = segmentClipTimeCursorView.getContext().getString(R.string.ief);
                    kotlin.jvm.internal.o.f(string, "getString(...)");
                    String str2 = String.format(string, Arrays.copyOf(new Object[]{str}, 1));
                    kotlin.jvm.internal.o.f(str2, "format(...)");
                    TextView textView = segmentClipTimeCursorView.f140128g;
                    if (textView != null) {
                        textView.setText(str2);
                    }
                    segmentClipTimeCursorView.f140125d = kotlinx.coroutines.l.d(us4.m.a(segmentClipTimeCursorView), null, null, new f1(segmentClipTimeCursorView, null), 3, null);
                }
                e eVar = segmentClipRecyclerThumbBarView.f140113o;
                if (eVar != null && (yVar = (segmentClipThumbSeekBarContainer = ((cc4.p0) eVar).f22887a).f165995g) != null) {
                    yVar.f279028f = yVar.f279026d * dComputeHorizontalScrollOffset;
                    jb0.x behaviorHolder = segmentClipThumbSeekBarContainer.getBehaviorHolder();
                    if (behaviorHolder != null) {
                        os0.v vVar = (os0.v) behaviorHolder;
                        if (vVar.b(yVar)) {
                            Iterator it = vVar.f322056c.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                Object next = it.next();
                                if (kotlin.jvm.internal.o.b(((com.tencent.maas.instamovie.a) next).f29615a, yVar.f279023a)) {
                                    obj = next;
                                    break;
                                }
                            }
                            com.tencent.maas.instamovie.a aVar = (com.tencent.maas.instamovie.a) obj;
                            if (aVar != null) {
                                MJTime mJTimeFromMilliseconds = MJTime.fromMilliseconds((long) yVar.f279028f);
                                l7 l7Var = vVar.f322060g.f65677d;
                                if (l7Var != null) {
                                    String str3 = aVar.f29615a;
                                    kotlin.jvm.internal.o.f(str3, "getId(...)");
                                    kotlin.jvm.internal.o.d(mJTimeFromMilliseconds);
                                    l7Var.f299793a.skimToSegment(str3, mJTimeFromMilliseconds);
                                }
                            }
                        }
                    }
                }
                segmentClipRecyclerThumbBarView.getMediaItemStartTimeMsPositionMap().put(segmentClipRecyclerThumbBarView.f140107f, Double.valueOf(segmentClipRecyclerThumbBarView.f140109h * dComputeHorizontalScrollOffset));
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/mmsight/segment/SegmentClipRecyclerThumbBarView$frameRecyclerScrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
