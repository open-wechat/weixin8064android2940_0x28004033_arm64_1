package pr3;

import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.HalfScreenScrollableFrameLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;

/* loaded from: classes4.dex */
public abstract class f1 {

    /* renamed from: d, reason: collision with root package name */
    public final View f330252d;

    /* renamed from: e, reason: collision with root package name */
    public final mt3.y f330253e;

    /* renamed from: f, reason: collision with root package name */
    public ct3.b f330254f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f330255g = oh5.h.a(new d1(this));

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f330256h = oh5.h.a(new c1(this));

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f330257i = oh5.h.a(new e1(this));

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f330258m = oh5.h.a(new z0(this));

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f330259n = oh5.h.a(new b1(this));

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f330260o = oh5.h.a(new y0(this));

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f330261p = oh5.h.a(new a1(this));

    public f1(View view, mt3.y yVar) {
        this.f330252d = view;
        this.f330253e = yVar;
    }

    public void a(ct3.a contentSizeAttr, Intent intent) {
        SnsMethodCalculate.markStartTimeMs("configHalfScreenContainer", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.IAdHalfScreenConfigUI");
        kotlin.jvm.internal.o.g(contentSizeAttr, "contentSizeAttr");
        kotlin.jvm.internal.o.g(intent, "intent");
        mt3.y yVar = this.f330253e;
        if (yVar == null) {
            SnsMethodCalculate.markEndTimeMs("configHalfScreenContainer", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.IAdHalfScreenConfigUI");
            return;
        }
        HalfScreenScrollableFrameLayout halfScreenScrollableFrameLayoutD = d();
        if (halfScreenScrollableFrameLayoutD != null) {
            halfScreenScrollableFrameLayoutD.setCanScrollToTop(yVar.a());
        }
        HalfScreenScrollableFrameLayout halfScreenScrollableFrameLayoutD2 = d();
        if (halfScreenScrollableFrameLayoutD2 != null) {
            halfScreenScrollableFrameLayoutD2.setSpaceHolderHeight(contentSizeAttr.f());
        }
        HalfScreenScrollableFrameLayout halfScreenScrollableFrameLayoutD3 = d();
        ViewGroup.LayoutParams layoutParams = halfScreenScrollableFrameLayoutD3 != null ? halfScreenScrollableFrameLayoutD3.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = contentSizeAttr.g() - contentSizeAttr.b();
            marginLayoutParams.height = contentSizeAttr.a(yVar.a());
        }
        RoundedCornerFrameLayout roundedCornerFrameLayoutF = f();
        ViewGroup.LayoutParams layoutParams2 = roundedCornerFrameLayoutF != null ? roundedCornerFrameLayoutF.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
        if (marginLayoutParams2 != null) {
            marginLayoutParams2.height = contentSizeAttr.a(yVar.a());
        }
        HalfScreenScrollableFrameLayout halfScreenScrollableFrameLayoutD4 = d();
        if (halfScreenScrollableFrameLayoutD4 != null) {
            halfScreenScrollableFrameLayoutD4.setContentViewHeight(contentSizeAttr.c());
        }
        StringBuilder sb6 = new StringBuilder("screenWidth is ");
        sb6.append(contentSizeAttr.e());
        sb6.append(", screenHeight is ");
        sb6.append(contentSizeAttr.d());
        sb6.append(", statusBarHeight is ");
        SnsMethodCalculate.markStartTimeMs("getStatusBarHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$ContentSizeAttr");
        int i16 = contentSizeAttr.f205891c;
        SnsMethodCalculate.markEndTimeMs("getStatusBarHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$ContentSizeAttr");
        sb6.append(i16);
        sb6.append(", actionBarHeight is ");
        SnsMethodCalculate.markStartTimeMs("getActionBarHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$ContentSizeAttr");
        int i17 = contentSizeAttr.f205892d;
        SnsMethodCalculate.markEndTimeMs("getActionBarHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$ContentSizeAttr");
        sb6.append(i17);
        sb6.append(", statusBarAndActionBarHeight is ");
        SnsMethodCalculate.markStartTimeMs("getStatusBarAndActionBarHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$ContentSizeAttr");
        int i18 = contentSizeAttr.f205893e;
        SnsMethodCalculate.markEndTimeMs("getStatusBarAndActionBarHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$ContentSizeAttr");
        sb6.append(i18);
        sb6.append(", spaceHolderHeight is ");
        sb6.append(contentSizeAttr.f());
        sb6.append(", halfScreenHeaderHeight is ");
        sb6.append(contentSizeAttr.b());
        sb6.append(", topContainerHeight is ");
        sb6.append(contentSizeAttr.g());
        sb6.append(", initVisibleHalfScreenHeight is ");
        sb6.append(contentSizeAttr.c());
        sb6.append(", contentViewHeight is ");
        sb6.append(contentSizeAttr.a(yVar.a()));
        m2.j("IAdHalfScreenConfigUI", sb6.toString(), null);
        SnsMethodCalculate.markEndTimeMs("configHalfScreenContainer", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.IAdHalfScreenConfigUI");
    }

    public abstract void b(Intent intent);

    public final FrameLayout c() {
        SnsMethodCalculate.markStartTimeMs("getHalfScreenBottomContainerContent", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.IAdHalfScreenConfigUI");
        FrameLayout frameLayout = (FrameLayout) ((oh5.n) this.f330260o).getValue();
        SnsMethodCalculate.markEndTimeMs("getHalfScreenBottomContainerContent", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.IAdHalfScreenConfigUI");
        return frameLayout;
    }

    public final HalfScreenScrollableFrameLayout d() {
        SnsMethodCalculate.markStartTimeMs("getHalfScreenContainer", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.IAdHalfScreenConfigUI");
        HalfScreenScrollableFrameLayout halfScreenScrollableFrameLayout = (HalfScreenScrollableFrameLayout) ((oh5.n) this.f330258m).getValue();
        SnsMethodCalculate.markEndTimeMs("getHalfScreenContainer", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.IAdHalfScreenConfigUI");
        return halfScreenScrollableFrameLayout;
    }

    public final FrameLayout e() {
        SnsMethodCalculate.markStartTimeMs("getHalfScreenContentContainer", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.IAdHalfScreenConfigUI");
        FrameLayout frameLayout = (FrameLayout) ((oh5.n) this.f330261p).getValue();
        SnsMethodCalculate.markEndTimeMs("getHalfScreenContentContainer", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.IAdHalfScreenConfigUI");
        return frameLayout;
    }

    public final RoundedCornerFrameLayout f() {
        SnsMethodCalculate.markStartTimeMs("getHalfScreenRoundCornerContainer", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.IAdHalfScreenConfigUI");
        RoundedCornerFrameLayout roundedCornerFrameLayout = (RoundedCornerFrameLayout) ((oh5.n) this.f330259n).getValue();
        SnsMethodCalculate.markEndTimeMs("getHalfScreenRoundCornerContainer", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.IAdHalfScreenConfigUI");
        return roundedCornerFrameLayout;
    }

    public final mt3.y g() {
        SnsMethodCalculate.markStartTimeMs("getPageParam", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.IAdHalfScreenConfigUI");
        SnsMethodCalculate.markEndTimeMs("getPageParam", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.IAdHalfScreenConfigUI");
        return this.f330253e;
    }

    public final View h() {
        SnsMethodCalculate.markStartTimeMs("getRootView", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.IAdHalfScreenConfigUI");
        SnsMethodCalculate.markEndTimeMs("getRootView", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.IAdHalfScreenConfigUI");
        return this.f330252d;
    }

    public abstract int i(ct3.a aVar);
}
