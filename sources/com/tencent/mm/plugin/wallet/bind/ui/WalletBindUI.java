package com.tencent.mm.plugin.wallet.bind.ui;

import android.content.Intent;
import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.KindaBindCardEvent;
import com.tencent.mm.autogen.events.WalletEndResultEvent;
import com.tencent.mm.autogen.events.WalletEntryChangeAccountEvent;
import com.tencent.mm.autogen.events.WalletGetUserInfoEvent;
import com.tencent.mm.autogen.events.WalletRealNameResultNotifyEvent;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.model.i1;
import com.tencent.mm.wallet_core.model.n1;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import dl.ei;
import dl.k10;
import java.util.ArrayList;
import java.util.HashSet;
import me4.f1;
import tw4.e1;
import wq4.dz;

@tw4.a(7)
/* loaded from: classes10.dex */
public class WalletBindUI extends WalletBaseUI {

    /* renamed from: u, reason: collision with root package name */
    public static final /* synthetic */ int f168554u = 0;

    /* renamed from: g, reason: collision with root package name */
    public String f168557g;

    /* renamed from: r, reason: collision with root package name */
    public final IListener f168565r;

    /* renamed from: s, reason: collision with root package name */
    public final IListener f168566s;

    /* renamed from: t, reason: collision with root package name */
    public final IListener f168567t;

    /* renamed from: e, reason: collision with root package name */
    public final PayInfo f168555e = new PayInfo();

    /* renamed from: f, reason: collision with root package name */
    public boolean f168556f = false;

    /* renamed from: h, reason: collision with root package name */
    public int f168558h = -1;

    /* renamed from: i, reason: collision with root package name */
    public String f168559i = null;

    /* renamed from: m, reason: collision with root package name */
    public boolean f168560m = false;

    /* renamed from: n, reason: collision with root package name */
    public String f168561n = null;

    /* renamed from: o, reason: collision with root package name */
    public jf4.d f168562o = null;

    /* renamed from: p, reason: collision with root package name */
    public boolean f168563p = false;

    /* renamed from: q, reason: collision with root package name */
    public boolean f168564q = false;

