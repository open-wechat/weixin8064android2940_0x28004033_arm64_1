package com.tencent.mm.mj_publisher.finder.movie_composing.panel.clip.crop;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.maas.base.MJID;
import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.moviecomposing.layout.OffsetRange;
import com.tencent.maas.moviecomposing.segments.ClipSegment;
import com.tencent.mm.mj_publisher.finder.widgets.timelineview.BaseTimelineView;
import cp0.a5;
import cp0.f5;
import cp0.y4;
import cp0.z4;
import ep0.i0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import mq0.b;
import mq0.h;
import mq0.i;
import ph5.b0;
import pq0.a0;
import rr0.q;
import sr0.y;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\b\b\u0002\u0010 \u001a\u00020\u001f\u00a2\u0006\u0004\b!\u0010\"J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0000\u00a2\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\r\u001a\u00020\b8\u0016X\u0096D\u00a2\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR(\u0010\u0014\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e8B@BX\u0082\u000e\u00a2\u0006\f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00158VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0019\u001a\u00020\b8\u0016X\u0096D\u00a2\u0006\f\n\u0004\b\u0019\u0010\n\u001a\u0004\b\u001a\u0010\f\u00a8\u0006#"}, d2 = {"Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/crop/CropMaterialTimelineView;", "Lcom/tencent/mm/mj_publisher/finder/widgets/timelineview/BaseTimelineView;", "Lcom/tencent/maas/moviecomposing/segments/ClipSegment;", "clipSegment", "Loh5/f0;", "setTargetSegment$plugin_mj_template_release", "(Lcom/tencent/maas/moviecomposing/segments/ClipSegment;)V", "setTargetSegment", "", "y", "Z", "getProhibitSelectStorylineSegment", "()Z", "prohibitSelectStorylineSegment", "Lcp0/f5;", "value", "getAdapter", "()Lcp0/f5;", "setAdapter", "(Lcp0/f5;)V", "adapter", "Lmq0/i;", "getTimelineLayoutType", "()Lmq0/i;", "timelineLayoutType", "enableTrim", "getEnableTrim", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-mj-template_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class CropMaterialTimelineView extends BaseTimelineView {
    public static final /* synthetic */ int A = 0;

    /* renamed from: y, reason: from kotlin metadata */
    public final boolean prohibitSelectStorylineSegment;

    /* renamed from: z */
    public ClipSegment f65202z;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CropMaterialTimelineView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    private final f5 getAdapter() {
        c2 adapter = getRecyclerView().getAdapter();
        if (adapter instanceof f5) {
            return (f5) adapter;
        }
        return null;
    }

    private final void setAdapter(f5 f5Var) {
        getRecyclerView().setAdapter(f5Var);
    }

    @Override // com.tencent.mm.mj_publisher.finder.widgets.timelineview.BaseTimelineView
    public boolean c(a0 timelineVM, x0 mainScope) {
        o.g(timelineVM, "timelineVM");
        o.g(mainScope, "mainScope");
        h timelineLayoutCalc = getTimelineLayoutCalc();
        if (timelineLayoutCalc == null) {
            return false;
        }
        Context context = getContext();
        o.f(context, "getContext(...)");
        setAdapter(new f5(context, timelineVM, timelineLayoutCalc, getThumbnailProviderManager()));
        f5 adapter = getAdapter();
        if (adapter == null) {
            return true;
        }
        adapter.f204810o = new i0(this);
        return true;
    }

    @Override // com.tencent.mm.mj_publisher.finder.widgets.timelineview.BaseTimelineView
    public void d() {
        q mainItemDecoration = getMainItemDecoration();
        if (mainItemDecoration != null) {
            Context context = getContext();
            o.f(context, "getContext(...)");
            mainItemDecoration.p(b0.c(new y(context)));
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
            a5 a5Var = h3VarO0 instanceof a5 ? (a5) h3VarO0 : null;
            if (a5Var != null && o.b(a5Var.f204724f, segmentID)) {
                a5Var.f204723e.post(new y4(a5Var, getScrolledX()));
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
            a5 a5Var = h3VarO0 instanceof a5 ? (a5) h3VarO0 : null;
            if (a5Var != null && o.b(a5Var.f204724f, segmentID)) {
                a5Var.f204723e.post(new z4(a5Var, getScrolledX(), offsetRange));
            }
            if (iW == iY) {
                return;
            } else {
                iW++;
            }
        }
    }

    @Override // com.tencent.mm.mj_publisher.finder.widgets.timelineview.BaseTimelineView
    public boolean getEnableTrim() {
        return false;
    }

    @Override // com.tencent.mm.mj_publisher.finder.widgets.timelineview.BaseTimelineView
    public boolean getProhibitSelectStorylineSegment() {
        return this.prohibitSelectStorylineSegment;
    }

    @Override // com.tencent.mm.mj_publisher.finder.widgets.timelineview.BaseTimelineView
    public i getTimelineLayoutType() {
        return i.f306238i;
    }

    @Override // com.tencent.mm.mj_publisher.finder.widgets.timelineview.BaseTimelineView
    public void j() {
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
            a5 a5Var = h3VarO0 instanceof a5 ? (a5) h3VarO0 : null;
            if (a5Var != null) {
                a5Var.f204723e.post(new y4(a5Var, getScrolledX()));
                MJID mjid = a5Var.f204724f;
                if (mjid != null) {
                    getThumbnailProviderManager().e(mjid, rectB);
                }
            }
            if (iW == iY) {
                return;
            } else {
                iW++;
            }
        }
    }

    public final void n(MJID segmentID, MJTime timeInTimeline) {
        o.g(segmentID, "segmentID");
        o.g(timeInTimeline, "timeInTimeline");
        f5 adapter = getAdapter();
        if (adapter != null) {
            adapter.v(segmentID, timeInTimeline);
        }
        j();
    }

    public final void setTargetSegment$plugin_mj_template_release(ClipSegment clipSegment) {
        o.g(clipSegment, "clipSegment");
        this.f65202z = clipSegment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CropMaterialTimelineView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.prohibitSelectStorylineSegment = true;
    }
}
