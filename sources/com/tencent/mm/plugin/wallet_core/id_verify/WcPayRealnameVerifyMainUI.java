package com.tencent.mm.plugin.wallet_core.id_verify;

import android.content.Intent;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.WalletRealNameResultNotifyEvent;
import com.tencent.mm.plugin.wallet_core.ui.aa;
import com.tencent.mm.plugin.wallet_core.ui.ca;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import java.io.IOException;
import org.json.JSONException;
import wq4.nt3;
import wq4.uc3;

/* loaded from: classes10.dex */
public class WcPayRealnameVerifyMainUI extends WalletBaseUI {

    /* renamed from: e, reason: collision with root package name */
    public Button f169282e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f169283f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f169284g;

    /* renamed from: h, reason: collision with root package name */
    public ViewGroup f169285h;

    /* renamed from: m, reason: collision with root package name */
    public boolean f169287m;

    /* renamed from: i, reason: collision with root package name */
    public final ca f169286i = new ca();

    /* renamed from: n, reason: collision with root package name */
    public final IListener f169288n = new IListener<WalletRealNameResultNotifyEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.wallet_core.id_verify.WcPayRealnameVerifyMainUI.1
        {
            this.__eventId = 323604482;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            WcPayRealnameVerifyMainUI wcPayRealnameVerifyMainUI = WcPayRealnameVerifyMainUI.this;
            wcPayRealnameVerifyMainUI.f169288n.dead();
            int i16 = ((WalletRealNameResultNotifyEvent) iEvent).f52314g.f214693a;
            if (i16 != -1 && i16 != 0) {
                return false;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WcPayRealnameVerifyMainUI", "WcPayRealnameVerifyMainUI finish", null);
            wcPayRealnameVerifyMainUI.finish();
            return false;
        }
    };

