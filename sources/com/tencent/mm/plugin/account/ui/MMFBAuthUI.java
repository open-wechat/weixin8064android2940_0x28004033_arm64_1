package com.tencent.mm.plugin.account.ui;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.LoginDisasterEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import dl.hj;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;

/* loaded from: classes13.dex */
public class MMFBAuthUI extends MMPreference implements com.tencent.mm.modelbase.u0 {

    /* renamed from: r, reason: collision with root package name */
    public static final String[] f69139r = {"public_profile", Scopes.EMAIL, "user_location"};

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.ui.mmfb.sdk.l f69140e;

    /* renamed from: f, reason: collision with root package name */
    public ProgressDialog f69141f;

    /* renamed from: g, reason: collision with root package name */
    public DialogInterface.OnCancelListener f69142g;

    /* renamed from: h, reason: collision with root package name */
    public rz0.z0 f69143h;

    /* renamed from: o, reason: collision with root package name */
    public com.tencent.mm.ui.base.preference.r f69147o;

    /* renamed from: i, reason: collision with root package name */
    public boolean f69144i = false;

    /* renamed from: m, reason: collision with root package name */
    public boolean f69145m = false;

    /* renamed from: n, reason: collision with root package name */
    public String f69146n = "";

    /* renamed from: p, reason: collision with root package name */
    public final Map f69148p = new HashMap();

