package ir3;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.tencent.mm.plugin.sns.ad.halfscreen.AdGalleryOpenAppHalfScreenHelper;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;

/* loaded from: classes4.dex */
public final class s implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d */
    public final /* synthetic */ AdGalleryOpenAppHalfScreenHelper f272210d;

    public s(AdGalleryOpenAppHalfScreenHelper adGalleryOpenAppHalfScreenHelper) {
        this.f272210d = adGalleryOpenAppHalfScreenHelper;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        ViewTreeObserver viewTreeObserver;
        SnsMethodCalculate.markStartTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ad.halfscreen.AdGalleryOpenAppHalfScreenHelper$doExpandClickAreaLogic$1");
        AdGalleryOpenAppHalfScreenHelper adGalleryOpenAppHalfScreenHelper = this.f272210d;
        View viewF = adGalleryOpenAppHalfScreenHelper.f();
        if (viewF != null && (viewTreeObserver = viewF.getViewTreeObserver()) != null) {
            viewTreeObserver.removeOnPreDrawListener(this);
        }
        int[] iArr = new int[2];
        SnsMethodCalculate.markStartTimeMs("access$getMGalleryContainer$p", "com.tencent.mm.plugin.sns.ad.halfscreen.AdGalleryOpenAppHalfScreenHelper");
        LinearLayout linearLayout = adGalleryOpenAppHalfScreenHelper.f152916r;
        SnsMethodCalculate.markEndTimeMs("access$getMGalleryContainer$p", "com.tencent.mm.plugin.sns.ad.halfscreen.AdGalleryOpenAppHalfScreenHelper");
        if (linearLayout != null) {
            linearLayout.getLocationInWindow(iArr);
        }
        int[] iArr2 = new int[2];
        MMRoundCornerImageView mMRoundCornerImageViewE = adGalleryOpenAppHalfScreenHelper.e();
        if (mMRoundCornerImageViewE != null) {
            mMRoundCornerImageViewE.getLocationInWindow(iArr2);
        }
        int i16 = iArr[1] - iArr2[1];
        SnsMethodCalculate.markStartTimeMs("access$getMGalleryContainer$p", "com.tencent.mm.plugin.sns.ad.halfscreen.AdGalleryOpenAppHalfScreenHelper");
        LinearLayout linearLayout2 = adGalleryOpenAppHalfScreenHelper.f152916r;
        SnsMethodCalculate.markEndTimeMs("access$getMGalleryContainer$p", "com.tencent.mm.plugin.sns.ad.halfscreen.AdGalleryOpenAppHalfScreenHelper");
        int height = i16 + (linearLayout2 != null ? linearLayout2.getHeight() : 0) + is4.a.b(adGalleryOpenAppHalfScreenHelper.g(), 12);
        SnsMethodCalculate.markStartTimeMs("getMExpandClickAreaTop", "com.tencent.mm.plugin.sns.ad.halfscreen.AdGalleryOpenAppHalfScreenHelper");
        FrameLayout frameLayout = adGalleryOpenAppHalfScreenHelper.f152918t;
        SnsMethodCalculate.markEndTimeMs("getMExpandClickAreaTop", "com.tencent.mm.plugin.sns.ad.halfscreen.AdGalleryOpenAppHalfScreenHelper");
        ViewGroup.LayoutParams layoutParams = frameLayout != null ? frameLayout.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.height = height;
        }
        int[] iArr3 = new int[2];
        Button buttonH = adGalleryOpenAppHalfScreenHelper.h();
        if (buttonH != null) {
            buttonH.getLocationInWindow(iArr3);
        }
        int iB = is4.a.b(adGalleryOpenAppHalfScreenHelper.g(), 12) * 2;
        Button buttonH2 = adGalleryOpenAppHalfScreenHelper.h();
        int width = (buttonH2 != null ? buttonH2.getWidth() : 0) + iB;
        Button buttonH3 = adGalleryOpenAppHalfScreenHelper.h();
        int height2 = iB + (buttonH3 != null ? buttonH3.getHeight() : 0);
        SnsMethodCalculate.markStartTimeMs("getMExpandClickAreaBottom", "com.tencent.mm.plugin.sns.ad.halfscreen.AdGalleryOpenAppHalfScreenHelper");
        FrameLayout frameLayout2 = adGalleryOpenAppHalfScreenHelper.f152919u;
        SnsMethodCalculate.markEndTimeMs("getMExpandClickAreaBottom", "com.tencent.mm.plugin.sns.ad.halfscreen.AdGalleryOpenAppHalfScreenHelper");
        Object layoutParams2 = frameLayout2 != null ? frameLayout2.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
        if (marginLayoutParams2 != null) {
            marginLayoutParams2.width = width;
            marginLayoutParams2.height = height2;
            marginLayoutParams2.topMargin = ((iArr3[1] - iArr2[1]) - height) - is4.a.b(adGalleryOpenAppHalfScreenHelper.g(), 12);
        }
        SnsMethodCalculate.markStartTimeMs("access$getMExpandClickArea$p", "com.tencent.mm.plugin.sns.ad.halfscreen.AdGalleryOpenAppHalfScreenHelper");
        LinearLayout linearLayout3 = adGalleryOpenAppHalfScreenHelper.f152917s;
        SnsMethodCalculate.markEndTimeMs("access$getMExpandClickArea$p", "com.tencent.mm.plugin.sns.ad.halfscreen.AdGalleryOpenAppHalfScreenHelper");
        if (linearLayout3 != null) {
            linearLayout3.requestLayout();
        }
        SnsMethodCalculate.markEndTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ad.halfscreen.AdGalleryOpenAppHalfScreenHelper$doExpandClickAreaLogic$1");
        return true;
    }
}
