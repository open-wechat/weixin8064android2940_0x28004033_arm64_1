package com.tencent.mm.plugin.sns.ad.landingpage.ui.activity;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import bt3.b;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.HalfScreenScrollableFrameLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.base.MMViewPager;
import com.tencent.mm.ui.tools.w3;
import com.tencent.mm.ui.tools.z3;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;
import com.tencent.mm.ui.widget.SwipeBackLayout;
import com.tencent.mm.ui.widget.dialog.i1;
import com.tencent.mm.ui.y9;
import ct3.i;
import ct3.s;
import ct3.t;
import dt3.g;
import dt3.j;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import mt3.y;
import oh5.f0;
import p55.d;
import pr3.h1;
import pr3.m0;
import pr3.q0;
import pw3.l0;
import pw3.p;
import rd5.t0;
import rd5.u0;
import rs3.o;
import tw4.a;

@a(32)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0002\u0006\u0007B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/plugin/sns/ad/landingpage/ui/activity/AdHalfScreenPageUI;", "Lcom/tencent/mm/ui/MMActivity;", "Lbt3/b;", "Lcom/tencent/mm/ui/tools/w3;", "<init>", "()V", "ct3/a", "ct3/b", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
@d(0)
/* loaded from: classes4.dex */
public final class AdHalfScreenPageUI extends MMActivity implements b, w3 {
    public static final /* synthetic */ int S = 0;
    public jy3.b A;
    public jy3.b B;
    public pr3.d C;
    public boolean D;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;

    /* renamed from: J */
    public int f153436J;
    public int K;
    public View L;
    public boolean M;
    public int N;
    public z3 P;
    public i1 R;

    /* renamed from: e */
    public View f153437e;

    /* renamed from: f */
    public FrameLayout f153438f;

    /* renamed from: g */
    public FrameLayout f153439g;

    /* renamed from: h */
    public FrameLayout f153440h;

    /* renamed from: i */
    public MMViewPager f153441i;

    /* renamed from: m */
    public HalfScreenScrollableFrameLayout f153442m;

    /* renamed from: n */
    public RoundedCornerFrameLayout f153443n;

    /* renamed from: o */
    public FrameLayout f153444o;

    /* renamed from: p */
    public FrameLayout f153445p;

    /* renamed from: q */
    public FrameLayout f153446q;

    /* renamed from: x */
    public boolean f153453x;

    /* renamed from: y */
    public dt3.d f153454y;

    /* renamed from: z */
    public g f153455z;

    /* renamed from: r */
    public final m0 f153447r = new m0();

    /* renamed from: s */
    public final y f153448s = new y();

    /* renamed from: t */
    public final q0 f153449t = new q0();

    /* renamed from: u */
    public final ct3.a f153450u = new ct3.a(0, 0, 0, 0, 0, 0, 0, 0, 255, null);

    /* renamed from: v */
    public final ct3.b f153451v = new ct3.b(0, 0, 0, 0, 15, null);

    /* renamed from: w */
    public final ct3.b f153452w = new ct3.b(0, 0, 0, 0, 15, null);
    public o E = o.f349225d;
    public final Map Q = new LinkedHashMap();

