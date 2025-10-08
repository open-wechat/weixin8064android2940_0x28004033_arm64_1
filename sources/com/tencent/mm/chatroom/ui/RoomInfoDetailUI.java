package com.tencent.mm.chatroom.ui;

import android.app.ProgressDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.chatroom.ui.preference.SignaturePreference;
import com.tencent.mm.ui.MMFragment;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import wq4.pc4;
import wq4.qc4;

@Deprecated
/* loaded from: classes7.dex */
public class RoomInfoDetailUI extends MMPreference implements ht4.o0 {

    /* renamed from: e, reason: collision with root package name */
    public boolean f60906e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.ui.base.preference.r f60907f;

    /* renamed from: g, reason: collision with root package name */
    public String f60908g;

    /* renamed from: h, reason: collision with root package name */
    public int f60909h;

    /* renamed from: i, reason: collision with root package name */
    public com.tencent.mm.storage.d3 f60910i;

    /* renamed from: m, reason: collision with root package name */
    public SignaturePreference f60911m;

    /* renamed from: n, reason: collision with root package name */
    public CheckBoxPreference f60912n;

    /* renamed from: o, reason: collision with root package name */
    public CheckBoxPreference f60913o;

    /* renamed from: p, reason: collision with root package name */
    public CheckBoxPreference f60914p;

    /* renamed from: q, reason: collision with root package name */
    public String f60915q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f60916r = false;

    /* renamed from: s, reason: collision with root package name */
    public boolean f60917s = false;

    public static void M6(RoomInfoDetailUI roomInfoDetailUI, ProgressDialog progressDialog) {
        nt0.g9.h(roomInfoDetailUI.f60910i.h1(), new r6(roomInfoDetailUI, progressDialog));
        p90.j jVar = (p90.j) bv4.n0.c(p90.j.class);
        String strH1 = roomInfoDetailUI.f60910i.h1();
        ((o90.e) jVar).getClass();
        com.tencent.mm.modelsimple.h1.L(strH1, 15);
    }

