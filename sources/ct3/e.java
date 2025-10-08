package ct3;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.SnsAdHalfScreenNotifyFloatPreferenceEvent;
import com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.HalfScreenScrollableFrameLayout;
import com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.SwipeBackLayout;
import pr3.h1;
import pr3.m0;

/* loaded from: classes4.dex */
public final class e implements rs3.t {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AdHalfScreenPageUI f205907a;

    public e(AdHalfScreenPageUI adHalfScreenPageUI) {
        this.f205907a = adHalfScreenPageUI;
    }

    @Override // rs3.t
    public void a() {
        SnsMethodCalculate.markStartTimeMs("onWholeScreen", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$configHalfScreenContainer$1");
        AdHalfScreenPageUI adHalfScreenPageUI = this.f205907a;
        HalfScreenScrollableFrameLayout halfScreenScrollableFrameLayoutQ6 = AdHalfScreenPageUI.Q6(adHalfScreenPageUI);
        if (halfScreenScrollableFrameLayoutQ6 != null) {
            halfScreenScrollableFrameLayoutQ6.setScrollable(false);
        }
        SnsMethodCalculate.markStartTimeMs("access$setWholeScreen$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
        adHalfScreenPageUI.I = true;
        SnsMethodCalculate.markEndTimeMs("access$setWholeScreen$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
        AdHalfScreenPageUI.M6(adHalfScreenPageUI).o();
        m0 m0VarM6 = AdHalfScreenPageUI.M6(adHalfScreenPageUI);
        AppCompatActivity context = adHalfScreenPageUI.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        Drawable drawableD = m0VarM6.d(context, false);
        if (drawableD != null) {
            adHalfScreenPageUI.updateBackBtn(drawableD);
        }
        mt3.y yVarR6 = AdHalfScreenPageUI.R6(adHalfScreenPageUI);
        yVarR6.getClass();
        SnsMethodCalculate.markStartTimeMs("getCanShowCommonMoreBtn", "com.tencent.mm.plugin.sns.ad.model.AdHalfScreenParameter");
        boolean z16 = yVarR6.f306880t;
        SnsMethodCalculate.markEndTimeMs("getCanShowCommonMoreBtn", "com.tencent.mm.plugin.sns.ad.model.AdHalfScreenParameter");
        if (z16 && AdHalfScreenPageUI.R6(adHalfScreenPageUI).b() == 0) {
            adHalfScreenPageUI.addIconOptionMenu(0, R.raw.icons_outlined_more, new d(adHalfScreenPageUI));
            adHalfScreenPageUI.enableOptionMenu(true);
            adHalfScreenPageUI.showOptionMenu(true);
        }
        SnsMethodCalculate.markEndTimeMs("onWholeScreen", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$configHalfScreenContainer$1");
    }

    @Override // rs3.t
    public void b(float f16) {
        SnsMethodCalculate.markStartTimeMs("onTranslationY", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$configHalfScreenContainer$1");
        AdHalfScreenPageUI adHalfScreenPageUI = this.f205907a;
        try {
            if (f16 >= 0.0f) {
                int i16 = AdHalfScreenPageUI.S;
                SnsMethodCalculate.markStartTimeMs("access$getAdHalfScreenDraggableHelper$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
                pr3.d dVar = adHalfScreenPageUI.C;
                SnsMethodCalculate.markEndTimeMs("access$getAdHalfScreenDraggableHelper$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
                if (dVar != null) {
                    dVar.c(f16);
                }
                SnsMethodCalculate.markStartTimeMs("access$isPlayingShowHalfScreenAnimation$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
                boolean z16 = adHalfScreenPageUI.F;
                SnsMethodCalculate.markEndTimeMs("access$isPlayingShowHalfScreenAnimation$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
                if (!z16) {
                    float fC = 1.0f - (f16 / AdHalfScreenPageUI.O6(adHalfScreenPageUI).c());
                    if (AdHalfScreenPageUI.R6(adHalfScreenPageUI).g() == h1.f330267e) {
                        AdHalfScreenPageUI.M6(adHalfScreenPageUI).c(fC, AdHalfScreenPageUI.T6(adHalfScreenPageUI));
                    } else if (AdHalfScreenPageUI.R6(adHalfScreenPageUI).g() == h1.f330266d || AdHalfScreenPageUI.R6(adHalfScreenPageUI).g() == h1.f330268f) {
                        SnsMethodCalculate.markStartTimeMs("access$getMaterialContainer$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
                        FrameLayout frameLayout = adHalfScreenPageUI.f153439g;
                        SnsMethodCalculate.markEndTimeMs("access$getMaterialContainer$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
                        FrameLayout frameLayout2 = frameLayout instanceof View ? frameLayout : null;
                        if (frameLayout2 == null) {
                            SnsMethodCalculate.markEndTimeMs("onTranslationY", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$configHalfScreenContainer$1");
                            return;
                        }
                        dt3.c cVar = dt3.d.f216000o;
                        ViewGroup.MarginLayoutParams marginLayoutParamsB = cVar.b(fC, AdHalfScreenPageUI.T6(adHalfScreenPageUI), AdHalfScreenPageUI.O6(adHalfScreenPageUI).d(), AdHalfScreenPageUI.O6(adHalfScreenPageUI).g());
                        if (marginLayoutParamsB == null) {
                            SnsMethodCalculate.markEndTimeMs("onTranslationY", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$configHalfScreenContainer$1");
                            return;
                        }
                        cVar.a(fC, frameLayout2, marginLayoutParamsB, AdHalfScreenPageUI.U6(adHalfScreenPageUI).b(), AdHalfScreenPageUI.U6(adHalfScreenPageUI).c(), AdHalfScreenPageUI.U6(adHalfScreenPageUI).d(), AdHalfScreenPageUI.U6(adHalfScreenPageUI).a(), AdHalfScreenPageUI.P6(adHalfScreenPageUI).b(), AdHalfScreenPageUI.P6(adHalfScreenPageUI).c(), AdHalfScreenPageUI.P6(adHalfScreenPageUI).d(), AdHalfScreenPageUI.P6(adHalfScreenPageUI).a());
                    }
                }
                AdHalfScreenPageUI.L6(adHalfScreenPageUI, 0.0f);
            } else {
                float f17 = (-f16) / AdHalfScreenPageUI.O6(adHalfScreenPageUI).f();
                if (f17 >= 1.0f) {
                    AdHalfScreenPageUI.L6(adHalfScreenPageUI, 1.0f);
                } else {
                    AdHalfScreenPageUI.L6(adHalfScreenPageUI, f17);
                }
            }
        } catch (Throwable th6) {
            pw3.p.c("AdHalfScreenPageUI", th6);
        }
        SnsMethodCalculate.markEndTimeMs("onTranslationY", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$configHalfScreenContainer$1");
    }

    @Override // rs3.t
    public void c(rs3.o type) {
        SwipeBackLayout swipeBackLayout;
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$configHalfScreenContainer$1");
        kotlin.jvm.internal.o.g(type, "type");
        rs3.o oVar = rs3.o.f349227f;
        AdHalfScreenPageUI adHalfScreenPageUI = this.f205907a;
        if (type == oVar) {
            int i16 = AdHalfScreenPageUI.S;
            SnsMethodCalculate.markStartTimeMs("access$setPlayingShowHalfScreenAnimation$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
            adHalfScreenPageUI.F = false;
            SnsMethodCalculate.markEndTimeMs("access$setPlayingShowHalfScreenAnimation$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
            new SnsAdHalfScreenNotifyFloatPreferenceEvent().e();
        } else if (type == rs3.o.f349225d) {
            int i17 = AdHalfScreenPageUI.S;
            SnsMethodCalculate.markStartTimeMs("access$setPlayingHideHalfScreenAnimation$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
            adHalfScreenPageUI.G = false;
            SnsMethodCalculate.markEndTimeMs("access$setPlayingHideHalfScreenAnimation$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
            SnsMethodCalculate.markStartTimeMs("access$setAlreadyExpend$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
            adHalfScreenPageUI.D = true;
            SnsMethodCalculate.markEndTimeMs("access$setAlreadyExpend$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
            SnsMethodCalculate.markStartTimeMs("access$getDragToFullScreenCount$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
            int i18 = adHalfScreenPageUI.K;
            SnsMethodCalculate.markEndTimeMs("access$getDragToFullScreenCount$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
            SnsMethodCalculate.markStartTimeMs("access$setDragToFullScreenCount$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
            adHalfScreenPageUI.K = i18 + 1;
            SnsMethodCalculate.markEndTimeMs("access$setDragToFullScreenCount$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
            m0 m0VarM6 = AdHalfScreenPageUI.M6(adHalfScreenPageUI);
            AppCompatActivity context = adHalfScreenPageUI.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            Drawable drawableD = m0VarM6.d(context, false);
            if (drawableD != null) {
                adHalfScreenPageUI.updateBackBtn(drawableD);
            }
        } else if (type == rs3.o.f349226e || type == rs3.o.f349228g) {
            int i19 = AdHalfScreenPageUI.S;
            SnsMethodCalculate.markStartTimeMs("access$setPlayingToTopHalfScreenAnimation$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
            adHalfScreenPageUI.H = false;
            SnsMethodCalculate.markEndTimeMs("access$setPlayingToTopHalfScreenAnimation$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
        }
        if (adHalfScreenPageUI.isSupportNavigationSwipeBack() && (swipeBackLayout = adHalfScreenPageUI.getSwipeBackLayout()) != null) {
            swipeBackLayout.setEnableGesture(true);
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$configHalfScreenContainer$1");
    }

    @Override // rs3.t
    public void d(rs3.o type) {
        SwipeBackLayout swipeBackLayout;
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$configHalfScreenContainer$1");
        kotlin.jvm.internal.o.g(type, "type");
        rs3.o oVar = rs3.o.f349227f;
        AdHalfScreenPageUI adHalfScreenPageUI = this.f205907a;
        if (type == oVar) {
            HalfScreenScrollableFrameLayout halfScreenScrollableFrameLayoutQ6 = AdHalfScreenPageUI.Q6(adHalfScreenPageUI);
            if (halfScreenScrollableFrameLayoutQ6 != null) {
                halfScreenScrollableFrameLayoutQ6.setVisibility(0);
            }
            SnsMethodCalculate.markStartTimeMs("access$setPlayingShowHalfScreenAnimation$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
            adHalfScreenPageUI.F = true;
            SnsMethodCalculate.markEndTimeMs("access$setPlayingShowHalfScreenAnimation$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
            SnsMethodCalculate.markStartTimeMs("access$setAnimationType$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
            adHalfScreenPageUI.E = oVar;
            SnsMethodCalculate.markEndTimeMs("access$setAnimationType$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
        } else {
            rs3.o oVar2 = rs3.o.f349225d;
            if (type == oVar2) {
                int i16 = AdHalfScreenPageUI.S;
                SnsMethodCalculate.markStartTimeMs("access$setPlayingHideHalfScreenAnimation$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
                adHalfScreenPageUI.G = true;
                SnsMethodCalculate.markEndTimeMs("access$setPlayingHideHalfScreenAnimation$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
                SnsMethodCalculate.markStartTimeMs("access$setAnimationType$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
                adHalfScreenPageUI.E = oVar2;
                SnsMethodCalculate.markEndTimeMs("access$setAnimationType$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
            } else {
                rs3.o oVar3 = rs3.o.f349226e;
                if (type == oVar3 || type == rs3.o.f349228g) {
                    int i17 = AdHalfScreenPageUI.S;
                    SnsMethodCalculate.markStartTimeMs("access$setPlayingToTopHalfScreenAnimation$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
                    adHalfScreenPageUI.H = true;
                    SnsMethodCalculate.markEndTimeMs("access$setPlayingToTopHalfScreenAnimation$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
                    SnsMethodCalculate.markStartTimeMs("access$setAnimationType$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
                    adHalfScreenPageUI.E = oVar3;
                    SnsMethodCalculate.markEndTimeMs("access$setAnimationType$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
                }
            }
        }
        if (adHalfScreenPageUI.isSupportNavigationSwipeBack() && (swipeBackLayout = adHalfScreenPageUI.getSwipeBackLayout()) != null) {
            swipeBackLayout.setEnableGesture(false);
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$configHalfScreenContainer$1");
    }
}