    public static void L6(WcPayRealnameVerifyMainUI wcPayRealnameVerifyMainUI, Intent intent) {
        wcPayRealnameVerifyMainUI.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WcPayRealnameVerifyMainUI", "go to id input ui", null);
        if (intent != null) {
            wcPayRealnameVerifyMainUI.getInput().putBoolean("key_marketing_switch_closed", intent.getBooleanExtra("key_marketing_switch_closed", false));
        }
        com.tencent.mm.wallet_core.a.d(wcPayRealnameVerifyMainUI, wcPayRealnameVerifyMainUI.getInput());
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d9e;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00ab  */
    @Override // com.tencent.mm.ui.MMActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void initView() throws org.json.JSONException {
        /*
            r13 = this;
            r0 = 2131323820(0x7f096bac, float:1.826633E38)
            android.view.View r0 = r13.findViewById(r0)
            android.widget.Button r0 = (android.widget.Button) r0
            r13.f169282e = r0
            r0 = 2131323816(0x7f096ba8, float:1.8266322E38)
            android.view.View r0 = r13.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r13.f169283f = r0
            r0 = 2131323818(0x7f096baa, float:1.8266326E38)
            android.view.View r0 = r13.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r13.f169284g = r0
            r0 = 2131323817(0x7f096ba9, float:1.8266324E38)
            android.view.View r0 = r13.findViewById(r0)
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            r13.f169285h = r0
            android.widget.Button r0 = r13.f169282e
            com.tencent.mm.plugin.wallet_core.id_verify.t3 r1 = new com.tencent.mm.plugin.wallet_core.id_verify.t3
            r1.<init>(r13)
            r0.setOnClickListener(r1)
            java.lang.String r0 = " dddd time="
            rg0.j1.i()
            rg0.b0 r1 = rg0.j1.u()
            com.tencent.mm.storage.r2 r1 = r1.d()
            com.tencent.mm.storage.y2 r2 = com.tencent.mm.storage.y2.USERINFO_WALLET_REALNAME_SWITCH_WORDING_STRING_SYNC
            java.lang.String r3 = ""
            java.lang.Object r1 = r1.m(r2, r3)
            r2 = 0
            java.lang.String r4 = "MicroMsg.WcPayRealnameVerifyMainUI"
            r5 = 0
            if (r1 == 0) goto Lab
            java.lang.String r1 = (java.lang.String) r1
            boolean r6 = com.tencent.mm.sdk.platformtools.x8.K0(r1)
            if (r6 != 0) goto Lab
            org.json.JSONObject r6 = new org.json.JSONObject     // Catch: org.json.JSONException -> L9f
            r6.<init>(r1)     // Catch: org.json.JSONException -> L9f
            long r7 = java.lang.System.currentTimeMillis()     // Catch: org.json.JSONException -> L9f
            r9 = 1000(0x3e8, double:4.94E-321)
            long r7 = r7 / r9
            java.lang.String r1 = "timestamp"
            long r9 = r6.getLong(r1)     // Catch: org.json.JSONException -> L9f
            java.lang.String r1 = "cache_time"
            long r11 = r6.getLong(r1)     // Catch: org.json.JSONException -> L9f
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: org.json.JSONException -> L9f
            r1.<init>(r0)     // Catch: org.json.JSONException -> L9f
            r1.append(r7)     // Catch: org.json.JSONException -> L9f
            java.lang.String r0 = ";timestamp="
            r1.append(r0)     // Catch: org.json.JSONException -> L9f
            r1.append(r9)     // Catch: org.json.JSONException -> L9f
            java.lang.String r0 = ";cachetime="
            r1.append(r0)     // Catch: org.json.JSONException -> L9f
            r1.append(r11)     // Catch: org.json.JSONException -> L9f
            java.lang.String r0 = r1.toString()     // Catch: org.json.JSONException -> L9f
            com.tencent.mm.sdk.platformtools.m2.j(r4, r0, r5)     // Catch: org.json.JSONException -> L9f
            long r7 = r7 - r9
            int r0 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            if (r0 <= 0) goto L9d
            java.lang.String r0 = "wording data from cache is out of date"
            com.tencent.mm.sdk.platformtools.m2.e(r4, r0, r5)     // Catch: org.json.JSONException -> L9f
            goto Lb0
        L9d:
            r5 = r6
            goto Lb0
        L9f:
            r0 = move-exception
            java.lang.Object[] r1 = new java.lang.Object[r2]
            com.tencent.mm.sdk.platformtools.m2.n(r4, r0, r3, r1)
            java.lang.String r0 = "parse wording data form cache error"
            com.tencent.mm.sdk.platformtools.m2.e(r4, r0, r5)
            goto Lb0
        Lab:
            java.lang.String r0 = "cache is null"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r0, r5)
        Lb0:
            if (r5 == 0) goto Lf4
            java.lang.String r0 = "cache_header_titles"
            r1 = 2131777691(0x7f10589b, float:1.918689E38)
            java.lang.String r3 = r13.getString(r1)
            java.lang.String r0 = r5.optString(r0, r3)
            java.lang.String r1 = r13.getString(r1)
            boolean r3 = com.tencent.mm.sdk.platformtools.x8.f182599a
            if (r0 != 0) goto Lc8
            r0 = r1
        Lc8:
            android.widget.TextView r1 = r13.f169283f
            r1.setText(r0)
            java.lang.String r0 = "isShowCapitalSecurity"
            boolean r0 = r5.optBoolean(r0, r2)
            if (r0 == 0) goto Led
            android.widget.TextView r0 = r13.f169284g
            r1 = 2131779825(0x7f1060f1, float:1.9191218E38)
            r0.setText(r1)
            android.view.ViewGroup r0 = r13.f169285h
            com.tencent.mm.plugin.wallet_core.id_verify.u3 r1 = new com.tencent.mm.plugin.wallet_core.id_verify.u3
            r1.<init>(r13)
            r0.setOnClickListener(r1)
            android.view.ViewGroup r0 = r13.f169285h
            r0.setVisibility(r2)
            goto Lf4
        Led:
            android.view.ViewGroup r0 = r13.f169285h
            r1 = 8
            r0.setVisibility(r1)
        Lf4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.wallet_core.id_verify.WcPayRealnameVerifyMainUI.initView():void");
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (i16 == 1) {
            ca caVar = this.f169286i;
            if (i17 == -1) {
                caVar.a(intent);
            } else {
                aa aaVar = caVar.f170150g;
                if (aaVar != null) {
                    aaVar.cancel();
                }
            }
        }
        super.onActivityResult(i16, i17, intent);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws JSONException {
        super.onCreate(bundle);
        setActionbarColor(getResources().getColor(R.color.f35335f));
        hideActionbarLine();
        setMMTitle("");
        this.f169286i.f170149f = new q3(this);
        setBackBtn(new r3(this));
        String string = getInput().getString("realname_verify_process_get_wording_cache");
        try {
            if (!x8.K0(string)) {
                uc3 uc3Var = (uc3) new uc3().parseFrom(string.getBytes(wm5.a.f393986a));
                this.f169287m = uc3Var.f411505z;
                nt3 nt3Var = uc3Var.A;
                if (nt3Var != null) {
                    com.tencent.mm.wallet_core.model.p0.d(nt3Var).g(this, new v3(this));
                }
            }
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WcPayRealnameVerifyMainUI", e16, "", new Object[0]);
        }
        initView();
        this.f169288n.alive();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.f169286i.b();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.f169286i.c();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        return false;
    }
}
