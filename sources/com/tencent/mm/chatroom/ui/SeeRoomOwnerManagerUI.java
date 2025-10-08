package com.tencent.mm.chatroom.ui;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.SetLocalQQMobileEvent;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.NormalIconPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.PreferenceTitleCategory;
import dl.au;

/* loaded from: classes.dex */
public class SeeRoomOwnerManagerUI extends MMPreference {

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.storage.e2 f61014e;

    /* renamed from: f, reason: collision with root package name */
    public String f61015f;

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.f50441bo;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.f48681i52);
        setBackBtn(new u9(this));
        this.f61015f = getIntent().getStringExtra("RoomInfo_Id");
        com.tencent.mm.storage.f2 f2VarA = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a();
        String str = this.f61015f;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str == null) {
            str = "";
        }
        com.tencent.mm.storage.e2 e2VarG0 = f2VarA.G0(str);
        this.f61014e = e2VarG0;
        if (e2VarG0 != null) {
            PreferenceTitleCategory preferenceTitleCategory = new PreferenceTitleCategory(getContext(), null);
            preferenceTitleCategory.R(R.string.f48697i72);
            ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).d(preferenceTitleCategory, -1);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SeeRoomOwnerManagerUI", "[onCreate] owner:%s", this.f61014e.field_roomowner);
            com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(this.f61014e.field_roomowner, true);
            v9 v9Var = new v9(this, getContext(), d3VarN);
            v9Var.J(d3VarN.h1());
            v9Var.s().putString(gl.d4.COL_USERNAME, d3VarN.h1());
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            AppCompatActivity context = getContext();
            String strL2 = d3VarN.l2();
            ((w90.e) xVar).getClass();
            v9Var.S(com.tencent.mm.pluginsdk.ui.span.a0.i(context, strL2));
            ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).d(v9Var, -1);
            PreferenceTitleCategory preferenceTitleCategory2 = new PreferenceTitleCategory(getContext(), null);
            preferenceTitleCategory2.R(R.string.i58);
            boolean z17 = false;
            for (String str2 : this.f61014e.J0()) {
                if (this.f61014e.O0(str2)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SeeRoomOwnerManagerUI", "[resetData] Room Manager:%s", str2);
                    if (!z17) {
                        ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).d(preferenceTitleCategory2, -1);
                        z17 = true;
                    }
                    com.tencent.mm.storage.d3 d3VarN2 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str2, true);
                    w9 w9Var = new w9(this, getContext(), d3VarN2);
                    w9Var.J(str2);
                    w9Var.s().putString(gl.d4.COL_USERNAME, d3VarN2.h1());
                    x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
                    AppCompatActivity context2 = getContext();
                    String strL22 = d3VarN2.l2();
                    ((w90.e) xVar2).getClass();
                    w9Var.S(com.tencent.mm.pluginsdk.ui.span.a0.i(context2, strL22));
                    ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).d(w9Var, -1);
                }
            }
            ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).notifyDataSetChanged();
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) {
        com.tencent.mm.storage.v9 v9VarG0;
        if (!(preference instanceof NormalIconPreference)) {
            return false;
        }
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(preference.s().getString(gl.d4.COL_USERNAME), true);
        String strH1 = d3VarN.h1();
        String strL2 = d3VarN.l2();
        String strS0 = d3VarN.S0();
        if (com.tencent.mm.sdk.platformtools.x8.K0(strL2) && (v9VarG0 = ((com.tencent.mm.storage.x9) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ra()).G0(strH1)) != null && !com.tencent.mm.sdk.platformtools.x8.K0(v9VarG0.field_encryptUsername)) {
            strL2 = v9VarG0.field_conRemark;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(strH1)) {
            return false;
        }
        Intent intent = new Intent();
        intent.putExtra("Contact_User", strH1);
        intent.putExtra("Contact_RemarkName", strL2);
        com.tencent.mm.storage.e2 e2Var = this.f61014e;
        if (e2Var != null) {
            intent.putExtra("Contact_RoomNickname", e2Var.I0(strH1));
        }
        intent.putExtra("Contact_Nick", strS0);
        intent.putExtra("Contact_RoomMember", true);
        intent.putExtra("room_name", this.f61015f);
        com.tencent.mm.storage.d3 d3VarN2 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(strH1, true);
        if (d3VarN2 != null && ((int) d3VarN2.f61774x2) > 0 && d3VarN2.u2()) {
            SetLocalQQMobileEvent setLocalQQMobileEvent = new SetLocalQQMobileEvent();
            au auVar = setLocalQQMobileEvent.f52108g;
            auVar.f212339a = intent;
            auVar.f212340b = strH1;
            setLocalQQMobileEvent.e();
        }
        if (d3VarN2 != null && d3VarN2.o2()) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(10298, d3VarN2.h1() + ",14");
        }
        intent.putExtra("Contact_Scene", 96);
        intent.putExtra("Is_RoomOwner", true);
        intent.putExtra("Contact_ChatRoomId", this.f61015f);
        oq4.l.j(this, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
        return false;
    }
}
