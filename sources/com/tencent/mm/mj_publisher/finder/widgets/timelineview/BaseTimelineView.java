package com.tencent.mm.mj_publisher.finder.widgets.timelineview;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Size;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.s2;
import com.tencent.maas.base.MJID;
import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.layout.OffsetRange;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.ArrayList;
import java.util.List;
import js4.m;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import mq0.h;
import mq0.i;
import mq0.j;
import oq0.n;
import org.chromium.base.BaseSwitches;
import pq0.a0;
import qr0.a;
import qr0.b;
import qr0.c;
import qr0.d;
import qr0.e;
import qr0.f;
import qr0.g;
import qr0.k;
import qr0.p;
import qr0.t;
import rr0.q;

@Metadata(d1 = {"\u0000\u00ce\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u00002\u00020\u0001:\u0004\u0006\u0010\t\u0002B/\b\u0007\u0012\b\u0010\u0093\u0001\u001a\u00030\u0092\u0001\u0012\f\b\u0002\u0010\u0095\u0001\u001a\u0005\u0018\u00010\u0094\u0001\u0012\n\b\u0002\u0010\u0096\u0001\u001a\u00030\u0081\u0001\u00a2\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tJ\u0006\u0010\r\u001a\u00020\fJ\u0006\u0010\u000f\u001a\u00020\u000eJ\u000e\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010J\u0010\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0016J\u000e\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0016R\u001a\u0010\u001e\u001a\u00020\u00198\u0016X\u0096D\u00a2\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR$\u0010%\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f8\u0000@BX\u0080\u000e\u00a2\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R$\u0010-\u001a\u0004\u0018\u00010&8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R$\u00105\u001a\u0004\u0018\u00010.8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R$\u0010=\u001a\u0004\u0018\u0001068\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u001a\u0010C\u001a\u00020>8\u0004X\u0084\u0004\u00a2\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u0017\u0010H\u001a\u00020\f8\u0006\u00a2\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u001a\u0010N\u001a\u00020I8\u0004X\u0084\u0004\u00a2\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010MR$\u0010V\u001a\u0004\u0018\u00010O8\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\"\u0010^\u001a\u00020W8\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\u001a\u0010d\u001a\u00020_8\u0004X\u0084\u0004\u00a2\u0006\f\n\u0004\b`\u0010a\u001a\u0004\bb\u0010cR$\u0010l\u001a\u0004\u0018\u00010e8\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\bf\u0010g\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR\u0011\u0010p\u001a\u00020m8F\u00a2\u0006\u0006\u001a\u0004\bn\u0010oR\u001a\u0010q\u001a\u00020\u00198\u0016X\u0096D\u00a2\u0006\f\n\u0004\bq\u0010\u001b\u001a\u0004\br\u0010\u001dR\u001a\u0010s\u001a\u00020\u00198\u0016X\u0096D\u00a2\u0006\f\n\u0004\bs\u0010\u001b\u001a\u0004\bt\u0010\u001dR\u001a\u0010u\u001a\u00020\u00198\u0016X\u0096D\u00a2\u0006\f\n\u0004\bu\u0010\u001b\u001a\u0004\bv\u0010\u001dR\u001a\u0010w\u001a\u00020\u00198\u0016X\u0096D\u00a2\u0006\f\n\u0004\bw\u0010\u001b\u001a\u0004\bx\u0010\u001dR\u001a\u0010y\u001a\u00020\u00198\u0016X\u0096D\u00a2\u0006\f\n\u0004\by\u0010\u001b\u001a\u0004\bz\u0010\u001dR\u001a\u0010{\u001a\u00020\u00198\u0016X\u0096D\u00a2\u0006\f\n\u0004\b{\u0010\u001b\u001a\u0004\b|\u0010\u001dR\u0015\u0010\u0080\u0001\u001a\u00020}8&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b~\u0010\u007fR\u0018\u0010\u0084\u0001\u001a\u00030\u0081\u00018DX\u0084\u0004\u00a2\u0006\b\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001R\u0013\u0010\u0086\u0001\u001a\u00020W8F\u00a2\u0006\u0007\u001a\u0005\b\u0085\u0001\u0010[R\u0015\u0010\u0088\u0001\u001a\u00030\u0081\u00018F\u00a2\u0006\b\u001a\u0006\b\u0087\u0001\u0010\u0083\u0001R\u0015\u0010\u008a\u0001\u001a\u00030\u0081\u00018F\u00a2\u0006\b\u001a\u0006\b\u0089\u0001\u0010\u0083\u0001R\u0014\u0010\u008d\u0001\u001a\u00020\u000e8F\u00a2\u0006\b\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001R\u0015\u0010\u0091\u0001\u001a\u00030\u008e\u00018F\u00a2\u0006\b\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001\u00a8\u0006\u0099\u0001"}, d2 = {"Lcom/tencent/mm/mj_publisher/finder/widgets/timelineview/BaseTimelineView;", "Landroid/widget/FrameLayout;", "Lqr0/d;", "timelineScaleListener", "Loh5/f0;", "setTimelineScaleListener", "Lqr0/a;", "onScrollStateChangedListener", "setScrollStateChangeListener", "Lqr0/c;", "playbackStateListener", "setPlaybackStateListener", "Landroidx/recyclerview/widget/RecyclerView;", "getInternalRecyclerView", "", "getCurrentScrolledX", "Lqr0/b;", "scrollTimeChangedListener", "setScrollTimeChangedListener", "Lrr0/j;", "timelineItemDecorationTrimListener", "setTimelineItemDecorationTrimListener", "Lrr0/h;", "tapSegmentListener", "setTapSelectSegmentListener", "", "d", "Z", "getEnableTrim", "()Z", "enableTrim", "Lmq0/j;", "<set-?>", "e", "Lmq0/j;", "getUiStyle$plugin_mj_template_release", "()Lmq0/j;", "uiStyle", "Lpq0/a0;", "f", "Lpq0/a0;", "getTimelineVM$plugin_mj_template_release", "()Lpq0/a0;", "setTimelineVM$plugin_mj_template_release", "(Lpq0/a0;)V", "timelineVM", "Lmq0/h;", "g", "Lmq0/h;", "getTimelineLayoutCalc$plugin_mj_template_release", "()Lmq0/h;", "setTimelineLayoutCalc$plugin_mj_template_release", "(Lmq0/h;)V", "timelineLayoutCalc", "Lrr0/q;", "h", "Lrr0/q;", "getMainItemDecoration", "()Lrr0/q;", "setMainItemDecoration", "(Lrr0/q;)V", "mainItemDecoration", "Landroidx/recyclerview/widget/LinearLayoutManager;", "i", "Landroidx/recyclerview/widget/LinearLayoutManager;", "getLayoutManager", "()Landroidx/recyclerview/widget/LinearLayoutManager;", "layoutManager", "m", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Loq0/n;", "n", "Loq0/n;", "getThumbnailProviderManager", "()Loq0/n;", "thumbnailProviderManager", "Lqr0/q;", "o", "Lqr0/q;", "getInsetsItemDecoration", "()Lqr0/q;", "setInsetsItemDecoration", "(Lqr0/q;)V", "insetsItemDecoration", "Lx3/d;", "u", "Lx3/d;", "getInitTimelineInsets", "()Lx3/d;", "setInitTimelineInsets", "(Lx3/d;)V", "initTimelineInsets", "Lqr0/p;", BaseSwitches.V, "Lqr0/p;", "getGestureDetector", "()Lqr0/p;", "gestureDetector", "Lqr0/t;", "w", "Lqr0/t;", "getScrollHelper", "()Lqr0/t;", "setScrollHelper", "(Lqr0/t;)V", "scrollHelper", "", "getTimelineScale", "()F", "timelineScale", "enableTapSelectSegment", "getEnableTapSelectSegment", "enableLongPressSelectSegment", "getEnableLongPressSelectSegment", "enableSnapPlayhead", "getEnableSnapPlayhead", "enableScale", "getEnableScale", "displayTransition", "getDisplayTransition", "prohibitSelectStorylineSegment", "getProhibitSelectStorylineSegment", "Lmq0/i;", "getTimelineLayoutType", "()Lmq0/i;", "timelineLayoutType", "", "getScreenWidth", "()I", "screenWidth", "getInsets", "insets", "getStorylineHeight", "storylineHeight", "getTimelineViewContentWidth", "timelineViewContentWidth", "getScrolledX", "()D", "scrolledX", "Lcom/tencent/maas/model/time/MJTime;", "getScrolledTime", "()Lcom/tencent/maas/model/time/MJTime;", "scrolledTime", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-mj-template_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public abstract class BaseTimelineView extends FrameLayout {

    /* renamed from: d, reason: from kotlin metadata */
    public final boolean enableTrim;

    /* renamed from: e, reason: from kotlin metadata */
    public j uiStyle;

    /* renamed from: f, reason: from kotlin metadata */
    public a0 timelineVM;

    /* renamed from: g, reason: from kotlin metadata */
    public h timelineLayoutCalc;

    /* renamed from: h, reason: from kotlin metadata */
    public q mainItemDecoration;

    /* renamed from: i, reason: from kotlin metadata */
    public final LinearLayoutManager layoutManager;

    /* renamed from: m, reason: from kotlin metadata */
    public final RecyclerView recyclerView;

    /* renamed from: n, reason: from kotlin metadata */
    public final n thumbnailProviderManager;

    /* renamed from: o, reason: from kotlin metadata */
    public qr0.q insetsItemDecoration;

    /* renamed from: p */
    public b f65627p;

    /* renamed from: q */
    public d f65628q;

    /* renamed from: r */
    public a f65629r;

    /* renamed from: s */
    public c f65630s;

    /* renamed from: t */
    public final List f65631t;

    /* renamed from: u, reason: from kotlin metadata */
    public x3.d initTimelineInsets;

    /* renamed from: v */
    public final p gestureDetector;

    /* renamed from: w, reason: from kotlin metadata */
    public t scrollHelper;

    /* renamed from: x */
    public final s2 f65635x;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BaseTimelineView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    public static /* synthetic */ void i(BaseTimelineView baseTimelineView, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: refresh");
        }
        if ((i16 & 1) != 0) {
            z16 = true;
        }
        baseTimelineView.h(z16);
    }

    public static /* synthetic */ void l(BaseTimelineView baseTimelineView, MJTime mJTime, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: scrollToTime");
        }
        if ((i16 & 2) != 0) {
            z16 = true;
        }
        baseTimelineView.k(mJTime, z16);
    }

    public void a() {
    }

    public final void b(a0 timelineVM, j uiStyle, x0 mainScope) {
        o.g(timelineVM, "timelineVM");
        o.g(uiStyle, "uiStyle");
        o.g(mainScope, "mainScope");
        this.timelineVM = timelineVM;
        this.uiStyle = uiStyle;
        h hVar = new h(this, timelineVM, uiStyle, getTimelineLayoutType(), getDisplayTransition());
        this.timelineLayoutCalc = hVar;
        hVar.a();
        q qVar = this.mainItemDecoration;
        List list = this.f65631t;
        RecyclerView recyclerView = this.recyclerView;
        if (qVar != null) {
            recyclerView.R0(qVar);
            ((ArrayList) list).remove(qVar);
        }
        Context context = getContext();
        o.f(context, "getContext(...)");
        q qVar2 = new q(context, this, timelineVM, hVar, new f(this));
        this.mainItemDecoration = qVar2;
        recyclerView.N(qVar2);
        ((ArrayList) list).add(qVar2);
        d();
        this.initTimelineInsets = uiStyle.f306240a;
        qVar2.A = getEnableTapSelectSegment();
        qVar2.B = getEnableLongPressSelectSegment();
        qVar2.C = getEnableSnapPlayhead();
        qVar2.D = getProhibitSelectStorylineSegment();
        qr0.q qVar3 = this.insetsItemDecoration;
        if (qVar3 != null) {
            recyclerView.R0(qVar3);
        }
        qr0.q qVar4 = new qr0.q(uiStyle.f306240a);
        recyclerView.N(qVar4);
        this.insetsItemDecoration = qVar4;
        int i16 = uiStyle.f306241b;
        Size size = new Size(i16, i16);
        n nVar = this.thumbnailProviderManager;
        nVar.getClass();
        nVar.f321402d = timelineVM;
        nVar.f321403e = size;
        nVar.f321404f = hVar;
        c(timelineVM, mainScope);
        s2 s2Var = this.f65635x;
        recyclerView.T0(s2Var);
        recyclerView.P(s2Var);
        t tVar = this.scrollHelper;
        if (tVar != null) {
            recyclerView.U0(tVar);
        }
        t tVar2 = new t(this, new g(this, hVar), getScreenWidth(), false);
        recyclerView.f(tVar2);
        this.scrollHelper = tVar2;
    }

    public abstract boolean c(a0 a0Var, x0 x0Var);

    public abstract void d();

    public void e(MJID segmentID) {
        o.g(segmentID, "segmentID");
    }

    public void f(MJID segmentID, OffsetRange offsetRange) {
        o.g(segmentID, "segmentID");
        o.g(offsetRange, "offsetRange");
    }

    public final void g(double d16) {
        t tVar = this.scrollHelper;
        if (tVar != null) {
            tVar.d(d16, false);
        }
    }

    public final double getCurrentScrolledX() {
        t tVar = this.scrollHelper;
        if (tVar != null) {
            return tVar.f339244m;
        }
        return 0.0d;
    }

    public boolean getDisplayTransition() {
        return false;
    }

    public boolean getEnableLongPressSelectSegment() {
        return false;
    }

    public boolean getEnableScale() {
        return false;
    }

    public boolean getEnableSnapPlayhead() {
        return false;
    }

    public boolean getEnableTapSelectSegment() {
        return false;
    }

    public boolean getEnableTrim() {
        return this.enableTrim;
    }

    public final p getGestureDetector() {
        return this.gestureDetector;
    }

    public final x3.d getInitTimelineInsets() {
        return this.initTimelineInsets;
    }

    public final x3.d getInsets() {
        return this.uiStyle.f306240a;
    }

    public final qr0.q getInsetsItemDecoration() {
        return this.insetsItemDecoration;
    }

    /* renamed from: getInternalRecyclerView, reason: from getter */
    public final RecyclerView getRecyclerView() {
        return this.recyclerView;
    }

    public final LinearLayoutManager getLayoutManager() {
        return this.layoutManager;
    }

    public final q getMainItemDecoration() {
        return this.mainItemDecoration;
    }

    public boolean getProhibitSelectStorylineSegment() {
        return false;
    }

    public final RecyclerView getRecyclerView() {
        return this.recyclerView;
    }

    public final int getScreenWidth() {
        return getContext().getResources().getDisplayMetrics().widthPixels;
    }

    public final t getScrollHelper() {
        return this.scrollHelper;
    }

    public final MJTime getScrolledTime() {
        MJTime mJTimeFromSeconds = MJTime.fromSeconds(getScrolledX() / (this.timelineVM != null ? r2.s(getTimelineLayoutType()) : 1.0f));
        o.f(mJTimeFromSeconds, "fromSeconds(...)");
        return mJTimeFromSeconds;
    }

    public final double getScrolledX() {
        t tVar = this.scrollHelper;
        if (tVar != null) {
            return tVar.f339244m;
        }
        return 0.0d;
    }

    public final int getStorylineHeight() {
        return this.uiStyle.f306241b;
    }

    public final n getThumbnailProviderManager() {
        return this.thumbnailProviderManager;
    }

    /* renamed from: getTimelineLayoutCalc$plugin_mj_template_release, reason: from getter */
    public final h getTimelineLayoutCalc() {
        return this.timelineLayoutCalc;
    }

    public abstract i getTimelineLayoutType();

    public final float getTimelineScale() {
        a0 a0Var = this.timelineVM;
        if (a0Var != null) {
            return a0Var.s(getTimelineLayoutType());
        }
        return 1.0f;
    }

    /* renamed from: getTimelineVM$plugin_mj_template_release, reason: from getter */
    public final a0 getTimelineVM() {
        return this.timelineVM;
    }

    public final int getTimelineViewContentWidth() {
        h hVar = this.timelineLayoutCalc;
        if (hVar != null) {
            return hVar.e();
        }
        return 0;
    }

    /* renamed from: getUiStyle$plugin_mj_template_release, reason: from getter */
    public final j getUiStyle() {
        return this.uiStyle;
    }

    public final void h(boolean z16) {
        if (!k.a()) {
            post(new qr0.i(this, z16));
            return;
        }
        h hVar = this.timelineLayoutCalc;
        if (hVar != null) {
            hVar.a();
        }
        j();
        this.recyclerView.C0();
    }

    public void j() {
    }

    public final void k(MJTime targetTime, boolean z16) {
        h hVar;
        a0 a0Var;
        Timeline timeline;
        MJTime mJTimeA;
        o.g(targetTime, "targetTime");
        if (targetTime.isValid() && (hVar = this.timelineLayoutCalc) != null) {
            if (z16 && (a0Var = this.timelineVM) != null && (timeline = a0Var.f329772b) != null && (mJTimeA = timeline.a(targetTime)) != null) {
                targetTime = mJTimeA;
            }
            double dPixelOffsetForTime = hVar.f306222d.f306212s.pixelOffsetForTime(targetTime) - getInsets().f419668a;
            t tVar = this.scrollHelper;
            if (tVar != null) {
                tVar.d(dPixelOffsetForTime, false);
            }
        }
    }

    public final void m(double d16) {
        t tVar = this.scrollHelper;
        if (tVar != null) {
            tVar.d(d16, false);
        }
    }

    public final void setInitTimelineInsets(x3.d dVar) {
        o.g(dVar, "<set-?>");
        this.initTimelineInsets = dVar;
    }

    public final void setInsetsItemDecoration(qr0.q qVar) {
        this.insetsItemDecoration = qVar;
    }

    public final void setMainItemDecoration(q qVar) {
        this.mainItemDecoration = qVar;
    }

    public final void setPlaybackStateListener(c playbackStateListener) {
        o.g(playbackStateListener, "playbackStateListener");
        this.f65630s = playbackStateListener;
    }

    public final void setScrollHelper(t tVar) {
        this.scrollHelper = tVar;
    }

    public final void setScrollStateChangeListener(a onScrollStateChangedListener) {
        o.g(onScrollStateChangedListener, "onScrollStateChangedListener");
        this.f65629r = onScrollStateChangedListener;
    }

    public final void setScrollTimeChangedListener(b scrollTimeChangedListener) {
        o.g(scrollTimeChangedListener, "scrollTimeChangedListener");
        this.f65627p = scrollTimeChangedListener;
    }

    public final void setTapSelectSegmentListener(rr0.h tapSegmentListener) {
        o.g(tapSegmentListener, "tapSegmentListener");
        q qVar = this.mainItemDecoration;
        if (qVar != null) {
            qVar.f348684n = tapSegmentListener;
        }
    }

    public void setTimelineItemDecorationTrimListener(rr0.j timelineItemDecorationTrimListener) {
        o.g(timelineItemDecorationTrimListener, "timelineItemDecorationTrimListener");
        q qVar = this.mainItemDecoration;
        if (qVar != null) {
            qVar.f348683m = timelineItemDecorationTrimListener;
        }
    }

    public final void setTimelineLayoutCalc$plugin_mj_template_release(h hVar) {
        this.timelineLayoutCalc = hVar;
    }

    public final void setTimelineScaleListener(d timelineScaleListener) {
        o.g(timelineScaleListener, "timelineScaleListener");
        this.f65628q = timelineScaleListener;
    }

    public final void setTimelineVM$plugin_mj_template_release(a0 a0Var) {
        this.timelineVM = a0Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseTimelineView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.enableTrim = true;
        qr0.j jVar = new qr0.j(this);
        this.uiStyle = new j(x3.d.a(0, 0, 0, 0), (int) (m.a(a3.f181960a).getDisplayMetrics().density * 48));
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context, 0, false);
        this.layoutManager = linearLayoutManager;
        RecyclerView recyclerView = new RecyclerView(context, attributeSet, i16);
        recyclerView.setLayoutManager(linearLayoutManager);
        this.recyclerView = recyclerView;
        this.thumbnailProviderManager = new n(jVar, null, null, 6, null);
        recyclerView.setItemAnimator(null);
        addView(recyclerView, new FrameLayout.LayoutParams(-1, -1));
        ArrayList arrayList = new ArrayList();
        this.f65631t = arrayList;
        this.initTimelineInsets = x3.d.f419667e;
        this.gestureDetector = new p(context, new e(this), arrayList, null);
        this.f65635x = new qr0.h(this);
    }
}
