package com.tencent.mm.mj_publisher.finder.movie_composing.panel.text.timeline;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.maas.base.MJID;
import com.tencent.maas.moviecomposing.layout.OffsetRange;
import com.tencent.mm.mj_publisher.finder.widgets.timelineview.BaseTimelineView;
import hq0.c;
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
import sr0.x;
import sr0.x2;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010%\u001a\u00020$\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010&\u0012\b\b\u0002\u0010(\u001a\u00020\u0017\u00a2\u0006\u0004\b)\u0010*R\u001a\u0010\u0007\u001a\u00020\u00028\u0016X\u0096D\u00a2\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\u00020\u00028\u0016X\u0096D\u00a2\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001a\u0010\r\u001a\u00020\u00028\u0016X\u0096D\u00a2\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001a\u0010\u0010\u001a\u00020\u00028\u0016X\u0096D\u00a2\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006R\u001a\u0010\u0016\u001a\u00020\u00118\u0016X\u0096\u0004\u00a2\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001c\u001a\u00020\u00178FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR(\u0010#\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d8B@BX\u0082\u000e\u00a2\u0006\f\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"\u00a8\u0006+"}, d2 = {"Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/text/timeline/CaptionTimelineView;", "Lcom/tencent/mm/mj_publisher/finder/widgets/timelineview/BaseTimelineView;", "", "y", "Z", "getEnableTapSelectSegment", "()Z", "enableTapSelectSegment", "z", "getEnableLongPressSelectSegment", "enableLongPressSelectSegment", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "getEnableScale", "enableScale", "B", "getProhibitSelectStorylineSegment", "prohibitSelectStorylineSegment", "Lmq0/i;", "C", "Lmq0/i;", "getTimelineLayoutType", "()Lmq0/i;", "timelineLayoutType", "", "D", "Loh5/g;", "getGapWidth", "()I", "gapWidth", "Ljp0/h;", "value", "getAdapter", "()Ljp0/h;", "setAdapter", "(Ljp0/h;)V", "adapter", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-mj-template_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class CaptionTimelineView extends BaseTimelineView {
    public static final /* synthetic */ int E = 0;

    /* renamed from: A, reason: from kotlin metadata */
    public final boolean enableScale;

    /* renamed from: B, reason: from kotlin metadata */
    public final boolean prohibitSelectStorylineSegment;

    /* renamed from: C, reason: from kotlin metadata */
    public final i timelineLayoutType;

    /* renamed from: D, reason: from kotlin metadata */
    public final g gapWidth;

    /* renamed from: y, reason: collision with root package name and from kotlin metadata */
    public final boolean enableTapSelectSegment;

    /* renamed from: z, reason: collision with root package name and from kotlin metadata */
    public final boolean enableLongPressSelectSegment;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CaptionTimelineView(Context context, AttributeSet attributeSet) {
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
        h adapter = getAdapter();
        if (adapter != null) {
            adapter.f281664n = new c(this);
        }
        return getAdapter() != null;
    }

    @Override // com.tencent.mm.mj_publisher.finder.widgets.timelineview.BaseTimelineView
    public void d() {
        q mainItemDecoration = getMainItemDecoration();
        if (mainItemDecoration != null) {
            Context context = getContext();
            o.f(context, "getContext(...)");
            Context context2 = getContext();
            o.f(context2, "getContext(...)");
            mainItemDecoration.p(c0.i(new x(context), new x2(context2)));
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
    public boolean getEnableLongPressSelectSegment() {
        return this.enableLongPressSelectSegment;
    }

    @Override // com.tencent.mm.mj_publisher.finder.widgets.timelineview.BaseTimelineView
    public boolean getEnableScale() {
        return this.enableScale;
    }

    @Override // com.tencent.mm.mj_publisher.finder.widgets.timelineview.BaseTimelineView
    public boolean getEnableTapSelectSegment() {
        return this.enableTapSelectSegment;
    }

    public final int getGapWidth() {
        return ((Number) ((n) this.gapWidth).getValue()).intValue();
    }

    @Override // com.tencent.mm.mj_publisher.finder.widgets.timelineview.BaseTimelineView
    public boolean getProhibitSelectStorylineSegment() {
        return this.prohibitSelectStorylineSegment;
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

    /* JADX WARN: Removed duplicated region for block: B:59:0x00c9  */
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
            if (r3 == 0) goto Ld7
            pq0.r r3 = r3.n()
            if (r3 != 0) goto L36
            goto Ld7
        L36:
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L3e
            goto Ld0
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
            int[] r0 = hq0.a.f264332a
            int r11 = r11.ordinal()
            r11 = r0[r11]
        L5e:
            bg.m r0 = bg.m.Caption
            bg.m r1 = r3.f329849c
            com.tencent.maas.base.MJID r4 = r3.f329848b
            r5 = 0
            r7 = 0
            r8 = 2
            r9 = 1
            if (r11 == r9) goto L90
            if (r11 == r8) goto L73
            if (r1 != r0) goto Ld0
            r2.g(r4)
            goto Ld0
        L73:
            if (r1 == r0) goto L76
            goto L8c
        L76:
            android.graphics.Rect r11 = r2.b(r4, r7)
            int r11 = r11.left
            int r0 = r2.f306232n
            int r11 = r11 - r0
            double r0 = r2.f306224f
            double r7 = (double) r11
            double r0 = r0 + r7
            int r11 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r11 >= 0) goto L88
            goto L89
        L88:
            r5 = r0
        L89:
            r10.m(r5)
        L8c:
            r2.g(r4)
            goto Ld0
        L90:
            boolean r11 = r3 instanceof pq0.f
            if (r11 != 0) goto L95
            goto Lcd
        L95:
            if (r1 == r0) goto L98
            goto Lcd
        L98:
            android.graphics.Rect r11 = r2.b(r4, r7)
            pq0.f r3 = (pq0.f) r3
            lq0.a r0 = r3.f329814j
            int r0 = r0.ordinal()
            if (r0 == r9) goto Lb0
            if (r0 == r8) goto La9
            goto Lb8
        La9:
            int r0 = r11.width()
            int r1 = r2.f306231m
            goto Lb6
        Lb0:
            int r0 = r2.f306231m
            int r1 = r11.width()
        Lb6:
            int r7 = r0 - r1
        Lb8:
            lq0.a r0 = r3.f329814j
            java.util.Objects.toString(r0)
            r11.width()
            double r0 = r2.f306224f
            double r7 = (double) r7
            double r0 = r0 + r7
            int r11 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r11 >= 0) goto Lc9
            goto Lca
        Lc9:
            r5 = r0
        Lca:
            r10.m(r5)
        Lcd:
            r2.g(r4)
        Ld0:
            androidx.recyclerview.widget.RecyclerView r11 = r10.getRecyclerView()
            r11.invalidate()
        Ld7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.mj_publisher.finder.movie_composing.panel.text.timeline.CaptionTimelineView.n(nq0.c):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CaptionTimelineView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.enableTapSelectSegment = true;
        this.enableLongPressSelectSegment = true;
        this.enableScale = true;
        this.prohibitSelectStorylineSegment = true;
        this.timelineLayoutType = i.f306237h;
        this.gapWidth = oh5.h.a(new hq0.b(context));
    }
}