    /* renamed from: q, reason: collision with root package name */
    public final IListener f69149q = new IListener<LoginDisasterEvent>(this, com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.account.ui.MMFBAuthUI.1
        {
            this.__eventId = -1399051904;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            hj hjVar;
            LoginDisasterEvent loginDisasterEvent = (LoginDisasterEvent) iEvent;
            if (loginDisasterEvent == null || (hjVar = loginDisasterEvent.f51830g) == null) {
                return false;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FacebookAuthUI", "summerdiz loginDisasterListener callback content[%s], url[%s]", hjVar.f213040a, hjVar.f213041b);
            Intent intent = new Intent();
            intent.putExtra("key_disaster_content", hjVar.f213040a);
            intent.putExtra("key_disaster_url", hjVar.f213041b);
            intent.setClass(com.tencent.mm.sdk.platformtools.a3.f181960a, DisasterUI.class).addFlags(268435456);
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/MMFBAuthUI$1", "callback", "(Lcom/tencent/mm/autogen/events/LoginDisasterEvent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/account/ui/MMFBAuthUI$1", "callback", "(Lcom/tencent/mm/autogen/events/LoginDisasterEvent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return true;
        }
    };

    public final void M6() {
        ProgressDialog progressDialogShow = ProgressDialog.show(this, getString(R.string.f46545yv), getString(R.string.c86), true);
        this.f69141f = progressDialogShow;
        progressDialogShow.setOnCancelListener(this.f69142g);
        this.f69143h = new rz0.z0(1, this.f69146n);
        rg0.j1.d().g(this.f69143h);
        N6(true);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(582L, 1L, 1L, false);
    }

    public final void N6(boolean z16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new lv0.p(32, z16 ? "0" : "1"));
        ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new lv0.q(arrayList));
    }

    public final void O6() {
        ((com.tencent.mm.ui.base.preference.h0) this.f69147o).t();
        boolean zV = this.f69144i ? false : nt0.w1.v();
        Map map = this.f69148p;
        if (((HashMap) map).containsKey("facebook_auth_tip")) {
            Preference preference = (Preference) ((HashMap) map).get("facebook_auth_tip");
            preference.R(zV ? R.string.c8d : R.string.f47121c85);
            ((com.tencent.mm.ui.base.preference.h0) this.f69147o).d(preference, -1);
        }
        if (((HashMap) map).containsKey("facebook_auth_cat")) {
            ((com.tencent.mm.ui.base.preference.h0) this.f69147o).d((Preference) ((HashMap) map).get("facebook_auth_cat"), -1);
        }
        if (!zV) {
            if (((HashMap) map).containsKey("facebook_auth_bind_btn")) {
                ((com.tencent.mm.ui.base.preference.h0) this.f69147o).d((Preference) ((HashMap) map).get("facebook_auth_bind_btn"), -1);
                return;
            }
            return;
        }
        if (((HashMap) map).containsKey("facebook_auth_account")) {
            Preference preference2 = (Preference) ((HashMap) map).get("facebook_auth_account");
            preference2.S(getString(R.string.c87) + rg0.j1.u().d().l(65826, null));
            ((com.tencent.mm.ui.base.preference.h0) this.f69147o).d(preference2, -1);
        }
        if (((HashMap) map).containsKey("facebook_auth_cat2")) {
            ((com.tencent.mm.ui.base.preference.h0) this.f69147o).d((Preference) ((HashMap) map).get("facebook_auth_cat2"), -1);
        }
        if (((HashMap) map).containsKey("facebook_auth_unbind_btn")) {
            ((com.tencent.mm.ui.base.preference.h0) this.f69147o).d((Preference) ((HashMap) map).get("facebook_auth_unbind_btn"), -1);
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.f50390ad;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f69144i = getIntent().getBooleanExtra("is_force_unbind", false);
        this.f69142g = new m7(this);
        setMMTitle(R.string.afl);
        ((com.tencent.mm.ui.base.preference.h0) this.f69147o).g(R.xml.f50390ad);
        Preference preferenceH = ((com.tencent.mm.ui.base.preference.h0) this.f69147o).h("facebook_auth_tip");
        Map map = this.f69148p;
        if (preferenceH != null) {
            ((HashMap) map).put("facebook_auth_tip", preferenceH);
        }
        Preference preferenceH2 = ((com.tencent.mm.ui.base.preference.h0) this.f69147o).h("facebook_auth_cat");
        if (preferenceH2 != null) {
            ((HashMap) map).put("facebook_auth_cat", preferenceH2);
        }
        Preference preferenceH3 = ((com.tencent.mm.ui.base.preference.h0) this.f69147o).h("facebook_auth_bind_btn");
        if (preferenceH3 != null) {
            ((HashMap) map).put("facebook_auth_bind_btn", preferenceH3);
        }
        Preference preferenceH4 = ((com.tencent.mm.ui.base.preference.h0) this.f69147o).h("facebook_auth_account");
        if (preferenceH4 != null) {
            ((HashMap) map).put("facebook_auth_account", preferenceH4);
        }
        Preference preferenceH5 = ((com.tencent.mm.ui.base.preference.h0) this.f69147o).h("facebook_auth_cat2");
        if (preferenceH5 != null) {
            ((HashMap) map).put("facebook_auth_cat2", preferenceH5);
        }
        Preference preferenceH6 = ((com.tencent.mm.ui.base.preference.h0) this.f69147o).h("facebook_auth_unbind_btn");
        if (preferenceH6 != null) {
            ((HashMap) map).put("facebook_auth_unbind_btn", preferenceH6);
        }
        setBackBtn(new n7(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        Object[] objArr = new Object[3];
        objArr[0] = Integer.valueOf(i16);
        objArr[1] = Integer.valueOf(i17);
        objArr[2] = Boolean.valueOf(intent == null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FacebookAuthUI", "onActivityResult, requestCode:%d, resultCode:%d, data==null:%b", objArr);
        if (i17 == -1 && i16 == 1024 && intent != null) {
            String stringExtra = intent.getStringExtra("VoiceLoginAuthPwd");
            int intExtra = intent.getIntExtra("KVoiceHelpCode", 0);
            Object[] objArr2 = new Object[3];
            objArr2[0] = Boolean.valueOf(com.tencent.mm.sdk.platformtools.x8.K0(stringExtra));
            objArr2[1] = Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.K0(stringExtra) ? 0 : stringExtra.length());
            objArr2[2] = Integer.valueOf(intExtra);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FacebookAuthUI", "onActivityResult, do voiceprint auth, authPwd is null:%b, authPwd.len:%d, lastErrCode:%d", objArr2);
            if (intExtra == -217) {
                M6();
                return;
            }
        }
        com.tencent.mm.ui.mmfb.sdk.l lVar = this.f69140e;
        if (lVar != null) {
            lVar.b(i16, i17, intent);
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f69147o = getPreferenceScreen();
        initView();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        com.tencent.mm.ui.mmfb.sdk.l lVar = this.f69140e;
        if (lVar != null) {
            lVar.c(this);
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 == 4) {
            Intent intent = getIntent();
            intent.putExtra("bind_facebook_succ", this.f69145m);
            setResult(-1, intent);
        }
        return super.onKeyDown(i16, keyEvent);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.f69149q.dead();
        rg0.j1.d().s(183, this);
        rg0.j1.d().s(254, this);
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) throws JSONException {
        String str = preference.f186190q;
        if (str == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FacebookAuthUI", "onPreferenceTreeClick, key is null", null);
            return true;
        }
        if (!str.equals("facebook_auth_bind_btn")) {
            if (!str.equals("facebook_auth_unbind_btn")) {
                return false;
            }
            tw4.e1.n(this, R.string.c8b, R.string.f46545yv, new o7(this), new p7(this));
            return true;
        }
        try {
            com.tencent.mm.ui.mmfb.sdk.l lVar = this.f69140e;
            lVar.getClass();
            com.tencent.xweb.d.g().e();
            lVar.g(null);
            lVar.f196074b = 0L;
            lVar.h(this);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.FacebookAuthUI", e16, "", new Object[0]);
        }
        com.tencent.mm.ui.mmfb.sdk.l lVar2 = new com.tencent.mm.ui.mmfb.sdk.l();
        this.f69140e = lVar2;
        lVar2.a(this, f69139r, new u7(this, null));
        return true;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        this.f69149q.alive();
        super.onResume();
        rg0.j1.d().a(183, this);
        rg0.j1.d().a(254, this);
        O6();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (n1Var.getType() == 254) {
            if (i16 == 0 && i17 == 0) {
                this.f69143h = new rz0.z0(0, "");
                rg0.j1.d().g(this.f69143h);
                return;
            }
            ProgressDialog progressDialog = this.f69141f;
            if (progressDialog != null) {
                progressDialog.dismiss();
            }
            if (i17 == -82) {
                tw4.e1.m(this, R.string.inx, R.string.f46545yv, new q7(this));
                return;
            }
            if (i17 == -83) {
                tw4.e1.m(this, R.string.inu, R.string.f46545yv, new r7(this));
                return;
            }
            if (i17 == -84) {
                tw4.e1.m(this, R.string.inv, R.string.f46545yv, new s7(this));
                return;
            }
            if (i17 == -85) {
                tw4.e1.m(this, R.string.int_res_0x7f10504d, R.string.f46545yv, new t7(this));
                return;
            }
            if (i17 == -86) {
                tw4.e1.m(this, R.string.iny, R.string.f46545yv, new l7(this));
                return;
            }
            if (i17 == -106) {
                yy0.i1.c(this, str, 0);
                return;
            }
            if (i17 == -217) {
                yy0.i1.f(this, yy0.i.a((com.tencent.mm.modelsimple.v0) n1Var), i17);
                return;
            }
            tl.a aVarB = tl.a.b(str);
            if (aVarB != null) {
                aVarB.c(this, null, null);
                return;
            }
            return;
        }
        if (n1Var.getType() == 183) {
            ProgressDialog progressDialog2 = this.f69141f;
            if (progressDialog2 != null) {
                progressDialog2.dismiss();
            }
            int i18 = ((rz0.z0) n1Var).f351061f;
            if (i16 == 0 && i17 == 0) {
                co.a.makeText(this, i18 == 0 ? R.string.bdi : R.string.bde, 1).show();
                this.f69144i = false;
                O6();
                if (i18 == 1) {
                    ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().k("facebookapp");
                    ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().R0("facebookapp");
                    this.f69145m = true;
                    return;
                }
                return;
            }
            if (i16 == 4 && i17 == -67) {
                co.a.makeText(this, R.string.c89, 1).show();
                return;
            }
            if (i16 == 4 && i17 == -5) {
                co.a.makeText(this, i18 == 1 ? R.string.f47119c83 : R.string.c8a, 1).show();
                return;
            }
            if (i17 == -106) {
                yy0.i1.c(this, str, 0);
                return;
            }
            tl.a aVarB2 = tl.a.b(str);
            if (aVarB2 != null) {
                aVarB2.c(this, null, null);
            } else {
                co.a.makeText(this, i18 == 0 ? R.string.bdh : R.string.bdd, 1).show();
            }
        }
    }
}
