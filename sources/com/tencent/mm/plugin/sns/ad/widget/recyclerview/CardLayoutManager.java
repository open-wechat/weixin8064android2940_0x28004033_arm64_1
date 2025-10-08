package com.tencent.mm.plugin.sns.ad.widget.recyclerview;

import android.os.Handler;
import android.util.SparseBooleanArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.h3;
import androidx.recyclerview.widget.w2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import vv3.a;
import vv3.b;
import vv3.c;
import vv3.d;
import vv3.e;

/* loaded from: classes14.dex */
public class CardLayoutManager extends RecyclerView.LayoutManager {

    /* renamed from: d, reason: collision with root package name */
    public int f153994d;

    /* renamed from: h, reason: collision with root package name */
    public int f153998h;

    /* renamed from: p, reason: collision with root package name */
    public final a f154003p;

    /* renamed from: r, reason: collision with root package name */
    public d f154005r;

    /* renamed from: t, reason: collision with root package name */
    public final RecyclerView f154007t;

    /* renamed from: u, reason: collision with root package name */
    public c f154008u;

    /* renamed from: y, reason: collision with root package name */
    public int f154012y;

    /* renamed from: e, reason: collision with root package name */
    public int f153995e = -1;

    /* renamed from: f, reason: collision with root package name */
    public int f153996f = -1;

    /* renamed from: g, reason: collision with root package name */
    public final int f153997g = 3;

    /* renamed from: i, reason: collision with root package name */
    public int f153999i = Integer.MIN_VALUE;

    /* renamed from: m, reason: collision with root package name */
    public int f154000m = Integer.MIN_VALUE;

    /* renamed from: n, reason: collision with root package name */
    public float f154001n = 0.0f;

    /* renamed from: o, reason: collision with root package name */
    public boolean f154002o = true;

    /* renamed from: q, reason: collision with root package name */
    public int f154004q = 0;

    /* renamed from: v, reason: collision with root package name */
    public boolean f154009v = false;

    /* renamed from: w, reason: collision with root package name */
    public boolean f154010w = false;

    /* renamed from: x, reason: collision with root package name */
    public int f154011x = 0;

    /* renamed from: z, reason: collision with root package name */
    public boolean f154013z = true;

    /* renamed from: s, reason: collision with root package name */
    public final e f154006s = new e(this);

    public CardLayoutManager(RecyclerView recyclerView) {
        this.f154007t = recyclerView;
        if (recyclerView == null) {
            m2.e("SnsAd.CardLayoutManager", "the layout manager will not work properly, because of null recycler view!!!", null);
            return;
        }
        recyclerView.setOnFlingListener(new b(this));
        this.f154003p = new a(recyclerView.getContext(), this);
        m2.j("SnsAd.CardLayoutManager", "new CardLayoutManager, and recyclerView hashCode is " + recyclerView.hashCode(), null);
    }

