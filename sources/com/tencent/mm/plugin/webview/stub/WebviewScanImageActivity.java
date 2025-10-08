package com.tencent.mm.plugin.webview.stub;

import android.app.Activity;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.CancelDealQBarStrEvent;
import com.tencent.mm.autogen.events.DealQBarStrEvent;
import com.tencent.mm.autogen.events.NotifyDealQBarStrResultEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.vfs.w6;
import dl.kl;
import dl.q1;
import dl.s3;
import nt0.i2;
import nt0.k2;
import rg0.j1;
import v80.d2;
import wq4.tk3;
import wq4.yb4;

@tw4.a(7)
/* loaded from: classes9.dex */
public class WebviewScanImageActivity extends MMActivity {

    /* renamed from: g */
    public int f173463g;

    /* renamed from: h */
    public int f173464h;

    /* renamed from: i */
    public String f173465i;

    /* renamed from: m */
    public String f173466m;

    /* renamed from: n */
    public String f173467n;

    /* renamed from: e */
    public boolean f173461e = false;

    /* renamed from: f */
    public String f173462f = null;

    /* renamed from: o */
    public final IListener f173468o = new IListener<NotifyDealQBarStrResultEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.webview.stub.WebviewScanImageActivity.1
        public AnonymousClass1(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 1280295539;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            NotifyDealQBarStrResultEvent notifyDealQBarStrResultEvent = (NotifyDealQBarStrResultEvent) iEvent;
            if (notifyDealQBarStrResultEvent == null) {
                m2.e("MicroMsg.WebviewScanImageActivity", "event is null or not a instant of NotifyDealQBarStrResultEvent", null);
                return false;
            }
            kl klVar = notifyDealQBarStrResultEvent.f51885g;
            m2.j("MicroMsg.WebviewScanImageActivity", "notify Event: %d", Integer.valueOf(klVar.f213423c));
            Activity activity = klVar.f213422b;
            WebviewScanImageActivity webviewScanImageActivity = WebviewScanImageActivity.this;
            if (activity != webviewScanImageActivity || !klVar.f213421a.equals(webviewScanImageActivity.f173462f)) {
                m2.e("MicroMsg.WebviewScanImageActivity", "not the same, eventStr: %s, origin: %s", klVar.f213421a, webviewScanImageActivity.f173462f);
                return false;
            }
            int i16 = klVar.f213423c;
            IListener iListener = webviewScanImageActivity.f173468o;
            if (i16 == 0 || i16 == 1 || i16 == 2) {
                iListener.dead();
                webviewScanImageActivity.finish();
                return false;
            }
            if (i16 != 3) {
                return false;
            }
            iListener.dead();
            webviewScanImageActivity.finish();
            return false;
        }
    };

    /* renamed from: com.tencent.mm.plugin.webview.stub.WebviewScanImageActivity$1 */
    /* loaded from: classes3.dex */
    public class AnonymousClass1 extends IListener<NotifyDealQBarStrResultEvent> {
        public AnonymousClass1(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 1280295539;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            NotifyDealQBarStrResultEvent notifyDealQBarStrResultEvent = (NotifyDealQBarStrResultEvent) iEvent;
            if (notifyDealQBarStrResultEvent == null) {
                m2.e("MicroMsg.WebviewScanImageActivity", "event is null or not a instant of NotifyDealQBarStrResultEvent", null);
                return false;
            }
            kl klVar = notifyDealQBarStrResultEvent.f51885g;
            m2.j("MicroMsg.WebviewScanImageActivity", "notify Event: %d", Integer.valueOf(klVar.f213423c));
            Activity activity = klVar.f213422b;
            WebviewScanImageActivity webviewScanImageActivity = WebviewScanImageActivity.this;
            if (activity != webviewScanImageActivity || !klVar.f213421a.equals(webviewScanImageActivity.f173462f)) {
                m2.e("MicroMsg.WebviewScanImageActivity", "not the same, eventStr: %s, origin: %s", klVar.f213421a, webviewScanImageActivity.f173462f);
                return false;
            }
            int i16 = klVar.f213423c;
            IListener iListener = webviewScanImageActivity.f173468o;
            if (i16 == 0 || i16 == 1 || i16 == 2) {
                iListener.dead();
                webviewScanImageActivity.finish();
                return false;
            }
            if (i16 != 3) {
                return false;
            }
            iListener.dead();
            webviewScanImageActivity.finish();
            return false;
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m2.j("MicroMsg.WebviewScanImageActivity", "hy: on create", null);
        getWindow().addFlags(Integer.MIN_VALUE);
        getWindow().setStatusBarColor(0);
        if (x8.K0(getIntent().getStringExtra("img_gallery_session_id"))) {
            String stringExtra = getIntent().getStringExtra("key_string_for_url");
            if (!x8.K0(stringExtra)) {
                String strA = k2.a("WebviewQrCode");
                i2 i2VarC = k2.d().c(strA, true);
                i2VarC.i("url", stringExtra);
                i2VarC.i("Contact_Sub_Scene", Integer.valueOf(((rj1.f0) ((sj1.u) j1.s(sj1.u.class))).o(stringExtra) ? 1 : 6));
                i2VarC.i("Contact_Scene_Note", stringExtra);
                getIntent().putExtra("img_gallery_session_id", strA);
            }
        }
        setContentView(R.layout.bo0);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        m2.j("MicroMsg.WebviewScanImageActivity", "hy: on pause", null);
        CancelDealQBarStrEvent cancelDealQBarStrEvent = new CancelDealQBarStrEvent();
        q1 q1Var = cancelDealQBarStrEvent.f51372g;
        q1Var.f213891b = this;
        q1Var.f213890a = this.f173462f;
        cancelDealQBarStrEvent.e();
        this.f173468o.dead();
        finish();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        m2.j("MicroMsg.WebviewScanImageActivity", "hy: on start", null);
        if (!this.f173461e && getIntent() != null) {
            this.f173462f = getIntent().getStringExtra("key_string_for_scan");
            this.f173463g = getIntent().getIntExtra("key_codetype_for_scan", 0);
            this.f173464h = getIntent().getIntExtra("key_codeversion_for_scan", 0);
            this.f173465i = getIntent().getStringExtra("key_string_for_url");
            this.f173466m = getIntent().getStringExtra("key_string_for_image_url");
            this.f173467n = getIntent().getStringExtra("key_string_for_wxapp_id");
            int intExtra = getIntent().getIntExtra("geta8key_init_request_id", 0);
            if (this.f173462f != null) {
                this.f173468o.alive();
                DealQBarStrEvent dealQBarStrEvent = new DealQBarStrEvent();
                s3 s3Var = dealQBarStrEvent.f51426g;
                s3Var.f214054b = this;
                s3Var.f214053a = this.f173462f;
                s3Var.f214056d = this.f173464h;
                s3Var.f214055c = this.f173463g;
                s3Var.f214057e = 6;
                s3Var.f214062j = this.f173466m;
                s3Var.f214061i = getIntent().getIntExtra("geta8key_scene", 40);
                s3Var.f214065m = getIntent().getStringExtra("key_file_path_for_scan");
                s3Var.f214067o = true;
                boolean booleanExtra = getIntent().getBooleanExtra("key_delete_file_after_deal", false);
                if (!x8.K0(s3Var.f214065m)) {
                    s3Var.f214066n = w6.O(s3Var.f214065m, 0, -1);
                    String str = s3Var.f214065m;
                    if (booleanExtra) {
                        w6.h(str);
                    }
                }
                Bundle bundle = new Bundle();
                bundle.putString("stat_app_id", this.f173467n);
                bundle.putString("stat_url", this.f173465i);
                bundle.putInt("stat_scene", 4);
                bundle.putInt("geta8key_init_request_id", intExtra);
                bundle.putString("stat_send_msg_user", getIntent().getStringExtra("key_string_for_from_username"));
                bundle.putString("wxappPathWithQuery", getIntent().getStringExtra("wxappPathWithQuery"));
                if (x8.K0(this.f173467n)) {
                    m2.j("MicroMsg.WebviewScanImageActivity", "addStatInfo4AppBrand, from h5", null);
                    bundle.putInt("LaunchCodeScene_ScanScene", 3);
                    bundle.putInt("pay_qrcode_session_type", 4);
                    bundle.putString("pay_qrcode_session_name", this.f173465i);
                } else {
                    m2.j("MicroMsg.WebviewScanImageActivity", "addStatInfo4AppBrand, from wxapp", null);
                    bundle.putInt("LaunchCodeScene_ScanScene", 5);
                    bundle.putInt("pay_qrcode_session_type", 5);
                    bundle.putString("pay_qrcode_session_name", this.f173467n);
                }
                if (x8.K0(this.f173467n)) {
                    String stringExtra = getIntent().getStringExtra("key_string_for_url");
                    tk3 tk3Var = new tk3();
                    if (!x8.K0(stringExtra)) {
                        try {
                            tk3Var.f410823d = qj4.b.c(stringExtra);
                            d2 d2Var = (d2) ((w80.i2) bv4.n0.c(w80.i2.class));
                            d2Var.getClass();
                            d2Var.aa(dealQBarStrEvent);
                            s3Var.f214068p.f408079d.f405726i = tk3Var;
                        } catch (Exception e16) {
                            m2.n("MicroMsg.WebviewScanImageActivity", e16, "addDealQBarStrExtraInfo exception", new Object[0]);
                        }
                    }
                } else {
                    yb4 yb4Var = new yb4();
                    yb4Var.f415084d = this.f173467n;
                    yb4Var.f415085e = getIntent().getIntExtra("key_int_for_wxapp_open_scene", 0);
                    ((d2) ((w80.i2) bv4.n0.c(w80.i2.class))).da(dealQBarStrEvent, 0, yb4Var);
                }
                s3Var.f214064l = bundle;
                dealQBarStrEvent.e();
            }
        }
        this.f173461e = true;
    }
}
