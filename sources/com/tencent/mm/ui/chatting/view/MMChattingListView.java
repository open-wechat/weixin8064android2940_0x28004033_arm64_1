package com.tencent.mm.ui.chatting.view;

import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.SpannableString;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.y;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.tools.ChattingRecyclerView;
import com.tencent.mm.pluginsdk.ui.tools.ScrollControlRecyclerView;
import com.tencent.mm.pluginsdk.ui.tools.l3;
import com.tencent.mm.pluginsdk.ui.tools.m3;
import com.tencent.mm.repairer.config.chatting.RepairerConfigMsgListTopPreLoadCount;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.base.MMPullDownView;
import com.tencent.mm.ui.chatting.bb;
import com.tencent.mm.ui.chatting.eb;
import com.tencent.mm.ui.chatting.layoutmanager.ChattingLinearLayoutManager;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.MMNeat7extView;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import kotlin.jvm.internal.o;
import pz4.t0;
import pz4.u0;
import pz4.v0;
import pz4.w0;
import tw4.j5;
import tw4.k5;
import tw4.l5;
import tw4.m5;
import tw4.o5;

/* loaded from: classes7.dex */
public class MMChattingListView extends MMPullDownView implements j5, k5, l5, o5, m5 {

    /* renamed from: x1 */
    public static final /* synthetic */ int f190296x1 = 0;
    public m3 T;
    public l3 U;
    public hz4.z V;
    public final Rect W;

    /* renamed from: l1 */
    public eb f190297l1;

    /* renamed from: p0 */
    public Paint f190298p0;

    /* renamed from: p1 */
    public boolean f190299p1;

    /* renamed from: q1 */
    public boolean f190300q1;

    /* renamed from: r1 */
    public Bundle f190301r1;

    /* renamed from: s1 */
    public int f190302s1;

    /* renamed from: t1 */
    public int f190303t1;

    /* renamed from: u1 */
    public int f190304u1;

    /* renamed from: v1 */
    public boolean f190305v1;

    /* renamed from: w1 */
    public boolean f190306w1;

    /* renamed from: x0 */
    public boolean f190307x0;

    /* renamed from: y0 */
    public boolean f190308y0;

