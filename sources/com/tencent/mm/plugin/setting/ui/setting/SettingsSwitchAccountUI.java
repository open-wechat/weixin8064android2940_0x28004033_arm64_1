package com.tencent.mm.plugin.setting.ui.setting;

import android.animation.ValueAnimator;
import android.content.BroadcastReceiver;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.os.Process;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.BackupProcessMgrExitEvent;
import com.tencent.mm.autogen.events.FcmUnRegisterEvent;
import com.tencent.mm.autogen.events.LogoutEvent;
import com.tencent.mm.plugin.setting.model.SwitchAccountModel;
import com.tencent.mm.plugin.setting.ui.widget.SwitchAccountGridView;
import com.tencent.mm.repairer.config.global.RepairerConfigSwitchProtectByConfigStg;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

@tw4.a(19)
/* loaded from: classes9.dex */
public class SettingsSwitchAccountUI extends MMActivity implements com.tencent.mm.modelbase.u0 {

    /* renamed from: w, reason: collision with root package name */
    public static final /* synthetic */ int f151274w = 0;

    /* renamed from: e, reason: collision with root package name */
    public TextView f151275e;

    /* renamed from: f, reason: collision with root package name */
    public SwitchAccountGridView f151276f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f151277g;

    /* renamed from: h, reason: collision with root package name */
    public View f151278h;

    /* renamed from: i, reason: collision with root package name */
    public View f151279i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f151280m;

    /* renamed from: n, reason: collision with root package name */
    public ValueAnimator f151281n;

    /* renamed from: o, reason: collision with root package name */
    public String f151282o;

    /* renamed from: p, reason: collision with root package name */
    public com.tencent.mm.sdk.platformtools.e4 f151283p;

    /* renamed from: q, reason: collision with root package name */
    public int f151284q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f151285r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f151286s;

    /* renamed from: t, reason: collision with root package name */
    public final Map f151287t = new HashMap();

    /* renamed from: u, reason: collision with root package name */
    public final BroadcastReceiver f151288u = new ll(this);

    /* renamed from: v, reason: collision with root package name */
    public final zp3.s f151289v = new sl(this);

    public final void K6(String str) {
        SwitchAccountModel switchAccountModel = (SwitchAccountModel) ((HashMap) this.f151287t).get(str);
        if (switchAccountModel == null || this.f151285r) {
            return;
        }
        this.f151285r = true;
        this.f151276f.setLoginState(true);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsSwitchAccountUI", "doLoginScene: wxid: %s username:%s, ticket:%s", str, switchAccountModel.f150680e, switchAccountModel.f150682g);
        rg0.j1.d().g(new com.tencent.mm.modelsimple.v0(str, switchAccountModel.f150680e, switchAccountModel.f150682g, true, "", 0));
        this.f151276f.setSwitchToWxUsername(str);
        this.f151276f.b();
        P6();
    }

    public final void L6() {
        if (rg0.j1.b().u() && !nt0.w1.y()) {
            ((o90.e) ((p90.j) bv4.n0.c(p90.j.class))).getClass();
            rg0.j1.d().g(new com.tencent.mm.modelsimple.n1(2, 0, 0, ""));
        }
        ((o90.e) ((p90.j) bv4.n0.c(p90.j.class))).getClass();
        rg0.j1.d().g(new com.tencent.mm.modelsimple.r0(0));
        this.f151276f.setLogoutState(true);
        this.f151276f.b();
        if (this.f151283p == null) {
            com.tencent.mm.sdk.platformtools.e4 e4Var = new com.tencent.mm.sdk.platformtools.e4(Looper.getMainLooper(), (com.tencent.mm.sdk.platformtools.d4) new kl(this), false);
            this.f151283p = e4Var;
            e4Var.c(8000L, 8000L);
        }
    }

