package com.tencent.mm.plugin.sns.ad.widget.twistad;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.m;
import androidx.lifecycle.x;
import androidx.lifecycle.y;
import aw3.s;
import aw3.t;
import aw3.v;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.storage.r;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import nx3.n0;
import org.json.JSONException;
import org.json.JSONObject;
import pw3.l0;
import pw3.x0;
import sr3.a;
import sr3.b;
import sr3.g;

/* loaded from: classes4.dex */
public class TwistCoverView extends FrameLayout implements x {
    public static final /* synthetic */ int C = 0;
    public final a A;
    public v B;

    /* renamed from: d */
    public TwistDegreeView f154128d;

    /* renamed from: e */
    public ImageView f154129e;

    /* renamed from: f */
    public TextView f154130f;

    /* renamed from: g */
    public TextView f154131g;

    /* renamed from: h */
    public SnsInfo f154132h;

    /* renamed from: i */
    public volatile r f154133i;

    /* renamed from: m */
    public g f154134m;

    /* renamed from: n */
    public AnimatorSet f154135n;

    /* renamed from: o */
    public boolean f154136o;

    /* renamed from: p */
    public boolean f154137p;

    /* renamed from: q */
    public boolean f154138q;

    /* renamed from: r */
    public boolean f154139r;

    /* renamed from: s */
    public int f154140s;

    /* renamed from: t */
    public boolean f154141t;

    /* renamed from: u */
    public boolean f154142u;

    /* renamed from: v */
    public boolean f154143v;

    /* renamed from: w */
    public boolean f154144w;

    /* renamed from: x */
    public boolean f154145x;

    /* renamed from: y */
    public final Handler f154146y;

    /* renamed from: z */
    public float f154147z;

    public TwistCoverView(Context context) {
        super(context);
        this.f154136o = false;
        this.f154137p = false;
        this.f154138q = false;
        this.f154139r = false;
        this.f154141t = true;
        this.f154142u = false;
        this.f154143v = false;
        this.f154144w = false;
        this.f154145x = false;
        this.f154146y = new aw3.r(this);
        this.f154147z = 0.0f;
        this.A = new t(this);
        c(context);
    }

