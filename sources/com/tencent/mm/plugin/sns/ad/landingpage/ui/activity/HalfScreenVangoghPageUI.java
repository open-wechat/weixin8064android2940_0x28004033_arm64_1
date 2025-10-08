package com.tencent.mm.plugin.sns.ad.landingpage.ui.activity;

import android.app.Activity;
import android.content.Intent;
import android.view.ViewGroup;
import bt3.b;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.feature.lite.i;
import com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.ScrollableFrameLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import i40.g0;
import j61.p;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import m51.e;
import oh5.f0;
import p55.d;
import qs3.j0;
import qs3.k0;
import qs3.l;
import qs3.x;
import tw4.a;

@a(35)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001\u0007B\u0007\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/plugin/sns/ad/landingpage/ui/activity/HalfScreenVangoghPageUI;", "Lcom/tencent/mm/ui/MMActivity;", "Lqs3/x;", "Lbt3/b;", "Lcom/tencent/liteapp/ui/a;", "<init>", "()V", "ct3/x", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
@d(0)
/* loaded from: classes4.dex */
public final class HalfScreenVangoghPageUI extends MMActivity implements x, b, com.tencent.liteapp.ui.a {

    /* renamed from: o */
    public static final /* synthetic */ int f153457o = 0;

    /* renamed from: g */
    public ScrollableFrameLayout f153460g;

    /* renamed from: h */
    public ViewGroup f153461h;

    /* renamed from: i */
    public boolean f153462i;

    /* renamed from: e */
    public final Map f153458e = new LinkedHashMap();

    /* renamed from: f */
    public final k0 f153459f = new k0(true);

    /* renamed from: m */
    public final ct3.x f153463m = new ct3.x(0, 0, 0, 0, 0, 0, 63, null);

    /* renamed from: n */
    public final l f153464n = new l();

