package com.tencent.mm.plugin.account.ui;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.LoginDisasterEvent;
import com.tencent.mm.autogen.mmdata.rpt.ThirdAppRegisterStruct;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import dl.hj;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;

/* loaded from: classes13.dex */
public class MMFBLoginUI extends MMPreference implements com.tencent.mm.modelbase.u0 {

    /* renamed from: q, reason: collision with root package name */
    public static final String[] f69159q = {"public_profile", Scopes.EMAIL, "user_location"};

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.ui.mmfb.sdk.l f69160e;

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.r3 f69162g;

    /* renamed from: h, reason: collision with root package name */
    public DialogInterface.OnCancelListener f69163h;

    /* renamed from: i, reason: collision with root package name */
    public com.tencent.mm.modelsimple.v0 f69164i;

    /* renamed from: m, reason: collision with root package name */
    public String f69165m;

    /* renamed from: o, reason: collision with root package name */
    public j f69167o;

    /* renamed from: f, reason: collision with root package name */
    public String f69161f = "";

    /* renamed from: n, reason: collision with root package name */
    public final ThirdAppRegisterStruct f69166n = new ThirdAppRegisterStruct();

    /* renamed from: p, reason: collision with root package name */
    public final IListener f69168p = new IListener<LoginDisasterEvent>(this, com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.account.ui.MMFBLoginUI.1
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
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FacebookLoginUI", "summerdiz loginDisasterListener callback content[%s], url[%s]", hjVar.f213040a, hjVar.f213041b);
            Intent intent = new Intent();
            intent.putExtra("key_disaster_content", hjVar.f213040a);
            intent.putExtra("key_disaster_url", hjVar.f213041b);
            intent.setClass(com.tencent.mm.sdk.platformtools.a3.f181960a, DisasterUI.class).addFlags(268435456);
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/MMFBLoginUI$1", "callback", "(Lcom/tencent/mm/autogen/events/LoginDisasterEvent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/account/ui/MMFBLoginUI$1", "callback", "(Lcom/tencent/mm/autogen/events/LoginDisasterEvent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return true;
        }
    };

    public static void M6(MMFBLoginUI mMFBLoginUI, boolean z16) {
        mMFBLoginUI.getClass();
        int i16 = z16 ? 19 : 20;
        rg0.j1.u().f345454a.f(i16, Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.j1((Integer) rg0.j1.u().f345454a.a(i16), 0) + 1));
    }

    public final void N6() throws JSONException {
        try {
            com.tencent.mm.ui.mmfb.sdk.l lVar = this.f69160e;
            if (lVar != null) {
                com.tencent.xweb.d.g().e();
                lVar.g(null);
                lVar.f196074b = 0L;
                lVar.h(this);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.FacebookLoginUI", e16, "", new Object[0]);
        }
        StringBuilder sb6 = new StringBuilder();
        rg0.j1.b();
        sb6.append(rg0.m.e());
        sb6.append(",");
        sb6.append(getClass().getName());
        sb6.append(",L14,");
        rg0.j1.b();
        sb6.append(rg0.m.f("L14"));
        sb6.append(",1");
        l01.a.b(10645, sb6.toString());
        com.tencent.mm.ui.mmfb.sdk.l lVar2 = new com.tencent.mm.ui.mmfb.sdk.l();
        this.f69160e = lVar2;
        lVar2.a(this, f69159q, new s8(this, null));
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(582L, 5L, 1L, false);
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.f50391ae;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() throws JSONException {
        this.f69160e = new com.tencent.mm.ui.mmfb.sdk.l();
        this.f69163h = new q8(this);
        N6();
        setBackBtn(new r8(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) throws JSONException {
        Object[] objArr = new Object[3];
        objArr[0] = Integer.valueOf(i16);
        objArr[1] = Integer.valueOf(i17);
        objArr[2] = Boolean.valueOf(intent == null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FacebookLoginUI", "onActivityResult, requestCode:%d, resultCode:%d, data==null:%b", objArr);
        if (i17 == -1 && i16 == 1024 && intent != null) {
            String stringExtra = intent.getStringExtra("VoiceLoginAuthPwd");
            int intExtra = intent.getIntExtra("KVoiceHelpCode", 0);
            Object[] objArr2 = new Object[3];
            objArr2[0] = Boolean.valueOf(com.tencent.mm.sdk.platformtools.x8.K0(stringExtra));
            objArr2[1] = Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.K0(stringExtra) ? 0 : stringExtra.length());
            objArr2[2] = Integer.valueOf(intExtra);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FacebookLoginUI", "onActivityResult, do voiceprint auth, authPwd is null:%b, authPwd.len:%d, lastErrCode:%d", objArr2);
            if (intExtra == -217) {
                N6();
                return;
            }
        }
        com.tencent.mm.ui.mmfb.sdk.l lVar = this.f69160e;
        if (lVar != null) {
            lVar.b(i16, i17, intent);
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws JSONException {
        super.onCreate(bundle);
        setMMTitle(R.string.ghi);
        ((com.tencent.mm.app.f7) ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa()).getClass();
        com.tencent.mm.ui.nb.e();
        this.f69165m = l01.a.a();
        initView();
        rg0.j1.d().a(701, this);
        rg0.j1.d().a(252, this);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        rg0.j1.d().s(701, this);
        rg0.j1.d().s(252, this);
        com.tencent.mm.ui.mmfb.sdk.l lVar = this.f69160e;
        if (lVar != null) {
            lVar.c(this);
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4 || keyEvent.getRepeatCount() != 0) {
            return super.onKeyDown(i16, keyEvent);
        }
        l01.a.e(this.f69165m);
        finish();
        return true;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.f69168p.dead();
        StringBuilder sb6 = new StringBuilder();
        rg0.j1.b();
        sb6.append(rg0.m.e());
        sb6.append(",");
        sb6.append(getClass().getName());
        sb6.append(",L100_200_FB,");
        rg0.j1.b();
        sb6.append(rg0.m.f("L100_200_FB"));
        sb6.append(",2");
        l01.a.c(10645, false, sb6.toString());
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) throws JSONException {
        String str = preference.f186190q;
        if (str == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FacebookLoginUI", "onPreferenceTreeClick, key is null", null);
            return true;
        }
        if (!str.equals("facebook_auth_bind_btn")) {
            return false;
        }
        N6();
        return true;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        this.f69168p.alive();
        super.onResume();
        StringBuilder sb6 = new StringBuilder();
        rg0.j1.b();
        sb6.append(rg0.m.e());
        sb6.append(",");
        sb6.append(getClass().getName());
        sb6.append(",L100_200_FB,");
        rg0.j1.b();
        sb6.append(rg0.m.f("L100_200_FB"));
        sb6.append(",1");
        l01.a.c(10645, true, sb6.toString());
        l01.a.d("L100_200_FB");
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x00c2, code lost:
    
        if (r20 != (-3)) goto L67;
     */
    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onSceneEnd(int r19, int r20, java.lang.String r21, com.tencent.mm.modelbase.n1 r22) {
        /*
            Method dump skipped, instructions count: 488
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.account.ui.MMFBLoginUI.onSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):void");
    }
}
