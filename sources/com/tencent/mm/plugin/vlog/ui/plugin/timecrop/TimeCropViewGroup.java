package com.tencent.mm.plugin.vlog.ui.plugin.timecrop;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import cc4.b1;
import cc4.c1;
import cc4.r;
import com.tencent.mm.R;
import com.tencent.mm.plugin.vlog.model.h1;
import com.tencent.mm.plugin.vlog.model.i1;
import com.tencent.mm.plugin.vlog.ui.thumb.FrameListView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tav.coremedia.CMTimeRange;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import org.chromium.base.BaseSwitches;
import ph5.c0;
import ph5.d0;
import r75.a0;
import xb4.e;
import xb4.f;
import xb4.h;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u001eB!\u0012\u0006\u0010+\u001a\u00020*\u0012\b\u0010-\u001a\u0004\u0018\u00010,\u0012\u0006\u0010.\u001a\u00020\u0012\u00a2\u0006\u0004\b/\u00100B\u001b\b\u0016\u0012\u0006\u0010+\u001a\u00020*\u0012\b\u0010-\u001a\u0004\u0018\u00010,\u00a2\u0006\u0004\b/\u00101J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\n\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0003R(\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@BX\u0086\u000e\u00a2\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\"\u0010\u0019\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u001d\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001a\u0010\u0014\u001a\u0004\b\u001b\u0010\u0016\"\u0004\b\u001c\u0010\u0018R$\u0010%\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R$\u0010)\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b&\u0010 \u001a\u0004\b'\u0010\"\"\u0004\b(\u0010$\u00a8\u00062"}, d2 = {"Lcom/tencent/mm/plugin/vlog/ui/plugin/timecrop/TimeCropViewGroup;", "Landroid/widget/FrameLayout;", "", "", "getScrollTime", "", "enable", "Loh5/f0;", "setEnableLengthEdit", "timeMs", "setProgress", "Lcom/tencent/mm/plugin/vlog/ui/plugin/timecrop/TimeCropSliderSeekBar;", "<set-?>", "g", "Lcom/tencent/mm/plugin/vlog/ui/plugin/timecrop/TimeCropSliderSeekBar;", "getSeekSlider", "()Lcom/tencent/mm/plugin/vlog/ui/plugin/timecrop/TimeCropSliderSeekBar;", "seekSlider", "", "u", "I", "getDragCnt", "()I", "setDragCnt", "(I)V", "dragCnt", BaseSwitches.V, "getCutCnt", "setCutCnt", "cutCnt", "Lxb4/e;", "x", "Lxb4/e;", "getCallback", "()Lxb4/e;", "setCallback", "(Lxb4/e;)V", "callback", "y", "getRealTimeCallback", "setRealTimeCallback", "realTimeCallback", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-vlog_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class TimeCropViewGroup extends FrameLayout implements a0 {

    /* renamed from: d, reason: collision with root package name */
    public final String f165876d;

    /* renamed from: e, reason: collision with root package name */
    public RecyclerView f165877e;

    /* renamed from: f, reason: collision with root package name */
    public r f165878f;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public TimeCropSliderSeekBar seekSlider;

    /* renamed from: h, reason: collision with root package name */
    public final int f165880h;

    /* renamed from: i, reason: collision with root package name */
    public final int f165881i;

    /* renamed from: m, reason: collision with root package name */
    public long f165882m;

    /* renamed from: n, reason: collision with root package name */
    public long f165883n;

    /* renamed from: o, reason: collision with root package name */
    public long f165884o;

    /* renamed from: p, reason: collision with root package name */
    public long f165885p;

    /* renamed from: q, reason: collision with root package name */
    public float f165886q;

    /* renamed from: r, reason: collision with root package name */
    public int f165887r;

    /* renamed from: s, reason: collision with root package name */
    public final c1 f165888s;

    /* renamed from: t, reason: collision with root package name */
    public final c1 f165889t;

    /* renamed from: u, reason: collision with root package name and from kotlin metadata */
    public int dragCnt;

    /* renamed from: v, reason: collision with root package name and from kotlin metadata */
    public int cutCnt;

    /* renamed from: w, reason: collision with root package name */
    public Runnable f165892w;

    /* renamed from: x, reason: collision with root package name and from kotlin metadata */
    public e callback;

    /* renamed from: y, reason: collision with root package name and from kotlin metadata */
    public e realTimeCallback;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimeCropViewGroup(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f165876d = "MicroMsg.TrackCropView";
        this.f165880h = 112;
        this.f165881i = 63;
        this.f165885p = 1L;
        this.f165886q = 1.0f;
        b1 b1Var = c1.f22851o;
        this.f165888s = b1Var.a(0);
        this.f165889t = b1Var.a(0);
    }

    public static final void a(TimeCropViewGroup timeCropViewGroup) {
        View childAt;
        long jC;
        TimeCropSliderSeekBar timeCropSliderSeekBar;
        RecyclerView recyclerView = timeCropViewGroup.f165877e;
        View view = null;
        if (recyclerView != null) {
            int childCount = recyclerView.getChildCount();
            for (int i16 = 0; i16 < childCount; i16++) {
                childAt = recyclerView.getChildAt(i16);
                if (childAt instanceof FrameListView) {
                    int iT0 = recyclerView.t0(childAt);
                    if (iT0 >= 0) {
                        r rVar = timeCropViewGroup.f165878f;
                        o.d(rVar);
                        if (iT0 < rVar.getItemCount()) {
                            r rVar2 = timeCropViewGroup.f165878f;
                            o.d(rVar2);
                            jC = ((c1) rVar2.v(iT0)).c();
                            break;
                        }
                    }
                    view = childAt;
                }
            }
            childAt = view;
            jC = 0;
        } else {
            childAt = view;
            jC = 0;
        }
        if (childAt == null || (timeCropSliderSeekBar = timeCropViewGroup.seekSlider) == null) {
            timeCropViewGroup.f165884o = 0L;
            timeCropViewGroup.f165885p = timeCropViewGroup.f165882m;
            return;
        }
        float f16 = jC;
        long leftSliderBound = (long) (((timeCropSliderSeekBar.getLeftSliderBound() - childAt.getLeft()) / timeCropViewGroup.f165886q) + f16);
        timeCropViewGroup.f165884o = leftSliderBound;
        if (leftSliderBound < 0) {
            timeCropViewGroup.f165884o = 0L;
        }
        o.d(timeCropViewGroup.seekSlider);
        long rightSliderBound = (long) (((r1.getRightSliderBound() - childAt.getLeft()) / timeCropViewGroup.f165886q) + f16);
        timeCropViewGroup.f165885p = rightSliderBound;
        long j16 = timeCropViewGroup.f165882m;
        if (rightSliderBound > j16) {
            timeCropViewGroup.f165885p = j16;
        }
    }

    private final long getScrollTime() {
        View childAt;
        long jC;
        RecyclerView recyclerView = this.f165877e;
        View view = null;
        if (recyclerView != null) {
            int childCount = recyclerView.getChildCount();
            for (int i16 = 0; i16 < childCount; i16++) {
                childAt = recyclerView.getChildAt(i16);
                if (childAt instanceof FrameListView) {
                    int iT0 = recyclerView.t0(childAt);
                    if (iT0 >= 0) {
                        r rVar = this.f165878f;
                        o.d(rVar);
                        if (iT0 < rVar.getItemCount()) {
                            r rVar2 = this.f165878f;
                            o.d(rVar2);
                            jC = rVar2.v(iT0).c();
                            break;
                        }
                    }
                    view = childAt;
                }
            }
            childAt = view;
            jC = 0;
        } else {
            childAt = view;
            jC = 0;
        }
        if (childAt == null) {
            return 0L;
        }
        return (long) ((childAt.getLeft() / this.f165886q) + jC);
    }

    public final void b(h1 composition, long j16, long j17) {
        o.g(composition, "composition");
        this.dragCnt = 0;
        this.cutCnt = 0;
        LinkedList linkedList = new LinkedList();
        this.f165882m = composition.g();
        CMTimeRange cMTimeRangeI = composition.i();
        this.f165883n = composition.g();
        this.f165884o = j16;
        this.f165885p = j17;
        if (j16 < 0 || j17 < 0) {
            long j18 = 1000;
            this.f165884o = cMTimeRangeI.getStartUs() / j18;
            this.f165885p = cMTimeRangeI.getEndUs() / j18;
        }
        List listM = composition.m();
        ArrayList arrayList = new ArrayList(d0.q(listM, 10));
        int i16 = 0;
        for (Object obj : listM) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            c1 c1Var = new c1((i1) obj);
            c1Var.f22835i = i16;
            c1Var.f22828b = this.f165880h;
            c1Var.f22827a = this.f165881i;
            arrayList.add(c1Var);
            i16 = i17;
        }
        linkedList.addAll(arrayList);
        if (linkedList.size() == 1) {
            int i18 = ((c1) linkedList.get(0)).f22853n.f165546b;
        }
        h hVar = new h(this, linkedList, 1000L);
        this.f165892w = hVar;
        hVar.run();
    }

    public final e getCallback() {
        return this.callback;
    }

    public final int getCutCnt() {
        return this.cutCnt;
    }

    public final int getDragCnt() {
        return this.dragCnt;
    }

    public final e getRealTimeCallback() {
        return this.realTimeCallback;
    }

    public final TimeCropSliderSeekBar getSeekSlider() {
        return this.seekSlider;
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f165877e = (RecyclerView) findViewById(R.id.f43562oi2);
        TimeCropSliderSeekBar timeCropSliderSeekBar = (TimeCropSliderSeekBar) findViewById(R.id.f43561oi1);
        this.seekSlider = timeCropSliderSeekBar;
        if (timeCropSliderSeekBar != null) {
            timeCropSliderSeekBar.setMaskColor(1999383596);
        }
        TimeCropSliderSeekBar timeCropSliderSeekBar2 = this.seekSlider;
        if (timeCropSliderSeekBar2 != null) {
            timeCropSliderSeekBar2.setEnableHapticAtEdge(true);
        }
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext(), 0, false);
        RecyclerView recyclerView = this.f165877e;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(linearLayoutManager);
        }
        r rVar = new r();
        this.f165878f = rVar;
        rVar.f22897m = true;
        RecyclerView recyclerView2 = this.f165877e;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(rVar);
        }
        RecyclerView recyclerView3 = this.f165877e;
        if (recyclerView3 != null) {
            recyclerView3.setItemAnimator(null);
        }
        f fVar = new f(this);
        TimeCropSliderSeekBar timeCropSliderSeekBar3 = this.seekSlider;
        if (timeCropSliderSeekBar3 != null) {
            timeCropSliderSeekBar3.setOnSliderTouchListener(fVar);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        m2.j(this.f165876d, "onLayout", null);
        TimeCropSliderSeekBar timeCropSliderSeekBar = this.seekSlider;
        if (timeCropSliderSeekBar != null) {
            RecyclerView recyclerView = this.f165877e;
            timeCropSliderSeekBar.setContentTop(recyclerView != null ? recyclerView.getTop() : 0);
        }
        TimeCropSliderSeekBar timeCropSliderSeekBar2 = this.seekSlider;
        if (timeCropSliderSeekBar2 != null) {
            RecyclerView recyclerView2 = this.f165877e;
            timeCropSliderSeekBar2.setContentHeight(recyclerView2 != null ? recyclerView2.getMeasuredHeight() : 0);
        }
    }

    public final void setCallback(e eVar) {
        this.callback = eVar;
    }

    public final void setCutCnt(int i16) {
        this.cutCnt = i16;
    }

    public final void setDragCnt(int i16) {
        this.dragCnt = i16;
    }

    public final void setEnableLengthEdit(boolean z16) {
        if (z16) {
            TimeCropSliderSeekBar timeCropSliderSeekBar = this.seekSlider;
            if (timeCropSliderSeekBar != null) {
                timeCropSliderSeekBar.f165858f = false;
                return;
            }
            return;
        }
        TimeCropSliderSeekBar timeCropSliderSeekBar2 = this.seekSlider;
        if (timeCropSliderSeekBar2 != null) {
            timeCropSliderSeekBar2.f165858f = true;
        }
    }

    public final void setProgress(long j16) {
        float f16 = this.f165887r / this.f165886q;
        TimeCropSliderSeekBar timeCropSliderSeekBar = this.seekSlider;
        if (timeCropSliderSeekBar != null) {
            timeCropSliderSeekBar.setCursorPos((j16 + getScrollTime()) / (this.f165883n + (f16 * 2)));
        }
    }

    public final void setRealTimeCallback(e eVar) {
        this.realTimeCallback = eVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TimeCropViewGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }
}