    public void A(d dVar) {
        SnsMethodCalculate.markStartTimeMs("setLayoutHelper", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
        this.f154005r = dVar;
        if (dVar != null) {
            SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager$LayoutHelper");
            dVar.getClass();
            SnsMethodCalculate.markStartTimeMs("setLayoutManager", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager$LayoutHelper");
            dVar.f386959c = this;
            SnsMethodCalculate.markEndTimeMs("setLayoutManager", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager$LayoutHelper");
            SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager$LayoutHelper");
        }
        SnsMethodCalculate.markEndTimeMs("setLayoutHelper", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
    }

    public void B(c cVar) {
        SnsMethodCalculate.markStartTimeMs("setScrollStateChangedListener", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
        this.f154008u = cVar;
        SnsMethodCalculate.markEndTimeMs("setScrollStateChangedListener", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
    }

    public int C(int i16) {
        SnsMethodCalculate.markStartTimeMs("virtualPositionToAdapterPosition", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
        int i17 = this.f153998h;
        if (i17 == 0) {
            SnsMethodCalculate.markEndTimeMs("virtualPositionToAdapterPosition", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
            return 0;
        }
        if (i16 >= 0) {
            int i18 = i16 % i17;
            SnsMethodCalculate.markEndTimeMs("virtualPositionToAdapterPosition", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
            return i18;
        }
        if (i16 % i17 == 0) {
            SnsMethodCalculate.markEndTimeMs("virtualPositionToAdapterPosition", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
            return 0;
        }
        int i19 = i17 + (i16 % i17);
        SnsMethodCalculate.markEndTimeMs("virtualPositionToAdapterPosition", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
        return i19;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollHorizontally() {
        SnsMethodCalculate.markStartTimeMs("canScrollHorizontally", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
        boolean z16 = this.f153995e > 0 && this.f153996f > 0;
        SnsMethodCalculate.markEndTimeMs("canScrollHorizontally", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
        return z16;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        SnsMethodCalculate.markStartTimeMs("generateDefaultLayoutParams", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
        RecyclerView.LayoutParams layoutParams = new RecyclerView.LayoutParams(-2, -2);
        SnsMethodCalculate.markEndTimeMs("generateDefaultLayoutParams", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
        return layoutParams;
    }

    public void m(w2 w2Var) {
        SnsMethodCalculate.markStartTimeMs("calculateChildViewSize", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
        d dVar = this.f154005r;
        if (dVar == null) {
            SnsMethodCalculate.markEndTimeMs("calculateChildViewSize", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
            return;
        }
        View viewF = w2Var.f(0);
        dVar.a(viewF);
        addView(viewF);
        measureChildWithMargins(viewF, 0, 0);
        this.f153995e = getDecoratedMeasuredWidth(viewF);
        this.f153996f = getDecoratedMeasuredHeight(viewF);
        SnsMethodCalculate.markStartTimeMs("setVisibleCount", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager$LayoutHelper");
        dVar.f386960d = this.f153997g;
        SnsMethodCalculate.markEndTimeMs("setVisibleCount", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager$LayoutHelper");
        int i16 = this.f153995e;
        int i17 = this.f153996f;
        SnsMethodCalculate.markStartTimeMs("setChildViewSize", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager$LayoutHelper");
        dVar.f386957a = i16;
        dVar.f386958b = i17;
        SnsMethodCalculate.markEndTimeMs("setChildViewSize", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager$LayoutHelper");
        SnsMethodCalculate.markEndTimeMs("calculateChildViewSize", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
    }

    public final int n(int i16) {
        SnsMethodCalculate.markStartTimeMs("calculateFixedPosition", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
        if (!this.f154013z && i16 == this.f153998h - 1 && this.f154004q == 2) {
            this.f154004q = 0;
            SnsMethodCalculate.markEndTimeMs("calculateFixedPosition", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
            return i16;
        }
        int i17 = this.f154004q;
        this.f154004q = 0;
        if (i17 == 2) {
            int i18 = i16 + 1;
            SnsMethodCalculate.markEndTimeMs("calculateFixedPosition", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
            return i18;
        }
        if (i17 == 1) {
            SnsMethodCalculate.markEndTimeMs("calculateFixedPosition", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
            return i16;
        }
        if (q() < 0.5f) {
            SnsMethodCalculate.markEndTimeMs("calculateFixedPosition", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
            return i16;
        }
        int i19 = i16 + 1;
        SnsMethodCalculate.markEndTimeMs("calculateFixedPosition", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
        return i19;
    }

    public void o() {
        SnsMethodCalculate.markStartTimeMs("cancelScrollToNextItemDelay", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
        try {
            a aVar = this.f154003p;
            if (aVar != null) {
                aVar.a();
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("cancelScrollToNextItemDelay", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onDetachedFromWindow(RecyclerView recyclerView, w2 w2Var) {
        SnsMethodCalculate.markStartTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
        super.onDetachedFromWindow(recyclerView, w2Var);
        if (this.f154012y == 0) {
            this.f153994d = 0;
            this.f154000m = Integer.MIN_VALUE;
        }
        SnsMethodCalculate.markEndTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(w2 w2Var, e3 e3Var) {
        int iB;
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("onLayoutChildren", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
        this.f154009v = false;
        if (e3Var == null || w2Var == null) {
            m2.e("SnsAd.CardLayoutManager", "the state or recycler is null!!! Right?", null);
            SnsMethodCalculate.markEndTimeMs("onLayoutChildren", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
            return;
        }
        try {
            iB = e3Var.b();
            this.f153998h = iB;
            z16 = e3Var.f7703g;
        } catch (Throwable unused) {
        }
        if (iB != 0 && !z16) {
            if (this.f153995e == -1 || this.f153996f == -1) {
                m(w2Var);
            }
            detachAndScrapAttachedViews(w2Var);
            v(w2Var, 0);
            SnsMethodCalculate.markEndTimeMs("onLayoutChildren", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
            return;
        }
        removeAndRecycleAllViews(w2Var);
        SnsMethodCalculate.markEndTimeMs("onLayoutChildren", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutCompleted(e3 e3Var) {
        SnsMethodCalculate.markStartTimeMs("onLayoutCompleted", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
        try {
            super.onLayoutCompleted(e3Var);
            if (!this.f154009v) {
                w(this.f154000m, this.f153999i, 0);
            }
            this.f154009v = true;
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("onLayoutCompleted", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onMeasure(w2 w2Var, e3 e3Var, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onMeasure", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
        try {
            d dVar = this.f154005r;
            if (dVar == null || !dVar.c(w2Var, e3Var, i16, i17)) {
                super.onMeasure(w2Var, e3Var, i16, i17);
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("onMeasure", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onScrollStateChanged(int i16) {
        SnsMethodCalculate.markStartTimeMs("onScrollStateChanged", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
        try {
            x(i16);
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("onScrollStateChanged", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
    }

    public int p() {
        SnsMethodCalculate.markStartTimeMs("getCurrentAdapterPosition", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
        try {
            if (this.f154009v) {
                int iC = C(this.f154000m);
                SnsMethodCalculate.markEndTimeMs("getCurrentAdapterPosition", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
                return iC;
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("getCurrentAdapterPosition", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
        return -1;
    }

    public float q() {
        SnsMethodCalculate.markStartTimeMs("getFirstVisibleViewScrollPercent", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
        int i16 = this.f153995e;
        if (i16 <= 0 || this.f153996f <= 0) {
            SnsMethodCalculate.markEndTimeMs("getFirstVisibleViewScrollPercent", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
            return 0.0f;
        }
        int i17 = this.f153994d;
        if (i17 >= 0) {
            float f16 = ((i17 % i16) * 1.0f) / i16;
            SnsMethodCalculate.markEndTimeMs("getFirstVisibleViewScrollPercent", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
            return f16;
        }
        if (i17 % i16 == 0) {
            SnsMethodCalculate.markEndTimeMs("getFirstVisibleViewScrollPercent", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
            return 0.0f;
        }
        float f17 = (((i17 % i16) * 1.0f) / i16) + 1.0f;
        SnsMethodCalculate.markEndTimeMs("getFirstVisibleViewScrollPercent", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
        return f17;
    }

    public int r() {
        SnsMethodCalculate.markStartTimeMs("getFirstVisibleViewVirtualPosition", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
        int i16 = this.f153995e;
        if (i16 <= 0 || this.f153996f <= 0) {
            SnsMethodCalculate.markEndTimeMs("getFirstVisibleViewVirtualPosition", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
            return 0;
        }
        int iFloor = (int) Math.floor((this.f153994d * 1.0d) / i16);
        SnsMethodCalculate.markEndTimeMs("getFirstVisibleViewVirtualPosition", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
        return iFloor;
    }

    public int s() {
        SnsMethodCalculate.markStartTimeMs("getLastVisibleViewVirtualPosition", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
        int iR = r();
        boolean z16 = this.f154013z;
        int i16 = this.f153997g;
        if (z16) {
            int i17 = iR + i16;
            SnsMethodCalculate.markEndTimeMs("getLastVisibleViewVirtualPosition", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
            return i17;
        }
        int iMin = Math.min(iR + i16, this.f153998h - 1);
        SnsMethodCalculate.markEndTimeMs("getLastVisibleViewVirtualPosition", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
        return iMin;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int i16, w2 w2Var, e3 e3Var) {
        e eVar = this.f154006s;
        SnsMethodCalculate.markStartTimeMs("scrollHorizontallyBy", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
        try {
            eVar.getClass();
            SnsMethodCalculate.markStartTimeMs("reverseValue", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager$LayoutManagerRecycleHelper");
            SparseBooleanArray sparseBooleanArray = eVar.f386961a;
            if (sparseBooleanArray == null) {
                SnsMethodCalculate.markEndTimeMs("reverseValue", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager$LayoutManagerRecycleHelper");
            } else {
                for (int i17 = 0; i17 < sparseBooleanArray.size(); i17++) {
                    sparseBooleanArray.put(sparseBooleanArray.keyAt(i17), false);
                }
                SnsMethodCalculate.markEndTimeMs("reverseValue", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager$LayoutManagerRecycleHelper");
            }
            this.f153994d += i16;
            if (!this.f154013z) {
                int iB = is4.a.b(a3.f181960a, 64) * 2;
                int i18 = this.f153998h - 1;
                SnsMethodCalculate.markStartTimeMs("getPositionOffset", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
                int i19 = i18 * this.f153995e;
                SnsMethodCalculate.markEndTimeMs("getPositionOffset", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
                int i26 = i19 + iB;
                int i27 = this.f153994d;
                if (i27 > i26) {
                    this.f153994d = i26;
                } else if (i27 < 0) {
                    this.f153994d = 0;
                }
            }
            detachAndScrapAttachedViews(w2Var);
            v(w2Var, i16);
            eVar.a(w2Var);
            SnsMethodCalculate.markEndTimeMs("scrollHorizontallyBy", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
            return i16;
        } catch (Throwable unused) {
            SnsMethodCalculate.markEndTimeMs("scrollHorizontallyBy", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
            return 0;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, e3 e3Var, int i16) {
        SnsMethodCalculate.markStartTimeMs("smoothScrollToPosition", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
        if (e3Var == null || this.f153995e == 0 || this.f153996f == 0) {
            SnsMethodCalculate.markEndTimeMs("smoothScrollToPosition", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
            return;
        }
        if (e3Var.b() == 0) {
            SnsMethodCalculate.markEndTimeMs("smoothScrollToPosition", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("getPositionOffset", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
        int i17 = i16 * this.f153995e;
        SnsMethodCalculate.markEndTimeMs("getPositionOffset", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
        recyclerView.smoothScrollBy(i17 - this.f153994d, 0);
        SnsMethodCalculate.markEndTimeMs("smoothScrollToPosition", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
    }

    public h3 t(int i16) {
        SnsMethodCalculate.markStartTimeMs("getViewHolderByAdapterPosition", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
        RecyclerView recyclerView = this.f154007t;
        if (recyclerView == null) {
            SnsMethodCalculate.markEndTimeMs("getViewHolderByAdapterPosition", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
            return null;
        }
        try {
            for (int childCount = recyclerView.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = recyclerView.getChildAt(childCount);
                if (recyclerView.t0(childAt) == i16) {
                    h3 h3VarV0 = recyclerView.v0(childAt);
                    SnsMethodCalculate.markEndTimeMs("getViewHolderByAdapterPosition", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
                    return h3VarV0;
                }
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("getViewHolderByAdapterPosition", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
        return null;
    }

    public boolean u() {
        SnsMethodCalculate.markStartTimeMs("isCurrentLastItem", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
        int iR = r();
        boolean z16 = (s() - iR) + 1 == 1 && iR == this.f153998h - 1;
        SnsMethodCalculate.markEndTimeMs("isCurrentLastItem", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
        return z16;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void v(androidx.recyclerview.widget.w2 r19, int r20) {
        /*
            r18 = this;
            r0 = r18
            java.lang.String r1 = "layoutChildView"
            java.lang.String r2 = "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r1, r2)
            int r3 = r0.f153998h
            if (r3 == 0) goto Lb1
            int r3 = r0.f153995e
            if (r3 <= 0) goto Lb1
            int r3 = r0.f153996f
            if (r3 <= 0) goto Lb1
            vv3.d r3 = r0.f154005r
            if (r3 != 0) goto L1c
            goto Lb1
        L1c:
            int r3 = r18.r()
            int r4 = r18.s()
            float r5 = r18.q()
            vv3.d r6 = r0.f154005r
            r6.d()
            int r6 = r4 - r3
            r7 = 1
            int r6 = r6 + r7
            float r8 = r0.f154001n
            r9 = 1056964608(0x3f000000, float:0.5)
            int r8 = (r8 > r9 ? 1 : (r8 == r9 ? 0 : -1))
            if (r8 <= 0) goto L40
            int r8 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r8 >= 0) goto L40
            if (r20 >= 0) goto L40
            r5 = r9
        L40:
            r15 = r3
        L41:
            if (r15 > r4) goto L98
            int r14 = r0.C(r15)
            if (r14 < 0) goto L91
            int r8 = r0.f153998h
            if (r14 >= r8) goto L91
            r13 = r19
            android.view.View r11 = r13.f(r14)
            vv3.d r8 = r0.f154005r
            r8.a(r11)
            if (r11 == 0) goto L91
            vv3.e r12 = r0.f154006s
            if (r12 == 0) goto L91
            r8 = 0
            r0.addView(r11, r8)
            r0.measureChildWithMargins(r11, r8, r8)
            vv3.d r8 = r0.f154005r
            int r9 = r0.f153994d
            int r16 = r15 - r3
            r10 = r5
            r17 = r12
            r12 = r16
            r13 = r20
            r16 = r4
            r4 = r14
            r14 = r6
            r8.b(r9, r10, r11, r12, r13, r14)
            r17.getClass()
            java.lang.String r8 = "setPositionValue"
            java.lang.String r9 = "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager$LayoutManagerRecycleHelper"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r8, r9)
            r10 = r17
            android.util.SparseBooleanArray r10 = r10.f386961a
            if (r10 == 0) goto L8d
            r10.append(r4, r7)
        L8d:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r8, r9)
            goto L93
        L91:
            r16 = r4
        L93:
            int r15 = r15 + 1
            r4 = r16
            goto L41
        L98:
            r0.f154001n = r5
            java.lang.String r4 = "updateVisibleItemPosition"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r4, r2)
            int r5 = r0.f154000m
            if (r5 == r3) goto Laa
            r0.f153999i = r5
            r0.f154000m = r3
            r0.f154010w = r7
        Laa:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r4, r2)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r1, r2)
            return
        Lb1:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager.v(androidx.recyclerview.widget.w2, int):void");
    }

    public final void w(int i16, int i17, int i18) {
        SnsMethodCalculate.markStartTimeMs("notifyVisibleItemChanged", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
        boolean z16 = this.f154010w;
        c cVar = this.f154008u;
        if (z16 && cVar != null && i16 != Integer.MIN_VALUE) {
            cVar.a(this, C(i16), i17 != Integer.MIN_VALUE ? C(i17) : -1, i18);
        }
        this.f154010w = false;
        SnsMethodCalculate.markEndTimeMs("notifyVisibleItemChanged", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
    }

    public void x(int i16) {
        SnsMethodCalculate.markStartTimeMs("onScrollStateChangedInternal", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
        super.onScrollStateChanged(i16);
        c cVar = this.f154008u;
        if (cVar != null) {
            cVar.b(this, i16);
        }
        if (i16 == 0) {
            if (this.f154002o) {
                w(this.f154000m, this.f153999i, 1);
            } else {
                SnsMethodCalculate.markStartTimeMs("calculateAndScrollToFixedTarget", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
                int iN = n(r());
                SnsMethodCalculate.markStartTimeMs("scrollToTarget", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
                SnsMethodCalculate.markStartTimeMs("getPositionOffset", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
                int i17 = iN * this.f153995e;
                SnsMethodCalculate.markEndTimeMs("getPositionOffset", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
                this.f154007t.smoothScrollBy(i17 - this.f153994d, 0);
                SnsMethodCalculate.markEndTimeMs("scrollToTarget", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
                SnsMethodCalculate.markEndTimeMs("calculateAndScrollToFixedTarget", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
                this.f154002o = true;
            }
        } else if (i16 == 1) {
            this.f154002o = false;
            d dVar = this.f154005r;
            if (this.f154011x == 1 && dVar != null) {
                float fQ = q();
                dVar.d();
                if (fQ > 0.5f) {
                    this.f154010w = true;
                    this.f154011x = 0;
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("onScrollStateChangedInternal", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
    }

    public void y() {
        SnsMethodCalculate.markStartTimeMs("scrollToNextItem", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
        try {
            a aVar = this.f154003p;
            if (aVar != null) {
                aVar.getClass();
                SnsMethodCalculate.markStartTimeMs("scrollImmediately", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager$CardRecyclerViewScrollHelper");
                Handler handler = aVar.f386954d;
                if (handler != null) {
                    aVar.a();
                    handler.sendEmptyMessage(0);
                }
                SnsMethodCalculate.markEndTimeMs("scrollImmediately", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager$CardRecyclerViewScrollHelper");
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("scrollToNextItem", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
    }

    public void z(long j16) {
        SnsMethodCalculate.markStartTimeMs("scrollToNextItemDelay", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
        try {
            a aVar = this.f154003p;
            if (aVar != null && j16 > 0) {
                aVar.getClass();
                SnsMethodCalculate.markStartTimeMs("delayScroll", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager$CardRecyclerViewScrollHelper");
                Handler handler = aVar.f386954d;
                if (handler != null) {
                    aVar.a();
                    handler.sendEmptyMessageDelayed(0, j16);
                }
                SnsMethodCalculate.markEndTimeMs("delayScroll", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager$CardRecyclerViewScrollHelper");
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("scrollToNextItemDelay", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
    }
}