    public final void M6() {
        if (this.f151285r) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SettingsSwitchAccountUI", "doing login now, ignore go back request.", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsSwitchAccountUI", "go back", null);
        int i16 = this.f151284q;
        if (i16 != 2 && i16 != 1) {
            ji1.h0.b();
            finish();
            return;
        }
        Intent intentB = ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.b(this);
        intentB.addFlags(67108864);
        intentB.putExtra("can_finish", true);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intentB);
        Collections.reverse(arrayList);
        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsSwitchAccountUI", "goBack", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList.get(0));
        ie0.a.f(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsSwitchAccountUI", "goBack", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        finish();
        tw4.f.i(this);
        this.f151285r = false;
    }

    public final void N6() {
        if (rg0.j1.d() != null && rg0.j1.d().f66669d != null) {
            rg0.j1.d().f66669d.x(false);
        }
        new FcmUnRegisterEvent().e();
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SettingsSwitchAccountUI", "dklogout User LOGOUT Now uin:%d , clear cookie", Integer.valueOf(rg0.j1.b().h()));
        ((com.tencent.mm.plugin.expt.pageflow.l) ((iw1.n0) bv4.n0.c(iw1.n0.class))).ga();
        com.tencent.mm.modelsimple.w0 w0Var = new com.tencent.mm.modelsimple.w0(2);
        w0Var.f67298f = 1;
        rg0.j1.d().g(w0Var);
    }

    public final void O6() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsSwitchAccountUI", "switch account logout", null);
        ((com.tencent.mm.app.f7) hp3.g.a()).getClass();
        com.tencent.mm.booter.p2.c();
        setBackBtnVisible(false);
        showOptionMenu(false);
        LogoutEvent logoutEvent = new LogoutEvent();
        dl.ij ijVar = logoutEvent.f51831g;
        ijVar.getClass();
        ijVar.f213154a = 0;
        logoutEvent.e();
        BackupProcessMgrExitEvent backupProcessMgrExitEvent = new BackupProcessMgrExitEvent();
        backupProcessMgrExitEvent.f51340g.f213367a = true;
        backupProcessMgrExitEvent.e();
        com.tencent.mm.sdk.platformtools.f3.b("show_whatsnew");
        rg0.k2.a(this, true);
        if (rg0.j1.a()) {
            rt.c0 c0Var = (rt.c0) bv4.n0.c(rt.c0.class);
            String strS = nt0.w1.s();
            ((com.tencent.mm.feature.avatar.w) c0Var).getClass();
            nt0.l8.f314322c.b(com.tencent.mm.modelavatar.g.c(strS, false, false));
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsSwitchAccountUI", "last login username in sp %s", nt0.l8.f314322c.a("login_user_name", ""));
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_LAST_LOGIN_USERNAME_STRING;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsSwitchAccountUI", "last login username in configStg %s", r2VarD.v(y2Var, ""));
        Map mapR = nt0.w1.r();
        HashMap map = (HashMap) mapR;
        if (com.tencent.mm.sdk.platformtools.x8.K0((String) map.get("login_user_name")) && v55.c1.f378898a.g(new RepairerConfigSwitchProtectByConfigStg()) == 1) {
            map.put("login_user_name", rg0.j1.u().d().v(y2Var, ""));
        }
        nt0.wb.f314525c.h(nt0.w1.s(), mapR);
        com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("switch_account_preferences", 0).edit().putBoolean("last_logout_switch_account", true).commit();
        String strS2 = nt0.w1.s();
        IntentFilter intentFilter = new IntentFilter("action_kill_mm_process");
        boolean zA = eo.h.a(33);
        BroadcastReceiver broadcastReceiver = this.f151288u;
        if (zA) {
            registerReceiver(broadcastReceiver, intentFilter);
        } else {
            registerReceiver(broadcastReceiver, intentFilter, 4);
        }
        Intent intent = new Intent(this, (Class<?>) FakeSwitchAccountUI.class);
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        arrayList.addAll(((HashMap) this.f151287t).values());
        intent.putParcelableArrayListExtra("key_switch_account_users", arrayList);
        intent.putExtra("key_switch_from_wx_username", strS2);
        com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("switch_account_preferences", 0).edit().putBoolean("transit_to_switch_account", true).commit();
        String strN = com.tencent.mm.sdk.platformtools.k2.n(getSharedPreferences(com.tencent.mm.sdk.platformtools.a3.e(), 0), this);
        float fQ = is4.a.q(this);
        intent.putExtra("key_langauage_code", strN);
        intent.putExtra("key_font_scale_size", fQ);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsSwitchAccountUI", "mm pid %d", Integer.valueOf(Process.myPid()));
        intent.putExtra("key_mm_process_pid", Process.myPid());
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(this, arrayList2.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsSwitchAccountUI", "transitToSwitchAccount", "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList2.get(0));
        ie0.a.f(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsSwitchAccountUI", "transitToSwitchAccount", "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        tw4.f.f(this);
    }

    public final void P6() {
        if (this.f151285r) {
            showOptionMenu(false);
            return;
        }
        if (((HashMap) this.f151287t).size() <= 1 && this.f151284q == 0) {
            showOptionMenu(false);
            this.f151277g = false;
            this.f151276f.setDeleteState(false);
        } else if (!this.f151277g) {
            this.f151275e.setText(R.string.iz5);
            this.f151280m.setVisibility(8);
            addTextOptionMenu(0, getString(R.string.f46442w0), new vl(this));
        } else {
            this.f151275e.setText(R.string.f48870iz2);
            this.f151280m.setVisibility(0);
            if (this.f151286s) {
                addTextOptionMenu(0, getString(R.string.f46412v5), new wl(this));
            } else {
                addTextOptionMenu(0, getString(R.string.f46319sg), new il(this));
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f45462cm3;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x016e  */
    @Override // com.tencent.mm.ui.MMActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void initView() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 796
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.setting.ui.setting.SettingsSwitchAccountUI.initView():void");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) throws Throwable {
        super.onActivityResult(i16, i17, intent);
        if (i16 == 701) {
            if (i17 == -1) {
                L6();
                return;
            }
            return;
        }
        if (i16 == 702) {
            if (i17 == 1) {
                SharedPreferences sharedPreferences = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("switch_account_preferences", 0);
                sharedPreferences.edit().putString("last_switch_account_to_wx_username", "").commit();
                sharedPreferences.edit().putBoolean("last_switch_account_to_regui", true).commit();
                N6();
                return;
            }
            if (i17 == -1) {
                Set setE = nt0.wb.f314525c.e();
                Map map = this.f151287t;
                ((HashMap) map).clear();
                Iterator it = ((HashSet) setE).iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    nt0.wb wbVar = nt0.wb.f314525c;
                    ((HashMap) map).put(str, new SwitchAccountModel(str, wbVar.d(str, "login_user_name"), wbVar.d(str, "last_avatar_path"), wbVar.d(str, "last_logout_no_pwd_ticket"), com.tencent.mm.sdk.platformtools.x8.D1(wbVar.d(str, "last_login_use_voice"), 0), wbVar.d(str, "last_login_nick_name"), wbVar.d(str, "last_login_alias")));
                }
                this.f151276f.a(map);
                P6();
                this.f151276f.b();
                this.f151276f.post(new jl(this, intent));
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Throwable {
        super.onCreate(bundle);
        initView();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        rg0.j1.d().s(701, this);
        rg0.j1.d().s(252, this);
        rg0.j1.d().s(281, this);
        rg0.j1.d().s(282, this);
        rg0.j1.d().s(255, this);
        try {
            unregisterReceiver(this.f151288u);
        } catch (IllegalArgumentException unused) {
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4) {
            return super.onKeyDown(i16, keyEvent);
        }
        M6();
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsSwitchAccountUI", "onResume", null);
        ji1.h0.a(true, true, true);
        this.f151276f.b();
        P6();
        int i16 = this.f151284q;
        if ((i16 == 1 || i16 == 2) && rg0.j1.a() && rg0.j1.b().f345558p) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsSwitchAccountUI", "account initialized", null);
            this.f151285r = true;
            Intent intentB = ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.b(this);
            intentB.addFlags(67108864);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intentB);
            Collections.reverse(arrayList);
            ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsSwitchAccountUI", "onResume", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList.get(0));
            ie0.a.f(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsSwitchAccountUI", "onResume", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            finish();
            tw4.f.i(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x021a  */
    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onSceneEnd(int r33, int r34, java.lang.String r35, com.tencent.mm.modelbase.n1 r36) throws java.lang.ClassNotFoundException {
        /*
            Method dump skipped, instructions count: 842
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.setting.ui.setting.SettingsSwitchAccountUI.onSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):void");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsSwitchAccountUI", "onStop", null);
        if (this.f151284q == 1) {
            this.f151276f.getClass();
        }
    }
}
