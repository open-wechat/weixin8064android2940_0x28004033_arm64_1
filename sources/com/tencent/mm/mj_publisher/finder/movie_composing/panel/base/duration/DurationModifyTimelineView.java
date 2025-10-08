package com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.duration;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.maas.base.MJID;
import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.moviecomposing.layout.OffsetRange;
import com.tencent.mm.mj_publisher.finder.widgets.timelineview.BaseTimelineView;
import di5.l;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import jp0.f;
import jp0.h;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import mq0.b;
import mq0.i;
import oh5.g;
import oh5.n;
import ph5.c0;
import pq0.a0;
import rr0.q;
import sr0.a3;
import sr0.l1;
import sr0.u1;
import sr0.x2;
import sr0.y;
import uo0.g0;
import uo0.i0;
import uo0.j0;
import uo0.m0;
import uo0.n0;

@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001)B'\b\u0007\u0012\u0006\u0010M\u001a\u00020L\u0012\n\b\u0002\u0010O\u001a\u0004\u0018\u00010N\u0012\b\b\u0002\u0010P\u001a\u00020@\u00a2\u0006\u0004\bQ\u0010RJ\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0000\u00a2\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\r\u001a\u00020\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0000\u00a2\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0014\u001a\u00020\u00042\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eH\u0000\u00a2\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u001a\u001a\u00020\u00158\u0016X\u0096\u0004\u00a2\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001f\u001a\u00020\u00108\u0016X\u0096D\u00a2\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\"\u001a\u00020\u00108\u0016X\u0096D\u00a2\u0006\f\n\u0004\b \u0010\u001c\u001a\u0004\b!\u0010\u001eR\u001a\u0010%\u001a\u00020\u00108\u0016X\u0096D\u00a2\u0006\f\n\u0004\b#\u0010\u001c\u001a\u0004\b$\u0010\u001eR\u001a\u0010(\u001a\u00020\u00108\u0016X\u0096D\u00a2\u0006\f\n\u0004\b&\u0010\u001c\u001a\u0004\b'\u0010\u001eR$\u0010/\u001a\u00020)2\u0006\u0010*\u001a\u00020)8\u0006@BX\u0086\u000e\u00a2\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u001b\u00105\u001a\u0002008BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u001b\u0010:\u001a\u0002068BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b7\u00102\u001a\u0004\b8\u00109R\u001b\u0010?\u001a\u00020;8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b<\u00102\u001a\u0004\b=\u0010>R\u001b\u0010D\u001a\u00020@8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bA\u00102\u001a\u0004\bB\u0010CR(\u0010K\u001a\u0004\u0018\u00010E2\b\u0010F\u001a\u0004\u0018\u00010E8B@BX\u0082\u000e\u00a2\u0006\f\u001a\u0004\bG\u0010H\"\u0004\bI\u0010J\u00a8\u0006S"}, d2 = {"Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/base/duration/DurationModifyTimelineView;", "Lcom/tencent/mm/mj_publisher/finder/widgets/timelineview/BaseTimelineView;", "Lcom/tencent/maas/base/MJID;", "segmentID", "Loh5/f0;", "setSegmentID$plugin_mj_template_release", "(Lcom/tencent/maas/base/MJID;)V", "setSegmentID", "", "Lcom/tencent/maas/model/time/MJTime;", "additionalSnapTimeList", "setAdditionalSnapTimeList$plugin_mj_template_release", "(Ljava/util/List;)V", "setAdditionalSnapTimeList", "Lkotlin/Function1;", "Lpq0/j0;", "", "checker", "setTransitionShadowedChecker$plugin_mj_template_release", "(Ldi5/l;)V", "setTransitionShadowedChecker", "Lmq0/i;", "y", "Lmq0/i;", "getTimelineLayoutType", "()Lmq0/i;", "timelineLayoutType", "z", "Z", "getEnableScale", "()Z", "enableScale", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "getEnableLongPressSelectSegment", "enableLongPressSelectSegment", "B", "getDisplayTransition", "displayTransition", "C", "getProhibitSelectStorylineSegment", "prohibitSelectStorylineSegment", "Luo0/g0;", "<set-?>", "D", "Luo0/g0;", "getState", "()Luo0/g0;", "state", "Lsr0/l1;", "F", "Loh5/g;", "getDurationModifyDrawer", "()Lsr0/l1;", "durationModifyDrawer", "Lsr0/y;", "G", "getMiddleLineDrawer", "()Lsr0/y;", "middleLineDrawer", "Lsr0/u1;", "H", "getSnapDrawer", "()Lsr0/u1;", "snapDrawer", "", "I", "getGapWidth", "()I", "gapWidth", "Ljp0/h;", "value", "getAdapter", "()Ljp0/h;", "setAdapter", "(Ljp0/h;)V", "adapter", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-mj-template_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class DurationModifyTimelineView extends BaseTimelineView {

    /* renamed from: J */
    public static final /* synthetic */ int f65149J = 0;

    /* renamed from: A */
    public final boolean enableLongPressSelectSegment;

    /* renamed from: B, reason: from kotlin metadata */
    public final boolean displayTransition;

    /* renamed from: C, reason: from kotlin metadata */
    public final boolean prohibitSelectStorylineSegment;

    /* renamed from: D, reason: from kotlin metadata */
    public g0 state;
    public final a3 E;

    /* renamed from: F, reason: from kotlin metadata */
    public final g durationModifyDrawer;

    /* renamed from: G, reason: from kotlin metadata */
    public final g middleLineDrawer;

    /* renamed from: H, reason: from kotlin metadata */
    public final g snapDrawer;

    /* renamed from: I, reason: from kotlin metadata */
    public final g gapWidth;

    /* renamed from: y, reason: from kotlin metadata */
    public final i timelineLayoutType;

    /* renamed from: z, reason: from kotlin metadata */
    public final boolean enableScale;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DurationModifyTimelineView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    private final h getAdapter() {
        c2 adapter = getRecyclerView().getAdapter();
        if (adapter instanceof h) {
            return (h) adapter;
        }
        return null;
    }

    private final l1 getDurationModifyDrawer() {
        return (l1) ((n) this.durationModifyDrawer).getValue();
    }

    private final int getGapWidth() {
        return ((Number) ((n) this.gapWidth).getValue()).intValue();
    }

    private final y getMiddleLineDrawer() {
        return (y) ((n) this.middleLineDrawer).getValue();
    }

    private final u1 getSnapDrawer() {
        return (u1) ((n) this.snapDrawer).getValue();
    }

    private final void setAdapter(h hVar) {
        getRecyclerView().setAdapter(hVar);
    }

    @Override // com.tencent.mm.mj_publisher.finder.widgets.timelineview.BaseTimelineView
    public void a() {
        mq0.h timelineLayoutCalc = getTimelineLayoutCalc();
        if (timelineLayoutCalc != null) {
            timelineLayoutCalc.a();
        }
        h adapter = getAdapter();
        if (adapter != null) {
            adapter.v(null);
        }
        getRecyclerView().invalidate();
    }

    @Override // com.tencent.mm.mj_publisher.finder.widgets.timelineview.BaseTimelineView
    public boolean c(a0 timelineVM, x0 mainScope) {
        o.g(timelineVM, "timelineVM");
        o.g(mainScope, "mainScope");
        mq0.h timelineLayoutCalc = getTimelineLayoutCalc();
        if (timelineLayoutCalc == null) {
            return false;
        }
        setAdapter(new h(timelineVM, timelineLayoutCalc, getThumbnailProviderManager(), getGapWidth(), false, mainScope, 16, null));
        return getAdapter() != null;
    }

    @Override // com.tencent.mm.mj_publisher.finder.widgets.timelineview.BaseTimelineView
    public void d() {
        q mainItemDecoration = getMainItemDecoration();
        if (mainItemDecoration != null) {
            Context context = getContext();
            o.f(context, "getContext(...)");
            mainItemDecoration.p(c0.i(this.E, getDurationModifyDrawer(), getSnapDrawer(), getMiddleLineDrawer(), new x2(context)));
        }
        q mainItemDecoration2 = getMainItemDecoration();
        if (mainItemDecoration2 != null) {
            mainItemDecoration2.S = true;
        }
    }

    @Override // com.tencent.mm.mj_publisher.finder.widgets.timelineview.BaseTimelineView
    public void e(MJID segmentID) {
        int iW;
        int iY;
        o.g(segmentID, "segmentID");
        RecyclerView.LayoutManager layoutManager = getRecyclerView().getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager == null || (iW = linearLayoutManager.w()) > (iY = linearLayoutManager.y())) {
            return;
        }
        while (true) {
            h3 h3VarO0 = getRecyclerView().o0(iW);
            f fVar = h3VarO0 instanceof f ? (f) h3VarO0 : null;
            if (fVar != null && o.b(fVar.f281654e, segmentID)) {
                fVar.i(getScrolledX());
            }
            if (iW == iY) {
                return;
            } else {
                iW++;
            }
        }
    }

    @Override // com.tencent.mm.mj_publisher.finder.widgets.timelineview.BaseTimelineView
    public void f(MJID segmentID, OffsetRange offsetRange) {
        int iW;
        int iY;
        o.g(segmentID, "segmentID");
        o.g(offsetRange, "offsetRange");
        super.f(segmentID, offsetRange);
        RecyclerView.LayoutManager layoutManager = getRecyclerView().getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager == null || (iW = linearLayoutManager.w()) > (iY = linearLayoutManager.y())) {
            return;
        }
        while (true) {
            h3 h3VarO0 = getRecyclerView().o0(iW);
            f fVar = h3VarO0 instanceof f ? (f) h3VarO0 : null;
            if (fVar != null && o.b(fVar.f281654e, segmentID)) {
                fVar.j(getScrolledX(), offsetRange);
            }
            if (iW == iY) {
                return;
            } else {
                iW++;
            }
        }
    }

    @Override // com.tencent.mm.mj_publisher.finder.widgets.timelineview.BaseTimelineView
    public boolean getDisplayTransition() {
        return this.displayTransition;
    }

    @Override // com.tencent.mm.mj_publisher.finder.widgets.timelineview.BaseTimelineView
    public boolean getEnableLongPressSelectSegment() {
        return this.enableLongPressSelectSegment;
    }

    @Override // com.tencent.mm.mj_publisher.finder.widgets.timelineview.BaseTimelineView
    public boolean getEnableScale() {
        return this.enableScale;
    }

    @Override // com.tencent.mm.mj_publisher.finder.widgets.timelineview.BaseTimelineView
    public boolean getProhibitSelectStorylineSegment() {
        return this.prohibitSelectStorylineSegment;
    }

    public final g0 getState() {
        return this.state;
    }

    @Override // com.tencent.mm.mj_publisher.finder.widgets.timelineview.BaseTimelineView
    public i getTimelineLayoutType() {
        return this.timelineLayoutType;
    }

    @Override // com.tencent.mm.mj_publisher.finder.widgets.timelineview.BaseTimelineView
    public void j() {
        MJID mjid;
        RecyclerView.LayoutManager layoutManager = getRecyclerView().getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager == null) {
            return;
        }
        int iW = linearLayoutManager.w();
        int iY = linearLayoutManager.y();
        Rect rectB = b.b((int) getScrolledX(), 0, getScreenWidth(), getHeight());
        if (iW > iY) {
            return;
        }
        while (true) {
            h3 h3VarO0 = getRecyclerView().o0(iW);
            f fVar = h3VarO0 instanceof f ? (f) h3VarO0 : null;
            if (fVar != null && (mjid = fVar.f281654e) != null) {
                if (getGestureDetector().f339209c == qr0.n.f339203d) {
                    getThumbnailProviderManager().e(mjid, rectB);
                }
                fVar.i(getScrolledX());
            }
            if (iW == iY) {
                return;
            } else {
                iW++;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x00c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void n(nq0.c r11) {
        /*
            r10 = this;
            java.lang.String r0 = "mutationInfo"
            kotlin.jvm.internal.o.g(r11, r0)
            nq0.d r0 = nq0.d.f313321f
            java.util.EnumSet r1 = r11.f313314d
            boolean r2 = r1.contains(r0)
            if (r2 == 0) goto L21
            mq0.h r2 = r10.getTimelineLayoutCalc()
            if (r2 == 0) goto L18
            r2.a()
        L18:
            jp0.h r2 = r10.getAdapter()
            if (r2 == 0) goto L21
            r2.v(r11)
        L21:
            mq0.h r2 = r10.getTimelineLayoutCalc()
            if (r2 != 0) goto L28
            return
        L28:
            pq0.a0 r3 = r10.getTimelineVM()
            if (r3 == 0) goto Lce
            pq0.r r3 = r3.n()
            if (r3 != 0) goto L36
            goto Lce
        L36:
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L3e
            goto Lc7
        L3e:
            mq0.h r0 = r10.getTimelineLayoutCalc()
            if (r0 == 0) goto L47
            r0.a()
        L47:
            jp0.h r0 = r10.getAdapter()
            if (r0 == 0) goto L50
            r0.v(r11)
        L50:
            nq0.e r11 = r11.f313315e
            if (r11 != 0) goto L56
            r11 = -1
            goto L5e
        L56:
            int[] r0 = uo0.h0.f374581a
            int r11 = r11.ordinal()
            r11 = r0[r11]
        L5e:
            com.tencent.maas.base.MJID r0 = r3.f329848b
            r4 = 0
            r1 = 0
            r6 = 2
            r7 = 1
            if (r11 == r7) goto L8b
            if (r11 == r6) goto L71
            boolean r11 = r3 instanceof pq0.f
            if (r11 == 0) goto Lc7
            r2.g(r0)
            goto Lc7
        L71:
            android.graphics.Rect r11 = r2.b(r0, r1)
            int r11 = r11.left
            int r1 = r2.f306232n
            int r11 = r11 - r1
            double r6 = r2.f306224f
            double r8 = (double) r11
            double r6 = r6 + r8
            int r11 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r11 >= 0) goto L83
            goto L84
        L83:
            r4 = r6
        L84:
            r10.m(r4)
            r2.g(r0)
            goto Lc7
        L8b:
            boolean r11 = r3 instanceof pq0.f
            if (r11 != 0) goto L90
            goto Lc4
        L90:
            android.graphics.Rect r11 = r2.b(r0, r1)
            pq0.f r3 = (pq0.f) r3
            lq0.a r8 = r3.f329814j
            int r8 = r8.ordinal()
            if (r8 == r7) goto La8
            if (r8 == r6) goto La1
            goto Laf
        La1:
            int r1 = r11.width()
            int r6 = r2.f306231m
            goto Lae
        La8:
            int r1 = r2.f306231m
            int r6 = r11.width()
        Lae:
            int r1 = r1 - r6
        Laf:
            lq0.a r3 = r3.f329814j
            java.util.Objects.toString(r3)
            r11.width()
            double r6 = r2.f306224f
            double r8 = (double) r1
            double r6 = r6 + r8
            int r11 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r11 >= 0) goto Lc0
            goto Lc1
        Lc0:
            r4 = r6
        Lc1:
            r10.m(r4)
        Lc4:
            r2.g(r0)
        Lc7:
            androidx.recyclerview.widget.RecyclerView r11 = r10.getRecyclerView()
            r11.invalidate()
        Lce:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.duration.DurationModifyTimelineView.n(nq0.c):void");
    }

    public final void o() {
        getDurationModifyDrawer().f358119q = true;
    }

    public final void p() {
        getDurationModifyDrawer().f358119q = false;
    }

    public final void setAdditionalSnapTimeList$plugin_mj_template_release(List<? extends MJTime> additionalSnapTimeList) {
        o.g(additionalSnapTimeList, "additionalSnapTimeList");
        q mainItemDecoration = getMainItemDecoration();
        if (mainItemDecoration != null) {
            ArrayList arrayList = (ArrayList) mainItemDecoration.f348696z;
            arrayList.clear();
            arrayList.addAll(additionalSnapTimeList);
        }
        u1 snapDrawer = getSnapDrawer();
        snapDrawer.getClass();
        Set set = snapDrawer.f358217c;
        set.clear();
        set.addAll(additionalSnapTimeList);
        BaseTimelineView.i(this, false, 1, null);
    }

    public final void setSegmentID$plugin_mj_template_release(MJID segmentID) {
        o.g(segmentID, "segmentID");
        l1 durationModifyDrawer = getDurationModifyDrawer();
        durationModifyDrawer.getClass();
        durationModifyDrawer.f358103a = segmentID;
        u1 snapDrawer = getSnapDrawer();
        snapDrawer.getClass();
        snapDrawer.f358215a = segmentID;
        BaseTimelineView.i(this, false, 1, null);
    }

    public final void setTransitionShadowedChecker$plugin_mj_template_release(l checker) {
        o.g(checker, "checker");
        a3 a3Var = this.E;
        a3Var.getClass();
        a3Var.f358027r = checker;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DurationModifyTimelineView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.timelineLayoutType = i.f306235f;
        this.enableScale = true;
        this.enableLongPressSelectSegment = true;
        this.displayTransition = true;
        this.prohibitSelectStorylineSegment = true;
        this.state = g0.f374574d;
        this.E = new a3(context, false);
        this.durationModifyDrawer = oh5.h.a(new i0(context));
        this.middleLineDrawer = oh5.h.a(new m0(context, this));
        this.snapDrawer = oh5.h.a(new n0(context));
        this.gapWidth = oh5.h.a(new j0(context));
    }
}