    public MMChattingListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.W = new Rect();
        this.f190299p1 = false;
        this.f190300q1 = false;
        this.f190303t1 = -1;
        this.f190304u1 = Integer.MIN_VALUE;
        this.f190305v1 = false;
        this.f190306w1 = false;
        k(context);
    }

    private void setTopLoadViewRpt(final View view) {
        if (!(view.getContext() instanceof MMFragmentActivity)) {
            m2.e("MicroMsg.MMChattingListView", "setTopLoadViewRpt getContext error", null);
            return;
        }
        MMFragmentActivity lifecycleOwner = (MMFragmentActivity) getContext();
        boolean z16 = w0.f332019a;
        t0 t0Var = new t0();
        kotlin.jvm.internal.o.g(lifecycleOwner, "lifecycleOwner");
        Object tag = view.getTag(112828121);
        Boolean bool = Boolean.TRUE;
        if (kotlin.jvm.internal.o.b(tag, bool)) {
            return;
        }
        v0 v0Var = new v0(view, -208931566, t0Var);
        final kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        h0Var.f292782d = new u0(v0Var);
        view.getViewTreeObserver().addOnScrollChangedListener((ViewTreeObserver.OnScrollChangedListener) h0Var.f292782d);
        lifecycleOwner.getLifecycle().a(new androidx.lifecycle.f() { // from class: com.tencent.mm.ui.chatting.utils.TopLoadExpReportKt$onVisibilityChange$2
            @Override // androidx.lifecycle.f, androidx.lifecycle.h
            public void onDestroy(y owner) {
                o.g(owner, "owner");
                view.getViewTreeObserver().removeOnScrollChangedListener((ViewTreeObserver.OnScrollChangedListener) h0Var.f292782d);
            }
        });
        view.setTag(112828121, bool);
    }

    @Override // tw4.l5
    public boolean A6() {
        if (this.V.isLoading()) {
            return true;
        }
        this.f190302s1 = getCurCount();
        m2.j("MicroMsg.MMChattingListView", "[onBottomLoadData] mPreCount:" + this.f190302s1, null);
        hz4.z zVar = this.V;
        if (zVar != null) {
            zVar.a(hy4.m.ACTION_BOTTOM, false, this.f190301r1);
            this.f190301r1 = null;
            this.f190300q1 = false;
        }
        return false;
    }

    @Override // tw4.k5
    public boolean E0() {
        View childAt = getListView().getChildAt(getListView().getFirstVisiblePosition());
        return childAt != null && childAt.getTop() == 0;
    }

    @Override // tw4.o5
    public boolean a() {
        Bundle bundle;
        if (this.V.isLoading()) {
            return true;
        }
        this.f190302s1 = getCurCount();
        this.f190304u1 = Integer.MIN_VALUE;
        this.f190303t1 = -1;
        m2.j("MicroMsg.MMChattingListView", "[onTopLoadData] mPreCount:" + this.f190302s1 + " isForceTopLoadDataForPosition:" + this.f190300q1, null);
        if (this.V != null) {
            if (this.f190300q1 && (bundle = this.f190301r1) != null) {
                bundle.putInt("SCENE", 2);
            }
            this.V.a(this.f190300q1 ? hy4.m.ACTION_POSITION : hy4.m.ACTION_TOP, false, this.f190301r1);
        }
        this.f190301r1 = null;
        this.f190300q1 = false;
        return false;
    }

    @Override // com.tencent.mm.ui.base.MMPullDownView
    public void e(boolean z16, int i16) {
        m2.j("MicroMsg.MMChattingListView", "[forceTopLoadData] start:" + z16 + " isForceTopLoadDataForPosition:" + this.f190300q1, null);
        if (this.f190300q1) {
            return;
        }
        f(z16, i16, false);
    }

    @Override // com.tencent.mm.ui.base.MMPullDownView
    public void g() {
        super.g();
        if (this.f190299p1) {
            setTopLoadViewRpt(getChildAt(0));
        }
    }

    public l3 getBaseAdapter() {
        return this.U;
    }

    public int getBottomSpace() {
        int height = this.T.getHeight() - this.T.getPaddingBottom();
        if (this.T.getChildCount() <= 0) {
            return height;
        }
        View childAt = getListView().getChildAt(getListView().getChildCount() - 1);
        if (childAt == null || this.T.getLastVisiblePosition() != ((ChattingRecyclerView) this.T).q().getCount() - 1) {
            return 0;
        }
        return height - childAt.getBottom();
    }

    public int getCurCount() {
        l3 l3Var = this.U;
        if (l3Var == null) {
            return 0;
        }
        return l3Var.getCount();
    }

    public m3 getListView() {
        return this.T;
    }

    public int getPreCount() {
        return this.f190302s1;
    }

    public int getPreloadFirstVisitPos() {
        return this.f190303t1;
    }

    public int getPreloadFirstVisitViewTop() {
        return this.f190304u1;
    }

    @Override // com.tencent.mm.ui.base.MMPullDownView
    public boolean h() {
        if (((hx4.w) ((hz4.e) this.V).f265891b.f315255c.a(hx4.w.class)) != null) {
            return ((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) ((hz4.e) this.V).f265891b.f315255c.a(hx4.w.class))).H1;
        }
        return false;
    }

    @Override // com.tencent.mm.ui.base.MMPullDownView
    public boolean i() throws NumberFormatException {
        int i16;
        boolean z16 = this.V instanceof hz4.m;
        try {
            i16 = Integer.parseInt(qy1.d.g().f(new RepairerConfigMsgListTopPreLoadCount()));
        } catch (Exception e16) {
            m2.n("MicroMsg.MMChattingListView", e16, "", new Object[0]);
            i16 = 0;
        }
        return ((i16 > 0) && z16) ? false : true;
    }

    public final void k(Context context) {
        Paint paint = new Paint();
        this.f190298p0 = paint;
        paint.setColor(-16777216);
        ScrollControlRecyclerView scrollControlRecyclerView = (ScrollControlRecyclerView) LayoutInflater.from(this.f185946y).inflate(R.layout.xy, (ViewGroup) null);
        scrollControlRecyclerView.setOnDrawListener(new n(this));
        scrollControlRecyclerView.setItemAnimator(null);
        scrollControlRecyclerView.setLayoutAnimation(null);
        scrollControlRecyclerView.setLayoutManager(new ChattingLinearLayoutManager(getContext()));
        oh5.g gVar = com.tencent.mm.ui.chatting.adapter.m.f186799a;
        scrollControlRecyclerView.setRecycledViewPool(new c75.a(50));
        this.T = scrollControlRecyclerView;
        scrollControlRecyclerView.setBackgroundDrawable(null);
        this.T.setSelector(R.drawable.aoc);
        this.T.setCacheColorHint(0);
        this.T.setDivider(null);
        this.T.setPadding(0, 0, 0, is4.a.b(context, 6));
        this.T.setClipToPadding(false);
        this.T.setScrollBarStyle(TPMediaCodecProfileLevel.HEVCHighTierLevel62);
        this.T.setId(R.id.bp0);
        setOverScrollMode(2);
        addView(this.T.d(), new FrameLayout.LayoutParams(-1, -1));
        setCanOverScrool(false);
        d(false);
        c(false);
        setTopViewVisible(true);
        setOnBottomLoadDataListener(this);
        setOnTopLoadDataListener(this);
        setOnPreTopLoadDataListener(this);
        setAtBottomCallBack(this);
        setAtTopCallBack(this);
        setIsBottomShowAll(true);
        setIsTopShowAll(false);
        setBottomViewVisible(true);
        setNestedOverScrollEnabled(true);
        this.f190308y0 = false;
    }

    public void l() {
        int firstVisiblePosition = this.T.getFirstVisiblePosition();
        ChattingRecyclerView chattingRecyclerView = (ChattingRecyclerView) this.T;
        chattingRecyclerView.getFirstVisiblePosition();
        h3 h3VarO0 = chattingRecyclerView.o0(firstVisiblePosition);
        View view = h3VarO0 != null ? h3VarO0.itemView : null;
        if (firstVisiblePosition < 0 || view == null) {
            return;
        }
        this.f190304u1 = view.getTop();
        this.f190303t1 = firstVisiblePosition - this.T.getHeaderViewsCount();
        this.T.getHeaderViewsCount();
    }

    public void m(int i16, wn4.d dVar) throws Exception {
        this.f190308y0 = true;
        if (oj.C()) {
            this.f190298p0.setColor(getResources().getColor(R.color.an));
        } else {
            this.f190298p0.setColor(getResources().getColor(R.color.f3));
        }
        m2.j("MicroMsg.MMChattingListView", "[newStyle] setfalse" + this.f190308y0, null);
        int iMax = Math.max(0, i16);
        m3 m3Var = this.T;
        if (m3Var == null) {
            m2.e("MicroMsg.MMChattingListView", "null == listView index:%s", Integer.valueOf(iMax));
            return;
        }
        ChattingRecyclerView chattingRecyclerView = (ChattingRecyclerView) m3Var;
        chattingRecyclerView.getFirstVisiblePosition();
        h3 h3VarO0 = chattingRecyclerView.o0(iMax);
        View view = h3VarO0 != null ? h3VarO0.itemView : null;
        if (view == null) {
            m2.e("MicroMsg.MMChattingListView", "null == view index:%s", Integer.valueOf(iMax));
            return;
        }
        m2.j("MicroMsg.MMChattingListView", "[setHighLightChild] index:%s view rect:%s headerCount:%s", Integer.valueOf(iMax), new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()), Integer.valueOf(this.T.getHeaderViewsCount()));
        ValueAnimator valueAnimatorOfPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder(oj.C() ? PropertyValuesHolder.ofFloat("alpha", 0.0f, 0.08f, 0.08f, 0.08f, 0.08f, 0.08f, 0.0f) : PropertyValuesHolder.ofFloat("alpha", 0.0f, 0.1f, 0.1f, 0.1f, 0.1f, 0.1f, 0.0f));
        TextView textView = (TextView) view.findViewById(R.id.br1);
        if (textView == null || textView.getVisibility() != 0) {
            this.f190307x0 = false;
        } else {
            this.f190307x0 = true;
        }
        view.clearAnimation();
        if (dVar != null && (view.findViewById(R.id.bkl) instanceof MMNeat7extView)) {
            final MMNeat7extView mMNeat7extView = (MMNeat7extView) view.findViewById(R.id.bkl);
            CharSequence charSequenceA = mMNeat7extView.a();
            eb ebVar = this.f190297l1;
            if (ebVar != null) {
                ebVar.b();
                this.f190297l1 = null;
            }
            bb bbVar = new bb(mMNeat7extView);
            bbVar.f186861d = true;
            eb ebVar2 = new eb(bbVar, null);
            this.f190297l1 = ebVar2;
            ebVar2.f188508e = dVar.f394024a;
            ebVar2.f188509f = dVar.f394025b;
            SpannableString spannableString = new SpannableString(charSequenceA);
            ebVar2.a(spannableString, getContext().getResources().getColor(R.color.Brand_Alpha_0_3));
            if (mMNeat7extView.isLongClickable()) {
                m2.j("MicroMsg.MMChattingListView", "[setHighLightChild] should locate high select text,disable long click first", null);
                mMNeat7extView.setLongClickable(false);
                mMNeat7extView.postDelayed(new Runnable() { // from class: com.tencent.mm.ui.chatting.view.MMChattingListView$$a
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i17 = MMChattingListView.f190296x1;
                        mMNeat7extView.setLongClickable(true);
                    }
                }, this.f190297l1.f188512i);
            }
            mMNeat7extView.c(spannableString, TextView.BufferType.SPANNABLE, null);
        }
        valueAnimatorOfPropertyValuesHolder.addUpdateListener(new q(this, view));
        valueAnimatorOfPropertyValuesHolder.addListener(new r(this));
        valueAnimatorOfPropertyValuesHolder.setDuration(1150L);
        valueAnimatorOfPropertyValuesHolder.start();
    }

    @Override // com.tencent.mm.ui.base.MMPullDownView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        if (this.f190305v1) {
            this.f190305v1 = false;
            this.f190306w1 = true;
        }
    }

    public void setAdapter(l3 l3Var) {
        this.U = l3Var;
        getListView().h(this.U);
    }

    public void setHighLightChild(int i16) {
        int iMax = Math.max(0, i16);
        m3 m3Var = this.T;
        if (m3Var == null) {
            m2.e("MicroMsg.MMChattingListView", "null == listView index:%s", Integer.valueOf(iMax));
            return;
        }
        View childAt = m3Var.getChildAt(iMax);
        if (childAt == null) {
            m2.e("MicroMsg.MMChattingListView", "null == view index:%s", Integer.valueOf(iMax));
            return;
        }
        if (childAt.getBottom() - childAt.getTop() <= 0) {
            m3 m3Var2 = this.T;
            childAt = m3Var2.getChildAt(m3Var2.getHeaderViewsCount() + iMax);
        }
        if (childAt == null) {
            m2.e("MicroMsg.MMChattingListView", "null == view index:%s", Integer.valueOf(iMax + this.T.getHeaderViewsCount()));
            return;
        }
        m2.j("MicroMsg.MMChattingListView", "[setHighLightChild] index:%s view rect:%s headerCount:%s", Integer.valueOf(iMax), new Rect(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom()), Integer.valueOf(this.T.getHeaderViewsCount()));
        ValueAnimator valueAnimatorOfPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofFloat("alpha", 0.0f, 0.85f, 0.85f, 0.85f, 0.85f, 0.85f, 0.0f));
        valueAnimatorOfPropertyValuesHolder.addUpdateListener(new o(this, childAt));
        valueAnimatorOfPropertyValuesHolder.addListener(new p(this));
        valueAnimatorOfPropertyValuesHolder.setDuration(1600L);
        valueAnimatorOfPropertyValuesHolder.start();
    }

    public void setHighLightChildNew(int i16) throws Exception {
        m(i16, null);
    }

    public void setLoadExecutor(hz4.z zVar) {
        hz4.z zVar2 = this.V;
        if (zVar2 != null) {
            ((hz4.e) zVar2).f265894e = null;
        }
        this.V = zVar;
        m2.j("MicroMsg.MMChattingListView", "initResetLoadStateListener", null);
        ((hz4.e) this.V).f265894e = new m(this);
    }

    @Override // tw4.j5
    public boolean x5() {
        View childAt = getListView().getChildAt(getListView().getChildCount() - 1);
        if (childAt == null) {
            return true;
        }
        return childAt.getBottom() <= getListView().getHeight() - getListView().getPaddingBottom() && getListView().getLastVisiblePosition() == getListView().q().getCount() - 1;
    }

    public MMChattingListView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.W = new Rect();
        this.f190299p1 = false;
        this.f190300q1 = false;
        this.f190303t1 = -1;
        this.f190304u1 = Integer.MIN_VALUE;
        this.f190305v1 = false;
        this.f190306w1 = false;
        k(context);
    }
}