    public static final void K6(HalfScreenVangoghPageUI halfScreenVangoghPageUI) {
        SnsMethodCalculate.markStartTimeMs("access$adjustHalfScreenContainerTransYIfNeed", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
        halfScreenVangoghPageUI.getClass();
        SnsMethodCalculate.markStartTimeMs("adjustHalfScreenContainerTransYIfNeed", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
        ScrollableFrameLayout scrollableFrameLayout = halfScreenVangoghPageUI.f153460g;
        if (scrollableFrameLayout != null) {
            float translationY = scrollableFrameLayout.getTranslationY();
            if (translationY < 0.0f && Math.abs(translationY) > scrollableFrameLayout.getSpaceHolderHeight()) {
                m2.j("SnsAd.HalfScreenVangogh", "it is going to adjust transY", null);
                scrollableFrameLayout.setTranslationY(-scrollableFrameLayout.getSpaceHolderHeight());
            }
        }
        SnsMethodCalculate.markEndTimeMs("adjustHalfScreenContainerTransYIfNeed", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
        SnsMethodCalculate.markEndTimeMs("access$adjustHalfScreenContainerTransYIfNeed", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
    }

    public static final /* synthetic */ void L6(HalfScreenVangoghPageUI halfScreenVangoghPageUI) {
        SnsMethodCalculate.markStartTimeMs("access$animateHide", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
        halfScreenVangoghPageUI.N6();
        SnsMethodCalculate.markEndTimeMs("access$animateHide", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
    }

    public static final /* synthetic */ ct3.x M6(HalfScreenVangoghPageUI halfScreenVangoghPageUI) {
        SnsMethodCalculate.markStartTimeMs("access$getContentSizeAttr$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
        ct3.x xVar = halfScreenVangoghPageUI.f153463m;
        SnsMethodCalculate.markEndTimeMs("access$getContentSizeAttr$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
        return xVar;
    }

    @Override // bt3.b
    public void D0(int i16, bt3.a observer) {
        SnsMethodCalculate.markStartTimeMs("putActivityResultObserver", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
        o.g(observer, "observer");
        this.f153458e.put(Integer.valueOf(i16), observer);
        SnsMethodCalculate.markEndTimeMs("putActivityResultObserver", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
    }

    @Override // bt3.b
    public void G3(int i16) {
        SnsMethodCalculate.markStartTimeMs("removeActivityResultObserver", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
        this.f153458e.remove(Integer.valueOf(i16));
        SnsMethodCalculate.markEndTimeMs("removeActivityResultObserver", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
    }

    public final void N6() {
        SnsMethodCalculate.markStartTimeMs("animateHide", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
        ScrollableFrameLayout scrollableFrameLayout = this.f153460g;
        if (scrollableFrameLayout == null) {
            SnsMethodCalculate.markEndTimeMs("animateHide", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("hideWithAnimation", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.ScrollableFrameLayout");
        scrollableFrameLayout.m();
        SnsMethodCalculate.markEndTimeMs("hideWithAnimation", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.ScrollableFrameLayout");
        SnsMethodCalculate.markEndTimeMs("animateHide", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
    }

    public final void O6() {
        SnsMethodCalculate.markStartTimeMs("configContentLayoutParams", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
        ScrollableFrameLayout scrollableFrameLayout = this.f153460g;
        ct3.x xVar = this.f153463m;
        if (scrollableFrameLayout != null) {
            scrollableFrameLayout.setSpaceHolderHeight(xVar.a());
        }
        ScrollableFrameLayout scrollableFrameLayout2 = this.f153460g;
        ViewGroup.LayoutParams layoutParams = scrollableFrameLayout2 != null ? scrollableFrameLayout2.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = xVar.a();
            boolean zR = v4().r();
            SnsMethodCalculate.markStartTimeMs("getContentViewHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI$ContentSizeAttr");
            int i16 = zR ? xVar.f205943e : (xVar.f205940b - xVar.f205941c) - xVar.f205942d;
            SnsMethodCalculate.markEndTimeMs("getContentViewHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI$ContentSizeAttr");
            marginLayoutParams.height = i16;
        }
        SnsMethodCalculate.markEndTimeMs("configContentLayoutParams", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
    }

    public final void P6(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("liteAppRunStatus", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
        g0 g0Var = (g0) n0.c(g0.class);
        if (g0Var != null) {
            ((i) g0Var).Qd(Boolean.valueOf(z16));
        }
        SnsMethodCalculate.markEndTimeMs("liteAppRunStatus", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
    }

    public final void Q6(String event) {
        Long l16;
        SnsMethodCalculate.markStartTimeMs("notifyEventToFront", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
        g0 g0Var = (g0) n0.c(g0.class);
        if (g0Var == null) {
            SnsMethodCalculate.markEndTimeMs("notifyEventToFront", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
            return;
        }
        Iterator it = ((i) g0Var).sb("wxalite0c45e912005759856ea55eb382e8c509").iterator();
        while (true) {
            if (!it.hasNext()) {
                l16 = null;
                break;
            } else {
                l16 = (Long) it.next();
                if (l16 != null) {
                    break;
                }
            }
        }
        if (l16 == null) {
            SnsMethodCalculate.markEndTimeMs("notifyEventToFront", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
            return;
        }
        long jLongValue = l16.longValue();
        SnsMethodCalculate.markStartTimeMs("onEvent", "com.tencent.mm.plugin.sns.ad.liteapp.jsapi.LiteAppEventSender");
        o.g(event, "event");
        try {
            ((i) ((g0) n0.c(g0.class))).Ad(jLongValue, event, null);
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("onEvent", "com.tencent.mm.plugin.sns.ad.liteapp.jsapi.LiteAppEventSender");
        SnsMethodCalculate.markEndTimeMs("notifyEventToFront", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
    }

    public final void R6(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onNavigationBarVisibleChanged", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
        O6();
        ScrollableFrameLayout scrollableFrameLayout = this.f153460g;
        if (scrollableFrameLayout != null) {
            scrollableFrameLayout.requestLayout();
        }
        if (z16 && !v4().r()) {
            Q6("onNavigationBarChanged");
        }
        SnsMethodCalculate.markEndTimeMs("onNavigationBarVisibleChanged", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        SnsMethodCalculate.markStartTimeMs("finish", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
        super.finish();
        overridePendingTransition(0, 0);
        SnsMethodCalculate.markEndTimeMs("finish", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        SnsMethodCalculate.markStartTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
        SnsMethodCalculate.markEndTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
        return R.layout.coz;
    }

    @Override // com.tencent.liteapp.ui.a
    /* renamed from: getWxaLiteAppActivity */
    public Activity getF27503q() {
        SnsMethodCalculate.markStartTimeMs("getWxaLiteAppActivity", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
        SnsMethodCalculate.markEndTimeMs("getWxaLiteAppActivity", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
        return this;
    }

    @Override // com.tencent.liteapp.ui.a
    public void h1(Map map) {
        SnsMethodCalculate.markStartTimeMs("openWebView", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
        SnsMethodCalculate.markEndTimeMs("openWebView", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
    }

    @Override // com.tencent.liteapp.ui.a
    public void hideKeyboard() {
        SnsMethodCalculate.markStartTimeMs(e.NAME, "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
        m2.j("SnsAd.HalfScreenVangogh", "hide key board called!!", null);
        SnsMethodCalculate.markEndTimeMs(e.NAME, "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
    }

    @Override // com.tencent.liteapp.ui.a
    public void i() {
        SnsMethodCalculate.markStartTimeMs("exitFullScreen", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
        SnsMethodCalculate.markEndTimeMs("exitFullScreen", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
    }

    @Override // com.tencent.liteapp.ui.a
    public void l3(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("keyboardEnable", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
        SnsMethodCalculate.markEndTimeMs("keyboardEnable", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
    }

    @Override // com.tencent.liteapp.ui.a, com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void navigateBack(boolean z16) {
        SnsMethodCalculate.markStartTimeMs(p.NAME, "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
        SnsMethodCalculate.markEndTimeMs(p.NAME, "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        f0 f0Var;
        SnsMethodCalculate.markStartTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
        bt3.a aVar = (bt3.a) ((LinkedHashMap) this.f153458e).get(Integer.valueOf(i16));
        if (aVar != null) {
            aVar.onActivityResult(i16, i17, intent);
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            super.onActivityResult(i16, i17, intent);
        }
        SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        SnsMethodCalculate.markStartTimeMs("onBackPressed", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
        N6();
        SnsMethodCalculate.markEndTimeMs("onBackPressed", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(38:315|317|(1:321)|322|(1:324)|325|(2:327|(1:329)(1:330))(1:331)|332|(1:334)|335|(1:337)(1:338)|(1:340)(4:342|625|343|(1:345)(57:347|(1:349)|350|(1:352)|353|(1:355)|356|(1:358)|359|(1:361)(1:362)|(1:364)|365|(1:367)(1:368)|(1:370)|371|(1:373)(1:374)|(1:376)|377|(1:383)(1:382)|(3:385|(1:387)|388)|389|(1:395)(1:394)|(3:397|(1:399)|400)|401|(1:403)|404|(1:410)(1:409)|(3:412|(1:414)|415)|416|(1:422)(1:421)|(1:424)|425|427|628|428|(2:430|(3:432|433|434)(1:437))|627|441|(1:443)(1:444)|445|(2:447|(1:449))|450|(1:452)|453|(1:457)|458|(1:460)(1:461)|462|(1:467)|468|(1:471)|472|(1:474)|475|623|476|(15:478|495|496|(3:511|(1:516)|517)(5:499|(1:501)(3:502|(1:504)(1:505)|506)|507|(1:509)|510)|518|(1:520)(1:521)|522|(4:524|(1:527)|(1:530)|531)(3:532|(2:534|(1:536))(2:537|(1:539))|540)|541|(1:543)|544|(1:550)|551|(1:590)(3:556|(1:558)(1:559)|(1:561)(11:562|(1:564)(1:565)|566|(1:569)|570|(1:572)|(1:574)|575|(1:577)(1:578)|(1:580)(4:581|(1:583)(1:584)|(1:586)(1:587)|588)|589))|(2:592|593)(7:594|(1:596)(3:597|(1:599)|600)|(1:602)(3:603|(1:607)|608)|609|(1:611)(4:621|612|(1:614)|618)|619|620))(3:479|624|(16:481|482|483|496|(3:511|(2:513|516)|517)(0)|518|(0)(0)|522|(0)(0)|541|(0)|544|(3:546|548|550)(2:548|550)|551|(2:553|590)(0)|(0)(0))(18:486|491|(1:493)|494|495|496|(0)(0)|518|(0)(0)|522|(0)(0)|541|(0)|544|(0)(0)|551|(0)(0)|(0)(0)))))|341|427|628|428|(0)|627|441|(0)(0)|445|(0)|450|(0)|453|(2:455|457)|458|(0)(0)|462|(2:464|467)|468|(0)|472|(0)|475|623|476|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:439:0x025b, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:440:0x025c, code lost:
    
        pw3.p.c("linkToLandingPageProxy", r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:488:0x0412, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:489:0x0413, code lost:
    
        r22 = "onCreate";
        r23 = "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI";
     */
    /* JADX WARN: Removed duplicated region for block: B:430:0x023d A[Catch: all -> 0x025b, TRY_LEAVE, TryCatch #4 {all -> 0x025b, blocks: (B:428:0x0237, B:430:0x023d, B:434:0x0247, B:437:0x024e), top: B:628:0x0237 }] */
    /* JADX WARN: Removed duplicated region for block: B:443:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:444:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:447:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:452:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:460:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:461:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:471:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:474:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:478:0x03c3 A[Catch: all -> 0x0412, TryCatch #1 {all -> 0x0412, blocks: (B:476:0x03a6, B:478:0x03c3, B:479:0x03cc), top: B:623:0x03a6 }] */
    /* JADX WARN: Removed duplicated region for block: B:479:0x03cc A[Catch: all -> 0x0412, TryCatch #1 {all -> 0x0412, blocks: (B:476:0x03a6, B:478:0x03c3, B:479:0x03cc), top: B:623:0x03a6 }] */
    /* JADX WARN: Removed duplicated region for block: B:493:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:498:0x044d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:511:0x0524  */
    /* JADX WARN: Removed duplicated region for block: B:520:0x057e  */
    /* JADX WARN: Removed duplicated region for block: B:521:0x0581  */
    /* JADX WARN: Removed duplicated region for block: B:524:0x05bc  */
    /* JADX WARN: Removed duplicated region for block: B:532:0x061d  */
    /* JADX WARN: Removed duplicated region for block: B:543:0x06a6  */
    /* JADX WARN: Removed duplicated region for block: B:546:0x06b6  */
    /* JADX WARN: Removed duplicated region for block: B:548:0x06c2  */
    /* JADX WARN: Removed duplicated region for block: B:553:0x06da  */
    /* JADX WARN: Removed duplicated region for block: B:590:0x07a6  */
    /* JADX WARN: Removed duplicated region for block: B:592:0x07b3  */
    /* JADX WARN: Removed duplicated region for block: B:594:0x07cb  */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r32) {
        /*
            Method dump skipped, instructions count: 2163
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
        P6(false);
        l pageParam = v4();
        k0 k0Var = this.f153459f;
        k0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghPageUIHelper");
        o.g(pageParam, "pageParam");
        long jCurrentTimeMillis = k0Var.f339569a > 0 ? System.currentTimeMillis() - k0Var.f339569a : 0L;
        if (jCurrentTimeMillis > 0) {
            long j16 = jCurrentTimeMillis - k0Var.f339571c;
            if (j16 > 0) {
                jCurrentTimeMillis = j16;
            }
        }
        j0.f339568a.a(4003056, (int) jCurrentTimeMillis, pageParam);
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghPageUIHelper");
        if (!v4().u()) {
            m2.j("SnsAd.HalfScreenVangogh", "the half screen vangogh page state is false", null);
            rs3.i.d(false);
        }
        super.onDestroy();
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        SnsMethodCalculate.markStartTimeMs("onStart", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
        super.onStart();
        k0 k0Var = this.f153459f;
        k0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("onStart", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghPageUIHelper");
        if (k0Var.f339570b > 0) {
            k0Var.f339571c += System.currentTimeMillis() - k0Var.f339570b;
        }
        k0Var.f339570b = 0L;
        SnsMethodCalculate.markEndTimeMs("onStart", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghPageUIHelper");
        SnsMethodCalculate.markEndTimeMs("onStart", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        SnsMethodCalculate.markStartTimeMs("onStop", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
        super.onStop();
        k0 k0Var = this.f153459f;
        k0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("onStop", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghPageUIHelper");
        k0Var.f339570b = System.currentTimeMillis();
        SnsMethodCalculate.markEndTimeMs("onStop", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghPageUIHelper");
        SnsMethodCalculate.markEndTimeMs("onStop", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
    }

    @Override // com.tencent.liteapp.ui.a
    public void r6() {
        SnsMethodCalculate.markStartTimeMs("openApp", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
        SnsMethodCalculate.markEndTimeMs("openApp", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
    }

    @Override // com.tencent.liteapp.ui.a
    public void setIsPopGestureEnabled(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setIsPopGestureEnabled", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
        SnsMethodCalculate.markEndTimeMs("setIsPopGestureEnabled", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
    }

    @Override // com.tencent.liteapp.ui.a
    public void v() {
        SnsMethodCalculate.markStartTimeMs("enterFullScreen", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
        SnsMethodCalculate.markEndTimeMs("enterFullScreen", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
    }

    @Override // qs3.x
    public l v4() {
        SnsMethodCalculate.markStartTimeMs("getPageParam", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
        SnsMethodCalculate.markEndTimeMs("getPageParam", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
        return this.f153464n;
    }
}