    public WalletBindUI() {
        com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f168565r = new IListener<WalletEntryChangeAccountEvent>(b0Var) { // from class: com.tencent.mm.plugin.wallet.bind.ui.WalletBindUI.3
            {
                this.__eventId = 92672998;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                WalletBindUI.this.finish();
                return false;
            }
        };
        this.f168566s = new IListener<KindaBindCardEvent>(b0Var) { // from class: com.tencent.mm.plugin.wallet.bind.ui.WalletBindUI.8
            {
                this.__eventId = 572563856;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                KindaBindCardEvent kindaBindCardEvent = (KindaBindCardEvent) iEvent;
                m2.j("MicroMsg.WalletBindUI", "KindaBindCardEvent callback", null);
                WalletBindUI walletBindUI = WalletBindUI.this;
                walletBindUI.f168566s.dead();
                if (kindaBindCardEvent == null) {
                    return false;
                }
                i1.a();
                ei eiVar = kindaBindCardEvent.f51801g;
                if (eiVar != null && !eiVar.f212713k.booleanValue()) {
                    walletBindUI.O6(eiVar.f212703a, eiVar.f212704b);
                }
                return true;
            }
        };
        this.f168567t = new IListener<WalletRealNameResultNotifyEvent>(b0Var) { // from class: com.tencent.mm.plugin.wallet.bind.ui.WalletBindUI.9
            {
                this.__eventId = 323604482;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                m2.j("MicroMsg.WalletBindUI", "WalletRealNameResultNotifyEvent callback", null);
                WalletBindUI walletBindUI = WalletBindUI.this;
                walletBindUI.f168567t.dead();
                if (((WalletRealNameResultNotifyEvent) iEvent).f52314g.f214693a == -1) {
                    walletBindUI.setResult(-1);
                    walletBindUI.P6(-1);
                    walletBindUI.finish();
                }
                walletBindUI.f168564q = true;
                return true;
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void L6() {
        /*
            r11 = this;
            me4.f1 r0 = me4.f1.aa()
            rf4.x1 r0 = r0.da()
            boolean r0 = r0.s()
            r1 = 0
            if (r0 == 0) goto L1b
            jf4.e0 r0 = new jf4.e0
            r2 = 12
            r0.<init>(r1, r2)
            r11.doSceneForceProgress(r0)
            goto Lf6
        L1b:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            android.content.Intent r2 = r11.getIntent()
            java.lang.String r3 = "packageExt"
            java.lang.String r2 = r2.getStringExtra(r3)
            r0.append(r2)
            java.lang.String r2 = ""
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.lang.String r3 = "&"
            java.lang.String[] r3 = r0.split(r3)
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            if (r0 != 0) goto Lf3
            int r0 = r3.length
            r4 = 2
            if (r0 < r4) goto Lf3
            int r0 = r3.length
            r4 = 0
            r6 = r1
            r7 = r6
            r5 = r4
        L4b:
            if (r5 >= r0) goto L6b
            r8 = r3[r5]
            java.lang.String r9 = "bankType="
            boolean r10 = r8.startsWith(r9)
            if (r10 == 0) goto L5c
            java.lang.String r7 = r8.replace(r9, r2)
            goto L68
        L5c:
            java.lang.String r9 = "bankName="
            boolean r10 = r8.startsWith(r9)
            if (r10 == 0) goto L68
            java.lang.String r6 = r8.replace(r9, r2)
        L68:
            int r5 = r5 + 1
            goto L4b
        L6b:
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r6)
            if (r0 != 0) goto Lf3
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r7)
            if (r0 != 0) goto Lf3
            me4.f1 r0 = me4.f1.aa()
            rf4.x1 r0 = r0.da()
            r0.getClass()
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.K0(r7)
            if (r2 == 0) goto L89
            goto Lce
        L89:
            java.util.ArrayList r2 = r0.f345166d
            if (r2 == 0) goto Lac
            java.util.Iterator r2 = r2.iterator()
        L91:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto Lac
            java.lang.Object r3 = r2.next()
            com.tencent.mm.plugin.wallet_core.model.Bankcard r3 = (com.tencent.mm.plugin.wallet_core.model.Bankcard) r3
            java.lang.String r5 = r3.field_bankcardType
            boolean r5 = r7.equals(r5)
            if (r5 == 0) goto L91
            boolean r3 = r3.L0()
            if (r3 == 0) goto L91
            goto Lce
        Lac:
            java.util.ArrayList r0 = r0.f345167e
            if (r0 == 0) goto Lcd
            java.util.Iterator r0 = r0.iterator()
        Lb4:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto Lcd
            java.lang.Object r2 = r0.next()
            com.tencent.mm.plugin.wallet_core.model.Bankcard r2 = (com.tencent.mm.plugin.wallet_core.model.Bankcard) r2
            java.lang.String r3 = r2.field_bankcardType
            boolean r3 = r7.equals(r3)
            if (r3 == 0) goto Lb4
            int r2 = r2.field_bankcardState
            if (r2 != 0) goto Lb4
            goto Lce
        Lcd:
            r4 = 1
        Lce:
            if (r4 == 0) goto Lf3
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            com.tencent.mm.plugin.wallet_core.model.Bankcard r2 = new com.tencent.mm.plugin.wallet_core.model.Bankcard
            r2.<init>()
            r2.field_bankName = r6
            r2.field_bankcardType = r7
            java.lang.String r3 = "key_bankcard"
            r0.putParcelable(r3, r2)
            java.lang.String r3 = "key_bank_type"
            java.lang.String r2 = r2.field_bankcardType
            r0.putString(r3, r2)
            java.lang.String r2 = "wxcredit"
            java.lang.String r3 = "WXCreditOpenProcess"
            com.tencent.mm.wallet_core.a.k(r11, r2, r3, r0, r1)
            return
        Lf3:
            r11.finish()
        Lf6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.wallet.bind.ui.WalletBindUI.L6():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0124  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void M6() {
        /*
            Method dump skipped, instructions count: 333
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.wallet.bind.ui.WalletBindUI.M6():void");
    }

    public final void N6(int i16) {
        StringBuilder sb6 = new StringBuilder("doBindCardForOtherScene ");
        boolean z16 = x8.f182599a;
        sb6.append(c4.b(true));
        m2.j("MicroMsg.WalletBindUI", sb6.toString(), null);
        Bundle input = getInput();
        PayInfo payInfo = this.f168555e;
        input.putParcelable("key_pay_info", payInfo);
        input.putBoolean("key_need_bind_response", true);
        input.putString("key_custom_bind_tips", getIntent().getStringExtra("key_custom_bind_tips"));
        boolean booleanExtra = getIntent().getBooleanExtra("from_kinda", false);
        if (booleanExtra) {
            input.putBoolean("is_from_new_cashier", true);
            input.putString("start_activity_class", getClass().getName());
        }
        if (f1.aa().da().s()) {
            m2.j("MicroMsg.WalletBindUI", "user status invalid", null);
            if (i16 == 4) {
                doSceneForceProgress(new jf4.e0(null, 20));
            } else {
                doSceneForceProgress(new jf4.e0(null, 12));
            }
        } else {
            boolean zW = f1.aa().da().w();
            IListener iListener = this.f168566s;
            if (zW) {
                m2.j("MicroMsg.WalletBindUI", "user status reg", null);
                this.f168556f = true;
                int i17 = this.f168558h;
                payInfo.f181648d = i17;
                input.putInt("key_bind_scene", i17);
                if (!x8.K0(this.f168559i)) {
                    input.putString("kreq_token", this.f168559i);
                }
                if (!this.f168560m || x8.K0(this.f168561n)) {
                    input.putBoolean("key_bind_card_can_pass_pwd", false);
                } else {
                    input.putBoolean("key_bind_card_can_pass_pwd", true);
                    input.putString("key_bind_card_user_token", this.f168561n);
                }
                String str = mq4.x.f306284a;
                if (str != null) {
                    input.putString("jsapi_reqkey", str);
                }
                if (com.tencent.mm.wallet_core.b.a().b()) {
                    iListener.alive();
                    S6(input);
                    return;
                } else {
                    getIntent().putExtra("process_id", hf4.j.class.hashCode());
                    com.tencent.mm.wallet_core.a.j(this, hf4.j.class, input, null);
                }
            } else {
                m2.j("MicroMsg.WalletBindUI", "user status unreg", null);
                this.f168556f = true;
                int i18 = this.f168558h;
                if (i18 >= 0) {
                    payInfo.f181648d = i18;
                } else {
                    payInfo.f181648d = 1;
                }
                input.putInt("key_bind_scene", payInfo.f181648d);
                if (!this.f168560m || x8.K0(this.f168561n)) {
                    input.putBoolean("key_bind_card_can_pass_pwd", false);
                } else {
                    input.putBoolean("key_bind_card_can_pass_pwd", true);
                    input.putString("key_bind_card_user_token", this.f168561n);
                }
                if (com.tencent.mm.wallet_core.b.a().b()) {
                    iListener.alive();
                    S6(input);
                    return;
                } else {
                    getIntent().putExtra("process_id", hf4.j.class.hashCode());
                    com.tencent.mm.wallet_core.a.j(this, hf4.j.class, input, null);
                }
            }
        }
        if (booleanExtra) {
            com.tencent.mm.wallet_core.h hVarG = com.tencent.mm.wallet_core.a.g(this);
            if (hVarG instanceof hf4.j) {
                ((hf4.j) hVarG).f261285d = new a0(this);
            }
        }
    }

    public void O6(boolean z16, boolean z17) {
        if (z16) {
            m2.j("MicroMsg.WalletBindUI", "kindaBindCardCallback bindCard Succ", null);
            if (this.f168558h == 4) {
                doSceneForceProgress(new jf4.e0(null, 20));
            } else {
                doSceneForceProgress(new jf4.e0(null, 12));
            }
            if (z17 && this.f168556f) {
                setResult(-1);
                P6(-1);
                finish();
                return;
            }
        } else {
            m2.j("MicroMsg.WalletBindUI", "kindaBindCardCallback bindCard Cancel", null);
            if (z17 && this.f168556f) {
                setResult(0);
                P6(0);
                finish();
                return;
            }
        }
        if (Q6()) {
            m2.j("MicroMsg.WalletBindUI", "kindaBindCardCallback delay finish", null);
            setResult(0);
            finish();
        }
    }

    public final void P6(int i16) {
        if (getIntent().getBooleanExtra("from_kinda", false)) {
            WalletEndResultEvent walletEndResultEvent = new WalletEndResultEvent();
            walletEndResultEvent.f52294g.f212776a = i16;
            walletEndResultEvent.e();
        }
    }

    public final boolean Q6() {
        return ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_android_bindui_delay_finish, false) && this.f168564q;
    }

    public void R6(String str) {
        if (x8.K0(str)) {
            str = getString(R.string.l0g);
        }
        e1.F(this, str, null, false, new e0(this));
    }

    public final void S6(Bundle bundle) {
        this.f168567t.alive();
        if (bundle != null) {
            n1.d(6, bundle.getInt("key_bind_scene"));
            i1.b(bundle.getInt("key_bind_scene"));
        } else {
            n1.d(6, 0);
            i1.b(0);
        }
        ((mq4.p) n0.c(mq4.p.class)).startBindCardUseCase(this, bundle);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean checkProcLife() {
        return false;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        addSceneEndListener(580);
        this.f168557g = getIntent().getStringExtra("key_import_key");
        this.f168558h = getIntent().getIntExtra("key_req_bind_scene", -1);
        getWindow().setStatusBarColor(0);
        int intExtra = getIntent() != null ? getIntent().getIntExtra("key_req_bind_scene", 13) : -1;
        WalletGetUserInfoEvent walletGetUserInfoEvent = new WalletGetUserInfoEvent();
        k10 k10Var = walletGetUserInfoEvent.f52299g;
        if (intExtra == 4) {
            k10Var.f213374a = 20;
        } else {
            k10Var.f213374a = 13;
        }
        walletGetUserInfoEvent.f181874d = new z(this);
        walletGetUserInfoEvent.e();
        this.f168565r.alive();
        n1.d(6, 0);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        removeSceneEndListener(580);
        this.f168565r.dead();
        this.f168566s.dead();
        this.f168567t.dead();
        super.onDestroy();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        if (intent == null) {
            m2.e("MicroMsg.WalletBindUI", "onNewIntent intent null", null);
            setResult(0);
            P6(0);
            finish();
            return;
        }
        super.onNewIntent(intent);
        if (Q6()) {
            m2.j("MicroMsg.WalletBindUI", "should delay finish after bindcard, skip setnewIntent", null);
            return;
        }
        setIntent(intent);
        if (intent.getBooleanExtra("intent_bind_end", false)) {
            intent.getBooleanExtra("intent_bind_end", false);
            setResult(-1, getIntent());
            P6(-1);
        } else {
            m2.j("MicroMsg.WalletBindUI", "pay cancel", null);
            setResult(0);
            P6(0);
        }
        finish();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity
    public void onRestoreInstanceState(Bundle bundle) {
        super.onRestoreInstanceState(bundle);
        this.f168556f = bundle.getBoolean("key_is_jump", false);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        if (this.f168556f && !Q6()) {
            m2.j("MicroMsg.WalletBindUI", "finish on resume", null);
            finish();
        }
        super.onResume();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("key_is_jump", this.f168556f);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        boolean z16 = n1Var instanceof ke4.c;
        if (z16) {
            this.f168556f = true;
        }
        if (i16 != 0 || i17 != 0) {
            R6(str);
            return true;
        }
        if (n1Var instanceof jf4.e0) {
            if (this.f168558h == 6) {
                L6();
            } else {
                M6();
            }
            return true;
        }
        if (!z16) {
            if (n1Var instanceof jf4.d) {
                jf4.d dVar = this.f168562o;
                if (dVar != null && dVar.equals(n1Var)) {
                    jf4.d dVar2 = (jf4.d) n1Var;
                    mq4.x.f306284a = dVar2.K();
                    com.tencent.mm.protobuf.f fVar = dVar2.f279658e.f66621b.f66604a;
                    this.f168559i = ((dz) fVar).f397777f;
                    dz dzVar = (dz) fVar;
                    this.f168560m = dzVar.f397780i;
                    this.f168561n = dzVar.f397781m;
                    N6(4);
                    return true;
                }
                i1.a();
            }
            return false;
        }
        ke4.c cVar = (ke4.c) n1Var;
        Bundle input = getInput();
        input.putBoolean("key_is_import_bind", true);
        ArrayList arrayList = cVar.f288955d;
        if (arrayList == null || arrayList.size() <= 0) {
            if (x8.K0(str)) {
                str = getString(R.string.kgo);
            }
            e1.F(this, str, null, false, new d0(this));
        } else {
            Bankcard bankcard = (Bankcard) cVar.f288955d.get(0);
            if (bankcard.S2) {
                e1.o(this, R.string.kii, 0, false, new c0(this));
            } else {
                input.putBoolean("key_need_bind_response", true);
                input.putString("kreq_token", cVar.f288956e);
                input.putString("key_bank_username", cVar.f288957f);
                input.putString("key_recommand_desc", cVar.f288958g);
                input.putParcelable("key_import_bankcard", bankcard);
                this.f168556f = true;
                input.putInt("key_bind_scene", 2);
                com.tencent.mm.wallet_core.a.j(this, hf4.j.class, input, new b0(this));
            }
        }
        return true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(g0.class);
    }
}