    public static void g(n0 n0Var, int i16) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("reportGetTwistIdResult", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
        if (n0Var == null) {
            m2.e("TwistCoverView_report", "reportGetTwistIdResult, landingPageData==null", null);
            SnsMethodCalculate.markEndTimeMs("reportGetTwistIdResult", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
            return;
        }
        String strJ = n0Var.j();
        String strO = n0Var.o();
        int iL = n0Var.l();
        try {
            JSONObject jSONObject = new JSONObject();
            boolean z16 = x8.f182599a;
            if (strJ == null) {
                strJ = "";
            }
            jSONObject.put("snsid", strJ);
            if (strO == null) {
                strO = "";
            }
            jSONObject.put("uxinfo", strO);
            jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, iL);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("result", i16);
            jSONObject.put("extInfo", jSONObject2);
            String string = jSONObject.toString();
            l0.a("timeline_twistad_canvas_get_twist_cardId_result", string);
            m2.j("TwistCoverView_report", "reportGetTwistIdResult, content=" + string, null);
        } catch (Exception e16) {
            m2.e("TwistCoverView_report", "reportGetTwistIdResult exp:" + e16.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("reportGetTwistIdResult", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
    }

    public void a() {
        SnsMethodCalculate.markStartTimeMs("clear", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
        this.f154138q = false;
        this.f154133i = null;
        this.f154132h = null;
        this.f154147z = 0.0f;
        this.f154140s = -1;
        setSensorEnabled(false);
        b();
        this.f154146y.removeCallbacksAndMessages(null);
        SnsMethodCalculate.markEndTimeMs("clear", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
    }

    public final void b() {
        SnsMethodCalculate.markStartTimeMs("hide", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
        if (!this.f154137p) {
            SnsMethodCalculate.markEndTimeMs("hide", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
            return;
        }
        this.f154137p = false;
        m2.j("TwistCoverView", "hide", null);
        SnsMethodCalculate.markStartTimeMs("stopIconAnim", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
        if (this.f154135n != null) {
            this.f154146y.removeMessages(4);
            this.f154135n.removeAllListeners();
            this.f154135n.end();
            this.f154135n.setTarget(null);
            this.f154135n = null;
        }
        SnsMethodCalculate.markEndTimeMs("stopIconAnim", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(250L);
        objectAnimatorOfFloat.addListener(new s(this));
        objectAnimatorOfFloat.start();
        SnsMethodCalculate.markEndTimeMs("hide", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(Context context) {
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
        SnsMethodCalculate.markStartTimeMs("initView", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
        LayoutInflater.from(context).inflate(R.layout.cqi, (ViewGroup) this, true);
        this.f154128d = (TwistDegreeView) findViewById(R.id.or4);
        this.f154129e = (ImageView) findViewById(R.id.ku4);
        this.f154130f = (TextView) findViewById(R.id.odh);
        this.f154131g = (TextView) findViewById(R.id.cuv);
        l0.p0(this.f154130f, R.dimen.aa3);
        l0.p0(this.f154131g, R.dimen.aa2);
        setBackgroundColor(Color.parseColor("#CC000000"));
        SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
        if (context instanceof y) {
            ((y) context).getLifecycle().a(this);
        }
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
    }

    public final boolean d() {
        SnsMethodCalculate.markStartTimeMs("isSensorEnabled", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
        g gVar = this.f154134m;
        boolean zB = false;
        if (gVar == null) {
            m2.j("TwistCoverView", "isSensorEnabled, sensorMgr==null", null);
            SnsMethodCalculate.markEndTimeMs("isSensorEnabled", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
            return false;
        }
        gVar.getClass();
        SnsMethodCalculate.markStartTimeMs("isSensorEnabled", "com.tencent.mm.plugin.sns.ad.helper.twist.TwistSensorManager");
        b bVar = gVar.f358395a;
        if (bVar != null) {
            zB = bVar.b();
            SnsMethodCalculate.markEndTimeMs("isSensorEnabled", "com.tencent.mm.plugin.sns.ad.helper.twist.TwistSensorManager");
        } else {
            SnsMethodCalculate.markEndTimeMs("isSensorEnabled", "com.tencent.mm.plugin.sns.ad.helper.twist.TwistSensorManager");
        }
        SnsMethodCalculate.markEndTimeMs("isSensorEnabled", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
        return zB;
    }

    public void e() {
        SnsMethodCalculate.markStartTimeMs("onTwistActionSucc", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
        v vVar = this.B;
        if (vVar != null && !this.f154136o) {
            vz3.s sVar = (vz3.s) vVar;
            sVar.getClass();
            SnsMethodCalculate.markStartTimeMs("onTwist", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.TwistAdBusiness$1");
            vz3.t tVar = sVar.f387589a;
            tVar.f387543f.T.f386202b = true;
            if (tVar.f387546i == null) {
                m2.e("TwistAdBusiness", "onTwist, mSnsInfo==null", null);
                SnsMethodCalculate.markEndTimeMs("onTwist", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.TwistAdBusiness$1");
            } else {
                Bundle bundle = new Bundle();
                bundle.putBoolean("ad_no_click_anim", true);
                r rVar = tVar.f387546i.getAdXml().adTwistInfo;
                if (rVar != null) {
                    bundle.putBoolean("isSimpleTwistAnim", rVar.f156379o);
                    bundle.putBoolean("isTwistClockwise", rVar.f156376i);
                    if (rVar.f156379o) {
                        x0.H0(new long[]{0, 80});
                    }
                }
                tVar.r(bundle);
                tVar.l();
                tVar.k(29);
                SnsMethodCalculate.markEndTimeMs("onTwist", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.TwistAdBusiness$1");
            }
            this.f154136o = true;
        }
        this.f154144w = true;
        SnsMethodCalculate.markEndTimeMs("onTwistActionSucc", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
    }

    public final void f() {
        SnsMethodCalculate.markStartTimeMs("pauseIconAnim", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
        this.f154146y.removeMessages(4);
        AnimatorSet animatorSet = this.f154135n;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.f154135n.pause();
        }
        SnsMethodCalculate.markEndTimeMs("pauseIconAnim", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
    }

    public void h(int i16, boolean z16, float f16) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("reportTwistActionResult", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
        SnsInfo snsInfo = this.f154132h;
        if (snsInfo == null) {
            m2.e("TwistCoverView_report", "reportTwistActionResult, snsInfo==null", null);
            SnsMethodCalculate.markEndTimeMs("reportTwistActionResult", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
            return;
        }
        String strT0 = x0.t0(snsInfo.field_snsId);
        String uxinfo = snsInfo.getUxinfo();
        int i17 = this.f154140s;
        if (TextUtils.isEmpty(strT0)) {
            m2.e("TwistCoverView_report", "reportTwistActionResult, snsId==null, source=" + i17, null);
            SnsMethodCalculate.markEndTimeMs("reportTwistActionResult", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
            return;
        }
        if (TextUtils.isEmpty(strT0)) {
            m2.e("TwistCoverView_report", "reportTwistActionResult, snsId==null, source=" + i17, null);
            SnsMethodCalculate.markEndTimeMs("reportTwistActionResult", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("snsid", strT0);
            boolean z17 = x8.f182599a;
            if (uxinfo == null) {
                uxinfo = "";
            }
            jSONObject.put("uxinfo", uxinfo);
            jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, i17);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("result", i16);
            jSONObject2.put("triggerByAcceleration", z16 ? 1 : 0);
            jSONObject2.put("failedMaxDegree", Math.round(f16));
            if (!this.f154145x) {
                jSONObject2.put("sensorDisable", 1);
            }
            jSONObject.put("extInfo", jSONObject2);
            String string = jSONObject.toString();
            l0.a("timeline_twistad_twist_result", string);
            m2.j("TwistCoverView_report", "reportTwistActionResult, content=" + string, null);
        } catch (Exception e16) {
            m2.e("TwistCoverView_report", "reportTwistActionResult exp:" + e16.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("reportTwistActionResult", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
    }

    public void i() {
        SnsMethodCalculate.markStartTimeMs("resetTwistAngle", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
        StringBuilder sb6 = new StringBuilder("resetTwistAngle, sensorMgr==null?");
        sb6.append(this.f154134m == null);
        m2.j("TwistCoverView", sb6.toString(), null);
        g gVar = this.f154134m;
        if (gVar != null) {
            gVar.getClass();
            SnsMethodCalculate.markStartTimeMs("reset", "com.tencent.mm.plugin.sns.ad.helper.twist.TwistSensorManager");
            b bVar = gVar.f358395a;
            if (bVar != null) {
                bVar.reset();
            }
            SnsMethodCalculate.markEndTimeMs("reset", "com.tencent.mm.plugin.sns.ad.helper.twist.TwistSensorManager");
        }
        TwistDegreeView twistDegreeView = this.f154128d;
        twistDegreeView.getClass();
        SnsMethodCalculate.markStartTimeMs("resetWithAnim", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistDegreeView");
        x3.h(new aw3.x(twistDegreeView));
        SnsMethodCalculate.markEndTimeMs("resetWithAnim", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistDegreeView");
        this.f154136o = false;
        this.f154147z = 0.0f;
        SnsMethodCalculate.markEndTimeMs("resetTwistAngle", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
    }

    public final void j() {
        SnsMethodCalculate.markStartTimeMs("resumeIconAnim", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
        this.f154146y.removeMessages(4);
        AnimatorSet animatorSet = this.f154135n;
        if (animatorSet != null) {
            animatorSet.isPaused();
        }
        AnimatorSet animatorSet2 = this.f154135n;
        if (animatorSet2 != null && !this.f154139r) {
            if (animatorSet2.isPaused()) {
                this.f154135n.resume();
            } else {
                k();
            }
        }
        SnsMethodCalculate.markEndTimeMs("resumeIconAnim", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
    }

    public final void k() {
        SnsMethodCalculate.markStartTimeMs("startIconAnim", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
        this.f154146y.removeMessages(4);
        AnimatorSet animatorSet = this.f154135n;
        if (animatorSet != null && !animatorSet.isRunning()) {
            this.f154135n.start();
        }
        SnsMethodCalculate.markEndTimeMs("startIconAnim", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() throws JSONException {
        SnsMethodCalculate.markStartTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
        super.onDetachedFromWindow();
        m2.j("TwistCoverView", "onDetachedFromWindow", null);
        if (this.f154143v && !this.f154144w) {
            h(2, false, this.f154147z);
        }
        a();
        this.f154141t = true;
        this.f154142u = false;
        this.f154144w = false;
        SnsMethodCalculate.markEndTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        SnsMethodCalculate.markStartTimeMs("onStartTemporaryDetach", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
        super.onStartTemporaryDetach();
        SnsMethodCalculate.markEndTimeMs("onStartTemporaryDetach", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
    }

    @androidx.lifecycle.l0(m.ON_PAUSE)
    public void onUIPause() {
        SnsMethodCalculate.markStartTimeMs("onUIPause", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
        if (this.f154133i == null) {
            SnsMethodCalculate.markEndTimeMs("onUIPause", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
            return;
        }
        m2.j("TwistCoverView", "onUIPause", null);
        this.f154139r = true;
        setSensorEnabled(false);
        if (this.f154137p) {
            f();
        }
        SnsMethodCalculate.markEndTimeMs("onUIPause", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
    }

    @androidx.lifecycle.l0(m.ON_RESUME)
    public void onUIResume() {
        SnsMethodCalculate.markStartTimeMs("onUIResume", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
        if (this.f154133i == null) {
            SnsMethodCalculate.markEndTimeMs("onUIResume", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
            return;
        }
        m2.j("TwistCoverView", "onUIResume, isTwistActionCalled=" + this.f154136o, null);
        this.f154139r = false;
        if (this.f154136o && getVisibility() == 0) {
            j();
        }
        i();
        SnsMethodCalculate.markEndTimeMs("onUIResume", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
    }

    public void setSensorEnabled(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setSensorEnabled", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
        if (this.f154133i == null && z16) {
            SnsMethodCalculate.markEndTimeMs("setSensorEnabled", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
            return;
        }
        if ((this.f154138q || this.f154139r) && z16) {
            m2.e("TwistCoverView", "setSensorEnabled to true when isUIPaused=" + this.f154139r + ", isPlayerPaused=" + this.f154138q, null);
            SnsMethodCalculate.markEndTimeMs("setSensorEnabled", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
            return;
        }
        StringBuilder sb6 = new StringBuilder("setSensorEnabled, enabled=");
        sb6.append(z16);
        sb6.append(", sensorMgr==null?");
        sb6.append(this.f154134m == null);
        m2.j("TwistCoverView", sb6.toString(), null);
        g gVar = this.f154134m;
        if (gVar != null) {
            gVar.getClass();
            SnsMethodCalculate.markStartTimeMs("setEnabled", "com.tencent.mm.plugin.sns.ad.helper.twist.TwistSensorManager");
            b bVar = gVar.f358395a;
            if (bVar != null) {
                bVar.setEnabled(z16);
            }
            SnsMethodCalculate.markEndTimeMs("setEnabled", "com.tencent.mm.plugin.sns.ad.helper.twist.TwistSensorManager");
        }
        SnsMethodCalculate.markEndTimeMs("setSensorEnabled", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
    }

    public void setTwistActionListener(v vVar) {
        SnsMethodCalculate.markStartTimeMs("setTwistActionListener", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
        this.B = vVar;
        SnsMethodCalculate.markEndTimeMs("setTwistActionListener", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
    }

    public TwistCoverView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f154136o = false;
        this.f154137p = false;
        this.f154138q = false;
        this.f154139r = false;
        this.f154141t = true;
        this.f154142u = false;
        this.f154143v = false;
        this.f154144w = false;
        this.f154145x = false;
        this.f154146y = new aw3.r(this);
        this.f154147z = 0.0f;
        this.A = new t(this);
        c(context);
    }
}
