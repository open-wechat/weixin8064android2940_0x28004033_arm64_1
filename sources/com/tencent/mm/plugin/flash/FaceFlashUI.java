package com.tencent.mm.plugin.flash;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FaceFlashStateEvent;
import com.tencent.mm.autogen.events.VoipEvent;
import com.tencent.mm.autogen.mmdata.rpt.FaceDetectInterfaceCalledResultStruct;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.v9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import org.json.JSONObject;
import rd5.t0;

/* loaded from: classes13.dex */
public class FaceFlashUI extends MMActivity implements View.OnClickListener {

    /* renamed from: e, reason: collision with root package name */
    public FaceFlashPreviewLayout f128855e;

    /* renamed from: f, reason: collision with root package name */
    public FaceFlashProcessLayout f128856f;

    /* renamed from: g, reason: collision with root package name */
    public WeImageView f128857g;

    /* renamed from: h, reason: collision with root package name */
    public final int f128858h = 90004;

    /* renamed from: i, reason: collision with root package name */
    public String f128859i = "";

    /* renamed from: m, reason: collision with root package name */
    public String f128860m = "";

    /* renamed from: n, reason: collision with root package name */
    public final long f128861n;

    /* renamed from: o, reason: collision with root package name */
    public final IListener f128862o;

    /* renamed from: p, reason: collision with root package name */
    public final IListener f128863p;

