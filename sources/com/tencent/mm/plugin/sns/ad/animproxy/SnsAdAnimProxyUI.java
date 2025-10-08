package com.tencent.mm.plugin.sns.ad.animproxy;

import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import au3.l;
import au3.n;
import com.tencent.mm.R;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.listener.i;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import iw1.c0;
import nr3.h4;
import p55.d;
import pw3.l0;
import tw4.a;
import vq3.b;
import vq3.c;
import vq3.f;

@a(7)
@d(0)
/* loaded from: classes4.dex */
public class SnsAdAnimProxyUI extends MMActivity {

    /* renamed from: n, reason: collision with root package name */
    public static f f152878n;

    /* renamed from: e, reason: collision with root package name */
    public f f152879e;

    /* renamed from: f, reason: collision with root package name */
    public vq3.a f152880f;

    /* renamed from: g, reason: collision with root package name */
    public FrameLayout f152881g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f152882h = false;

    /* renamed from: i, reason: collision with root package name */
    public final Handler f152883i = new Handler(Looper.getMainLooper());

    /* renamed from: m, reason: collision with root package name */
    public final cv3.f f152884m = new c(this);

    public static /* synthetic */ void K6(int i16) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI");
        M6(i16);
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI");
    }

    public static void M6(int i16) {
        SnsMethodCalculate.markStartTimeMs("idKeyReport", "com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI");
        g0.INSTANCE.y(2029, i16);
        SnsMethodCalculate.markEndTimeMs("idKeyReport", "com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI");
    }

    public final void L6() {
        i iVar;
        SnsMethodCalculate.markStartTimeMs("doJumpLandingPageAndFinish", "com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI");
        h4 h4Var = null;
        if (isFinishing()) {
            m2.s("SnsAdAnimProxyUI", "doJumpLandingPageAndFinish, activity destroyed", null);
            M6(11);
        } else {
            m2.j("SnsAdAnimProxyUI", "doJumpLandingPageAndFinish, handleClick", null);
            M6(10);
            int i16 = l0.R(this.f152879e.f385510b) ? 1 : 2;
            f fVar = this.f152879e;
            n nVar = new n(this, fVar.f385509a, fVar.f385511c, null, fVar.f385514f);
            f fVar2 = this.f152879e;
            nVar.o(fVar2.f385512d, fVar2.f385510b);
            SnsMethodCalculate.markStartTimeMs("setNativeSightType", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
            nVar.f9345m = i16;
            SnsMethodCalculate.markEndTimeMs("setNativeSightType", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
            View viewB = this.f152881g;
            l lVar = this.f152879e.f385514f;
            if (lVar == null || lVar.b() == null) {
                m2.e("SnsAdAnimProxyUI", "onGetAnimContentView==null, use mRoot", null);
            } else {
                viewB = this.f152879e.f385514f.b();
            }
            f fVar3 = this.f152879e;
            vu3.d dVar = fVar3.f385517i;
            if (dVar != null && (iVar = fVar3.f385516h) != null) {
                SnsInfo snsInfo = fVar3.f385510b;
                SnsMethodCalculate.markStartTimeMs("createFullCardAdLandingPageJumpAnimInfo", "com.tencent.mm.plugin.sns.ad.helper.ClickActionHelper");
                if (l0.l0(c0.clicfg_sns_full_card_ad_disable_jump_anim_info, 0) == 1) {
                    m2.j("ClickActionHelper", "disableJumpAnimInfo, do origin logic", null);
                    SnsMethodCalculate.markEndTimeMs("createFullCardAdLandingPageJumpAnimInfo", "com.tencent.mm.plugin.sns.ad.helper.ClickActionHelper");
                } else if (snsInfo == null || dVar == null) {
                    SnsMethodCalculate.markEndTimeMs("createFullCardAdLandingPageJumpAnimInfo", "com.tencent.mm.plugin.sns.ad.helper.ClickActionHelper");
                } else {
                    h4Var = new h4(snsInfo, dVar, iVar);
                    SnsMethodCalculate.markEndTimeMs("createFullCardAdLandingPageJumpAnimInfo", "com.tencent.mm.plugin.sns.ad.helper.ClickActionHelper");
                }
                if (h4Var != null) {
                    nVar.x(h4Var);
                    f fVar4 = this.f152879e;
                    fVar4.f385516h.V(h4Var, fVar4.f385510b.getAdXml().forbiddenCustomAnimation);
                }
            }
            nVar.k(viewB);
            SnsMethodCalculate.markStartTimeMs("delayFinish", "com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI");
            this.f152883i.postDelayed(new b(this), 300L);
            SnsMethodCalculate.markEndTimeMs("delayFinish", "com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI");
        }
        SnsMethodCalculate.markEndTimeMs("doJumpLandingPageAndFinish", "com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI");
    }

    public final void N6() {
        SnsMethodCalculate.markStartTimeMs("setActivityStyle", "com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI");
        try {
            hideActionbarLine();
            getWindow().getDecorView().setSystemUiVisibility(1280);
            setActionbarColor(getColor(R.color.a9e));
            getController().O0(this.f152879e.f385515g);
        } catch (Exception e16) {
            m2.e("SnsAdAnimProxyUI", "setActivityStyle, exp=" + e16, null);
        }
        SnsMethodCalculate.markEndTimeMs("setActivityStyle", "com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        SnsMethodCalculate.markStartTimeMs("finish", "com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI");
        m2.j("SnsAdAnimProxyUI", "finish", null);
        super.finish();
        overridePendingTransition(R.anim.f34573p, R.anim.f34573p);
        SnsMethodCalculate.markEndTimeMs("finish", "com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        SnsMethodCalculate.markStartTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI");
        SnsMethodCalculate.markEndTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI");
        return R.layout.coe;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00ab  */
    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r13) {
        /*
            Method dump skipped, instructions count: 585
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI");
        super.onDestroy();
        m2.j("SnsAdAnimProxyUI", "onDestroy, hash=" + hashCode(), null);
        M6(15);
        this.f152883i.removeCallbacksAndMessages(null);
        f152878n = null;
        vq3.a aVar = this.f152880f;
        if (aVar != null) {
            aVar.onDestroy();
        }
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        SnsMethodCalculate.markStartTimeMs("onKeyDown", "com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI");
        if (i16 == 4) {
            m2.j("SnsAdAnimProxyUI", "onKeyDown back, isEnableBack=" + this.f152882h, null);
            if (!this.f152882h) {
                SnsMethodCalculate.markEndTimeMs("onKeyDown", "com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI");
                return true;
            }
            M6(14);
        }
        boolean zOnKeyDown = super.onKeyDown(i16, keyEvent);
        SnsMethodCalculate.markEndTimeMs("onKeyDown", "com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI");
        return zOnKeyDown;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        SnsMethodCalculate.markStartTimeMs("onStop", "com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI");
        super.onStop();
        m2.j("SnsAdAnimProxyUI", "onStop, isFinishing=" + isFinishing() + ", hash=" + hashCode(), null);
        f152878n = null;
        if (!isFinishing()) {
            M6(12);
            finish();
        }
        SnsMethodCalculate.markEndTimeMs("onStop", "com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI");
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onWindowFocusChanged", "com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI");
        super.onWindowFocusChanged(z16);
        if (z16) {
            N6();
        }
        SnsMethodCalculate.markEndTimeMs("onWindowFocusChanged", "com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void setActionbarColor(int i16) {
        SnsMethodCalculate.markStartTimeMs("setActionbarColor", "com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI");
        super.setActionbarColor(i16);
        s35.n.e(getWindow());
        SnsMethodCalculate.markEndTimeMs("setActionbarColor", "com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI");
    }
}
