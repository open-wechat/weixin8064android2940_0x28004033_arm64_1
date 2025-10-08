package com.tencent.mm.plugin.exdevice.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ExDeviceBindHardDeviceEvent;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.preference.KeyValuePreference;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import wq4.tl3;

/* loaded from: classes10.dex */
public class ExdeviceDeviceProfileUI extends MMPreference implements com.tencent.mm.modelbase.u0 {

    /* renamed from: z */
    public static final /* synthetic */ int f93711z = 0;

    /* renamed from: e */
    public com.tencent.mm.ui.widget.dialog.r3 f93712e = null;

    /* renamed from: f */
    public com.tencent.mm.ui.widget.dialog.r3 f93713f;

    /* renamed from: g */
    public String f93714g;

    /* renamed from: h */
    public long f93715h;

    /* renamed from: i */
    public String f93716i;

    /* renamed from: m */
    public String f93717m;

    /* renamed from: n */
    public String f93718n;

    /* renamed from: o */
    public String f93719o;

    /* renamed from: p */
    public String f93720p;

    /* renamed from: q */
    public int f93721q;

    /* renamed from: r */
    public String f93722r;

    /* renamed from: s */
    public String f93723s;

    /* renamed from: t */
    public boolean f93724t;

    /* renamed from: u */
    public String f93725u;

    /* renamed from: v */
    public String f93726v;

    /* renamed from: w */
    public boolean f93727w;

    /* renamed from: x */
    public String f93728x;

    /* renamed from: y */
    public tw4.a1 f93729y;

    public final void M6(DeviceProfileHeaderPreference deviceProfileHeaderPreference) {
        String str = x8.K0(this.f93723s) ? this.f93716i : this.f93723s;
        if (x8.K0(this.f93722r)) {
            deviceProfileHeaderPreference.V = str;
            TextView textView = deviceProfileHeaderPreference.L;
            if (textView != null) {
                textView.setText(str);
            }
            deviceProfileHeaderPreference.U = "";
            TextView textView2 = deviceProfileHeaderPreference.N;
            if (textView2 != null) {
                textView2.setText("");
            }
            deviceProfileHeaderPreference.X(3, false);
            deviceProfileHeaderPreference.X(4, false);
            deviceProfileHeaderPreference.X(1, this.f93724t);
        } else {
            String str2 = this.f93722r;
            deviceProfileHeaderPreference.V = str2;
            TextView textView3 = deviceProfileHeaderPreference.L;
            if (textView3 != null) {
                textView3.setText(str2);
            }
            String string = getString(R.string.c3a, str);
            deviceProfileHeaderPreference.U = string;
            TextView textView4 = deviceProfileHeaderPreference.N;
            if (textView4 != null) {
                textView4.setText(string);
            }
            deviceProfileHeaderPreference.X(3, true);
            deviceProfileHeaderPreference.X(4, true);
            deviceProfileHeaderPreference.X(1, false);
        }
        String str3 = this.f93725u;
        deviceProfileHeaderPreference.T = str3;
        TextView textView5 = deviceProfileHeaderPreference.Q;
        if (textView5 != null) {
            textView5.setText(str3);
        }
    }

    public final void N6(zv1.b bVar) {
        if (bVar != null) {
            this.f93718n = bVar.field_deviceID;
            this.f93719o = bVar.field_deviceType;
            String str = bVar.f248198y;
            boolean z16 = x8.f182599a;
            if (str == null) {
                str = "";
            }
            this.f93722r = str;
            String str2 = bVar.B;
            if (str2 == null) {
                str2 = "";
            }
            this.f93723s = str2;
            String str3 = bVar.field_brandName;
            if (str3 == null) {
                str3 = "";
            }
            this.f93716i = str3;
            String str4 = bVar.C;
            if (str4 == null) {
                str4 = "";
            }
            this.f93725u = str4;
            String str5 = bVar.f248199z;
            if (str5 == null) {
                str5 = "";
            }
            this.f93726v = str5;
            String str6 = bVar.A;
            this.f93717m = str6 != null ? str6 : "";
        }
    }

