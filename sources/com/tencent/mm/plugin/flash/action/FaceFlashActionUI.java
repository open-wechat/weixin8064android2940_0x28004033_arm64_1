package com.tencent.mm.plugin.flash.action;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FaceFlashStateEvent;
import com.tencent.mm.autogen.events.VoipEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework;
import java.util.ArrayList;
import java.util.HashSet;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class FaceFlashActionUI extends MMActivity implements View.OnClickListener {

    /* renamed from: e, reason: collision with root package name */
    public FaceFlashActionPreviewLayout f128905e;

    /* renamed from: f, reason: collision with root package name */
    public FaceFlashActionProcessLayout f128906f;

    /* renamed from: g, reason: collision with root package name */
    public WeImageView f128907g;

    /* renamed from: h, reason: collision with root package name */
    public int f128908h = 90004;

    /* renamed from: i, reason: collision with root package name */
    public String f128909i = "";

    /* renamed from: m, reason: collision with root package name */
    public String f128910m = "";

    /* renamed from: n, reason: collision with root package name */
    public final long f128911n;

    /* renamed from: o, reason: collision with root package name */
    public final IListener f128912o;

    /* renamed from: p, reason: collision with root package name */
    public final IListener f128913p;

    public FaceFlashActionUI() {
        boolean z16 = x8.f182599a;
        this.f128911n = SystemClock.elapsedRealtime();
        com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f128912o = new IListener<VoipEvent>(b0Var) { // from class: com.tencent.mm.plugin.flash.action.FaceFlashActionUI.2
            {
                this.__eventId = -797557590;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                if (((VoipEvent) iEvent).f52286g.f214525b != 3) {
                    return false;
                }
                lq2.c.c().f53429s = 1;
                FaceFlashActionUI.this.N6(90030, "finish by voip call");
                return false;
            }
        };
        this.f128913p = new IListener<FaceFlashStateEvent>(this, b0Var) { // from class: com.tencent.mm.plugin.flash.action.FaceFlashActionUI.3
            {
                this.__eventId = -544026548;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FaceFlashStateEvent faceFlashStateEvent = (FaceFlashStateEvent) iEvent;
                if (faceFlashStateEvent == null) {
                    return false;
                }
                faceFlashStateEvent.f51581g.f213984a = true;
                return false;
            }
        };
    }

    public static Intent T6(int i16, int i17, String str) {
        Intent intent = new Intent();
        Bundle bundle = new Bundle();
        bundle.putInt("err_type", i16);
        bundle.putInt("err_code", i17);
        bundle.putString("err_msg", str);
        m2.j("MicroMsg.FaceFlashActionUI", "face result errorType:%s errorCode:%s errorMsg:%s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        intent.putExtras(bundle);
        return intent;
    }

    public void K6() {
        if (!TextUtils.isEmpty(this.f128910m)) {
            try {
                M6(new JSONObject(this.f128910m));
                return;
            } catch (Exception e16) {
                m2.n("MicroMsg.FaceFlashActionUI", e16, "", new Object[0]);
                return;
            }
        }
        m2.j("MicroMsg.FaceFlashActionUI", "[%s]FaceFlashActivity finishByCancel", Integer.valueOf(hashCode()));
        Intent intentT6 = T6(1, this.f128908h, "cancel");
        intentT6.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, getIntent().getIntExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0));
        boolean z16 = x8.f182599a;
        intentT6.putExtra("totalTime", SystemClock.elapsedRealtime() - this.f128911n);
        try {
            if (!TextUtils.isEmpty(this.f128909i)) {
                JSONObject jSONObject = new JSONObject(this.f128909i);
                intentT6.putExtra("serial_id", jSONObject.optString("serial_id"));
                if (mq2.a.d(jSONObject)) {
                    if (((Activity) this.f128905e.getContext()).getIntent() != null ? !x8.K0(r0.getStringExtra("otherVerifyTitle")) : false) {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(23269, 1, 2, 1);
                    } else {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(23269, 1, 2, 0);
                    }
                }
                L6(jSONObject);
                return;
            }
        } catch (Exception e17) {
            m2.n("MicroMsg.FaceFlashActionUI", e17, "", new Object[0]);
        }
        lq2.c.j("usrCancel");
        lq2.c.c().f53429s = 6;
        lq2.c.h(90004);
        setResult(0, intentT6);
        finish();
    }

    public void L6(JSONObject jSONObject) {
        m2.j("MicroMsg.FaceFlashActionUI", "[%s]FaceFlashActivity finishByFailed", Integer.valueOf(hashCode()));
        Intent intent = new Intent();
        Bundle bundleA = mq2.a.a(jSONObject);
        bundleA.putString("err_msg", "fail");
        intent.putExtras(bundleA);
        setResult(1, intent);
        finish();
    }

    public void M6(JSONObject jSONObject) {
        m2.j("MicroMsg.FaceFlashActionUI", "[%s]FaceFlashActivity finishBySuccess", Integer.valueOf(hashCode()));
        if (isFinishing() || isDestroyed()) {
            return;
        }
        Intent intent = new Intent();
        Bundle bundleA = mq2.a.a(jSONObject);
        bundleA.putString("err_msg", "ok");
        bundleA.putString("click_other_verify_btn", "no");
        boolean z16 = x8.f182599a;
        bundleA.putLong("totalTime", SystemClock.elapsedRealtime() - this.f128911n);
        intent.putExtras(bundleA);
        setResult(-1, intent);
        finish();
    }

    public void N6(int i16, String str) {
        m2.j("MicroMsg.FaceFlashActionUI", "[%s]FaceFlashActivity finishByUnexpectedError", Integer.valueOf(hashCode()));
        lq2.c.k("msgVerify", str);
        lq2.c.h(i16);
        setResult(1, T6(4, i16, "fail"));
        finish();
    }

    public void O6(Intent intent) throws JSONException {
        m2.j("MicroMsg.FaceFlashActionUI", "onKindaBackResult", null);
        if (intent == null) {
            m2.j("MicroMsg.FaceFlashActionUI", "resultData == null", null);
            K6();
        }
        String stringExtra = intent.getStringExtra("error_msg");
        if (x8.K0(stringExtra)) {
            m2.j("MicroMsg.FaceFlashActionUI", "errorMsg == null", null);
            K6();
            return;
        }
        m2.j("MicroMsg.FaceFlashActionUI", "errorMsg\uff1a%s", stringExtra);
        stringExtra.getClass();
        switch (stringExtra) {
            case "ok":
                try {
                    M6(new JSONObject(this.f128910m));
                    break;
                } catch (JSONException e16) {
                    m2.e("MicroMsg.FaceFlashActionUI", "parse face success result error\uff1a%s\uff0csuccessStr\uff1a%s", e16.toString(), this.f128910m);
                    K6();
                    return;
                }
            case "fail":
                try {
                    JSONObject jSONObject = new JSONObject(this.f128909i);
                    if ("yes".equals(intent.getStringExtra("other_verify_title_state"))) {
                        jSONObject.put("click_other_verify_btn", "yes");
                        if (mq2.a.d(jSONObject)) {
                            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(23269, 1, 1, 1);
                        }
                    } else {
                        String strOptString = jSONObject.optString("otherVerifyTitle");
                        if (mq2.a.d(jSONObject)) {
                            if (x8.K0(strOptString)) {
                                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(23269, 1, 3, 1);
                            } else {
                                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(23269, 1, 3, 0);
                            }
                        }
                    }
                    L6(jSONObject);
                    break;
                } catch (JSONException e17) {
                    m2.e("MicroMsg.FaceFlashActionUI", "parse face failed result error\uff1a%s\uff0cfailStr\uff1a%s", e17.toString(), this.f128909i);
                    K6();
                    return;
                }
            case "retry":
                P6();
                break;
            default:
                m2.e("MicroMsg.FaceFlashActionUI", "unknown type", null);
                K6();
                break;
        }
    }

    public void P6() {
        m2.j("MicroMsg.FaceFlashActionUI", "[%s]FaceFlashActivity reset", Integer.valueOf(hashCode()));
        lq2.c.j("reset");
        Q6(is4.a.d(getContext(), R.color.BW_0));
        this.f128909i = "";
        this.f128910m = "";
        FaceFlashActionPreviewLayout faceFlashActionPreviewLayout = this.f128905e;
        faceFlashActionPreviewLayout.getClass();
        m2.j("MicroMsg.FaceFlashActionPreviewLayout", "reset", null);
        faceFlashActionPreviewLayout.C = 0;
        CountDownTimer countDownTimer = faceFlashActionPreviewLayout.f128888x0;
        countDownTimer.cancel();
        countDownTimer.start();
        faceFlashActionPreviewLayout.K = false;
        faceFlashActionPreviewLayout.c();
        lq2.c.c().f53426p = 1;
        lq2.c.c().f53415e = faceFlashActionPreviewLayout.H;
        this.f128905e.setVisibility(0);
        this.f128906f.setVisibility(8);
    }

    public void Q6(int i16) {
        this.f128907g.setIconColor(i16);
    }

    public void R6(String str) {
        m2.j("MicroMsg.FaceFlashActionUI", "[%s]FaceFlashActivity showFailedLayout", Integer.valueOf(hashCode()));
        this.f128908h = 90006;
        try {
            JSONObject jSONObject = new JSONObject(str);
            if ((((Activity) this.f128905e.getContext()).getIntent() != null ? !x8.K0(r1.getStringExtra("otherVerifyTitle")) : false) && x8.K0(jSONObject.optString("otherVerifyTitle"))) {
                jSONObject.put("otherVerifyTitle", this.f128905e.getFaceOtherVerifyTitle());
                str = jSONObject.toString();
            }
        } catch (JSONException unused) {
        }
        this.f128909i = str;
        ((rd5.t0) rd5.t0.f344539d).B(new w0(this));
    }

    public void S6(String str) {
        this.f128906f.setVisibility(8);
        m2.j("MicroMsg.FaceFlashActionUI", "startKindaFaceCheckUseCase result\uff1a%s", str);
        str.getClass();
        if (str.equals("ok")) {
            Intent intent = new Intent();
            intent.putExtra("error_msg", "ok");
            ((mq4.p) bv4.n0.c(mq4.p.class)).startFaceCheckUseCase("faceCheckResultUseCase", intent, new mq4.i() { // from class: com.tencent.mm.plugin.flash.action.FaceFlashActionUI$$a
                @Override // mq4.i
                public final void onKindaBusinessCallback(Intent intent2) throws JSONException {
                    this.f128914a.O6(intent2);
                }
            });
        } else if (str.equals("fail")) {
            Intent intent2 = new Intent();
            intent2.putExtra("error_msg", "fail");
            try {
                JSONObject jSONObject = new JSONObject(this.f128909i);
                intent2.putExtra("error_tips", mq2.a.b(jSONObject, is4.a.r(getContext(), R.string.c6l)));
                boolean z16 = true;
                if (jSONObject.optInt("err_retry", 1) != 1) {
                    z16 = false;
                }
                intent2.putExtra("can_retry", z16);
                intent2.putExtra("other_verify_title", jSONObject.optString("otherVerifyTitle"));
            } catch (JSONException e16) {
                K6();
                m2.e("MicroMsg.FaceFlashActionUI", "parse failed result error\uff1a%s\uff0cfailStr\uff1a%s", e16.toString(), this.f128909i);
            }
            ((mq4.p) bv4.n0.c(mq4.p.class)).startFaceCheckUseCase("faceCheckResultUseCase", intent2, new mq4.i() { // from class: com.tencent.mm.plugin.flash.action.FaceFlashActionUI$$a
                @Override // mq4.i
                public final void onKindaBusinessCallback(Intent intent22) throws JSONException {
                    this.f128914a.O6(intent22);
                }
            });
        } else {
            m2.e("MicroMsg.FaceFlashActionUI", "unknown type", null);
            K6();
        }
        this.f128905e.setVisibility(8);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        m2.j("MicroMsg.FaceFlashActionUI", "[%s]FaceFlashActivity finish", Integer.valueOf(hashCode()));
        ((rd5.t0) rd5.t0.f344539d).B(new u0(this));
        this.f128912o.dead();
        this.f128913p.dead();
        super.finish();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44846aa3;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        m2.j("MicroMsg.FaceFlashActionUI", "[%s]FaceFlashActivity onBackPressed", Integer.valueOf(hashCode()));
        K6();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/flash/action/FaceFlashActionUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view.getId() == R.id.g7w) {
            K6();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/flash/action/FaceFlashActionUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        m2.j("MicroMsg.FaceFlashActionUI", "[%s]FaceFlashActivity onCreate", Integer.valueOf(hashCode()));
        lq2.c.j("enter");
        super.onCreate(bundle);
        getController().W0(this, is4.a.d(getContext(), R.color.aaw));
        this.f128905e = (FaceFlashActionPreviewLayout) findViewById(R.id.f41511g80);
        this.f128906f = (FaceFlashActionProcessLayout) findViewById(R.id.f41512g81);
        WeImageView weImageView = (WeImageView) findViewById(R.id.g7w);
        this.f128907g = weImageView;
        weImageView.setOnClickListener(this);
        this.f128912o.alive();
        this.f128913p.alive();
        ql3.f.INSTANCE.idkeyStat(1484L, 1L, 1L, false);
        if (getWindow() == null || Build.VERSION.SDK_INT < 28) {
            return;
        }
        getWindow().setNavigationBarDividerColor(0);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        m2.j("MicroMsg.FaceFlashManager", "[%s]FaceFlashActivity onDestroy", Integer.valueOf(hashCode()));
        ((rd5.t0) rd5.t0.f344539d).B(new u0(this));
        this.f128912o.dead();
        this.f128913p.dead();
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        m2.j("MicroMsg.FaceFlashActionUI", "[%s]FaceFlashActivity onPause", Integer.valueOf(hashCode()));
        super.onPause();
        YtSDKKitFramework.getInstance().doPause();
        FaceFlashActionPreviewLayout faceFlashActionPreviewLayout = this.f128905e;
        faceFlashActionPreviewLayout.f128880q.g();
        faceFlashActionPreviewLayout.h();
        jq2.l lVar = jq2.l.f282155d;
        faceFlashActionPreviewLayout.W = lVar;
        faceFlashActionPreviewLayout.i(lVar);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        m2.j("MicroMsg.FaceFlashActionUI", "[%s]FaceFlashActivity onResume", Integer.valueOf(hashCode()));
        super.onResume();
        YtSDKKitFramework.getInstance().doResume();
        FaceFlashActionPreviewLayout faceFlashActionPreviewLayout = this.f128905e;
        if (faceFlashActionPreviewLayout.getVisibility() == 0) {
            com.tencent.mm.plugin.flash.d0 d0Var = faceFlashActionPreviewLayout.f128880q;
            if (d0Var.f129011k || faceFlashActionPreviewLayout.f128869d == null || faceFlashActionPreviewLayout.f128876n.getVisibility() == 0) {
                return;
            }
            d0Var.f(faceFlashActionPreviewLayout.f128869d, new b0(faceFlashActionPreviewLayout));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, y45.u2
    public void onSwipeBack() {
        m2.j("MicroMsg.FaceFlashActionUI", "onSwipeBack", null);
        K6();
        super.onSwipeBack();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(hq2.e.class);
        hashSet.add(j0.class);
    }
}
