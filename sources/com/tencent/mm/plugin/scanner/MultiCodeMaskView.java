package com.tencent.mm.plugin.scanner;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.RelativeLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.ui.lk;
import java.util.ArrayList;
import kotlin.Metadata;
import w80.y1;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\bB\u001b\b\u0016\u0012\u0006\u0010)\u001a\u00020(\u0012\b\u0010+\u001a\u0004\u0018\u00010*\u00a2\u0006\u0004\b,\u0010-B#\b\u0016\u0012\u0006\u0010)\u001a\u00020(\u0012\b\u0010+\u001a\u0004\u0018\u00010*\u0012\u0006\u0010.\u001a\u00020\u000b\u00a2\u0006\u0004\b,\u0010/J \u0010\u0007\u001a\u00020\u00062\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u0004H\u0002J\u000e\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bJ\u000e\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bR2\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\u0002j\b\u0012\u0004\u0012\u00020\u000e`\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R$\u0010\u001c\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR2\u0010 \u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001d\u0010\u0010\u001a\u0004\b\u001e\u0010\u0012\"\u0004\b\u001f\u0010\u0014R\"\u0010'\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&\u00a8\u00060"}, d2 = {"Lcom/tencent/mm/plugin/scanner/MultiCodeMaskView;", "Landroid/widget/RelativeLayout;", "Ljava/util/ArrayList;", "Lcom/tencent/mm/plugin/scanner/ImageQBarDataBean;", "Lkotlin/collections/ArrayList;", "srcDataList", "Loh5/f0;", "setCancelView", "Lcom/tencent/mm/plugin/scanner/e0;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnMultiCodeMaskViewListener", "", "offSet", "setTopOffset", "Landroid/view/View;", "m", "Ljava/util/ArrayList;", "getMGreenPointViewList", "()Ljava/util/ArrayList;", "setMGreenPointViewList", "(Ljava/util/ArrayList;)V", "mGreenPointViewList", "n", "Lcom/tencent/mm/plugin/scanner/e0;", "getMMultiCodeMaskViewListener", "()Lcom/tencent/mm/plugin/scanner/e0;", "setMMultiCodeMaskViewListener", "(Lcom/tencent/mm/plugin/scanner/e0;)V", "mMultiCodeMaskViewListener", "o", "getMSrcDataList", "setMSrcDataList", "mSrcDataList", "q", "I", "getTopOffSet", "()I", "setTopOffSet", "(I)V", "topOffSet", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "common-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class MultiCodeMaskView extends RelativeLayout {

    /* renamed from: v */
    public static final /* synthetic */ int f149293v = 0;

    /* renamed from: d */
    public final int f149294d;

    /* renamed from: e */
    public final int f149295e;

    /* renamed from: f */
    public final int f149296f;

    /* renamed from: g */
    public final int f149297g;

    /* renamed from: h */
    public final int f149298h;

    /* renamed from: i */
    public final int f149299i;

    /* renamed from: m, reason: from kotlin metadata */
    public ArrayList mGreenPointViewList;

    /* renamed from: n, reason: from kotlin metadata */
    public e0 mMultiCodeMaskViewListener;

    /* renamed from: o, reason: from kotlin metadata */
    public ArrayList mSrcDataList;

    /* renamed from: p */
    public int f149303p;

    /* renamed from: q, reason: from kotlin metadata */
    public int topOffSet;

    /* renamed from: r */
    public final e4 f149305r;

    /* renamed from: s */
    public ValueAnimator f149306s;

    /* renamed from: t */
    public final AccelerateInterpolator f149307t;

    /* renamed from: u */
    public final DecelerateInterpolator f149308u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiCodeMaskView(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        setClickable(true);
        this.f149294d = is4.a.h(getContext(), R.dimen.a6t);
        this.f149295e = is4.a.h(getContext(), R.dimen.a6u);
        this.f149296f = is4.a.h(getContext(), R.dimen.a6v);
        this.f149297g = is4.a.h(getContext(), R.dimen.a6w);
        this.f149298h = is4.a.h(getContext(), R.dimen.a6x);
        this.f149299i = lk.a(getContext(), 32);
        this.mGreenPointViewList = new ArrayList();
        this.mSrcDataList = new ArrayList();
        this.f149305r = new e4(Looper.getMainLooper(), (d4) new n0(this), true);
        this.f149307t = new AccelerateInterpolator(1.5f);
        this.f149308u = new DecelerateInterpolator(1.5f);
    }

    private final void setCancelView(ArrayList<ImageQBarDataBean> arrayList) {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.boc, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = this.f149295e;
        layoutParams.topMargin = this.f149296f;
        int i16 = this.f149297g;
        viewInflate.setPadding(i16, i16, i16, i16);
        addView(viewInflate, layoutParams);
        viewInflate.setOnClickListener(new o0(this, arrayList));
    }

    public final void a() {
        ValueAnimator valueAnimator = this.f149306s;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
        }
        ValueAnimator valueAnimator2 = this.f149306s;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllUpdateListeners();
        }
        ValueAnimator valueAnimator3 = this.f149306s;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
        }
        this.f149306s = null;
        this.f149305r.d();
        this.mGreenPointViewList.clear();
        this.mSrcDataList.clear();
        removeAllViews();
        setVisibility(8);
    }

    public final Rect b(View view, int i16) {
        Rect rect = new Rect();
        rect.left = (getRootView().getWidth() / 2) - (view.getMeasuredWidth() / 2);
        int i17 = this.f149298h;
        rect.top = (i16 - i17) - view.getMeasuredHeight();
        rect.right = (getRootView().getWidth() / 2) + (view.getMeasuredWidth() / 2);
        rect.bottom = i16 - i17;
        return rect;
    }

    /* JADX WARN: Removed duplicated region for block: B:183:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x031b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(int r28, java.util.ArrayList r29, java.util.ArrayList r30, java.util.ArrayList r31, int r32) {
        /*
            Method dump skipped, instructions count: 1006
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.scanner.MultiCodeMaskView.c(int, java.util.ArrayList, java.util.ArrayList, java.util.ArrayList, int):void");
    }

    public final void d(long j16, boolean z16) {
        bv4.m mVarC = bv4.n0.c(y1.class);
        kotlin.jvm.internal.o.d(mVarC);
        c0.f149383a.c(j16, 3, this.mSrcDataList, null, 0L, z16, this.f149303p);
        a();
    }

    public final void e(float f16, float f17, Interpolator interpolator, Animator.AnimatorListener animatorListener) {
        ValueAnimator valueAnimator = this.f149306s;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
        }
        ValueAnimator valueAnimator2 = this.f149306s;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllUpdateListeners();
        }
        ValueAnimator valueAnimator3 = this.f149306s;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
        }
        this.f149306s = null;
        ValueAnimator valueAnimator4 = new ValueAnimator();
        this.f149306s = valueAnimator4;
        valueAnimator4.setFloatValues(f16, f17);
        valueAnimator4.setInterpolator(interpolator);
        valueAnimator4.setDuration(300L);
        valueAnimator4.addUpdateListener(new k0(this));
        valueAnimator4.addListener(animatorListener);
        valueAnimator4.start();
    }

    public final ArrayList<View> getMGreenPointViewList() {
        return this.mGreenPointViewList;
    }

    public final e0 getMMultiCodeMaskViewListener() {
        return this.mMultiCodeMaskViewListener;
    }

    public final ArrayList<ImageQBarDataBean> getMSrcDataList() {
        return this.mSrcDataList;
    }

    public final int getTopOffSet() {
        return this.topOffSet;
    }

    public final void setMGreenPointViewList(ArrayList<View> arrayList) {
        kotlin.jvm.internal.o.g(arrayList, "<set-?>");
        this.mGreenPointViewList = arrayList;
    }

    public final void setMMultiCodeMaskViewListener(e0 e0Var) {
        this.mMultiCodeMaskViewListener = e0Var;
    }

    public final void setMSrcDataList(ArrayList<ImageQBarDataBean> arrayList) {
        kotlin.jvm.internal.o.g(arrayList, "<set-?>");
        this.mSrcDataList = arrayList;
    }

    public final void setOnMultiCodeMaskViewListener(e0 listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        this.mMultiCodeMaskViewListener = listener;
    }

    public final void setTopOffSet(int i16) {
        this.topOffSet = i16;
    }

    public final void setTopOffset(int i16) {
        this.topOffSet = i16;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiCodeMaskView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        setClickable(true);
        this.f149294d = is4.a.h(getContext(), R.dimen.a6t);
        this.f149295e = is4.a.h(getContext(), R.dimen.a6u);
        this.f149296f = is4.a.h(getContext(), R.dimen.a6v);
        this.f149297g = is4.a.h(getContext(), R.dimen.a6w);
        this.f149298h = is4.a.h(getContext(), R.dimen.a6x);
        this.f149299i = lk.a(getContext(), 32);
        this.mGreenPointViewList = new ArrayList();
        this.mSrcDataList = new ArrayList();
        this.f149305r = new e4(Looper.getMainLooper(), (d4) new n0(this), true);
        this.f149307t = new AccelerateInterpolator(1.5f);
        this.f149308u = new DecelerateInterpolator(1.5f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiCodeMaskView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        setClickable(true);
        this.f149294d = is4.a.h(getContext(), R.dimen.a6t);
        this.f149295e = is4.a.h(getContext(), R.dimen.a6u);
        this.f149296f = is4.a.h(getContext(), R.dimen.a6v);
        this.f149297g = is4.a.h(getContext(), R.dimen.a6w);
        this.f149298h = is4.a.h(getContext(), R.dimen.a6x);
        this.f149299i = lk.a(getContext(), 32);
        this.mGreenPointViewList = new ArrayList();
        this.mSrcDataList = new ArrayList();
        this.f149305r = new e4(Looper.getMainLooper(), (d4) new n0(this), true);
        this.f149307t = new AccelerateInterpolator(1.5f);
        this.f149308u = new DecelerateInterpolator(1.5f);
    }
}
