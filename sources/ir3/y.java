package ir3;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.tencent.mm.plugin.sns.ad.halfscreen.AdOpenAppHalfScreenHelper;
import com.tencent.mm.plugin.sns.ad.widget.appcompat.AdAppCompatTextView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;

/* loaded from: classes4.dex */
public final class y implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AdOpenAppHalfScreenHelper f272216d;

    public y(AdOpenAppHalfScreenHelper adOpenAppHalfScreenHelper) {
        this.f272216d = adOpenAppHalfScreenHelper;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        ViewTreeObserver viewTreeObserver;
        SnsMethodCalculate.markStartTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ad.halfscreen.AdOpenAppHalfScreenHelper$doExpandClickAreaLogic$1");
        AdOpenAppHalfScreenHelper adOpenAppHalfScreenHelper = this.f272216d;
        View viewF = adOpenAppHalfScreenHelper.f();
        if (viewF != null && (viewTreeObserver = viewF.getViewTreeObserver()) != null) {
            viewTreeObserver.removeOnPreDrawListener(this);
        }
        int[] iArr = new int[2];
        MMRoundCornerImageView mMRoundCornerImageViewE = adOpenAppHalfScreenHelper.e();
        if (mMRoundCornerImageViewE != null) {
            mMRoundCornerImageViewE.getLocationInWindow(iArr);
        }
        int[] iArr2 = new int[2];
        SnsMethodCalculate.markStartTimeMs("access$getMTip2TextView$p", "com.tencent.mm.plugin.sns.ad.halfscreen.AdOpenAppHalfScreenHelper");
        AdAppCompatTextView adAppCompatTextView = adOpenAppHalfScreenHelper.f152924r;
        SnsMethodCalculate.markEndTimeMs("access$getMTip2TextView$p", "com.tencent.mm.plugin.sns.ad.halfscreen.AdOpenAppHalfScreenHelper");
        if (adAppCompatTextView != null) {
            adAppCompatTextView.getLocationInWindow(iArr2);
        }
        int i16 = nk.b(a3.f181960a).x;
        Button buttonH = adOpenAppHalfScreenHelper.h();
        int width = buttonH != null ? buttonH.getWidth() + is4.a.b(adOpenAppHalfScreenHelper.g(), 40) : 0;
        if (width <= i16) {
            i16 = width;
        }
        SnsMethodCalculate.markStartTimeMs("access$getMTip2TextView$p", "com.tencent.mm.plugin.sns.ad.halfscreen.AdOpenAppHalfScreenHelper");
        AdAppCompatTextView adAppCompatTextView2 = adOpenAppHalfScreenHelper.f152924r;
        SnsMethodCalculate.markEndTimeMs("access$getMTip2TextView$p", "com.tencent.mm.plugin.sns.ad.halfscreen.AdOpenAppHalfScreenHelper");
        Integer numValueOf = adAppCompatTextView2 != null ? Integer.valueOf(((adAppCompatTextView2.getHeight() + iArr2[1]) + is4.a.b(adOpenAppHalfScreenHelper.g(), 31)) - iArr[1]) : null;
        SnsMethodCalculate.markStartTimeMs("access$getMExpandClickAreaTop$p", "com.tencent.mm.plugin.sns.ad.halfscreen.AdOpenAppHalfScreenHelper");
        FrameLayout frameLayout = adOpenAppHalfScreenHelper.f152926t;
        SnsMethodCalculate.markEndTimeMs("access$getMExpandClickAreaTop$p", "com.tencent.mm.plugin.sns.ad.halfscreen.AdOpenAppHalfScreenHelper");
        ViewGroup.LayoutParams layoutParams = frameLayout != null ? frameLayout.getLayoutParams() : null;
        if (layoutParams != null) {
            layoutParams.width = i16;
        }
        SnsMethodCalculate.markStartTimeMs("access$getMExpandClickAreaTop$p", "com.tencent.mm.plugin.sns.ad.halfscreen.AdOpenAppHalfScreenHelper");
        FrameLayout frameLayout2 = adOpenAppHalfScreenHelper.f152926t;
        SnsMethodCalculate.markEndTimeMs("access$getMExpandClickAreaTop$p", "com.tencent.mm.plugin.sns.ad.halfscreen.AdOpenAppHalfScreenHelper");
        ViewGroup.LayoutParams layoutParams2 = frameLayout2 != null ? frameLayout2.getLayoutParams() : null;
        if (layoutParams2 != null) {
            layoutParams2.height = numValueOf.intValue();
        }
        Button buttonH2 = adOpenAppHalfScreenHelper.h();
        Integer numValueOf2 = buttonH2 != null ? Integer.valueOf(buttonH2.getHeight() + is4.a.b(adOpenAppHalfScreenHelper.g(), 40)) : null;
        SnsMethodCalculate.markStartTimeMs("access$getMExpandClickAreaBottom$p", "com.tencent.mm.plugin.sns.ad.halfscreen.AdOpenAppHalfScreenHelper");
        FrameLayout frameLayout3 = adOpenAppHalfScreenHelper.f152927u;
        SnsMethodCalculate.markEndTimeMs("access$getMExpandClickAreaBottom$p", "com.tencent.mm.plugin.sns.ad.halfscreen.AdOpenAppHalfScreenHelper");
        ViewGroup.LayoutParams layoutParams3 = frameLayout3 != null ? frameLayout3.getLayoutParams() : null;
        if (layoutParams3 != null) {
            layoutParams3.width = i16;
        }
        SnsMethodCalculate.markStartTimeMs("access$getMExpandClickAreaBottom$p", "com.tencent.mm.plugin.sns.ad.halfscreen.AdOpenAppHalfScreenHelper");
        FrameLayout frameLayout4 = adOpenAppHalfScreenHelper.f152927u;
        SnsMethodCalculate.markEndTimeMs("access$getMExpandClickAreaBottom$p", "com.tencent.mm.plugin.sns.ad.halfscreen.AdOpenAppHalfScreenHelper");
        ViewGroup.LayoutParams layoutParams4 = frameLayout4 != null ? frameLayout4.getLayoutParams() : null;
        if (layoutParams4 != null) {
            layoutParams4.height = numValueOf2.intValue();
        }
        FrameLayout frameLayoutQ = AdOpenAppHalfScreenHelper.q(adOpenAppHalfScreenHelper);
        ViewGroup.LayoutParams layoutParams5 = frameLayoutQ != null ? frameLayoutQ.getLayoutParams() : null;
        if (layoutParams5 != null) {
            Button buttonH3 = adOpenAppHalfScreenHelper.h();
            layoutParams5.width = (buttonH3 != null ? Integer.valueOf(buttonH3.getWidth()) : null).intValue();
        }
        FrameLayout frameLayoutQ2 = AdOpenAppHalfScreenHelper.q(adOpenAppHalfScreenHelper);
        ViewGroup.LayoutParams layoutParams6 = frameLayoutQ2 != null ? frameLayoutQ2.getLayoutParams() : null;
        if (layoutParams6 != null) {
            layoutParams6.height = (numValueOf != null ? Integer.valueOf(numValueOf.intValue() - is4.a.b(adOpenAppHalfScreenHelper.g(), 15)) : null).intValue();
        }
        FrameLayout frameLayoutP = AdOpenAppHalfScreenHelper.p(adOpenAppHalfScreenHelper);
        ViewGroup.LayoutParams layoutParams7 = frameLayoutP != null ? frameLayoutP.getLayoutParams() : null;
        if (layoutParams7 != null) {
            Button buttonH4 = adOpenAppHalfScreenHelper.h();
            layoutParams7.width = (buttonH4 != null ? Integer.valueOf(buttonH4.getWidth()) : null).intValue();
        }
        FrameLayout frameLayoutP2 = AdOpenAppHalfScreenHelper.p(adOpenAppHalfScreenHelper);
        ViewGroup.LayoutParams layoutParams8 = frameLayoutP2 != null ? frameLayoutP2.getLayoutParams() : null;
        if (layoutParams8 != null) {
            Button buttonH5 = adOpenAppHalfScreenHelper.h();
            layoutParams8.height = (buttonH5 != null ? Integer.valueOf(buttonH5.getHeight()) : null).intValue();
        }
        View viewF2 = adOpenAppHalfScreenHelper.f();
        ViewGroup.LayoutParams layoutParams9 = viewF2 != null ? viewF2.getLayoutParams() : null;
        if (layoutParams9 != null) {
            View viewF3 = adOpenAppHalfScreenHelper.f();
            layoutParams9.height = (viewF3 != null ? Integer.valueOf(viewF3.getHeight()) : null).intValue();
        }
        SnsMethodCalculate.markStartTimeMs("access$getMExpandClickArea$p", "com.tencent.mm.plugin.sns.ad.halfscreen.AdOpenAppHalfScreenHelper");
        LinearLayout linearLayout = adOpenAppHalfScreenHelper.f152925s;
        SnsMethodCalculate.markEndTimeMs("access$getMExpandClickArea$p", "com.tencent.mm.plugin.sns.ad.halfscreen.AdOpenAppHalfScreenHelper");
        if (linearLayout != null) {
            linearLayout.requestLayout();
        }
        SnsMethodCalculate.markEndTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ad.halfscreen.AdOpenAppHalfScreenHelper$doExpandClickAreaLogic$1");
        return true;
    }
}
