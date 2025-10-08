package com.tencent.mm.plugin.offline.ui;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Window;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.OfflinePayResultNewEvent;
import com.tencent.mm.autogen.mmdata.rpt.WC3DTouchHomeShortCutStruct;
import com.tencent.mm.plugin.appbrand.jsapi.m9;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import java.util.HashMap;
import wq4.jv3;

@tw4.a(7)
/* loaded from: classes10.dex */
public class WalletOfflineEntranceUI extends WalletBaseUI {

    /* renamed from: g */
    public int f143777g;

    /* renamed from: e */
    public boolean f143775e = true;

    /* renamed from: f */
    public int f143776f = -1;

    /* renamed from: h */
    public boolean f143778h = false;

    /* renamed from: i */
    public final IListener f143779i = new IListener<OfflinePayResultNewEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.offline.ui.WalletOfflineEntranceUI.1
        public AnonymousClass1(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 484738412;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            OfflinePayResultNewEvent offlinePayResultNewEvent = (OfflinePayResultNewEvent) iEvent;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineEntranceUI", "rcv funk event: %s", offlinePayResultNewEvent.f51903g.f212503a);
            Intent intent = new Intent();
            intent.putExtra("key_callback", offlinePayResultNewEvent.f51903g.f212503a);
            WalletOfflineEntranceUI walletOfflineEntranceUI = WalletOfflineEntranceUI.this;
            walletOfflineEntranceUI.setResult(-1, intent);
            walletOfflineEntranceUI.finish();
            return false;
        }
    };

    /* renamed from: com.tencent.mm.plugin.offline.ui.WalletOfflineEntranceUI$1 */
    public class AnonymousClass1 extends IListener<OfflinePayResultNewEvent> {
        public AnonymousClass1(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 484738412;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            OfflinePayResultNewEvent offlinePayResultNewEvent = (OfflinePayResultNewEvent) iEvent;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineEntranceUI", "rcv funk event: %s", offlinePayResultNewEvent.f51903g.f212503a);
            Intent intent = new Intent();
            intent.putExtra("key_callback", offlinePayResultNewEvent.f51903g.f212503a);
            WalletOfflineEntranceUI walletOfflineEntranceUI = WalletOfflineEntranceUI.this;
            walletOfflineEntranceUI.setResult(-1, intent);
            walletOfflineEntranceUI.finish();
            return false;
        }
    }

    public final void L6() {
        int i16;
        rf4.g0.d(1);
        com.tencent.mm.wallet_core.ui.r1.s0(30, 1);
        if (getIntent() != null) {
            int intExtra = getIntent().getIntExtra("key_from_scene", 0);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineEntranceUI", "parserCardData(), scene is " + intExtra, null);
            if (intExtra == 3) {
                pd3.l.f326664g = intExtra;
                int intExtra2 = getIntent().getIntExtra("key_expire_time", 0);
                long longExtra = getIntent().getLongExtra("key_begin_time", 0L);
                boolean booleanExtra = getIntent().getBooleanExtra("key_is_mark", false);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineEntranceUI", "expire_time:" + intExtra2 + " beginTime:" + longExtra + " isMark:" + booleanExtra, null);
                pd3.l.f326665h = intExtra2;
                pd3.l.f326666i = longExtra;
                pd3.l.f326667j = booleanExtra;
                pd3.l.f326668k = getIntent().getStringExtra("key_card_id");
                pd3.l.f326669l = getIntent().getStringExtra("key_user_card_id");
                pd3.l.f326670m = getIntent().getStringExtra("key_card_code");
            } else if (intExtra == 1 || intExtra == 2 || intExtra == 4) {
                pd3.l.f326664g = intExtra;
                pd3.l.f326665h = 0;
                pd3.l.f326666i = 0L;
                pd3.l.f326667j = false;
                pd3.l.f326668k = "";
                pd3.l.f326669l = "";
                pd3.l.f326670m = "";
            }
        }
        this.f143777g = getIntent().getIntExtra("key_from_scene", 0);
        if (getIntent().getBooleanExtra("is_offline_create", false) || !((i16 = this.f143777g) == 6 || i16 == 7)) {
            M6();
            this.f143775e = false;
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineEntranceUI", "from h5 or wxapp check sign: %s", Integer.valueOf(i16));
        Intent intent = getIntent();
        String stringExtra = intent.getStringExtra("appId");
        String stringExtra2 = intent.getStringExtra("timeStamp");
        String stringExtra3 = intent.getStringExtra("nonceStr");
        String stringExtra4 = intent.getStringExtra("packageExt");
        String stringExtra5 = intent.getStringExtra("signtype");
        String stringExtra6 = intent.getStringExtra("paySignature");
        int intExtra3 = intent.getIntExtra("pay_channel", 0);
        jf4.d dVar = this.f143777g == 6 ? new jf4.d(stringExtra, stringExtra2, stringExtra3, stringExtra4, stringExtra5, stringExtra6, intent.getStringExtra("url"), 16, m9.NAME, intExtra3) : new jf4.d(stringExtra, stringExtra2, stringExtra3, stringExtra4, stringExtra5, stringExtra6, 16, intent.getStringExtra("wxapp_username"), intent.getStringExtra("wxapp_path"), m9.NAME, intExtra3);
        addSceneEndListener(580);
        doSceneProgress(dVar, true);
        this.f143775e = false;
    }

    public final void M6() {
        Intent intent = getIntent();
        if (intent != null && intent.hasExtra("key_from_scene")) {
            int intExtra = intent.getIntExtra("key_from_scene", 0);
            int i16 = 2;
            if (intExtra == 1) {
                this.f143776f = 1;
            } else {
                if (intExtra == 2) {
                    this.f143776f = 2;
                } else if (intExtra == 3) {
                    this.f143776f = 3;
                    i16 = 3;
                } else {
                    i16 = 6;
                    int i17 = 4;
                    if (intExtra == 4) {
                        this.f143776f = 4;
                    } else {
                        if (intExtra == 5) {
                            this.f143776f = 8;
                        } else {
                            i17 = 7;
                            if (intExtra == 6) {
                                this.f143776f = 10;
                            } else if (intExtra == 7) {
                                this.f143776f = 11;
                                i16 = 8;
                            } else if (intExtra == 8) {
                                this.f143776f = 12;
                                i16 = 9;
                            } else {
                                this.f143776f = 0;
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineEntranceUI", "unknown scene: %d", Integer.valueOf(intExtra));
                            }
                        }
                        i16 = i17;
                    }
                }
                i16 = 1;
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14021, 1, Integer.valueOf(i16));
        }
        Boolean boolValueOf = Boolean.valueOf(((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().s() || ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().f345170h == null);
        HashMap map = null;
        if (Boolean.valueOf(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_android_ignore_bindquerynew_before_offlinepay, false)).booleanValue()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineEntranceUI", "ignore bindquery new before offline is true", null);
            boolValueOf = Boolean.FALSE;
        }
        if (boolValueOf.booleanValue()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineEntranceUI", "WalletOfflineEntranceUI isDataInvalid()", null);
            doSceneProgress(new jf4.e0(null, 8), true);
            this.f143775e = false;
            return;
        }
        if (!this.mKindaEnable || !pd3.l.i()) {
            Intent intent2 = new Intent();
            intent2.putExtra("key_entry_scene", this.f143776f);
            intent2.putExtra("key_from_scene", this.f143777g);
            String stringExtra = getIntent().getStringExtra("key_business_attach");
            if (!x8.K0(stringExtra)) {
                intent2.putExtra("key_business_attach", stringExtra);
            }
            intent2.putExtra("is_offline_create", getIntent().getBooleanExtra("is_offline_create", false));
            intent2.putExtra("key_appid", getIntent().getStringExtra("key_appid"));
            oq4.l.n(getContext(), "offline", ".ui.WalletOfflineCoinPurseUI", intent2, 1);
            return;
        }
        if (pd3.l.f326664g == 3) {
            map = new HashMap();
            String str = pd3.l.f326668k;
            if (str == null) {
                str = "";
            }
            map.put("card_id", str);
            String str2 = pd3.l.f326669l;
            if (str2 == null) {
                str2 = "";
            }
            map.put("user_card_id", str2);
            String str3 = pd3.l.f326670m;
            map.put("card_code", str3 != null ? str3 : "");
        }
        ((mq4.p) bv4.n0.c(mq4.p.class)).startOfflinePrePay(getContext(), this.f143776f, getIntent().getIntExtra("pay_channel", 0), this.f143777g, map);
        finish();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (i16 == 1 && i17 == -1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineEntranceUI", "do not finish", null);
        } else {
            finish();
        }
        super.onActivityResult(i16, i17, intent);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (26 != Build.VERSION.SDK_INT) {
            setRequestedOrientation(1);
        }
        Window window = getWindow();
        window.clearFlags(67108864);
        window.getDecorView().setSystemUiVisibility(1280);
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(0);
        com.tencent.mm.wallet_core.model.g.c().f(getApplicationContext());
        this.f143779i.alive();
        L6();
        jv3 jv3Var = (jv3) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).ma(this, 1, 3, jv3.class);
        if (jv3Var != null && "launch_type_offline_wallet".equals(jv3Var.f402705d)) {
            WC3DTouchHomeShortCutStruct wC3DTouchHomeShortCutStruct = new WC3DTouchHomeShortCutStruct();
            wC3DTouchHomeShortCutStruct.f59131d = 1L;
            wC3DTouchHomeShortCutStruct.f59132e = 1L;
            wC3DTouchHomeShortCutStruct.k();
            wC3DTouchHomeShortCutStruct.o();
        }
        setNavigationbarColor(getResources().getColor(R.color.a9e));
        ((kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.WalletOfflineEntranceUI)).sd(this, qq1.a.Money);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f143779i.dead();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i16, KeyEvent keyEvent) {
        if (i16 != 4) {
            return true;
        }
        finish();
        return true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineEntranceUI", "onNewIntent", null);
        if (intent == null || !intent.hasExtra("is_offline_create")) {
            this.f143775e = false;
            this.f143778h = true;
            setIntent(intent);
            L6();
            return;
        }
        this.f143775e = true;
        this.f143778h = true;
        setIntent(intent);
        L6();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineEntranceUI", "WalletOfflineEntranceUI onResume()", null);
        if (!this.f143775e) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineEntranceUI", "WalletOfflineEntranceUI isShouldFinishOnResume is false , not finish activity", null);
            this.f143775e = true;
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineEntranceUI", "WalletOfflineEntranceUI isShouldFinishOnResume is true , finish activity", null);
        if (!pd3.l.k()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineEntranceUI", "WalletOfflineEntranceUI isOfflineCreate() false", null);
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("key_entry_scene", this.f143776f);
        intent.putExtra("key_from_scene", 0);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (!(n1Var instanceof jf4.d)) {
            if (i16 == 0 && i17 == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineEntranceUI", "WalletOfflineEntranceUI onSceneEnd SUCC", null);
                M6();
                return true;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineEntranceUI", "net error: %d, %d", Integer.valueOf(i16), Integer.valueOf(i17));
            M6();
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WalletOfflineEntranceUI", "WalletOfflineEntranceUI onSceneEnd FAIL", null);
            finish();
            return false;
        }
        if (i16 != 0 || i17 != 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineEntranceUI", "net error: %d, %d", Integer.valueOf(i16), Integer.valueOf(i17));
            int i18 = this.f143777g;
            if (i18 == 6 || i18 == 7) {
                Intent intent = new Intent();
                intent.putExtra("key_callback", "fail");
                setResult(0, intent);
            }
            finish();
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineEntranceUI", "WalletOfflineEntranceUI onSceneEnd SUCC", null);
        mq4.x.f306284a = ((jf4.d) n1Var).K();
        int i19 = this.f143777g;
        if (i19 == 6 || i19 == 7) {
            Intent intent2 = new Intent();
            if (this.f143778h) {
                intent2.putExtra("key_callback", "return");
            } else {
                intent2.putExtra("key_callback", "ok");
            }
            setResult(-1, intent2);
        }
        M6();
        return true;
    }
}
