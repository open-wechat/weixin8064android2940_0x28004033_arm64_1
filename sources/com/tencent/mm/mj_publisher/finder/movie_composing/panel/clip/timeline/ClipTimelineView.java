package com.tencent.mm.mj_publisher.finder.movie_composing.panel.clip.timeline;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import bv4.n0;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.maas.base.MJID;
import com.tencent.maas.moviecomposing.layout.OffsetRange;
import com.tencent.mm.mj_publisher.finder.widgets.timelineview.BaseTimelineView;
import com.tencent.mm.repairer.config.mjpublisher.movie_composing.RepairerConfigMovieComposingTransitionEnable;
import di5.l;
import iw1.e0;
import java.util.EnumSet;
import java.util.List;
import jp0.f;
import jp0.h;
import jp0.k;
import jp0.m;
import js0.m0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import mq0.b;
import mq0.i;
import oh5.g;
import oh5.n;
import oy1.e;
import ph5.c0;
import pq0.a0;
import qr0.t;
import rr0.j;
import rr0.q;
import sr0.a3;
import sr0.p2;
import sr0.x2;
import x3.d;
import zj0.h0;

@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010<\u001a\u00020;\u0012\n\b\u0002\u0010>\u001a\u0004\u0018\u00010=\u0012\b\b\u0002\u0010?\u001a\u00020.\u00a2\u0006\u0004\b@\u0010AJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0006J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0016J\u001a\u0010\u000e\u001a\u00020\u00042\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00040\u000bJ#\u0010\u0014\u001a\u00020\u00042\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000bH\u0000\u00a2\u0006\u0004\b\u0012\u0010\u0013J\u0006\u0010\u0016\u001a\u00020\u0015R\u001a\u0010\u001b\u001a\u00020\u00108\u0016X\u0096D\u00a2\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001e\u001a\u00020\u00108\u0016X\u0096D\u00a2\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\u001aR\u001a\u0010!\u001a\u00020\u00108\u0016X\u0096D\u00a2\u0006\f\n\u0004\b\u001f\u0010\u0018\u001a\u0004\b \u0010\u001aR\u001a\u0010$\u001a\u00020\u00108\u0016X\u0096D\u00a2\u0006\f\n\u0004\b\"\u0010\u0018\u001a\u0004\b#\u0010\u001aR\u001a\u0010'\u001a\u00020\u00108\u0016X\u0096D\u00a2\u0006\f\n\u0004\b%\u0010\u0018\u001a\u0004\b&\u0010\u001aR\u001a\u0010-\u001a\u00020(8\u0016X\u0096\u0004\u00a2\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u001b\u00103\u001a\u00020.8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R(\u0010:\u001a\u0004\u0018\u0001042\b\u00105\u001a\u0004\u0018\u0001048B@BX\u0082\u000e\u00a2\u0006\f\u001a\u0004\b6\u00107\"\u0004\b8\u00109\u00a8\u0006B"}, d2 = {"Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/timeline/ClipTimelineView;", "Lcom/tencent/mm/mj_publisher/finder/widgets/timelineview/BaseTimelineView;", "Lrr0/f;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Loh5/f0;", "setLongPressSegmentListener", "Lrr0/i;", "setTimelineDecorationButtonClickListener", "Lrr0/j;", "timelineItemDecorationTrimListener", "setTimelineItemDecorationTrimListener", "Lkotlin/Function1;", "Lcom/tencent/maas/base/MJID;", "callback", "setTransitionTappedCallback", "Lpq0/j0;", "", "checker", "setTransitionShadowedChecker$plugin_mj_template_release", "(Ldi5/l;)V", "setTransitionShadowedChecker", "", "getButtonScroll", "y", "Z", "getEnableTapSelectSegment", "()Z", "enableTapSelectSegment", "z", "getEnableScale", "enableScale", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "getEnableLongPressSelectSegment", "enableLongPressSelectSegment", "B", "getEnableSnapPlayhead", "enableSnapPlayhead", "C", "getDisplayTransition", "displayTransition", "Lmq0/i;", "D", "Lmq0/i;", "getTimelineLayoutType", "()Lmq0/i;", "timelineLayoutType", "", "J", "Loh5/g;", "getGapWidth", "()I", "gapWidth", "Ljp0/h;", "value", "getAdapter", "()Ljp0/h;", "setAdapter", "(Ljp0/h;)V", "adapter", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-mj-template_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class ClipTimelineView extends BaseTimelineView {
    public static final /* synthetic */ int L = 0;

    /* renamed from: A */
    public final boolean enableLongPressSelectSegment;

    /* renamed from: B, reason: from kotlin metadata */
    public final boolean enableSnapPlayhead;

    /* renamed from: C, reason: from kotlin metadata */
    public final boolean displayTransition;

    /* renamed from: D, reason: from kotlin metadata */
    public final i timelineLayoutType;
    public final a3 E;
    public final p2 F;
    public final List G;
    public final List H;
    public final List I;

    /* renamed from: J, reason: from kotlin metadata */
    public final g gapWidth;
    public j K;

    /* renamed from: y, reason: from kotlin metadata */
    public final boolean enableTapSelectSegment;

    /* renamed from: z, reason: from kotlin metadata */
    public final boolean enableScale;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ClipTimelineView(Context context, AttributeSet attributeSet) {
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
        getRecyclerView().C0();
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
            adapter.f281664n = new k(this);
        }
        return getAdapter() != null;
    }

    @Override // com.tencent.mm.mj_publisher.finder.widgets.timelineview.BaseTimelineView
    public void d() {
        ((m0) ((h0) n0.c(h0.class))).getClass();
        boolean z16 = ((e) ((e0) n0.c(e0.class))).Ta(new RepairerConfigMovieComposingTransitionEnable()) == 1;
        this.F.f358161b = getGapWidth();
        if (z16) {
            q mainItemDecoration = getMainItemDecoration();
            if (mainItemDecoration != null) {
                mainItemDecoration.p(this.G);
            }
        } else {
            q mainItemDecoration2 = getMainItemDecoration();
            if (mainItemDecoration2 != null) {
                mainItemDecoration2.p(this.I);
            }
        }
        q mainItemDecoration3 = getMainItemDecoration();
        if (mainItemDecoration3 != null) {
            mainItemDecoration3.S = true;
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

    public final double getButtonScroll() {
        return getCurrentScrolledX() - (getUiStyle().f306240a.f419668a - getInitTimelineInsets().f419668a);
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
    public boolean getEnableSnapPlayhead() {
        return this.enableSnapPlayhead;
    }

    @Override // com.tencent.mm.mj_publisher.finder.widgets.timelineview.BaseTimelineView
    public boolean getEnableTapSelectSegment() {
        return this.enableTapSelectSegment;
    }

    public final int getGapWidth() {
        return ((Number) ((n) this.gapWidth).getValue()).intValue();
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

    /* JADX WARN: Removed duplicated region for block: B:109:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void n(nq0.c r12) {
        /*
            r11 = this;
            java.lang.String r0 = "mutationInfo"
            kotlin.jvm.internal.o.g(r12, r0)
            mq0.h r0 = r11.getTimelineLayoutCalc()
            if (r0 != 0) goto Lc
            return
        Lc:
            pq0.a0 r1 = r11.getTimelineVM()
            if (r1 == 0) goto Lba
            pq0.r r1 = r1.n()
            if (r1 != 0) goto L1a
            goto Lba
        L1a:
            nq0.d r2 = nq0.d.f313321f
            java.util.EnumSet r3 = r12.f313314d
            boolean r2 = r3.contains(r2)
            if (r2 != 0) goto L26
            goto Lb3
        L26:
            mq0.h r2 = r11.getTimelineLayoutCalc()
            if (r2 == 0) goto L2f
            r2.a()
        L2f:
            jp0.h r2 = r11.getAdapter()
            if (r2 == 0) goto L38
            r2.v(r12)
        L38:
            nq0.e r12 = r12.f313315e
            if (r12 != 0) goto L3e
            r12 = -1
            goto L46
        L3e:
            int[] r2 = jp0.i.f281665a
            int r12 = r12.ordinal()
            r12 = r2[r12]
        L46:
            bg.m r2 = bg.m.Music
            bg.m r3 = r1.f329849c
            com.tencent.maas.base.MJID r4 = r1.f329848b
            r5 = 0
            r7 = 0
            r8 = 2
            r9 = 1
            if (r12 == r9) goto L78
            if (r12 == r8) goto L5b
            if (r3 != r2) goto Lb3
            r0.g(r4)
            goto Lb3
        L5b:
            if (r3 == r2) goto L5e
            goto L74
        L5e:
            android.graphics.Rect r12 = r0.b(r4, r7)
            int r12 = r12.left
            int r1 = r0.f306232n
            int r12 = r12 - r1
            double r1 = r0.f306224f
            double r7 = (double) r12
            double r1 = r1 + r7
            int r12 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r12 >= 0) goto L70
            goto L71
        L70:
            r5 = r1
        L71:
            r11.m(r5)
        L74:
            r0.g(r4)
            goto Lb3
        L78:
            boolean r12 = r1 instanceof pq0.f
            if (r12 != 0) goto L7d
            goto Lb0
        L7d:
            if (r3 == r2) goto L80
            goto Lb0
        L80:
            android.graphics.Rect r12 = r0.b(r4, r7)
            pq0.f r1 = (pq0.f) r1
            lq0.a r1 = r1.f329814j
            int r1 = r1.ordinal()
            if (r1 == r9) goto L98
            if (r1 == r8) goto L91
            goto La3
        L91:
            int r12 = r12.width()
            int r1 = r0.f306231m
            goto La1
        L98:
            int r1 = r0.f306231m
            int r12 = r12.width()
            r10 = r1
            r1 = r12
            r12 = r10
        La1:
            int r7 = r12 - r1
        La3:
            double r1 = r0.f306224f
            double r7 = (double) r7
            double r1 = r1 + r7
            int r12 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r12 >= 0) goto Lac
            goto Lad
        Lac:
            r5 = r1
        Lad:
            r11.m(r5)
        Lb0:
            r0.g(r4)
        Lb3:
            androidx.recyclerview.widget.RecyclerView r12 = r11.getRecyclerView()
            r12.invalidate()
        Lba:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.mj_publisher.finder.movie_composing.panel.clip.timeline.ClipTimelineView.n(nq0.c):void");
    }

    public final void o() {
        mq0.h timelineLayoutCalc = getTimelineLayoutCalc();
        if (timelineLayoutCalc != null) {
            d newTimelineInsets = getInitTimelineInsets();
            o.g(newTimelineInsets, "newTimelineInsets");
            mq0.f fVar = timelineLayoutCalc.f306222d;
            fVar.getClass();
            fVar.f306211r = newTimelineInsets;
            fVar.f306210q = true;
            fVar.f306212s.markSequenceMapperDirty();
            fVar.b();
        }
        mq0.h timelineLayoutCalc2 = getTimelineLayoutCalc();
        if (timelineLayoutCalc2 != null) {
            timelineLayoutCalc2.f306229k = 0;
            timelineLayoutCalc2.f306230l = 0;
        }
        qr0.q insetsItemDecoration = getInsetsItemDecoration();
        if (insetsItemDecoration != null) {
            getRecyclerView().R0(insetsItemDecoration);
        }
        qr0.q qVar = new qr0.q(getInitTimelineInsets());
        getRecyclerView().N(qVar);
        setInsetsItemDecoration(qVar);
        int i16 = getUiStyle().f306240a.f419668a - getInitTimelineInsets().f419668a;
        mq0.j uiStyle = getUiStyle();
        d initTimelineInsets = getInitTimelineInsets();
        uiStyle.getClass();
        o.g(initTimelineInsets, "<set-?>");
        uiStyle.f306240a = initTimelineInsets;
        a0 timelineVM = getTimelineVM();
        if (timelineVM != null) {
            EnumSet enumSetOf = EnumSet.of(nq0.d.f313321f);
            o.f(enumSetOf, "of(...)");
            timelineVM.J(enumSetOf, null);
        }
        mq0.h timelineLayoutCalc3 = getTimelineLayoutCalc();
        if (timelineLayoutCalc3 != null) {
            timelineLayoutCalc3.a();
        }
        t scrollHelper = getScrollHelper();
        if (scrollHelper != null) {
            scrollHelper.d(getScrolledX() - i16, false);
        }
        getRecyclerView().C0();
    }

    public final void setLongPressSegmentListener(rr0.f listener) {
        o.g(listener, "listener");
        q mainItemDecoration = getMainItemDecoration();
        if (mainItemDecoration != null) {
            mainItemDecoration.f348682i = listener;
        }
    }

    public final void setTimelineDecorationButtonClickListener(rr0.i listener) {
        o.g(listener, "listener");
        q mainItemDecoration = getMainItemDecoration();
        if (mainItemDecoration != null) {
            mainItemDecoration.f348681h = listener;
        }
    }

    @Override // com.tencent.mm.mj_publisher.finder.widgets.timelineview.BaseTimelineView
    public void setTimelineItemDecorationTrimListener(j timelineItemDecorationTrimListener) {
        o.g(timelineItemDecorationTrimListener, "timelineItemDecorationTrimListener");
        this.K = timelineItemDecorationTrimListener;
        q mainItemDecoration = getMainItemDecoration();
        if (mainItemDecoration != null) {
            mainItemDecoration.f348683m = new m(this);
        }
    }

    public final void setTransitionShadowedChecker$plugin_mj_template_release(l checker) {
        o.g(checker, "checker");
        a3 a3Var = this.E;
        a3Var.getClass();
        a3Var.f358027r = checker;
    }

    public final void setTransitionTappedCallback(l callback) {
        o.g(callback, "callback");
        q mainItemDecoration = getMainItemDecoration();
        if (mainItemDecoration == null) {
            return;
        }
        mainItemDecoration.f348690t = callback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClipTimelineView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.enableTapSelectSegment = true;
        this.enableScale = true;
        this.enableLongPressSelectSegment = true;
        this.enableSnapPlayhead = true;
        this.displayTransition = true;
        this.timelineLayoutType = i.f306233d;
        a3 a3Var = new a3(context, true);
        this.E = a3Var;
        p2 p2Var = new p2(context);
        this.F = p2Var;
        sr0.l lVar = new sr0.l(context);
        x2 x2Var = new x2(context);
        this.G = c0.i(p2Var, a3Var, lVar, x2Var);
        this.H = c0.i(a3Var, p2Var, lVar, x2Var);
        this.I = c0.i(p2Var, lVar, x2Var);
        this.gapWidth = oh5.h.a(new jp0.j(context));
    }
}
