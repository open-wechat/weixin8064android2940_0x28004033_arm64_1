package com.tencent.mm.plugin.webview.stub;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ShowPhoneMenuEvent;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.webview.ui.tools.WebViewStubCallbackWrapper;
import com.tencent.mm.plugin.webview.ui.tools.jsapi.h8;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.g9;
import com.tencent.mm.storage.h9;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMWizardActivity;
import com.tencent.mm.ui.c2;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.ui;
import com.tencent.mm.ui.widget.dialog.r3;
import dl.qu;
import java.io.UnsupportedEncodingException;
import nt0.w1;
import org.json.JSONException;
import qo4.v1;
import r53.i3;
import rg0.j1;
import tw4.e1;

@c2
@tw4.a(7)
/* loaded from: classes.dex */
public class WebViewStubProxyUI extends MMActivity {

    /* renamed from: t */
    public static final /* synthetic */ int f173414t = 0;

    /* renamed from: h */
    public int f173418h;

    /* renamed from: e */
    public boolean f173415e = false;

    /* renamed from: f */
    public z0 f173416f = null;

    /* renamed from: g */
    public boolean f173417g = false;

    /* renamed from: i */
    public String f173419i = "";

    /* renamed from: m */
    public boolean f173420m = false;

    /* renamed from: n */
    public boolean f173421n = false;

    /* renamed from: o */
    public final z0 f173422o = new o(this);

    /* renamed from: p */
    public final DialogInterface.OnDismissListener f173423p = new p(this);

    /* renamed from: q */
    public int f173424q = 0;

    /* renamed from: r */
    public final e4 f173425r = new e4(new q(this), true);