    public final boolean N6() {
        return (((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().G0(this.f60915q).field_chatroomdataflag & 2) == 0;
    }

    public final void O6() {
        if (this.f60906e) {
            SharedPreferences sharedPreferences = getSharedPreferences(this.f60908g, 0);
            int i16 = this.f60909h;
            if (i16 == 0) {
                setTitleMuteIconVisibility(0);
                CheckBoxPreference checkBoxPreference = this.f60912n;
                if (checkBoxPreference != null) {
                    checkBoxPreference.W(true);
                    sharedPreferences.edit().putBoolean("room_msg_notify", true).commit();
                }
                CheckBoxPreference checkBoxPreference2 = this.f60914p;
                if (checkBoxPreference2 != null) {
                    checkBoxPreference2.W(N6());
                }
            } else if (i16 == 1) {
                setTitleMuteIconVisibility(8);
                CheckBoxPreference checkBoxPreference3 = this.f60912n;
                if (checkBoxPreference3 != null) {
                    checkBoxPreference3.W(false);
                    sharedPreferences.edit().putBoolean("room_msg_notify", false).commit();
                }
            }
            ((com.tencent.mm.ui.base.preference.h0) this.f60907f).m("room_show_msg_count", this.f60909h == 1);
        }
    }

    public final void P6() {
        if (this.f60910i == null || this.f60911m == null) {
            return;
        }
        com.tencent.mm.storage.e2 e2VarG0 = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().G0(this.f60915q);
        String string = e2VarG0 == null ? "" : e2VarG0.field_selfDisplayName;
        if (com.tencent.mm.sdk.platformtools.x8.K0(string)) {
            string = nt0.w1.m();
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(string)) {
            this.f60911m.P("");
            return;
        }
        SignaturePreference signaturePreference = this.f60911m;
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        if (string.length() <= 0) {
            string = getString(R.string.iy8);
        }
        ((w90.e) xVar).getClass();
        signaturePreference.P(com.tencent.mm.pluginsdk.ui.span.a0.i(this, string));
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.f50435bi;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.i77);
        this.f60907f = getPreferenceScreen();
        this.f60908g = getPackageName() + "_preferences";
        this.f60906e = getIntent().getBooleanExtra("Is_Chatroom", true);
        String stringExtra = getIntent().getStringExtra("RoomInfo_Id");
        this.f60915q = stringExtra;
        if (stringExtra == null) {
            this.f60915q = getIntent().getStringExtra("Single_Chat_Talker");
        }
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(this.f60915q, true);
        this.f60910i = d3VarN;
        if (this.f60906e) {
            this.f60909h = d3VarN.T;
            this.f60911m = (SignaturePreference) ((com.tencent.mm.ui.base.preference.h0) this.f60907f).h("room_name");
            this.f60912n = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) this.f60907f).h("room_msg_notify");
            this.f60914p = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) this.f60907f).h("room_show_msg_count");
            this.f60913o = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) this.f60907f).h("room_msg_show_username");
            this.f60914p.f186195v = false;
        } else {
            this.f60909h = 1;
        }
        setBackBtn(new m6(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i17 != -1) {
            return;
        }
        if (i16 == 1) {
            if (i17 == -1) {
                setResult(-1);
                finish();
                return;
            }
            return;
        }
        if (i16 == 2 && intent != null) {
            String stringExtra = intent.getStringExtra("Contact_Nick");
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (stringExtra == null) {
                stringExtra = "";
            }
            if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
                return;
            }
            String strS = nt0.w1.s();
            com.tencent.mm.storage.e2 e2VarG0 = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().G0(this.f60915q);
            if (e2VarG0 == null) {
                e2VarG0 = new com.tencent.mm.storage.e2();
            }
            e2VarG0.field_chatroomname = this.f60915q;
            e2VarG0.field_selfDisplayName = stringExtra;
            ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().update(e2VarG0, new String[0]);
            pc4 pc4Var = new pc4();
            pc4Var.f407282d = this.f60915q;
            pc4Var.f407283e = strS;
            pc4Var.f407284f = stringExtra;
            ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new s53.h0(48, pc4Var));
            P6();
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, ht4.u0 u0Var) {
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (this.f60917s) {
            com.tencent.mm.storage.e2 e2VarG0 = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().G0(this.f60915q);
            ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().update(e2VarG0, new String[0]);
            String strS = nt0.w1.s();
            int i16 = e2VarG0.field_isShowname > 0 ? 1 : 0;
            qc4 qc4Var = new qc4();
            qc4Var.f408198d = this.f60915q;
            qc4Var.f408199e = strS;
            qc4Var.f408200f = 1;
            qc4Var.f408201g = i16;
            ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new s53.h0(49, qc4Var));
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) {
        String str = preference.f186190q;
        if (str.equals("room_name")) {
            Intent intent = new Intent();
            intent.setClass(this, com.tencent.mm.ui.t2.class);
            intent.putExtra("Contact_mode_name_type", 4);
            String strS = nt0.w1.s();
            com.tencent.mm.storage.e2 e2VarG0 = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().G0(this.f60915q);
            intent.putExtra("Contact_Nick", e2VarG0 == null ? "" : e2VarG0.field_selfDisplayName);
            intent.putExtra("Contact_User", strS);
            intent.putExtra(MMFragment.FLAG_OVERRIDE_ENTER_ANIMATION, R.anim.f34630bc);
            intent.putExtra("MMActivity.OverrideExitAnimation", R.anim.f34702dd);
            getContext().startActivityForResult(intent, 2);
        }
        if (str.equals("room_msg_show_username")) {
            com.tencent.mm.storage.e2 e2VarG02 = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().G0(this.f60915q);
            e2VarG02.field_isShowname = (e2VarG02.field_isShowname > 0 ? 1 : 0) ^ 1;
            this.f60917s = true;
        }
        if (str.equals("room_msg_notify")) {
            this.f60909h = this.f60909h == 0 ? 1 : 0;
            ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new mm.a(this.f60915q, this.f60909h, 0));
            com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(this.f60915q, true);
            this.f60910i = d3VarN;
            d3VarN.M2(this.f60909h);
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().o0(this.f60915q, this.f60910i);
            O6();
            this.f60910i = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(this.f60915q, true);
            ((com.tencent.mm.ui.base.preference.h0) this.f60907f).notifyDataSetChanged();
        }
        if (str.equals("room_set_chatting_background")) {
            Intent intent2 = new Intent();
            intent2.putExtra("isApplyToAll", false);
            intent2.putExtra(gl.d4.COL_USERNAME, this.f60910i.h1());
            oq4.l.n(this, "setting", ".ui.setting.SettingsChattingBackgroundUI", intent2, 1);
        }
        if (str.equals("room_clear_chatting_history")) {
            tw4.e1.g(this, this.f60906e ? getString(R.string.fc9) : getString(R.string.fc7, this.f60910i.l2()), new String[]{getString(R.string.i46)}, null, new q6(this));
        }
        if (str.equals("room_placed_to_the_top")) {
            SharedPreferences sharedPreferences = getSharedPreferences(this.f60908g, 0);
            if (this.f60910i != null) {
                if (((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().M(this.f60910i.h1())) {
                    nt0.b2.y0(this.f60910i.h1(), true, true);
                } else {
                    nt0.b2.q0(this.f60910i.h1(), true, true);
                }
                sharedPreferences.edit().putBoolean("room_placed_to_the_top", ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().M(this.f60910i.h1())).commit();
            }
        }
        if ("room_show_msg_count".equals(str)) {
            boolean z16 = !N6();
            com.tencent.mm.storage.e2 e2VarG03 = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().G0(this.f60915q);
            if (z16) {
                if (e2VarG03.P0(e2VarG03.S1)) {
                    e2VarG03.y0();
                }
                e2VarG03.field_chatroomdataflag = (e2VarG03.S1.f305922e & (-3)) | 0;
            } else {
                if (e2VarG03.P0(e2VarG03.S1)) {
                    e2VarG03.y0();
                }
                e2VarG03.field_chatroomdataflag = (e2VarG03.S1.f305922e & (-3)) | 2;
            }
            ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().update(e2VarG03, new String[0]);
            String strS2 = nt0.w1.s();
            qc4 qc4Var = new qc4();
            qc4Var.f408198d = this.f60915q;
            qc4Var.f408199e = strS2;
            qc4Var.f408200f = 2;
            qc4Var.f408201g = z16 ? 2 : 1;
            ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new s53.h0(49, qc4Var));
            CheckBoxPreference checkBoxPreference = this.f60914p;
            if (checkBoxPreference != null) {
                checkBoxPreference.W(z16);
            }
            ((com.tencent.mm.ui.base.preference.h0) this.f60907f).notifyDataSetChanged();
        }
        return false;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        O6();
        P6();
        if (this.f60910i != null && this.f60913o != null) {
            com.tencent.mm.storage.e2 e2VarG1 = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().g1(this.f60915q);
            SharedPreferences sharedPreferences = getSharedPreferences(this.f60908g, 0);
            if (e2VarG1.field_isShowname > 0) {
                this.f60913o.W(true);
                sharedPreferences.edit().putBoolean("room_msg_show_username", true).commit();
            } else {
                this.f60913o.W(false);
                sharedPreferences.edit().putBoolean("room_msg_show_username", false).commit();
            }
        }
        ((com.tencent.mm.ui.base.preference.h0) this.f60907f).notifyDataSetChanged();
    }
}
