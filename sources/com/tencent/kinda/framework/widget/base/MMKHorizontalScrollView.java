package com.tencent.kinda.framework.widget.base;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.kinda.framework.widget.tools.MMKViewUtil;
import com.tencent.kinda.gen.KHorizontalScrollView;
import com.tencent.kinda.gen.KHorizontalScrollViewOnScrollCallback;
import com.tencent.kinda.gen.KPoint;
import com.tencent.kinda.gen.KView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.base.MMHorizontalScrollView;
import is4.a;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import tw4.x8;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 '2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001'B\u0007\u00a2\u0006\u0004\b%\u0010&J\u0012\u0010\u0006\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\tH\u0016J*\u0010\u0012\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016J\u0012\u0010\u0013\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J(\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\rH\u0016J\b\u0010\u001a\u001a\u00020\u0019H\u0016J\u0012\u0010\u001c\u001a\u00020\u000b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0019H\u0016J\u001a\u0010\u001c\u001a\u00020\u000b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0011\u001a\u00020\u0010H\u0016J\u0010\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u0010H\u0016J\b\u0010\u001f\u001a\u00020\u0010H\u0016J\u0010\u0010 \u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u0010H\u0016J\b\u0010!\u001a\u00020\u0010H\u0016J\u0012\u0010$\u001a\u00020\u000b2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016\u00a8\u0006("}, d2 = {"Lcom/tencent/kinda/framework/widget/base/MMKHorizontalScrollView;", "Lcom/tencent/kinda/framework/widget/base/MMKViewLayout;", "Lcom/tencent/mm/ui/base/MMHorizontalScrollView;", "Lcom/tencent/kinda/gen/KHorizontalScrollView;", "Landroid/content/Context;", "context", "createView", "Lcom/tencent/kinda/gen/KView;", "view", "", "position", "Loh5/f0;", "addView", "", "xOffset", "yOffset", "", "animated", "scrollTo", "setContent", "top", "left", "bottom", "right", "setContentInsect", "Lcom/tencent/kinda/gen/KPoint;", "getContentOffset", "offset", "setContentOffset", "value", "setShowScrollBar", "getShowScrollBar", "setScrollWhenViewSizeEnough", "getScrollWhenViewSizeEnough", "Lcom/tencent/kinda/gen/KHorizontalScrollViewOnScrollCallback;", "callback", "setOnScrollCallback", "<init>", "()V", "Companion", "kinda-framework-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class MMKHorizontalScrollView extends MMKViewLayout<MMHorizontalScrollView> implements KHorizontalScrollView {
    public static final String TAG = "MMKHorizontalScrollView";

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.kinda.framework.widget.base.MMKViewLayout, com.tencent.kinda.gen.KViewLayout
    public void addView(KView kView, int i16) {
        if (kView instanceof MMKViewLayout) {
            m2.m(TAG, this + " addView: " + kView + ", childCount: " + ((MMKViewLayout) kView).childList.size() + ' ' + this.childList.size(), new Object[0]);
        } else {
            m2.m(TAG, this + " addView: " + kView + ", childCount: " + this.childList.size(), new Object[0]);
        }
        this.childList.add((MMKView) kView);
        MMHorizontalScrollView mMHorizontalScrollView = (MMHorizontalScrollView) getView();
        o.e(kView, "null cannot be cast to non-null type com.tencent.kinda.framework.widget.base.MMKView<*>");
        MMKView mMKView = (MMKView) kView;
        mMHorizontalScrollView.addView(mMKView.getView());
        float marginLeft = mMKView.getMarginLeft();
        float marginRight = mMKView.getMarginRight();
        float marginTop = mMKView.getMarginTop();
        float marginBottom = mMKView.getMarginBottom();
        if (mMKView.getView().getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.LayoutParams layoutParams = mMKView.getView().getLayoutParams();
            o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.topMargin = (int) MMKViewUtil.dpToPx(this.mContext, marginTop);
            marginLayoutParams.bottomMargin = (int) MMKViewUtil.dpToPx(this.mContext, marginBottom);
            marginLayoutParams.leftMargin = (int) MMKViewUtil.dpToPx(this.mContext, marginLeft);
            marginLayoutParams.rightMargin = (int) MMKViewUtil.dpToPx(this.mContext, marginRight);
            mMKView.getView().setLayoutParams(marginLayoutParams);
        }
    }

    @Override // com.tencent.kinda.gen.KHorizontalScrollView
    public KPoint getContentOffset() {
        int iC = a.c(((MMHorizontalScrollView) this.view).getContext(), ((MMHorizontalScrollView) this.view).getScrollX());
        int iC2 = a.c(((MMHorizontalScrollView) this.view).getContext(), ((MMHorizontalScrollView) this.view).getScrollY());
        m2.m("MMKViewLayout", "getContentOffset X: " + iC + " , Y: " + iC2, new Object[0]);
        return new KPoint(iC, iC2);
    }

    @Override // com.tencent.kinda.gen.KHorizontalScrollView
    public boolean getScrollWhenViewSizeEnough() {
        return false;
    }

    @Override // com.tencent.kinda.gen.KHorizontalScrollView
    public boolean getShowScrollBar() {
        return ((MMHorizontalScrollView) this.view).isHorizontalScrollBarEnabled();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.kinda.gen.KHorizontalScrollView
    public void scrollTo(KView kView, float f16, float f17, boolean z16) {
        o.e(kView, "null cannot be cast to non-null type com.tencent.kinda.framework.widget.base.MMKView<*>");
        View view = ((MMKView) kView).getView();
        ((MMHorizontalScrollView) getView()).scrollTo((int) MMKViewUtil.dpToPx(this.mContext, f16), view.getTop() - ((int) MMKViewUtil.dpToPx(this.mContext, f17)));
    }

    @Override // com.tencent.kinda.gen.KHorizontalScrollView
    public void setContent(KView kView) {
    }

    @Override // com.tencent.kinda.gen.KHorizontalScrollView
    public void setContentInsect(float f16, float f17, float f18, float f19) {
    }

    @Override // com.tencent.kinda.gen.KHorizontalScrollView
    public void setContentOffset(KPoint kPoint) {
        final int iDpToPx = (int) MMKViewUtil.dpToPx(((MMHorizontalScrollView) this.view).getContext(), kPoint != null ? kPoint.getX() : 0.0f);
        final int iDpToPx2 = (int) MMKViewUtil.dpToPx(((MMHorizontalScrollView) this.view).getContext(), kPoint != null ? kPoint.getY() : 0.0f);
        ((MMHorizontalScrollView) this.view).postDelayed(new Runnable() { // from class: com.tencent.kinda.framework.widget.base.MMKHorizontalScrollView.setContentOffset.1
            @Override // java.lang.Runnable
            public final void run() {
                ((MMHorizontalScrollView) MMKHorizontalScrollView.this.view).scrollBy(iDpToPx, iDpToPx2);
            }
        }, 150L);
    }

    @Override // com.tencent.kinda.gen.KHorizontalScrollView
    public void setOnScrollCallback(final KHorizontalScrollViewOnScrollCallback kHorizontalScrollViewOnScrollCallback) {
        ((MMHorizontalScrollView) this.view).setOnScrollListener(new x8() { // from class: com.tencent.kinda.framework.widget.base.MMKHorizontalScrollView.setOnScrollCallback.1
            @Override // tw4.x8
            public void onScrollChange(View v16, int i16, int i17, int i18, int i19) {
                o.g(v16, "v");
                KHorizontalScrollViewOnScrollCallback kHorizontalScrollViewOnScrollCallback2 = kHorizontalScrollViewOnScrollCallback;
                if (kHorizontalScrollViewOnScrollCallback2 != null) {
                    kHorizontalScrollViewOnScrollCallback2.onScroll(i16, i17);
                }
            }
        });
    }

    @Override // com.tencent.kinda.gen.KHorizontalScrollView
    public void setScrollWhenViewSizeEnough(boolean z16) {
    }

    @Override // com.tencent.kinda.gen.KHorizontalScrollView
    public void setShowScrollBar(boolean z16) {
        ((MMHorizontalScrollView) this.view).setHorizontalScrollBarEnabled(z16);
    }

    @Override // com.tencent.kinda.framework.widget.base.MMKViewLayout, com.tencent.kinda.framework.widget.base.MMKView
    public MMHorizontalScrollView createView(Context context) {
        if (context == null) {
            ViewGroup viewGroupCreateView = super.createView(context);
            o.f(viewGroupCreateView, "createView(...)");
            return (MMHorizontalScrollView) viewGroupCreateView;
        }
        MMHorizontalScrollView mMHorizontalScrollView = new MMHorizontalScrollView(context);
        mMHorizontalScrollView.setOverScrollMode(2);
        mMHorizontalScrollView.setHorizontalScrollBarEnabled(false);
        mMHorizontalScrollView.setFillViewport(false);
        return mMHorizontalScrollView;
    }

    @Override // com.tencent.kinda.gen.KHorizontalScrollView
    public void setContentOffset(KPoint kPoint, boolean z16) {
        setContentOffset(kPoint);
    }
}
