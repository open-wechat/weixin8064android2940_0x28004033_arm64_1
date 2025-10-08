package rs3;

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AdLandingPageHalfScreenContainer;
import com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import nx3.n0;

/* loaded from: classes4.dex */
public class f {

    /* renamed from: a */
    public final SnsAdNativeLandingPagesUI f349207a;

    /* renamed from: b */
    public final AdLandingPageHalfScreenContainer f349208b;

    /* renamed from: c */
    public final Context f349209c;

    /* renamed from: d */
    public final View f349210d;

    /* renamed from: e */
    public final View f349211e;

    /* renamed from: f */
    public final int f349212f;

    /* renamed from: g */
    public final boolean f349213g;

    /* renamed from: h */
    public e f349214h;

    public f(SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI) {
        this.f349213g = false;
        b bVar = new b(this);
        this.f349207a = snsAdNativeLandingPagesUI;
        this.f349209c = snsAdNativeLandingPagesUI;
        this.f349213g = snsAdNativeLandingPagesUI.r7().u();
        AdLandingPageHalfScreenContainer adLandingPageHalfScreenContainer = (AdLandingPageHalfScreenContainer) snsAdNativeLandingPagesUI.findViewById(R.id.gw6);
        this.f349208b = adLandingPageHalfScreenContainer;
        adLandingPageHalfScreenContainer.setBackgroundColor(-16777216);
        boolean z16 = true;
        adLandingPageHalfScreenContainer.setHalfScreenModeEnable(true);
        float fB = is4.a.b(snsAdNativeLandingPagesUI.getApplicationContext(), 12);
        adLandingPageHalfScreenContainer.b(fB, fB, 0.0f, 0.0f);
        adLandingPageHalfScreenContainer.setHalfScreenListener(bVar);
        Point pointB = nk.b(a3.f181960a);
        int i16 = pointB.x;
        int i17 = pointB.y;
        System.nanoTime();
        if (!oj.y() && !oj.Q() && !oj.A()) {
            z16 = false;
        }
        String str = z.f182616a;
        if (!z16) {
            i17 = i17 >= i16 ? i17 : i16;
        }
        int iC = nk.c(snsAdNativeLandingPagesUI);
        boolean zU = oj.u(snsAdNativeLandingPagesUI, false);
        int iP = zU ? oj.p(snsAdNativeLandingPagesUI) : 0;
        int iCeil = ((int) Math.ceil(i17 * 0.75f)) + iC;
        n0 n0VarR7 = snsAdNativeLandingPagesUI.r7();
        n0VarR7.getClass();
        SnsMethodCalculate.markStartTimeMs("getHalfScreenHeight", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
        int i18 = n0VarR7.B;
        SnsMethodCalculate.markEndTimeMs("getHalfScreenHeight", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
        iCeil = i18 > 0 ? i18 : iCeil;
        boolean zR = snsAdNativeLandingPagesUI.r7().r();
        c(!zR);
        int i19 = (i17 - iCeil) - iP;
        this.f349212f = i19;
        if (zR) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) adLandingPageHalfScreenContainer.getLayoutParams();
            marginLayoutParams.topMargin += i19;
            adLandingPageHalfScreenContainer.setLayoutParams(marginLayoutParams);
            this.f349212f = 0;
            g0.INSTANCE.y(1898, 10);
        }
        m2.j("AdHalfScreenLandingPageHelper", "screenH=" + i17 + ", navH=" + iC + ", hasCutOut=" + zU + ", cutOutH=" + iP + ", contentH=" + iCeil, null);
        oj.u(snsAdNativeLandingPagesUI, false);
        int i26 = this.f349212f;
        SnsMethodCalculate.markStartTimeMs("setStayPosition", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AdLandingPageHalfScreenContainer");
        adLandingPageHalfScreenContainer.f153322g = i26;
        adLandingPageHalfScreenContainer.f153323h = 0;
        adLandingPageHalfScreenContainer.j(i26);
        SnsMethodCalculate.markEndTimeMs("setStayPosition", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AdLandingPageHalfScreenContainer");
        View viewFindViewById = snsAdNativeLandingPagesUI.findViewById(R.id.ght);
        this.f349210d = viewFindViewById;
        viewFindViewById.setOnClickListener(new a(this));
        this.f349211e = snsAdNativeLandingPagesUI.findViewById(R.id.gwf);
    }

    public static /* synthetic */ SnsAdNativeLandingPagesUI a(f fVar) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AdHalfScreenLandingPageHelper");
        SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI = fVar.f349207a;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AdHalfScreenLandingPageHelper");
        return snsAdNativeLandingPagesUI;
    }

    public static void d(MMActivity mMActivity) {
        SnsMethodCalculate.markStartTimeMs("setFullScreenForHalfMode", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AdHalfScreenLandingPageHelper");
        mMActivity.getWindow().getDecorView().setSystemUiVisibility(1280);
        mMActivity.getWindow().setStatusBarColor(0);
        mMActivity.getController().W0(mMActivity, 0);
        mMActivity.getController().O0(true);
        mMActivity.getController().F0(-16777216);
        SnsMethodCalculate.markEndTimeMs("setFullScreenForHalfMode", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AdHalfScreenLandingPageHelper");
    }

    public boolean b() {
        SnsMethodCalculate.markStartTimeMs("isStayTop", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AdHalfScreenLandingPageHelper");
        AdLandingPageHalfScreenContainer adLandingPageHalfScreenContainer = this.f349208b;
        if (adLandingPageHalfScreenContainer == null) {
            SnsMethodCalculate.markEndTimeMs("isStayTop", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AdHalfScreenLandingPageHelper");
            return false;
        }
        adLandingPageHalfScreenContainer.getClass();
        SnsMethodCalculate.markStartTimeMs("isStayTop", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AdLandingPageHalfScreenContainer");
        boolean z16 = adLandingPageHalfScreenContainer.f153328p;
        SnsMethodCalculate.markEndTimeMs("isStayTop", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AdLandingPageHalfScreenContainer");
        SnsMethodCalculate.markEndTimeMs("isStayTop", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AdHalfScreenLandingPageHelper");
        return z16;
    }

    public void c(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setEnableSlideToTop", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AdHalfScreenLandingPageHelper");
        m2.j("AdHalfScreenLandingPageHelper", "setEnableSlideToTop, enable=" + z16, null);
        this.f349208b.setEnableSlideToTop(z16);
        SnsMethodCalculate.markEndTimeMs("setEnableSlideToTop", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AdHalfScreenLandingPageHelper");
    }
}
