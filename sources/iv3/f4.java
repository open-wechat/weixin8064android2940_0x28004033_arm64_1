package iv3;

import android.content.Context;
import android.view.ViewStub;
import android.widget.ImageButton;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView;
import com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView;
import com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes4.dex */
public abstract class f4 {
    public static void a(SnsInfo snsInfo, vu3.d dVar) {
        ViewStub viewStub;
        SnsMethodCalculate.markStartTimeMs("checkAttractAnimationView", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeHelper");
        if ((d(snsInfo) || snsInfo.isFireworkCheerAd()) && !snsInfo.useNewAdSocialLogic()) {
            if (dVar.M == null && (viewStub = dVar.L) != null) {
                dVar.M = (AdAttitudeAttractView) viewStub.inflate();
            }
            AdAttitudeAttractView adAttitudeAttractView = dVar.M;
            if (adAttitudeAttractView != null) {
                dVar.H.setOnCancelAttractAnimationListener(adAttitudeAttractView);
                AdAttitudeAttractView adAttitudeAttractView2 = dVar.M;
                adAttitudeAttractView2.getClass();
                SnsMethodCalculate.markStartTimeMs("reset", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView");
                String snsId = snsInfo.getSnsId();
                if (x8.K0(snsId)) {
                    com.tencent.mm.sdk.platformtools.m2.e("AdAttitudeAttractView", "resetUI, snsId is null", null);
                    SnsMethodCalculate.markEndTimeMs("reset", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView");
                } else if (x8.D0(snsId, adAttitudeAttractView2.f153617i)) {
                    SnsMethodCalculate.markEndTimeMs("reset", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView");
                } else {
                    adAttitudeAttractView2.f153617i = snsId;
                    adAttitudeAttractView2.f153612d = snsInfo;
                    adAttitudeAttractView2.f153613e = dVar;
                    vu3.c cVar = dVar.T;
                    if (cVar != null) {
                        int i16 = cVar.f386201a;
                        SnsMethodCalculate.markStartTimeMs("calcParams", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView");
                        if (i16 == 0) {
                            adAttitudeAttractView2.f153629x = is4.a.b(adAttitudeAttractView2.getContext(), 14);
                            adAttitudeAttractView2.f153630y = is4.a.b(adAttitudeAttractView2.getContext(), 56);
                            adAttitudeAttractView2.f153631z = adAttitudeAttractView2.getContext().getResources().getDimensionPixelSize(R.dimen.i_);
                        } else {
                            Context context = adAttitudeAttractView2.f153614f;
                            adAttitudeAttractView2.f153629x = context.getResources().getDimensionPixelSize(R.dimen.i_);
                            adAttitudeAttractView2.f153630y = context.getResources().getDimensionPixelSize(R.dimen.aa7) + context.getResources().getDimensionPixelSize(R.dimen.bl);
                            adAttitudeAttractView2.f153631z = adAttitudeAttractView2.f153629x;
                        }
                        SnsMethodCalculate.markEndTimeMs("calcParams", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView");
                    }
                    adAttitudeAttractView2.f153616h = false;
                    ((kotlinx.coroutines.flow.g3) adAttitudeAttractView2.E).i(Boolean.FALSE);
                    adAttitudeAttractView2.D = false;
                    adAttitudeAttractView2.f153618m = null;
                    adAttitudeAttractView2.j();
                    SnsMethodCalculate.markEndTimeMs("reset", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView");
                }
            }
        } else {
            AdAttitudeAttractView adAttitudeAttractView3 = dVar.M;
            if (adAttitudeAttractView3 != null) {
                adAttitudeAttractView3.setVisibility(8);
            }
        }
        SnsMethodCalculate.markEndTimeMs("checkAttractAnimationView", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeHelper");
    }

    public static void b(vu3.d dVar, SnsInfo snsInfo, com.tencent.mm.plugin.sns.ui.listener.i iVar, com.tencent.mm.plugin.sns.ui.item.a0 a0Var) {
        SnsMethodCalculate.markStartTimeMs("checkShowAdAttitude", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeHelper");
        try {
            if (!g(snsInfo) || snsInfo.useNewAdSocialLogic()) {
                AdAttitudeAttractView adAttitudeAttractView = dVar.M;
                if (adAttitudeAttractView != null) {
                    adAttitudeAttractView.setVisibility(8);
                }
                AdSocialAttitudeView adSocialAttitudeView = dVar.H;
                if (adSocialAttitudeView != null) {
                    adSocialAttitudeView.setVisibility(8);
                }
                AdAttitudePlayView adAttitudePlayView = dVar.O;
                if (adAttitudePlayView != null) {
                    adAttitudePlayView.setVisibility(8);
                }
                if (snsInfo != null && !snsInfo.useNewAdSocialLogic()) {
                    f(0, dVar);
                }
            } else {
                boolean zL = zx3.p.l(snsInfo);
                if (dVar.O == null) {
                    dVar.O = (AdAttitudePlayView) dVar.N.inflate();
                }
                if (!dVar.E && !zL) {
                    dVar.G = (AdSocialAttitudeView) dVar.F.inflate();
                    dVar.E = true;
                }
                if (!dVar.I && zL) {
                    dVar.K = (AdSocialAttitudeView) dVar.f386209J.inflate();
                    dVar.I = true;
                }
                AdSocialAttitudeView adSocialAttitudeView2 = dVar.G;
                if (adSocialAttitudeView2 != null) {
                    adSocialAttitudeView2.setOnShowAttitudeListener(null);
                }
                if (zL) {
                    dVar.H = dVar.K;
                    AdSocialAttitudeView adSocialAttitudeView3 = dVar.G;
                    if (adSocialAttitudeView3 != null) {
                        adSocialAttitudeView3.setVisibility(8);
                    }
                } else {
                    dVar.H = dVar.G;
                    AdSocialAttitudeView adSocialAttitudeView4 = dVar.K;
                    if (adSocialAttitudeView4 != null) {
                        adSocialAttitudeView4.setVisibility(8);
                    }
                }
                dVar.H.setOnShowAttitudeListener(dVar.O);
                dVar.O.setOnAnimationStatusListener(dVar.H);
                a(snsInfo, dVar);
                f(8, dVar);
                dVar.H.setTag(a0Var);
                dVar.H.setOnCommentClickListener(iVar);
                dVar.H.setVisibility(0);
                dVar.H.n(snsInfo, dVar.T.f386201a, dVar.B, dVar.C, dVar.D);
                dVar.O.e(dVar, snsInfo);
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdSocialAttitudeHelper", "checkShowAdAttitude exp: " + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("checkShowAdAttitude", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeHelper");
    }

    public static void c(int i16, vu3.d dVar, SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("checkStartPlayAttractAnimation", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeHelper");
        try {
            if (!g(snsInfo)) {
                AdAttitudeAttractView adAttitudeAttractView = dVar.M;
                if (adAttitudeAttractView != null) {
                    adAttitudeAttractView.setVisibility(8);
                }
            } else if (h(snsInfo, i16, dVar)) {
                if (dVar.T.f386207g) {
                    AdSocialAttitudeView adSocialAttitudeView = dVar.H;
                    if (adSocialAttitudeView != null) {
                        SnsMethodCalculate.markStartTimeMs("hasShowAttractAnimation", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                        boolean z16 = adSocialAttitudeView.f153666p1;
                        SnsMethodCalculate.markEndTimeMs("hasShowAttractAnimation", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                        if (!z16) {
                            AdSocialAttitudeView adSocialAttitudeView2 = dVar.H;
                            adSocialAttitudeView2.getClass();
                            SnsMethodCalculate.markStartTimeMs("startPlayIconAttractAnimation", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                            adSocialAttitudeView2.u(true);
                            SnsMethodCalculate.markEndTimeMs("startPlayIconAttractAnimation", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                            com.tencent.mm.sdk.platformtools.m2.j("AdSocialAttitudeHelper", "checkStartPlayAttractAnimation, but isMagicWindowUseAd, only start play icon attract animation", null);
                        }
                    }
                    SnsMethodCalculate.markEndTimeMs("checkStartPlayAttractAnimation", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeHelper");
                    return;
                }
                AdAttitudeAttractView adAttitudeAttractView2 = dVar.M;
                if (adAttitudeAttractView2 != null) {
                    SnsMethodCalculate.markStartTimeMs("hasShowAttractAnimation", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView");
                    boolean z17 = adAttitudeAttractView2.f153616h;
                    SnsMethodCalculate.markEndTimeMs("hasShowAttractAnimation", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView");
                    if (!z17) {
                        dVar.M.h(snsInfo);
                    }
                }
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdSocialAttitudeHelper", "checkStartPlayAttractAnimation exp: " + th6, null);
        }
        SnsMethodCalculate.markEndTimeMs("checkStartPlayAttractAnimation", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeHelper");
    }

    public static boolean d(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("hasAdAttractAnimationInfo", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeHelper");
        boolean z16 = g(snsInfo) && (snsInfo.getAdXml().adSocialInfo.attractingAnimationInfo != null || snsInfo.isFireworkCheerAd());
        SnsMethodCalculate.markEndTimeMs("hasAdAttractAnimationInfo", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeHelper");
        return z16;
    }

    public static boolean e() {
        SnsMethodCalculate.markStartTimeMs("isLikedHapticFeedback", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeHelper");
        try {
            int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_ad_social_comp_liked_haptic_feedback, 1);
            com.tencent.mm.sdk.platformtools.m2.j("AdSocialAttitudeHelper", "isLikedHapticFeedback is " + iSa, null);
            boolean z16 = iSa == 1;
            SnsMethodCalculate.markEndTimeMs("isLikedHapticFeedback", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeHelper");
            return z16;
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdSocialAttitudeHelper", "isLikedHapticFeedback, exp is " + th6, null);
            SnsMethodCalculate.markEndTimeMs("isLikedHapticFeedback", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeHelper");
            return false;
        }
    }

    public static void f(int i16, vu3.d dVar) {
        SnsMethodCalculate.markStartTimeMs("setCommentVisibility", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeHelper");
        if (dVar.T.f386201a == 0) {
            ImageView imageView = (ImageView) dVar.f386233x.findViewById(R.id.r2);
            if (imageView != null) {
                imageView.setVisibility(i16);
            }
        } else {
            ImageButton imageButton = (ImageButton) dVar.f386233x.findViewById(R.id.r2);
            if (imageButton != null) {
                imageButton.setVisibility(i16);
            }
        }
        SnsMethodCalculate.markEndTimeMs("setCommentVisibility", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeHelper");
    }

    public static boolean g(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("showAdAttitude", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeHelper");
        boolean z16 = snsInfo != null && snsInfo.isSocialAttitudeAd();
        SnsMethodCalculate.markEndTimeMs("showAdAttitude", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeHelper");
        return z16;
    }

    public static boolean h(SnsInfo snsInfo, int i16, vu3.d dVar) {
        int i17;
        SnsMethodCalculate.markStartTimeMs("showAdAttractAnimation", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeHelper");
        if (!d(snsInfo)) {
            SnsMethodCalculate.markEndTimeMs("showAdAttractAnimation", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeHelper");
            return false;
        }
        if (dVar == null || dVar.H == null) {
            com.tencent.mm.sdk.platformtools.m2.e("AdSocialAttitudeHelper", "showAdAttractAnimation, viewHolder or showAdAttitudeView is null", null);
            SnsMethodCalculate.markEndTimeMs("showAdAttractAnimation", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeHelper");
            return false;
        }
        zx3.c cVar = snsInfo.getAdXml().adSocialInfo;
        cVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getAttractDelayTime", "com.tencent.mm.plugin.sns.storage.adsocial.AdSocialInfo");
        zx3.p pVar = cVar.f447926m;
        if (pVar != null) {
            SnsMethodCalculate.markStartTimeMs("getAttractDelayTime", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkCheerInfo");
            i17 = pVar.f447988h;
            SnsMethodCalculate.markEndTimeMs("getAttractDelayTime", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkCheerInfo");
            SnsMethodCalculate.markEndTimeMs("getAttractDelayTime", "com.tencent.mm.plugin.sns.storage.adsocial.AdSocialInfo");
        } else {
            zx3.b bVar = cVar.attractingAnimationInfo;
            if (bVar != null) {
                i17 = bVar.f447908a;
                SnsMethodCalculate.markEndTimeMs("getAttractDelayTime", "com.tencent.mm.plugin.sns.storage.adsocial.AdSocialInfo");
            } else {
                SnsMethodCalculate.markEndTimeMs("getAttractDelayTime", "com.tencent.mm.plugin.sns.storage.adsocial.AdSocialInfo");
                i17 = 0;
            }
        }
        if (i16 < i17 || i16 >= i17 + 1000) {
            SnsMethodCalculate.markEndTimeMs("showAdAttractAnimation", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeHelper");
            return false;
        }
        boolean zM = dVar.H.m();
        SnsMethodCalculate.markEndTimeMs("showAdAttractAnimation", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeHelper");
        return zM;
    }
}