    public final void O6() {
        com.tencent.mm.ui.base.preference.h0 h0Var = (com.tencent.mm.ui.base.preference.h0) getPreferenceScreen();
        DeviceProfileHeaderPreference deviceProfileHeaderPreference = (DeviceProfileHeaderPreference) h0Var.h("device_profile_header");
        deviceProfileHeaderPreference.W(1, new j2(this));
        deviceProfileHeaderPreference.W(4, new k2(this));
        M6(deviceProfileHeaderPreference);
        deviceProfileHeaderPreference.V(this.f93726v);
        KeyValuePreference keyValuePreference = (KeyValuePreference) h0Var.h("message_manage");
        KeyValuePreference keyValuePreference2 = (KeyValuePreference) h0Var.h("connect_setting");
        KeyValuePreference keyValuePreference3 = (KeyValuePreference) h0Var.h("user_list");
        keyValuePreference.W(true);
        keyValuePreference2.W(true);
        keyValuePreference3.W(true);
        h0Var.m("message_manage", true);
        h0Var.m("connect_setting", true);
        h0Var.m("user_list", true);
        if (this.f93727w) {
            h0Var.m("sub_device_desc", false);
            h0Var.h("sub_device_desc").S(getResources().getString(R.string.c5e, this.f93728x));
            h0Var.m("bind_device", true);
            h0Var.m("unbind_device", true);
        } else {
            h0Var.m("sub_device_desc", true);
            h0Var.m("bind_device", this.f93724t);
            h0Var.m("unbind_device", !this.f93724t);
        }
        if (x8.K0(this.f93717m)) {
            h0Var.m("open_device_panel", true);
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.ab;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        String str;
        super.onCreate(bundle);
        setBackBtn(new g2(this));
        setMMTitle(R.string.c2d);
        setActionbarColor(getContext().getResources().getColor(R.color.aaw));
        this.f93729y = new i2(this);
        Intent intent = getIntent();
        this.f93714g = intent.getStringExtra("device_mac");
        this.f93715h = intent.getLongExtra("device_ble_simple_proto", 0L);
        this.f93717m = intent.getStringExtra("device_jump_url");
        this.f93716i = intent.getStringExtra("device_brand_name");
        this.f93718n = intent.getStringExtra(TPDownloadProxyEnum.USER_DEVICE_ID);
        this.f93719o = intent.getStringExtra("device_type");
        this.f93720p = intent.getStringExtra("bind_ticket");
        boolean z16 = false;
        this.f93721q = intent.getIntExtra("subscribe_flag", 0);
        this.f93724t = intent.getBooleanExtra("device_has_bound", false);
        this.f93723s = intent.getStringExtra("device_title");
        this.f93722r = intent.getStringExtra("device_alias");
        this.f93725u = intent.getStringExtra("device_desc");
        this.f93726v = intent.getStringExtra("device_icon_url");
        if (x8.K0(this.f93718n) || x8.K0(this.f93719o)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ExdeviceDeviceProfileUI", "deviceId or deviceType is null.", this.f93718n, this.f93719o);
        } else {
            zv1.b bVarS0 = com.tencent.mm.plugin.exdevice.model.l3.ya().S0(this.f93718n, this.f93719o);
            if (bVarS0 != null) {
                this.f93724t = true;
                if (x8.K0(this.f93722r)) {
                    String str2 = bVarS0.f248198y;
                    if (str2 == null) {
                        str2 = "";
                    }
                    this.f93722r = str2;
                }
                if (x8.K0(this.f93723s)) {
                    String str3 = bVarS0.B;
                    if (str3 == null) {
                        str3 = "";
                    }
                    this.f93723s = str3;
                }
                if (x8.K0(this.f93716i)) {
                    String str4 = bVarS0.field_brandName;
                    if (str4 == null) {
                        str4 = "";
                    }
                    this.f93716i = str4;
                }
                if (x8.K0(this.f93725u)) {
                    String str5 = bVarS0.C;
                    if (str5 == null) {
                        str5 = "";
                    }
                    this.f93725u = str5;
                }
                if (x8.K0(this.f93726v)) {
                    String str6 = bVarS0.f248199z;
                    if (str6 == null) {
                        str6 = "";
                    }
                    this.f93726v = str6;
                }
                if (x8.K0(this.f93717m)) {
                    String str7 = bVarS0.A;
                    this.f93717m = str7 != null ? str7 : "";
                }
                if (bVarS0.F == 2) {
                    this.f93727w = true;
                    this.f93728x = this.f93723s;
                    for (zv1.b bVar : com.tencent.mm.plugin.exdevice.model.l3.ya().r1()) {
                        if (bVar.field_deviceType.equals(this.f93719o) && (str = bVar.K) != null && str.length() > 0) {
                            for (String str8 : str.split(",")) {
                                if (str8.equals(this.f93718n)) {
                                    if (x8.K0(bVar.f248198y)) {
                                        this.f93728x = bVar.B;
                                    } else {
                                        this.f93728x = bVar.f248198y;
                                    }
                                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExdeviceDeviceProfileUI", "mGateWayTitle %s", this.f93728x);
                                }
                            }
                        }
                    }
                }
            } else if (!x8.K0(this.f93720p)) {
            }
            z16 = true;
        }
        if (z16) {
            O6();
        } else {
            co.a.makeText(getContext(), R.string.c3l, 1).show();
            finish();
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        rg0.j1.n().f345592b.s(537, this);
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) {
        String str;
        if (!"bind_device".equals(preference.f186190q)) {
            if ("unbind_device".equals(preference.f186190q)) {
                tl3 tl3Var = new tl3();
                tl3Var.f410857e = this.f93718n;
                tl3Var.f410856d = this.f93719o;
                zv1.b bVarS0 = com.tencent.mm.plugin.exdevice.model.l3.ya().S0(this.f93718n, this.f93719o);
                if (bVarS0 != null && (str = bVarS0.K) != null && str.length() > 0) {
                    for (String str2 : str.split(",")) {
                        com.tencent.mm.plugin.exdevice.model.l3.ya().x0(str2, this.f93719o);
                    }
                }
                com.tencent.mm.plugin.exdevice.model.r2 r2Var = new com.tencent.mm.plugin.exdevice.model.r2(tl3Var, 2);
                runOnUiThread(new e2(this, r2Var));
                rg0.j1.n().f345592b.a(537, this);
                rg0.j1.n().f345592b.g(r2Var);
            } else if ("open_device_panel".equals(preference.f186190q)) {
                com.tencent.mm.plugin.exdevice.model.q0.c(getContext(), this.f93717m);
            } else if ("contact_info_biz_go_chatting".equals(preference.f186190q)) {
                com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(this.f93716i, true);
                Intent intent = new Intent();
                intent.putExtra(TPDownloadProxyEnum.USER_DEVICE_ID, this.f93718n);
                intent.putExtra("device_type", this.f93719o);
                intent.putExtra("KIsHardDevice", true);
                intent.putExtra("KHardDeviceBindTicket", this.f93720p);
                if (d3VarN != null) {
                    if (d3VarN.u2() && d3VarN.o2()) {
                        ((xt.q) ((yt.v2) bv4.n0.c(yt.v2.class))).da(d3VarN.h1());
                        intent.putExtra("Chat_User", this.f93716i);
                        intent.putExtra("finish_direct", true);
                        ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.h(intent, getContext());
                    } else {
                        intent.putExtra("Contact_User", this.f93716i);
                        intent.putExtra("force_get_contact", true);
                        oq4.l.j(getContext(), Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
                    }
                }
            } else if (!"message_manage".equals(preference.f186190q) && !"connect_setting".equals(preference.f186190q) && !"user_list".equals(preference.f186190q)) {
                return false;
            }
        } else if (x8.K0(this.f93720p)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExdeviceDeviceProfileUI", "Do unauth bind device.", null);
            com.tencent.mm.plugin.exdevice.model.f2 f2Var = new com.tencent.mm.plugin.exdevice.model.f2(ew1.i.h(this.f93714g), this.f93716i, "3", this.f93715h);
            runOnUiThread(new e2(this, f2Var));
            rg0.j1.n().f345592b.a(1262, this);
            rg0.j1.n().f345592b.g(f2Var);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExdeviceDeviceProfileUI", "Do normal bind device.", null);
            String str3 = this.f93720p;
            int i16 = this.f93721q;
            rg0.j1.n().f345592b.a(536, this);
            ExDeviceBindHardDeviceEvent exDeviceBindHardDeviceEvent = new ExDeviceBindHardDeviceEvent();
            dl.a5 a5Var = exDeviceBindHardDeviceEvent.f51460g;
            a5Var.f212278a = str3;
            a5Var.f212280c = 1;
            a5Var.f212279b = i16;
            exDeviceBindHardDeviceEvent.e();
            this.f93712e = tw4.e1.P(this, getString(R.string.yv), getString(R.string.c2f), true, true, new l2(this, exDeviceBindHardDeviceEvent.f51461h.f212376a));
        }
        return true;
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (n1Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ExdeviceDeviceProfileUI", "scene is null.", null);
            return;
        }
        n1Var.getType();
        if (n1Var instanceof com.tencent.mm.plugin.exdevice.model.e2) {
            runOnUiThread(new y1(this));
            rg0.j1.n().f345592b.s(n1Var.getType(), this);
            if (i16 != 0 || i17 != 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ExdeviceDeviceProfileUI", "onSceneEnd error(%d, %d, %s).(type : %d)", Integer.valueOf(i17), Integer.valueOf(i16), str, Integer.valueOf(n1Var.getType()));
                runOnUiThread(new z1(this));
                return;
            } else {
                runOnUiThread(new c2(this));
                N6(com.tencent.mm.plugin.exdevice.model.l3.ya().S0(this.f93718n, this.f93719o));
                runOnUiThread(new m2(this));
                return;
            }
        }
        if (n1Var instanceof com.tencent.mm.plugin.exdevice.model.f2) {
            runOnUiThread(new y1(this));
            rg0.j1.n().f345592b.s(n1Var.getType(), this);
            zv1.b bVarE1 = com.tencent.mm.plugin.exdevice.model.l3.ya().e1(ew1.i.h(this.f93714g));
            if (i16 != 0 || i17 != 0 || bVarE1 == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ExdeviceDeviceProfileUI", "onSceneEnd error(%d, %d, %s).(type : %d)", Integer.valueOf(i17), Integer.valueOf(i16), str, Integer.valueOf(n1Var.getType()));
                runOnUiThread(new z1(this));
                return;
            } else {
                N6(bVarE1);
                runOnUiThread(new n2(this));
                runOnUiThread(new c2(this));
                return;
            }
        }
        if (!(n1Var instanceof com.tencent.mm.plugin.exdevice.model.s2)) {
            if (n1Var instanceof com.tencent.mm.plugin.exdevice.model.r2) {
                runOnUiThread(new y1(this));
                if (i16 == 0 && i17 == 0) {
                    runOnUiThread(new p2(this));
                    finish();
                    return;
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ExdeviceDeviceProfileUI", "onSceneEnd, unbind failed (%d, %d, %s).(type : %d)", Integer.valueOf(i17), Integer.valueOf(i16), str, Integer.valueOf(n1Var.getType()));
                    runOnUiThread(new f2(this));
                    return;
                }
            }
            return;
        }
        runOnUiThread(new y1(this));
        rg0.j1.n().f345592b.s(1263, this);
        if (i16 != 0 || i17 != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ExdeviceDeviceProfileUI", "onSceneEnd error(%d, %d, %s).(type : %d)", Integer.valueOf(i17), Integer.valueOf(i16), str, Integer.valueOf(n1Var.getType()));
            co.a.makeText(getContext(), getString(R.string.c3f), 1).show();
            return;
        }
        this.f93722r = ((com.tencent.mm.plugin.exdevice.model.s2) n1Var).f93518g;
        runOnUiThread(new o2(this));
        zv1.b bVarS0 = com.tencent.mm.plugin.exdevice.model.l3.ya().S0(this.f93718n, this.f93719o);
        if (bVarS0 == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExdeviceDeviceProfileUI", "hard device info is null.(deviceId:%s, deviceType:%s)", this.f93718n, this.f93719o);
            return;
        }
        bVarS0.f248198y = this.f93722r;
        bVarS0.f248193t = true;
        com.tencent.mm.plugin.exdevice.model.l3.ya().update(bVarS0, new String[0]);
    }
}
