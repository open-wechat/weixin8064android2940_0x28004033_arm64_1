package ct3;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import bv3.y0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper;
import com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.base.MMViewPager;
import java.util.ArrayList;
import java.util.Collections;
import pr3.h1;
import pr3.m0;
import pr3.u0;

/* loaded from: classes4.dex */
public final class p implements jy3.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f205923a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AdHalfScreenPageUI f205924b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f205925c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f205926d;

    public p(ViewGroup viewGroup, AdHalfScreenPageUI adHalfScreenPageUI, View view, b bVar) {
        this.f205923a = viewGroup;
        this.f205924b = adHalfScreenPageUI;
        this.f205925c = view;
        this.f205926d = bVar;
    }

    @Override // jy3.c
    public void b(float f16) {
        SnsMethodCalculate.markStartTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$tryPlayEnterAnimation$1");
        AdHalfScreenPageUI adHalfScreenPageUI = this.f205924b;
        View viewS6 = AdHalfScreenPageUI.S6(adHalfScreenPageUI);
        if (viewS6 != null) {
            viewS6.setBackgroundColor(x3.b.c(adHalfScreenPageUI.getResources().getColor(R.color.a9e), adHalfScreenPageUI.getResources().getColor(R.color.f35550f3), 1.0f - f16));
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$tryPlayEnterAnimation$1");
    }

    @Override // jy3.c
    public void onAnimationEnd() {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$tryPlayEnterAnimation$1");
        View view = this.f205925c;
        y0.h(view);
        AdHalfScreenPageUI adHalfScreenPageUI = this.f205924b;
        FrameLayout frameLayoutN6 = AdHalfScreenPageUI.N6(adHalfScreenPageUI);
        if (frameLayoutN6 != null) {
            frameLayoutN6.setVisibility(8);
        }
        ViewGroup viewGroup = this.f205923a;
        y0.b(viewGroup, view, 0);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            b bVar = this.f205926d;
            marginLayoutParams.width = bVar.d();
            marginLayoutParams.height = bVar.a();
            marginLayoutParams.topMargin = bVar.c();
            marginLayoutParams.leftMargin = bVar.b();
            marginLayoutParams.bottomMargin = (viewGroup.getHeight() - bVar.a()) - bVar.c();
            marginLayoutParams.rightMargin = (viewGroup.getWidth() - bVar.d()) - bVar.b();
        }
        viewGroup.setAlpha(1.0f);
        if (AdHalfScreenPageUI.R6(adHalfScreenPageUI).g() == h1.f330267e) {
            FrameLayout frameLayoutT6 = AdHalfScreenPageUI.T6(adHalfScreenPageUI);
            if (frameLayoutT6 != null) {
                frameLayoutT6.setAlpha(1.0f);
            }
            SnsMethodCalculate.markStartTimeMs("access$getViewPagerContainer$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
            FrameLayout frameLayout = adHalfScreenPageUI.f153440h;
            SnsMethodCalculate.markEndTimeMs("access$getViewPagerContainer$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
            if (frameLayout != null) {
                frameLayout.setAlpha(1.0f);
            }
            SnsMethodCalculate.markStartTimeMs("access$getViewPager$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
            MMViewPager mMViewPager = adHalfScreenPageUI.f153441i;
            SnsMethodCalculate.markEndTimeMs("access$getViewPager$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
            if (mMViewPager != null) {
                mMViewPager.setAlpha(1.0f);
            }
        }
        SnsMethodCalculate.markStartTimeMs("access$getHalfScreenContainerHeader$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
        FrameLayout frameLayout2 = adHalfScreenPageUI.f153444o;
        SnsMethodCalculate.markEndTimeMs("access$getHalfScreenContainerHeader$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
        if (frameLayout2 != null) {
            frameLayout2.setVisibility(0);
        }
        View viewS6 = AdHalfScreenPageUI.S6(adHalfScreenPageUI);
        if (viewS6 != null) {
            viewS6.setBackgroundColor(adHalfScreenPageUI.getResources().getColor(R.color.f35550f3));
        }
        AdHalfScreenPageUI.V6(adHalfScreenPageUI, false);
        m0 m0VarM6 = AdHalfScreenPageUI.M6(adHalfScreenPageUI);
        m0VarM6.getClass();
        SnsMethodCalculate.markStartTimeMs("initPlay", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper");
        mt3.y yVar = m0VarM6.f330305a;
        h1 h1VarG = yVar != null ? yVar.g() : null;
        h1 h1Var = h1.f330268f;
        if (h1VarG == h1Var) {
            SnsMethodCalculate.markStartTimeMs("setMute", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper");
            mt3.y yVar2 = m0VarM6.f330305a;
            if ((yVar2 != null ? yVar2.g() : null) == h1Var) {
                u0 u0VarH = m0VarM6.h();
                u0VarH.getClass();
                SnsMethodCalculate.markStartTimeMs("setMute", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenVideoHelper");
                AdLandingGeneralVideoWrapper adLandingGeneralVideoWrapper = u0VarH.f330383d;
                if (adLandingGeneralVideoWrapper != null) {
                    adLandingGeneralVideoWrapper.setMute(false);
                }
                SnsMethodCalculate.markEndTimeMs("setMute", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenVideoHelper");
            }
            SnsMethodCalculate.markEndTimeMs("setMute", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper");
            if (!m0VarM6.f330320p) {
                m2.j("AdHalfScreenPageHelper", "initPlay", null);
                m0VarM6.p();
            }
        }
        SnsMethodCalculate.markEndTimeMs("initPlay", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper");
        m2.j("AdHalfScreenPageUI", "sns enter anim end", null);
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$tryPlayEnterAnimation$1");
    }

    @Override // jy3.c
    public void onAnimationStart() {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$tryPlayEnterAnimation$1");
        this.f205923a.setAlpha(0.0f);
        AdHalfScreenPageUI adHalfScreenPageUI = this.f205924b;
        if (AdHalfScreenPageUI.R6(adHalfScreenPageUI).g() == h1.f330267e) {
            FrameLayout frameLayoutT6 = AdHalfScreenPageUI.T6(adHalfScreenPageUI);
            if (frameLayoutT6 != null) {
                frameLayoutT6.setAlpha(0.0f);
            }
            SnsMethodCalculate.markStartTimeMs("access$getViewPagerContainer$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
            FrameLayout frameLayout = adHalfScreenPageUI.f153440h;
            SnsMethodCalculate.markEndTimeMs("access$getViewPagerContainer$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
            if (frameLayout != null) {
                frameLayout.setAlpha(0.0f);
            }
            SnsMethodCalculate.markStartTimeMs("access$getViewPager$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
            MMViewPager mMViewPager = adHalfScreenPageUI.f153441i;
            SnsMethodCalculate.markEndTimeMs("access$getViewPager$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
            if (mMViewPager != null) {
                mMViewPager.setAlpha(0.0f);
            }
        }
        FrameLayout frameLayoutN6 = AdHalfScreenPageUI.N6(adHalfScreenPageUI);
        if (frameLayoutN6 != null) {
            frameLayoutN6.setVisibility(0);
        }
        View view = this.f205925c;
        y0.h(view);
        y0.b(AdHalfScreenPageUI.N6(adHalfScreenPageUI), view, 0);
        SnsMethodCalculate.markStartTimeMs("access$getHalfScreenContainerHeader$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
        FrameLayout frameLayout2 = adHalfScreenPageUI.f153444o;
        SnsMethodCalculate.markEndTimeMs("access$getHalfScreenContainerHeader$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
        if (frameLayout2 != null) {
            frameLayout2.setVisibility(8);
        }
        View viewS6 = AdHalfScreenPageUI.S6(adHalfScreenPageUI);
        if (viewS6 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList);
            ie0.a.d(viewS6, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/landingpage/ui/activity/AdHalfScreenPageUI$tryPlayEnterAnimation$1", "onAnimationStart", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            viewS6.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(viewS6, "com/tencent/mm/plugin/sns/ad/landingpage/ui/activity/AdHalfScreenPageUI$tryPlayEnterAnimation$1", "onAnimationStart", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        View viewS62 = AdHalfScreenPageUI.S6(adHalfScreenPageUI);
        if (viewS62 != null) {
            viewS62.setBackgroundColor(adHalfScreenPageUI.getResources().getColor(R.color.a9e));
        }
        AdHalfScreenPageUI.V6(adHalfScreenPageUI, true);
        m2.j("AdHalfScreenPageUI", "sns enter anim start", null);
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$tryPlayEnterAnimation$1");
    }
}
