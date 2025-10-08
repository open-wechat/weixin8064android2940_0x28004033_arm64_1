package com.tencent.mm.plugin.mmsight.segment;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h3;
import androidx.recyclerview.widget.t2;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u00012\u00020\u0002:\u0006\u0017\u0018\u0019\u001a\u001b\u001cB\u001d\b\u0016\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u00a2\u0006\u0004\b\u0013\u0010\u0014B%\b\u0016\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u0015\u001a\u00020\u0007\u00a2\u0006\u0004\b\u0013\u0010\u0016J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0016J\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\fH\u0016\u00a8\u0006\u001d"}, d2 = {"Lcom/tencent/mm/plugin/mmsight/segment/RecyclerThumbSeekBarExtend;", "Landroid/widget/RelativeLayout;", "", "", "curPos", "Loh5/f0;", "setCurrentCursorPosition", "", "getDurationMs", "Lcom/tencent/mm/plugin/mmsight/segment/g;", "preparedListener", "setOnPreparedListener", "Lcom/tencent/mm/plugin/mmsight/segment/h;", "l", "setThumbBarSeekListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "com/tencent/mm/plugin/mmsight/segment/c0", "com/tencent/mm/plugin/mmsight/segment/d0", "com/tencent/mm/plugin/mmsight/segment/e0", "com/tencent/mm/plugin/mmsight/segment/f0", "com/tencent/mm/plugin/mmsight/segment/g0", "com/tencent/mm/plugin/mmsight/segment/h0", "plugin-mmsightui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class RecyclerThumbSeekBarExtend extends RelativeLayout {
    public static final /* synthetic */ int B = 0;
    public final int A;

    /* renamed from: d, reason: collision with root package name */
    public String f140085d;

    /* renamed from: e, reason: collision with root package name */
    public int f140086e;

    /* renamed from: f, reason: collision with root package name */
    public int f140087f;

    /* renamed from: g, reason: collision with root package name */
    public int f140088g;

    /* renamed from: h, reason: collision with root package name */
    public g f140089h;

    /* renamed from: i, reason: collision with root package name */
    public h f140090i;

    /* renamed from: m, reason: collision with root package name */
    public f0 f140091m;

    /* renamed from: n, reason: collision with root package name */
    public int f140092n;

    /* renamed from: o, reason: collision with root package name */
    public ArrayList f140093o;

    /* renamed from: p, reason: collision with root package name */
    public RecyclerView f140094p;

    /* renamed from: q, reason: collision with root package name */
    public FinderSliderSeekBar f140095q;

    /* renamed from: r, reason: collision with root package name */
    public long f140096r;

    /* renamed from: s, reason: collision with root package name */
    public long f140097s;

    /* renamed from: t, reason: collision with root package name */
    public long f140098t;

    /* renamed from: u, reason: collision with root package name */
    public final i f140099u;

    /* renamed from: v, reason: collision with root package name */
    public final Runnable f140100v;

    /* renamed from: w, reason: collision with root package name */
    public final t2 f140101w;

    /* renamed from: x, reason: collision with root package name */
    public final k1 f140102x;

    /* renamed from: y, reason: collision with root package name */
    public final int f140103y;

    /* renamed from: z, reason: collision with root package name */
    public final int f140104z;

    public RecyclerThumbSeekBarExtend(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f140086e = -1;
        this.f140093o = new ArrayList();
        this.f140099u = new i(4, new n0(this));
        this.f140100v = new j0(this);
        this.f140101w = new o0(this);
        this.f140102x = new k0(this);
        this.f140103y = 1;
        this.f140104z = 2;
        this.A = 3;
        e();
    }

    public static final ArrayList a(RecyclerThumbSeekBarExtend recyclerThumbSeekBarExtend, long j16, long j17) {
        recyclerThumbSeekBarExtend.getClass();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new e0(-1, 0L, recyclerThumbSeekBarExtend.f140103y));
        int i16 = 0;
        while (true) {
            long j18 = i16;
            if (j18 > j16) {
                arrayList.add(new e0(-1, 0L, recyclerThumbSeekBarExtend.f140104z));
                return arrayList;
            }
            long j19 = j16 - j18;
            if (j19 > j17) {
                j19 = j17;
            }
            arrayList.add(new e0(i16, j19, recyclerThumbSeekBarExtend.A));
            i16 += (int) j17;
        }
    }

    public float b() {
        FinderSliderSeekBar finderSliderSeekBar = this.f140095q;
        if (finderSliderSeekBar == null) {
            kotlin.jvm.internal.o.o("innerSeekBar");
            throw null;
        }
        float fD = d(finderSliderSeekBar.getRightSliderBound(), true);
        Object[] objArr = new Object[3];
        FinderSliderSeekBar finderSliderSeekBar2 = this.f140095q;
        if (finderSliderSeekBar2 == null) {
            kotlin.jvm.internal.o.o("innerSeekBar");
            throw null;
        }
        objArr[0] = Integer.valueOf(finderSliderSeekBar2.getRightSliderBound());
        objArr[1] = Float.valueOf(fD);
        objArr[2] = Integer.valueOf(fi5.d.b(this.f140086e * fD));
        m2.j("RecyclerThumbSeekBar", "computeEndPercent x : [%d] ret[%f] seekLoopEndTime[%d]", objArr);
        return fD;
    }

    public float c() {
        FinderSliderSeekBar finderSliderSeekBar = this.f140095q;
        if (finderSliderSeekBar == null) {
            kotlin.jvm.internal.o.o("innerSeekBar");
            throw null;
        }
        float fD = d(finderSliderSeekBar.getLeftSliderBound(), false);
        Object[] objArr = new Object[4];
        FinderSliderSeekBar finderSliderSeekBar2 = this.f140095q;
        if (finderSliderSeekBar2 == null) {
            kotlin.jvm.internal.o.o("innerSeekBar");
            throw null;
        }
        objArr[0] = Integer.valueOf(finderSliderSeekBar2.getLeftSliderBound());
        objArr[1] = Float.valueOf(fD);
        objArr[2] = Integer.valueOf(fi5.d.b(this.f140086e * fD));
        objArr[3] = Integer.valueOf(this.f140086e);
        m2.j("RecyclerThumbSeekBar", "computeStartPercent x : [%d] ret[%f] seekLoopStartTime[%d] durationMs[%d]", objArr);
        return fD;
    }

    public final float d(int i16, boolean z16) {
        Number numberValueOf;
        if (this.f140091m == null) {
            return 0.0f;
        }
        RecyclerView recyclerView = this.f140094p;
        if (recyclerView == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        View viewJ0 = recyclerView.j0(i16, 0.0f);
        if (viewJ0 == null) {
            m2.s("RecyclerThumbSeekBar", "getPositionInTotalRange x[%d] isEnd[%b], view is null.", Integer.valueOf(i16), Boolean.valueOf(z16));
            return 0.0f;
        }
        RecyclerView recyclerView2 = this.f140094p;
        if (recyclerView2 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        int iT0 = recyclerView2.t0(viewJ0);
        f0 f0Var = this.f140091m;
        kotlin.jvm.internal.o.d(f0Var);
        float left = (i16 - viewJ0.getLeft()) / this.f140088g;
        if (iT0 == f0Var.getItemCount() - 1) {
            numberValueOf = Integer.valueOf(this.f140086e);
        } else if (iT0 == 0) {
            numberValueOf = 0;
        } else {
            numberValueOf = Float.valueOf(((iT0 - 1) * r2) + (left * this.f140098t));
        }
        return ji5.p.e(numberValueOf.floatValue() / this.f140086e, 0.0f, 1.0f);
    }

    public final void e() {
        RecyclerView recyclerView = new RecyclerView(getContext(), null);
        this.f140094p = recyclerView;
        recyclerView.setOverScrollMode(2);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext(), 0, false);
        RecyclerView recyclerView2 = this.f140094p;
        if (recyclerView2 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        recyclerView2.setLayoutManager(linearLayoutManager);
        is4.a.h(getContext(), R.dimen.ad_);
        this.f140092n = is4.a.h(getContext(), R.dimen.ad9);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        RecyclerView recyclerView3 = this.f140094p;
        if (recyclerView3 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        addView(recyclerView3, layoutParams);
        FinderSliderSeekBar finderSliderSeekBar = new FinderSliderSeekBar(getContext());
        this.f140095q = finderSliderSeekBar;
        finderSliderSeekBar.setBlackMastPaintColor(is4.a.d(getContext(), R.color.f36329p5));
        FinderSliderSeekBar finderSliderSeekBar2 = this.f140095q;
        if (finderSliderSeekBar2 == null) {
            kotlin.jvm.internal.o.o("innerSeekBar");
            throw null;
        }
        finderSliderSeekBar2.setBorderColor(is4.a.d(getContext(), R.color.f36328p4));
        FinderSliderSeekBar finderSliderSeekBar3 = this.f140095q;
        if (finderSliderSeekBar3 == null) {
            kotlin.jvm.internal.o.o("innerSeekBar");
            throw null;
        }
        finderSliderSeekBar3.setEnableOldBorder(false);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
        FinderSliderSeekBar finderSliderSeekBar4 = this.f140095q;
        if (finderSliderSeekBar4 == null) {
            kotlin.jvm.internal.o.o("innerSeekBar");
            throw null;
        }
        addView(finderSliderSeekBar4, layoutParams2);
        FinderSliderSeekBar finderSliderSeekBar5 = this.f140095q;
        if (finderSliderSeekBar5 == null) {
            kotlin.jvm.internal.o.o("innerSeekBar");
            throw null;
        }
        finderSliderSeekBar5.setOnSliderTouchListener(this.f140102x);
        RecyclerView recyclerView4 = this.f140094p;
        if (recyclerView4 != null) {
            recyclerView4.f(this.f140101w);
        } else {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
    }

    /* renamed from: getDurationMs, reason: from getter */
    public int getF140086e() {
        return this.f140086e;
    }

    public void setCurrentCursorPosition(float f16) {
        FinderSliderSeekBar finderSliderSeekBar = this.f140095q;
        if (finderSliderSeekBar == null) {
            kotlin.jvm.internal.o.o("innerSeekBar");
            throw null;
        }
        float left = 0.0f;
        if (this.f140091m != null) {
            float itemCount = (r2.getItemCount() - 2) * f16;
            int iFloor = (int) Math.floor(itemCount);
            float f17 = itemCount - iFloor;
            RecyclerView recyclerView = this.f140094p;
            if (recyclerView == null) {
                kotlin.jvm.internal.o.o("recyclerView");
                throw null;
            }
            h3 h3VarO0 = recyclerView.o0(iFloor + 1);
            if (h3VarO0 != null) {
                View itemView = h3VarO0.itemView;
                kotlin.jvm.internal.o.f(itemView, "itemView");
                left = (itemView.getLeft() + (itemView.getWidth() * f17)) / getWidth();
            }
        }
        finderSliderSeekBar.setCursorPos(left);
    }

    public void setOnPreparedListener(g preparedListener) {
        kotlin.jvm.internal.o.g(preparedListener, "preparedListener");
        this.f140089h = preparedListener;
    }

    public void setThumbBarSeekListener(h l16) {
        kotlin.jvm.internal.o.g(l16, "l");
        this.f140090i = l16;
    }

    public RecyclerThumbSeekBarExtend(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f140086e = -1;
        this.f140093o = new ArrayList();
        this.f140099u = new i(4, new n0(this));
        this.f140100v = new j0(this);
        this.f140101w = new o0(this);
        this.f140102x = new k0(this);
        this.f140103y = 1;
        this.f140104z = 2;
        this.A = 3;
        e();
    }
}