    /* renamed from: s */
    public final e4 f173426s = new e4(new r(this), true);

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return getIntent().getIntExtra("screen_orientation", -1);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws NoSuchMethodException, SecurityException {
        super.onCreate(bundle);
        if (eo.h.c(21)) {
            getWindow().setStatusBarColor(0);
        }
        setNavigationbarColor(getResources().getColor(R.color.a9e));
        if (getIntent().getIntExtra("proxyui_darkmode_key", 0) == 1) {
            updataStatusBarIcon(true);
        }
        WebViewStubCallbackWrapper webViewStubCallbackWrapper = (WebViewStubCallbackWrapper) getIntent().getParcelableExtra("webview_stub_callbacker_key");
        if (webViewStubCallbackWrapper != null) {
            this.f173416f = webViewStubCallbackWrapper.f173737d;
        }
        Intent intent = getIntent();
        int intExtra = intent.getIntExtra("proxyui_action_code_key", 0);
        this.f173418h = intent.getIntExtra("webview_binder_id", 0);
        this.f173419i = intent.getStringExtra("proxyui_function_key");
        m2.j("MicroMsg.WebViewStubProxyUI", "onCreate, actionCode = %d, binderID = %d, functionName=%s", Integer.valueOf(intExtra), Integer.valueOf(this.f173418h), this.f173419i);
        if ("startMonitoringBeacons".equals(this.f173419i)) {
            this.f173415e = true;
        }
        e4 e4Var = this.f173425r;
        DialogInterface.OnDismissListener onDismissListener = this.f173423p;
        com.tencent.mm.ui.widget.dialog.g0 g0VarI = null;
        switch (intExtra) {
            case 1:
                if (oj.t0()) {
                    this.f173421n = true;
                    ui.e("com.tencent.mm.ui.transmit.SelectConversationUI", 0);
                    ui.e("com.tencent.mm.ui.chatting.ChattingUI", 0);
                }
                if (!this.f173417g) {
                    e4Var.c(100L, 100L);
                }
                if (this.f173415e) {
                    this.f173426s.c(5000L, 5000L);
                    break;
                }
                break;
            case 2:
                runOnUiThread(new i(this));
                break;
            case 3:
                g9 g9VarE0 = ((h9) ((u1) ((i3) j1.s(i3.class))).Na()).e0("@t.qq.com");
                if (!w1.t()) {
                    g0VarI = e1.n(this, R.string.bf0, R.string.yv, new j(this), null);
                } else if (g9VarE0 == null || x8.K0(g9VarE0.f183412b)) {
                    g0VarI = e1.i(this, R.string.j09, R.string.yv);
                } else {
                    String stringExtra = getIntent().getStringExtra("shortUrl");
                    if (stringExtra == null) {
                        stringExtra = "";
                    }
                    int intExtra2 = getIntent().getIntExtra("type", 0);
                    ((o90.e) ((p90.j) bv4.n0.c(p90.j.class))).getClass();
                    j1.d().g(new com.tencent.mm.modelsimple.e1(intExtra2, stringExtra, ""));
                    try {
                        this.f173416f.U2(0);
                    } catch (Exception e16) {
                        m2.s("MicroMsg.WebViewStubProxyUI", "setTitlePbVisibility, ex = " + e16.getMessage(), null);
                    }
                }
                if (g0VarI != null) {
                    g0VarI.setOnDismissListener(onDismissListener);
                    break;
                } else {
                    finish();
                    break;
                }
                break;
            case 4:
                e4Var.c(100L, 100L);
                break;
            case 5:
                v1 v1Var = (v1) bv4.n0.c(v1.class);
                String stringExtra2 = intent.getStringExtra("proxyui_handle_event_url");
                ((com.tencent.mm.app.plugin.n) v1Var).getClass();
                if (!x8.K0(stringExtra2)) {
                    if (!stringExtra2.endsWith("@mailto@")) {
                        if (stringExtra2.endsWith("@tel@")) {
                            String strSubstring = stringExtra2.substring(0, stringExtra2.length() - 5);
                            Bundle bundle2 = new Bundle();
                            bundle2.putInt("fromScene", 3);
                            com.tencent.mm.pluginsdk.ui.span.s0.d(this, strSubstring, onDismissListener, bundle2);
                            break;
                        }
                    } else {
                        com.tencent.mm.pluginsdk.ui.span.s0.c(this, stringExtra2.substring(0, stringExtra2.length() - 8), onDismissListener);
                        break;
                    }
                }
                break;
            case 6:
                int intExtra3 = getIntent().getIntExtra("proxyui_expired_errtype", 0);
                int intExtra4 = getIntent().getIntExtra("proxyui_expired_errcode", 0);
                if (intExtra3 == 0 && intExtra4 == 0) {
                    m2.e("MicroMsg.WebViewStubProxyUI", "PROXY_AC_VALUE_ACCOUNT_EXPIRED, errType & errCode should not both be 0", null);
                    break;
                }
                break;
            case 8:
                String stringExtra3 = getIntent().getStringExtra("proxyui_phone");
                if (!x8.K0(stringExtra3)) {
                    Bundle bundle3 = new Bundle();
                    bundle3.putInt("fromScene", 3);
                    ShowPhoneMenuEvent showPhoneMenuEvent = new ShowPhoneMenuEvent();
                    qu quVar = showPhoneMenuEvent.f52124g;
                    quVar.f213950a = this;
                    quVar.f213951b = stringExtra3;
                    quVar.f213952c = onDismissListener;
                    quVar.f213953d = bundle3;
                    showPhoneMenuEvent.e();
                    break;
                } else {
                    m2.e("MicroMsg.WebViewStubProxyUI", "show phone span dialog, phone is empty", null);
                    finish();
                    break;
                }
            case 9:
                Intent intent2 = (Intent) getIntent().getExtras().getParcelable("proxyui_next_intent_key");
                intent2.setFlags(603979776);
                Intent intent3 = new Intent();
                intent3.setClassName(this, "com.tencent.mm.plugin.account.ui.SimpleLoginUI");
                MMWizardActivity.P6(this, intent3, intent2);
                finish();
                break;
            case 10:
                String stringExtra4 = getIntent().getStringExtra("KAppId");
                String stringExtra5 = getIntent().getStringExtra("shortcut_user_name");
                if (!x8.K0(stringExtra4) && !x8.K0(stringExtra5)) {
                    r3 r3VarP = e1.P(this, getString(R.string.yv), getString(R.string.zq), true, true, new k(this));
                    r3VarP.show();
                    com.tencent.mm.plugin.webview.model.j0.a(a3.f181960a, stringExtra5, stringExtra4, new m(this, r3VarP));
                    break;
                }
                break;
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (oj.t0() && this.f173421n) {
            ui.k("com.tencent.mm.ui.transmit.SelectConversationUI", 0);
            ui.k("com.tencent.mm.ui.chatting.ChattingUI", 0);
        }
        if (!this.f173420m) {
            com.tencent.mm.plugin.webview.ui.tools.jsapi.y0 y0VarA = h8.a(this.f173418h);
            Context context = a3.f181960a;
            z0 z0Var = this.f173416f;
            y0VarA.V6(context, z0Var, z0Var);
        }
        h8.a(this.f173418h).g6();
        if (!this.f173415e) {
            this.f173416f = null;
        }
        com.tencent.mm.plugin.webview.ui.tools.jsapi.y0 y0VarA2 = h8.a(this.f173418h);
        ProgressDialog progressDialog = y0VarA2.f175435g;
        if (progressDialog != null) {
            progressDialog.dismiss();
            y0VarA2.f175435g = null;
        }
        if (!this.f173420m && x8.D0(h8.a(this.f173418h).f175453v, this.f173419i)) {
            h8.a(this.f173418h).W6(false, this.f173419i);
            m2.s("MicroMsg.WebViewStubProxyUI", "onDestroy setIsBusy false", null);
        }
        m2.j("MicroMsg.WebViewStubProxyUI", "onDestroy proxyui", null);
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) throws JSONException, NumberFormatException, UnsupportedEncodingException {
        if (i16 != 72 && i16 != 113) {
            switch (i16) {
                case 115:
                case 116:
                case 117:
                case 118:
                case 119:
                case 120:
                    break;
                default:
                    switch (i16) {
                    }
            }
        }
        if (iArr.length <= 0 || iArr[0] != 0) {
            h8.a(this.f173418h).mmOnActivityResult(i16, 0, null);
        } else {
            h8.a(this.f173418h).mmOnActivityResult(i16, -1, null);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity
    public void onRestoreInstanceState(Bundle bundle) {
        super.onRestoreInstanceState(bundle);
        m2.j("MicroMsg.WebViewStubProxyUI", "onRestoreInstanceState binderID = %d", Integer.valueOf(this.f173418h));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        m2.j("MicroMsg.WebViewStubProxyUI", "onSaveInstanceState binderID = %d", Integer.valueOf(this.f173418h));
    }
}