    public FaceFlashUI() {
        boolean z16 = x8.f182599a;
        this.f128861n = SystemClock.elapsedRealtime();
        com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f128862o = new IListener<VoipEvent>(b0Var) { // from class: com.tencent.mm.plugin.flash.FaceFlashUI.2
            {
                this.__eventId = -797557590;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                if (((VoipEvent) iEvent).f52286g.f214525b != 3) {
                    return false;
                }
                lq2.c.b().B = 1;
                FaceFlashUI.this.N6(90030, "finish by voip call");
                return false;
            }
        };
        this.f128863p = new IListener<FaceFlashStateEvent>(this, b0Var) { // from class: com.tencent.mm.plugin.flash.FaceFlashUI.3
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

    public static boolean O6(Activity activity, Bundle bundle, int i16) {
        s sVar = new s(activity);
        if (gp.b.h(activity, true, sVar) || gp.b.D(activity, sVar) || gp.b.w(activity, sVar) || gp.b.f(activity, sVar) || gp.b.k(activity, sVar)) {
            return false;
        }
        Intent intent = new Intent(activity, (Class<?>) FaceFlashUI.class);
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.k(activity, arrayList.toArray(), "com/tencent/mm/plugin/flash/FaceFlashUI", "jumpToFaceFlashUI", "(Landroid/app/Activity;Landroid/os/Bundle;I)Z", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
        return true;
    }

    public static Intent S6(int i16, int i17, String str) {
        Intent intent = new Intent();
        Bundle bundle = new Bundle();
        bundle.putInt("err_type", i16);
        bundle.putInt("err_code", i17);
        bundle.putString("err_msg", str);
        m2.j("MicroMsg.FaceFlashManager", "face result errorType:%s errorCode:%s errorMsg:%s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        intent.putExtras(bundle);
        return intent;
    }

    public void K6() {
        if (!TextUtils.isEmpty(this.f128860m)) {
            try {
                M6(new JSONObject(this.f128860m));
                return;
            } catch (Exception e16) {
                m2.n("MicroMsg.FaceFlashManager", e16, "", new Object[0]);
                return;
            }
        }
        m2.j("MicroMsg.FaceFlashManager", "[%s]FaceFlashActivity finishByCancel", Integer.valueOf(hashCode()));
        Intent intentS6 = S6(1, this.f128858h, "cancel");
        intentS6.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, getIntent().getIntExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0));
        boolean z16 = x8.f182599a;
        intentS6.putExtra("totalTime", SystemClock.elapsedRealtime() - this.f128861n);
        try {
            if (!TextUtils.isEmpty(this.f128859i)) {
                JSONObject jSONObject = new JSONObject(this.f128859i);
                intentS6.putExtra("serial_id", jSONObject.optString("serial_id"));
                L6(jSONObject);
                return;
            }
        } catch (Exception e17) {
            m2.n("MicroMsg.FaceFlashManager", e17, "", new Object[0]);
        }
        lq2.c.j("usrCancel");
        lq2.c.a(false);
        lq2.c.b().B = 6;
        lq2.c.f(90004);
        setResult(0, intentS6);
        finish();
    }

    public void L6(JSONObject jSONObject) {
        m2.j("MicroMsg.FaceFlashManager", "[%s]FaceFlashActivity finishByFailed", Integer.valueOf(hashCode()));
        this.f128855e.f128837u.d();
        lq2.c.a(false);
        Intent intent = new Intent();
        intent.putExtras(mq2.a.a(jSONObject));
        setResult(1, intent);
        finish();
    }

    public void M6(JSONObject jSONObject) {
        m2.j("MicroMsg.FaceFlashManager", "[%s]FaceFlashActivity finishBySuccess", Integer.valueOf(hashCode()));
        if (isFinishing() || isDestroyed()) {
            return;
        }
        lq2.c.a(true);
        Intent intent = new Intent();
        Bundle bundleA = mq2.a.a(jSONObject);
        bundleA.putString("click_other_verify_btn", "no");
        boolean z16 = x8.f182599a;
        bundleA.putLong("totalTime", SystemClock.elapsedRealtime() - this.f128861n);
        intent.putExtras(bundleA);
        setResult(-1, intent);
        finish();
    }

    public void N6(int i16, String str) {
        m2.j("MicroMsg.FaceFlashManager", "[%s]FaceFlashActivity finishByUnexpectedError", Integer.valueOf(hashCode()));
        lq2.c.k("msgVerify", str);
        lq2.c.f(i16);
        lq2.c.a(false);
        setResult(1, S6(4, i16, str));
        finish();
    }

    public void P6() {
        m2.j("MicroMsg.FaceFlashManager", "[%s]FaceFlashActivity reset", Integer.valueOf(hashCode()));
        lq2.c.j("reset");
        lq2.c.b().f53404q = System.currentTimeMillis();
        Q6(is4.a.d(getContext(), R.color.f35550f3));
        this.f128859i = "";
        this.f128860m = "";
        FaceFlashPreviewLayout faceFlashPreviewLayout = this.f128855e;
        faceFlashPreviewLayout.getClass();
        m2.j("MicroMsg.FaceFlashManager", "reset", null);
        faceFlashPreviewLayout.B = 0;
        CountDownTimer countDownTimer = faceFlashPreviewLayout.N;
        countDownTimer.cancel();
        countDownTimer.start();
        faceFlashPreviewLayout.H = false;
        lq2.c.m(12);
        lq2.c.b().f53402o = 1;
        lq2.c.b().f53392e = faceFlashPreviewLayout.D;
        faceFlashPreviewLayout.a();
        if (!faceFlashPreviewLayout.f128838v.isShowing() && ((((System.currentTimeMillis() - faceFlashPreviewLayout.f128822J) / 1000) / 60) / 60) / 24 >= 30) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            faceFlashPreviewLayout.f128822J = jCurrentTimeMillis;
            faceFlashPreviewLayout.I.y("show-dialog", jCurrentTimeMillis);
            faceFlashPreviewLayout.f128838v.show();
        }
        this.f128855e.setVisibility(0);
        this.f128855e.c();
        this.f128856f.setVisibility(8);
        lq2.c.d().f53380j++;
    }

    public void Q6(int i16) {
        this.f128857g.setIconColor(i16);
    }

    public void R6(String str) {
        m2.j("MicroMsg.FaceFlashManager", "[%s]FaceFlashActivity showFailedLayout", Integer.valueOf(hashCode()));
        FaceFlashPreviewLayout faceFlashPreviewLayout = this.f128855e;
        if (faceFlashPreviewLayout.f128838v.isShowing()) {
            faceFlashPreviewLayout.f128838v.dismiss();
        }
        this.f128859i = str;
        int intExtra = getIntent().getIntExtra("identify_type", 0);
        int intExtra2 = getIntent().getIntExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
        if (intExtra == 1 && intExtra2 == 5) {
            try {
                L6(new JSONObject(str));
            } catch (Exception e16) {
                m2.e("MicroMsg.FaceFlashManager", e16.getMessage(), null);
                finish();
            }
            lq2.c.g(str);
            return;
        }
        Q6(is4.a.d(getContext(), R.color.f35552f5));
        this.f128855e.setVisibility(8);
        this.f128855e.b();
        this.f128856f.setVisibility(0);
        FaceFlashProcessLayout faceFlashProcessLayout = this.f128856f;
        faceFlashProcessLayout.getClass();
        m2.j("MicroMsg.FaceFlashManager", "showFailedAnimation", null);
        faceFlashProcessLayout.findViewById(R.id.lqx).setPadding(0, nk.a(faceFlashProcessLayout.getContext()), 0, 0);
        try {
            faceFlashProcessLayout.f128849h.setImageResource(R.drawable.f38229t6);
            faceFlashProcessLayout.f128849h.startAnimation(faceFlashProcessLayout.f128852n);
            faceFlashProcessLayout.f128848g.setImageDrawable(is4.a.i(faceFlashProcessLayout.getContext(), R.raw.icons_filled_error3));
            faceFlashProcessLayout.f128848g.startAnimation(faceFlashProcessLayout.f128854p);
            if (v9.f182561c || vs4.c.a()) {
                faceFlashProcessLayout.f128848g.setOnLongClickListener(new k(faceFlashProcessLayout));
            } else {
                String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            }
            JSONObject jSONObject = new JSONObject(str);
            TextView textView = faceFlashProcessLayout.f128846e;
            String strR = is4.a.r(faceFlashProcessLayout.getContext(), R.string.c6l);
            String strOptString = jSONObject.optString("err_msg", jSONObject.optString("errormsg", strR));
            if (TextUtils.isEmpty(strOptString)) {
                lq2.c.k("msgVerify", strR);
            } else {
                lq2.c.k("msgVerify", strOptString);
                strR = strOptString;
            }
            textView.setText(strR);
            faceFlashProcessLayout.f128847f.setVisibility(0);
            TextView textView2 = faceFlashProcessLayout.f128847f;
            String strOptString2 = jSONObject.optString("err_tip", "");
            if (TextUtils.isEmpty(strOptString2)) {
                strOptString2 = "";
            }
            textView2.setText(strOptString2);
            String strOptString3 = jSONObject.optString("err_feedback", "");
            faceFlashProcessLayout.f128851m.setVisibility(TextUtils.isEmpty(strOptString3) ? 4 : 0);
            faceFlashProcessLayout.f128851m.setOnClickListener(new l(faceFlashProcessLayout, jSONObject, strOptString3));
            boolean zOptBoolean = jSONObject.optBoolean("err_retry", true);
            faceFlashProcessLayout.f128850i.setVisibility(0);
            faceFlashProcessLayout.f128850i.setText(zOptBoolean ? is4.a.r(faceFlashProcessLayout.getContext(), R.string.c7v) : is4.a.r(faceFlashProcessLayout.getContext(), R.string.c7t));
            faceFlashProcessLayout.f128850i.setOnClickListener(new m(faceFlashProcessLayout, zOptBoolean, jSONObject));
        } catch (JSONException e17) {
            m2.n("MicroMsg.FaceFlashManagerError", e17, "parse face failed result error.%s", str);
            faceFlashProcessLayout.f128846e.setText(str);
            faceFlashProcessLayout.f128851m.setVisibility(4);
            faceFlashProcessLayout.f128850i.setVisibility(0);
            faceFlashProcessLayout.f128850i.setText(is4.a.r(faceFlashProcessLayout.getContext(), R.string.c7v));
            faceFlashProcessLayout.f128850i.setOnClickListener(new n(faceFlashProcessLayout));
        }
        lq2.c.g(str);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        m2.j("MicroMsg.FaceFlashManager", "[%s]FaceFlashActivity finish", Integer.valueOf(hashCode()));
        ((t0) t0.f344539d).B(new t(this));
        super.finish();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.aa6;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        m2.j("MicroMsg.FaceFlashManager", "[%s]FaceFlashActivity onBackPressed", Integer.valueOf(hashCode()));
        K6();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/flash/FaceFlashUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view.getId() == R.id.g7w) {
            K6();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/flash/FaceFlashUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m2.j("MicroMsg.FaceFlashManager", "screen orientation %d", Integer.valueOf(configuration.orientation));
        this.f128855e.onConfigurationChanged(configuration);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        m2.j("MicroMsg.FaceFlashManager", "[%s]FaceFlashActivity onCreate", Integer.valueOf(hashCode()));
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (intent != null) {
            lq2.c.d().f53374d = System.currentTimeMillis();
            FaceDetectInterfaceCalledResultStruct faceDetectInterfaceCalledResultStructD = lq2.c.d();
            faceDetectInterfaceCalledResultStructD.f53375e = faceDetectInterfaceCalledResultStructD.b("functionName", intent.getStringExtra("key_function_name"), true);
            lq2.c.d().f53376f = intent.getIntExtra("key_business_type", -1);
            FaceDetectInterfaceCalledResultStruct faceDetectInterfaceCalledResultStructD2 = lq2.c.d();
            faceDetectInterfaceCalledResultStructD2.f53377g = faceDetectInterfaceCalledResultStructD2.b("appId", intent.getStringExtra("appId"), true);
            lq2.c.d().f53380j = 1L;
            lq2.c.d().f53381k = intent.getLongExtra("confirm_page_timestamp", -1L);
            lq2.c.d().f53382l = System.currentTimeMillis();
            lq2.c.d().f53385o = intent.getIntExtra("check_alive_type", -1);
        }
        lq2.c.j("enter");
        lq2.c.b().f53404q = System.currentTimeMillis();
        getController().W0(this, is4.a.d(getContext(), R.color.aaw));
        this.f128855e = (FaceFlashPreviewLayout) findViewById(R.id.f41511g80);
        this.f128856f = (FaceFlashProcessLayout) findViewById(R.id.f41512g81);
        WeImageView weImageView = (WeImageView) findViewById(R.id.g7w);
        this.f128857g = weImageView;
        weImageView.setOnClickListener(this);
        this.f128862o.alive();
        this.f128863p.alive();
        ql3.f.INSTANCE.idkeyStat(1484L, 1L, 1L, false);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        m2.j("MicroMsg.FaceFlashManager", "[%s]FaceFlashActivity onDestroy", Integer.valueOf(hashCode()));
        ((t0) t0.f344539d).B(new t(this));
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        m2.j("MicroMsg.FaceFlashManager", "[%s]FaceFlashActivity onPause", Integer.valueOf(hashCode()));
        super.onPause();
        YtSDKKitFramework.getInstance().doPause();
        this.f128855e.b();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        m2.j("MicroMsg.FaceFlashManager", "[%s]FaceFlashActivity onResume", Integer.valueOf(hashCode()));
        super.onResume();
        YtSDKKitFramework.getInstance().doResume();
        this.f128855e.c();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, y45.u2
    public void onSwipeBack() {
        m2.j("MicroMsg.FaceFlashManager", "onSwipeBack", null);
        K6();
        super.onSwipeBack();
    }
}
