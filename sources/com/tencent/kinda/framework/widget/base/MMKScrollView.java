package com.tencent.kinda.framework.widget.base;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.kinda.framework.widget.tools.KindaContext;
import com.tencent.kinda.framework.widget.tools.MMKViewUtil;
import com.tencent.kinda.gen.KPoint;
import com.tencent.kinda.gen.KScrollView;
import com.tencent.kinda.gen.KScrollViewOnScrollCallback;
import com.tencent.kinda.gen.KView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.ui.MMScrollView;
import com.tencent.mm.wallet_core.ui.o;
import is4.a;

/* loaded from: classes10.dex */
public class MMKScrollView extends MMKViewLayout<MMScrollView> implements KScrollView {
    protected static final String TAG = "MMKScrollView";

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.kinda.framework.widget.base.MMKViewLayout, com.tencent.kinda.gen.KViewLayout
    public void addView(KView kView, int i16) {
        if (kView instanceof MMKViewLayout) {
            m2.m(TAG, "%s addView: %s, childCount: %s %s", this, kView, Integer.valueOf(((MMKViewLayout) kView).childList.size()), Integer.valueOf(this.childList.size()));
        } else {
            m2.m(TAG, "%s addView: %s, childCount: %s", this, kView, Integer.valueOf(this.childList.size()));
        }
        MMKView mMKView = (MMKView) kView;
        this.childList.add(mMKView);
        ((MMScrollView) getView()).addView(mMKView.getView());
        float marginLeft = kView.getMarginLeft();
        float marginRight = kView.getMarginRight();
        float marginTop = kView.getMarginTop();
        float marginBottom = kView.getMarginBottom();
        MMKView mMKView2 = (MMKView) kView;
        if (mMKView2.getView().getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) mMKView2.getView().getLayoutParams();
            marginLayoutParams.topMargin = (int) MMKViewUtil.dpToPx(this.mContext, marginTop);
            marginLayoutParams.bottomMargin = (int) MMKViewUtil.dpToPx(this.mContext, marginBottom);
            marginLayoutParams.leftMargin = (int) MMKViewUtil.dpToPx(this.mContext, marginLeft);
            marginLayoutParams.rightMargin = (int) MMKViewUtil.dpToPx(this.mContext, marginRight);
            mMKView2.getView().setLayoutParams(marginLayoutParams);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.kinda.gen.KScrollView
    public KPoint getContentOffset() {
        int iC = a.c(((MMScrollView) getView()).getContext(), ((MMScrollView) getView()).getScrollX());
        int iC2 = a.c(((MMScrollView) getView()).getContext(), ((MMScrollView) getView()).getScrollY());
        KPoint kPoint = new KPoint(iC, iC2);
        m2.m(TAG, "getContentOffset  X: %s, Y: %s", Integer.valueOf(iC), Integer.valueOf(iC2));
        return kPoint;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.kinda.framework.widget.base.MMKView, com.tencent.kinda.gen.KView
    public float getHeight() {
        int iMin;
        if (KindaContext.get() != null) {
            DisplayMetrics displayMetrics = KindaContext.get().getResources().getDisplayMetrics();
            int iPxToDp = (int) MMKViewUtil.pxToDp(((MMScrollView) getView()).getContext(), ((MMScrollView) getView()).getHeight());
            int iPxToDp2 = (int) MMKViewUtil.pxToDp(((MMScrollView) getView()).getContext(), displayMetrics.heightPixels);
            m2.m(TAG, "getView() - %s scroolviewheight: %s,screenheight: %s", this, Integer.valueOf(iPxToDp), Integer.valueOf(iPxToDp2));
            iMin = Math.min(iPxToDp, iPxToDp2);
        } else {
            iMin = 0;
        }
        return iMin;
    }

    @Override // com.tencent.kinda.gen.KScrollView
    public boolean getScrollToDimissKeyboardEnabled() {
        return false;
    }

    @Override // com.tencent.kinda.gen.KScrollView
    public boolean getScrollWhenViewSizeEnough() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.kinda.gen.KScrollView
    public boolean getShowScrollBar() {
        return ((MMScrollView) getView()).isVerticalScrollBarEnabled();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.kinda.framework.widget.base.MMKViewLayout, com.tencent.kinda.gen.KViewLayout
    public void removeView(KView kView) {
        MMKView mMKView = (MMKView) kView;
        this.childList.remove(mMKView.getView());
        ((MMScrollView) getView()).removeView(mMKView.getView());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.kinda.gen.KScrollView
    public void scrollTo(KView kView, float f16, float f17, boolean z16) {
        View view = ((MMKView) kView).getView();
        int iDpToPx = (int) MMKViewUtil.dpToPx(this.mContext, f16);
        int iDpToPx2 = (int) MMKViewUtil.dpToPx(this.mContext, f17);
        if (this.childList.size() <= 0) {
            m2.e(TAG, "has not contentView", null);
            return;
        }
        KPoint kPointConvertPointToView = kView.convertPointToView(new KPoint(0.0f, 0.0f), this.childList.get(0));
        float fA = a.a(this.mContext, kView.convertPointToView(new KPoint(0.0f, 0.0f), this).mY);
        float height = view.getHeight() + fA;
        if (fA >= 0.0f && height <= ((MMScrollView) getView()).getHeight()) {
            m2.j(TAG, "view is perfect visible, no need scroll to", null);
            return;
        }
        int iA = a.a(this.mContext, kPointConvertPointToView.mX);
        int iA2 = iDpToPx2 + a.a(this.mContext, kPointConvertPointToView.mY);
        int i16 = iDpToPx + iA;
        m2.j(TAG, "scrollTo x:%s y:%s", Integer.valueOf(i16), Integer.valueOf(iA2));
        ((MMScrollView) getView()).scrollTo(Math.max(i16, 0), Math.max(iA2, 0));
    }

    @Override // com.tencent.kinda.gen.KScrollView
    public void setContent(KView kView) {
    }

    @Override // com.tencent.kinda.gen.KScrollView
    public void setContentInsect(float f16, float f17, float f18, float f19) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.kinda.gen.KScrollView
    public void setContentOffset(KPoint kPoint) {
        final int iDpToPx = (int) MMKViewUtil.dpToPx(((MMScrollView) getView()).getContext(), (int) kPoint.getX());
        final int iDpToPx2 = (int) MMKViewUtil.dpToPx(((MMScrollView) getView()).getContext(), (int) kPoint.getY());
        ((MMScrollView) getView()).postDelayed(new Runnable() { // from class: com.tencent.kinda.framework.widget.base.MMKScrollView.2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                ((MMScrollView) MMKScrollView.this.getView()).scrollBy(iDpToPx, iDpToPx2);
            }
        }, 150L);
        m2.m(TAG, "setContentOffset  X: %s, Y: %s", Integer.valueOf(iDpToPx), Integer.valueOf(iDpToPx2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.kinda.gen.KScrollView
    public void setOnScrollCallback(final KScrollViewOnScrollCallback kScrollViewOnScrollCallback) {
        if (kScrollViewOnScrollCallback != null) {
            ((MMScrollView) getView()).setOnScrollListener(new o() { // from class: com.tencent.kinda.framework.widget.base.MMKScrollView.1
                @Override // com.tencent.mm.wallet_core.ui.o
                public void onScrollChange(View view, int i16, int i17, int i18, int i19) {
                    kScrollViewOnScrollCallback.onScroll(a.c(MMKScrollView.this.mContext, i16), a.c(MMKScrollView.this.mContext, i17));
                }
            });
        }
    }

    @Override // com.tencent.kinda.gen.KScrollView
    public void setScrollToDimissKeyboardEnabled(boolean z16) {
    }

    @Override // com.tencent.kinda.gen.KScrollView
    public void setScrollWhenViewSizeEnough(boolean z16) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.kinda.gen.KScrollView
    public void setShowScrollBar(boolean z16) {
        ((MMScrollView) getView()).setVerticalScrollBarEnabled(z16);
    }

    @Override // com.tencent.kinda.framework.widget.base.MMKViewLayout, com.tencent.kinda.framework.widget.base.MMKView
    public MMScrollView createView(Context context) {
        MMScrollView mMScrollView = new MMScrollView(context);
        mMScrollView.setOverScrollMode(2);
        mMScrollView.setFillViewport(true);
        return mMScrollView;
    }

    @Override // com.tencent.kinda.gen.KScrollView
    public void setContentOffset(KPoint kPoint, boolean z16) {
        setContentOffset(kPoint);
    }
}
