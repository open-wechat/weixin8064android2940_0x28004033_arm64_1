package su3;

import android.content.Context;
import android.content.res.Resources;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.lk;
import com.tencent.mm.vfs.w6;
import qu3.c2;

/* loaded from: classes4.dex */
public final class t0 {

    /* renamed from: a */
    public static final t0 f359185a = new t0();

    public static final void a(View view, ViewGroup viewGroup, ViewGroup viewGroup2, ViewGroup viewGroup3, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("adjustContentContainerLayout", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardLogicHelper");
        if (view == null) {
            SnsMethodCalculate.markEndTimeMs("adjustContentContainerLayout", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardLogicHelper");
            return;
        }
        if (viewGroup == null) {
            SnsMethodCalculate.markEndTimeMs("adjustContentContainerLayout", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardLogicHelper");
            return;
        }
        if (viewGroup2 == null) {
            SnsMethodCalculate.markEndTimeMs("adjustContentContainerLayout", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardLogicHelper");
            return;
        }
        if (i16 <= 0) {
            m2.e("SlideFullCardLogicHelper", "adjustContentContainerLayout, adDisplayWidth <= 0", null);
            SnsMethodCalculate.markEndTimeMs("adjustContentContainerLayout", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardLogicHelper");
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            SnsMethodCalculate.markEndTimeMs("adjustContentContainerLayout", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardLogicHelper");
            return;
        }
        if (i17 == 0) {
            bv3.y0.l(viewGroup3, false);
        }
        bv3.y0.l(viewGroup, false);
        bv3.y0.l(viewGroup2, false);
        layoutParams.width = i16;
        view.setLayoutParams(layoutParams);
        SnsMethodCalculate.markStartTimeMs("dp", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardLogicHelper");
        float fB = is4.a.b(a3.f181960a, 8);
        SnsMethodCalculate.markEndTimeMs("dp", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardLogicHelper");
        view.setTranslationX(-fB);
        view.requestLayout();
        SnsMethodCalculate.markEndTimeMs("adjustContentContainerLayout", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardLogicHelper");
    }

    public static final void b(y0 y0Var, int i16, int i17) {
        FrameLayout frameLayout;
        SnsMethodCalculate.markStartTimeMs("adjustInnerItemLayout", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardLogicHelper");
        ViewGroup.LayoutParams layoutParams = null;
        if (i16 <= 0 || i17 <= 0) {
            m2.e("SlideFullCardLogicHelper", "adjustInnerItemLayout, materialWidth is " + i16 + ", materialHeight is " + i17, null);
            SnsMethodCalculate.markEndTimeMs("adjustInnerItemLayout", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardLogicHelper");
            return;
        }
        if (y0Var != null && (frameLayout = y0Var.f359212e) != null) {
            layoutParams = frameLayout.getLayoutParams();
        }
        if (layoutParams == null) {
            SnsMethodCalculate.markEndTimeMs("adjustInnerItemLayout", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardLogicHelper");
            return;
        }
        layoutParams.width = i16;
        layoutParams.height = i17;
        y0Var.f359212e.setLayoutParams(layoutParams);
        SnsMethodCalculate.markEndTimeMs("adjustInnerItemLayout", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardLogicHelper");
    }

    public static final int c(Context context, int i16, boolean z16) throws Resources.NotFoundException {
        int iD;
        int dimensionPixelSize;
        int iD2;
        Display defaultDisplay;
        Display defaultDisplay2;
        SnsMethodCalculate.markStartTimeMs("getAdDisplayWidth", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardLogicHelper");
        if (context == null) {
            SnsMethodCalculate.markEndTimeMs("getAdDisplayWidth", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardLogicHelper");
            return 0;
        }
        if (z16) {
            iD2 = lk.e(a3.f181960a, R.dimen.aav);
        } else {
            Object systemService = context.getSystemService("window");
            WindowManager windowManager = systemService instanceof WindowManager ? (WindowManager) systemService : null;
            int iMin = Math.min((windowManager == null || (defaultDisplay2 = windowManager.getDefaultDisplay()) == null) ? 0 : defaultDisplay2.getWidth(), (windowManager == null || (defaultDisplay = windowManager.getDefaultDisplay()) == null) ? 0 : defaultDisplay.getHeight());
            t0 t0Var = f359185a;
            int iD3 = t0Var.d(56);
            if (i16 == 0) {
                iD = t0Var.d(14);
                dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.i_);
            } else {
                iD = t0Var.d(12);
                dimensionPixelSize = iD;
            }
            iD2 = (((iMin - iD3) - iD) - dimensionPixelSize) + t0Var.d(16);
        }
        m2.j("SlideFullCardLogicHelper", "getAdDisplayWidth, remainSpace is " + iD2 + " and inLargeWindow is " + z16, null);
        if (iD2 <= 0) {
            SnsMethodCalculate.markEndTimeMs("getAdDisplayWidth", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardLogicHelper");
            return 0;
        }
        SnsMethodCalculate.markEndTimeMs("getAdDisplayWidth", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardLogicHelper");
        return iD2;
    }

    public static final int e() {
        SnsMethodCalculate.markStartTimeMs("getSlideFullCardBreakFrameRightOffset", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardLogicHelper");
        int iD = f359185a.d(12);
        SnsMethodCalculate.markEndTimeMs("getSlideFullCardBreakFrameRightOffset", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardLogicHelper");
        return iD;
    }

    public static final boolean f(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("isSlideFullCardAd", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardLogicHelper");
        boolean z16 = false;
        if (snsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("isSlideFullCardAd", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardLogicHelper");
            return false;
        }
        if (snsInfo.isAd() && snsInfo.isSlideFullCardAd()) {
            z16 = true;
        }
        SnsMethodCalculate.markEndTimeMs("isSlideFullCardAd", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardLogicHelper");
        return z16;
    }

    public static final void g(ImageView imageView, String str) {
        SnsMethodCalculate.markStartTimeMs("setBorderImage", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardLogicHelper");
        if (imageView == null) {
            SnsMethodCalculate.markEndTimeMs("setBorderImage", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardLogicHelper");
            return;
        }
        m2.j("SlideFullCardLogicHelper", "setBorderImage, the resInfo is img, thumbUrl is " + str, null);
        if (!(str == null || str.length() == 0)) {
            bv3.y0.o(imageView, true);
            String strL = mx3.t0.l("adId", str);
            imageView.setTag(R.id.nae, str);
            if (w6.k(strL)) {
                c2.c(imageView, strL, 0);
            } else {
                c2.a(imageView, str, 0);
            }
        }
        SnsMethodCalculate.markEndTimeMs("setBorderImage", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardLogicHelper");
    }

    public final int d(int i16) {
        SnsMethodCalculate.markStartTimeMs("getDp", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardLogicHelper");
        int iB = is4.a.b(a3.f181960a, i16);
        SnsMethodCalculate.markEndTimeMs("getDp", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardLogicHelper");
        return iB;
    }
}