    public static final void K6(AdHalfScreenPageUI adHalfScreenPageUI) {
        HalfScreenScrollableFrameLayout halfScreenScrollableFrameLayout;
        SnsMethodCalculate.markStartTimeMs("access$doTopMaterialClick", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
        adHalfScreenPageUI.getClass();
        SnsMethodCalculate.markStartTimeMs("doTopMaterialClick", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
        if (!adHalfScreenPageUI.I && adHalfScreenPageUI.W6()) {
            adHalfScreenPageUI.hideVKB();
            adHalfScreenPageUI.Z6();
            if (adHalfScreenPageUI.E == o.f349225d && (halfScreenScrollableFrameLayout = adHalfScreenPageUI.f153442m) != null) {
                halfScreenScrollableFrameLayout.l(adHalfScreenPageUI.f153450u.c());
            }
        }
        SnsMethodCalculate.markEndTimeMs("doTopMaterialClick", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
        SnsMethodCalculate.markEndTimeMs("access$doTopMaterialClick", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
    }

    public static final void L6(AdHalfScreenPageUI adHalfScreenPageUI, float f16) {
        SnsMethodCalculate.markStartTimeMs("access$doTranslationYUILogic", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
        adHalfScreenPageUI.getClass();
        SnsMethodCalculate.markStartTimeMs("doTranslationYUILogic", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
        int iC = x3.b.c(adHalfScreenPageUI.getContext().getResources().getColor(R.color.a9e), adHalfScreenPageUI.getContext().getResources().getColor(R.color.aaw), f16);
        float f17 = 1 - f16;
        float fB = adHalfScreenPageUI.f153450u.b() * f17;
        adHalfScreenPageUI.setActionbarColor(iC);
        y9 controller = adHalfScreenPageUI.getController();
        if (controller != null) {
            controller.W0(adHalfScreenPageUI.getContext(), iC);
        }
        adHalfScreenPageUI.setTitleAlpha(f16);
        RoundedCornerFrameLayout roundedCornerFrameLayout = adHalfScreenPageUI.f153443n;
        if (roundedCornerFrameLayout != null) {
            roundedCornerFrameLayout.b(fB, fB, 0.0f, 0.0f);
        }
        pr3.d dVar = adHalfScreenPageUI.C;
        if (dVar != null) {
            int i16 = (int) (f17 * 255);
            SnsMethodCalculate.markStartTimeMs("updateIconColorAlpha", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenDraggableHelper");
            View viewA = dVar.a();
            Drawable background = viewA != null ? viewA.getBackground() : null;
            if (background != null) {
                background.setAlpha(i16);
            }
            SnsMethodCalculate.markEndTimeMs("updateIconColorAlpha", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenDraggableHelper");
        }
        SnsMethodCalculate.markEndTimeMs("doTranslationYUILogic", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
        SnsMethodCalculate.markEndTimeMs("access$doTranslationYUILogic", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
    }

    public static final /* synthetic */ m0 M6(AdHalfScreenPageUI adHalfScreenPageUI) {
        SnsMethodCalculate.markStartTimeMs("access$getAdHalfScreenPageHelper$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
        m0 m0Var = adHalfScreenPageUI.f153447r;
        SnsMethodCalculate.markEndTimeMs("access$getAdHalfScreenPageHelper$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
        return m0Var;
    }

    public static final /* synthetic */ FrameLayout N6(AdHalfScreenPageUI adHalfScreenPageUI) {
        SnsMethodCalculate.markStartTimeMs("access$getAnimContainer$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
        FrameLayout frameLayout = adHalfScreenPageUI.f153445p;
        SnsMethodCalculate.markEndTimeMs("access$getAnimContainer$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
        return frameLayout;
    }

    public static final /* synthetic */ ct3.a O6(AdHalfScreenPageUI adHalfScreenPageUI) {
        SnsMethodCalculate.markStartTimeMs("access$getContentSizeAttr$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
        ct3.a aVar = adHalfScreenPageUI.f153450u;
        SnsMethodCalculate.markEndTimeMs("access$getContentSizeAttr$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
        return aVar;
    }

    public static final /* synthetic */ ct3.b P6(AdHalfScreenPageUI adHalfScreenPageUI) {
        SnsMethodCalculate.markStartTimeMs("access$getFullScreenMaterialSizeData$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
        ct3.b bVar = adHalfScreenPageUI.f153452w;
        SnsMethodCalculate.markEndTimeMs("access$getFullScreenMaterialSizeData$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
        return bVar;
    }

    public static final /* synthetic */ HalfScreenScrollableFrameLayout Q6(AdHalfScreenPageUI adHalfScreenPageUI) {
        SnsMethodCalculate.markStartTimeMs("access$getHalfScreenContainer$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
        HalfScreenScrollableFrameLayout halfScreenScrollableFrameLayout = adHalfScreenPageUI.f153442m;
        SnsMethodCalculate.markEndTimeMs("access$getHalfScreenContainer$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
        return halfScreenScrollableFrameLayout;
    }

    public static final /* synthetic */ y R6(AdHalfScreenPageUI adHalfScreenPageUI) {
        SnsMethodCalculate.markStartTimeMs("access$getPageParam$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
        y yVar = adHalfScreenPageUI.f153448s;
        SnsMethodCalculate.markEndTimeMs("access$getPageParam$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
        return yVar;
    }

    public static final /* synthetic */ View S6(AdHalfScreenPageUI adHalfScreenPageUI) {
        SnsMethodCalculate.markStartTimeMs("access$getRoot$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
        View view = adHalfScreenPageUI.f153437e;
        SnsMethodCalculate.markEndTimeMs("access$getRoot$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
        return view;
    }

    public static final /* synthetic */ FrameLayout T6(AdHalfScreenPageUI adHalfScreenPageUI) {
        SnsMethodCalculate.markStartTimeMs("access$getTopContainer$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
        FrameLayout frameLayout = adHalfScreenPageUI.f153438f;
        SnsMethodCalculate.markEndTimeMs("access$getTopContainer$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
        return frameLayout;
    }

    public static final /* synthetic */ ct3.b U6(AdHalfScreenPageUI adHalfScreenPageUI) {
        SnsMethodCalculate.markStartTimeMs("access$getTopMaterialSizeData$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
        ct3.b bVar = adHalfScreenPageUI.f153451v;
        SnsMethodCalculate.markEndTimeMs("access$getTopMaterialSizeData$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
        return bVar;
    }

    public static final /* synthetic */ void V6(AdHalfScreenPageUI adHalfScreenPageUI, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("access$setPlayingAnimation$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
        adHalfScreenPageUI.f153453x = z16;
        SnsMethodCalculate.markEndTimeMs("access$setPlayingAnimation$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
    }

    @Override // bt3.b
    public void D0(int i16, bt3.a observer) {
        SnsMethodCalculate.markStartTimeMs("putActivityResultObserver", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
        kotlin.jvm.internal.o.g(observer, "observer");
        this.Q.put(Integer.valueOf(i16), observer);
        SnsMethodCalculate.markEndTimeMs("putActivityResultObserver", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
    }

    @Override // bt3.b
    public void G3(int i16) {
        SnsMethodCalculate.markStartTimeMs("removeActivityResultObserver", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
        this.Q.remove(Integer.valueOf(i16));
        SnsMethodCalculate.markEndTimeMs("removeActivityResultObserver", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
    }

    public final boolean W6() {
        SnsMethodCalculate.markStartTimeMs("checkCanDoAnimation", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
        StringBuilder sb6 = new StringBuilder("checkCanDoAnimation, isPlayingHideHalfScreenAnimation is ");
        sb6.append(this.G);
        sb6.append(", isPlayingShowHalfScreenAnimation is ");
        sb6.append(this.F);
        sb6.append(", isPlayingToTopHalfScreenAnimation is ");
        sb6.append(this.H);
        sb6.append(", isPlayingAnimation is ");
        sb6.append(this.f153453x);
        sb6.append(", isBeingDragged is ");
        HalfScreenScrollableFrameLayout halfScreenScrollableFrameLayout = this.f153442m;
        sb6.append(halfScreenScrollableFrameLayout != null ? Boolean.valueOf(halfScreenScrollableFrameLayout.f()) : null);
        m2.j("AdHalfScreenPageUI", sb6.toString(), null);
        if (!this.G && !this.F && !this.H && !this.f153453x) {
            HalfScreenScrollableFrameLayout halfScreenScrollableFrameLayout2 = this.f153442m;
            if (!(halfScreenScrollableFrameLayout2 != null && halfScreenScrollableFrameLayout2.f())) {
                SnsMethodCalculate.markEndTimeMs("checkCanDoAnimation", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
                return true;
            }
        }
        SnsMethodCalculate.markEndTimeMs("checkCanDoAnimation", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
        return false;
    }

    public final void X6() {
        SwipeBackLayout swipeBackLayout;
        HalfScreenScrollableFrameLayout halfScreenScrollableFrameLayout;
        SnsMethodCalculate.markStartTimeMs("doExitClick", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
        if (W6()) {
            hideVKB();
            if (this.D) {
                Z6();
                if (this.E == o.f349225d && (halfScreenScrollableFrameLayout = this.f153442m) != null) {
                    halfScreenScrollableFrameLayout.l(this.f153450u.c());
                }
            } else if (this.I) {
                Y6();
                finish();
                overridePendingTransition(0, R.anim.e1);
            } else {
                Y6();
                SnsMethodCalculate.markStartTimeMs("doPlayExitAnimation", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
                this.f153453x = true;
                if (isSupportNavigationSwipeBack() && (swipeBackLayout = getSwipeBackLayout()) != null) {
                    swipeBackLayout.setEnableGesture(false);
                }
                l0.k(this);
                u0 u0Var = t0.f344539d;
                i iVar = new i(this);
                t0 t0Var = (t0) u0Var;
                t0Var.getClass();
                t0Var.z(iVar, 30L, false);
                SnsMethodCalculate.markEndTimeMs("doPlayExitAnimation", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
            }
        }
        SnsMethodCalculate.markEndTimeMs("doExitClick", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
    }

    public final void Y6() {
        i1 i1Var;
        SnsMethodCalculate.markStartTimeMs("hideMoreOptionMenu", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
        i1 i1Var2 = this.R;
        boolean z16 = false;
        if (i1Var2 != null && i1Var2.i()) {
            z16 = true;
        }
        if (z16 && (i1Var = this.R) != null) {
            i1Var.t();
        }
        SnsMethodCalculate.markEndTimeMs("hideMoreOptionMenu", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
    }

    public final void Z6() {
        SnsMethodCalculate.markStartTimeMs("tryPlayExpandOrShrinkAnimation", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
        FrameLayout frameLayout = this.f153438f;
        if (frameLayout == null) {
            SnsMethodCalculate.markEndTimeMs("tryPlayExpandOrShrinkAnimation", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
            return;
        }
        y yVar = this.f153448s;
        h1 h1VarG = yVar.g();
        h1 h1Var = h1.f330267e;
        FrameLayout frameLayout2 = h1VarG == h1Var ? this.f153440h : this.f153439g;
        if (frameLayout2 == null) {
            SnsMethodCalculate.markEndTimeMs("tryPlayExpandOrShrinkAnimation", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
            return;
        }
        boolean z16 = this.D;
        ct3.b bVar = this.f153452w;
        ct3.b bVar2 = this.f153451v;
        if (z16) {
            if (this.B == null) {
                if (yVar.g() == h1Var) {
                    this.B = new j(0.0f, 1.0f, 300L, this, frameLayout2, false, 32, null);
                } else {
                    g gVar = new g(this, frameLayout2, false, 4, null);
                    this.B = gVar;
                    gVar.b(bVar2.b(), bVar2.c(), bVar2.d(), bVar2.a(), bVar.b(), bVar.c(), bVar.d(), bVar.a());
                }
                jy3.b bVar3 = this.B;
                if (bVar3 != null) {
                    bVar3.c(new t(this, frameLayout2, frameLayout));
                }
            }
            jy3.b bVar4 = this.B;
            if (bVar4 != null) {
                bVar4.d(0L);
            }
        } else {
            if (this.A == null) {
                if (yVar.g() == h1Var) {
                    this.A = new j(1.0f, 0.0f, 400L, this, frameLayout2, false, 32, null);
                } else {
                    dt3.d dVar = new dt3.d(this, frameLayout2, false, 4, null);
                    this.A = dVar;
                    dVar.b(bVar2.b(), bVar2.c(), bVar2.d(), bVar2.a(), bVar.b(), bVar.c(), bVar.d(), bVar.a());
                }
                jy3.b bVar5 = this.A;
                if (bVar5 != null) {
                    bVar5.c(new s(frameLayout2, this));
                }
            }
            this.f153436J++;
            jy3.b bVar6 = this.A;
            if (bVar6 != null) {
                bVar6.d(0L);
            }
        }
        SnsMethodCalculate.markEndTimeMs("tryPlayExpandOrShrinkAnimation", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        SnsMethodCalculate.markStartTimeMs("getForceOrientation", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
        SnsMethodCalculate.markEndTimeMs("getForceOrientation", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        SnsMethodCalculate.markStartTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
        SnsMethodCalculate.markEndTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
        return R.layout.vd;
    }

    @Override // com.tencent.mm.ui.tools.w3
    public void n2(int i16, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onKeyboardHeightChanged", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
        y yVar = this.f153448s;
        if (yVar.b() == 0 || yVar.b() == 5) {
            boolean z17 = i16 > 200;
            HalfScreenScrollableFrameLayout halfScreenScrollableFrameLayout = this.f153442m;
            if (halfScreenScrollableFrameLayout == null) {
                SnsMethodCalculate.markEndTimeMs("onKeyboardHeightChanged", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
                return;
            }
            m2.j("AdHalfScreenPageUI", "onKeyboardHeightChanged, height is " + i16 + ", isResized is " + z16 + ", isShow is " + z17 + ", isKeyBoardShow is " + this.M + ", currentTranslationY is " + halfScreenScrollableFrameLayout.getTranslationY(), null);
            boolean z18 = this.M;
            m0 m0Var = this.f153447r;
            if (z17 != z18) {
                if (z17) {
                    this.N = i16;
                    HalfScreenScrollableFrameLayout halfScreenScrollableFrameLayout2 = this.f153442m;
                    if (halfScreenScrollableFrameLayout2 != null) {
                        halfScreenScrollableFrameLayout2.n();
                    }
                } else {
                    HalfScreenScrollableFrameLayout halfScreenScrollableFrameLayout3 = this.f153442m;
                    if (halfScreenScrollableFrameLayout3 != null) {
                        halfScreenScrollableFrameLayout3.setTranslationY(-this.f153450u.f());
                    }
                    this.N = 0;
                    m2.j("AdHalfScreenPageUI", "onKeyboardHeightChanged hide, reset height", null);
                }
                this.M = z17;
                m0Var.n(this.N);
            } else if (!z17) {
                m2.s("AdHalfScreenPageUI", "onKeyboardHeightChanged size changed, keyBoardHeight is " + this.N + ", height is " + i16 + ", but is not show keyboard", null);
            } else if (this.N != i16) {
                this.N = i16;
                m0Var.n(i16);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onKeyboardHeightChanged", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        f0 f0Var;
        SnsMethodCalculate.markStartTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
        try {
            bt3.a aVar = (bt3.a) ((LinkedHashMap) this.Q).get(Integer.valueOf(i16));
            if (aVar != null) {
                aVar.onActivityResult(i16, i17, intent);
                f0Var = f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                super.onActivityResult(i16, i17, intent);
            }
        } catch (Throwable th6) {
            p.c("AdHalfScreenPageUI", th6);
        }
        SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        SnsMethodCalculate.markStartTimeMs("onAttachedToWindow", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
        super.onAttachedToWindow();
        l0.k(this);
        SnsMethodCalculate.markEndTimeMs("onAttachedToWindow", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        SnsMethodCalculate.markStartTimeMs("onBackPressed", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
        hideVKB();
        X6();
        SnsMethodCalculate.markEndTimeMs("onBackPressed", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
    }

    /* JADX WARN: Removed duplicated region for block: B:344:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x03ab  */
    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r23) {
        /*
            Method dump skipped, instructions count: 1561
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI.onCreate(android.os.Bundle):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:214:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0345  */
    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onDestroy() {
        /*
            Method dump skipped, instructions count: 879
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI.onDestroy():void");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
        super.onPause();
        m2.j("AdHalfScreenPageUI", "onPause", null);
        m0 m0Var = this.f153447r;
        m0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper");
        m0Var.f330322r += System.currentTimeMillis() - m0Var.f330321q;
        m0Var.f330320p = true;
        if (m0Var.f330319o) {
            m2.j("AdHalfScreenPageHelper", "onPause pausePlay", null);
            m0Var.o();
            SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper");
        } else {
            SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper");
        }
        z3 z3Var = this.P;
        if (z3Var != null) {
            z3Var.d();
        }
        hideVKB();
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
        super.onResume();
        m2.j("AdHalfScreenPageUI", "onResume", null);
        boolean z16 = this.I;
        m0 m0Var = this.f153447r;
        m0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper");
        m0Var.f330321q = System.currentTimeMillis();
        m0Var.f330320p = false;
        if (m0Var.f330319o && !z16) {
            m2.j("AdHalfScreenPageHelper", "onResume startPlay", null);
            m0Var.p();
        }
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper");
        z3 z3Var = this.P;
        if (z3Var != null) {
            z3Var.e();
        }
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, y45.u2
    public void onSwipeBack() {
        SnsMethodCalculate.markStartTimeMs("onSwipeBack", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
        hideVKB();
        super.onSwipeBack();
        SnsMethodCalculate.markEndTimeMs("onSwipeBack", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z16) {
        z3 z3Var;
        SnsMethodCalculate.markStartTimeMs("onWindowFocusChanged", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
        super.onWindowFocusChanged(z16);
        l0.k(this);
        if (z16 && (z3Var = this.P) != null) {
            z3Var.e();
        }
        SnsMethodCalculate.markEndTimeMs("onWindowFocusChanged", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
    }
}
