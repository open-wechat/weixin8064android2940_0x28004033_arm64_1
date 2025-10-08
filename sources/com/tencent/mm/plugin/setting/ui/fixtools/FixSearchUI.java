package com.tencent.mm.plugin.setting.ui.fixtools;

import android.content.Intent;
import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.setting.ui.setting.SettingsAboutMMHeaderPreference;
import com.tencent.mm.pluginsdk.res.downloader.checkresupdate.c0;
import com.tencent.mm.pluginsdk.res.downloader.checkresupdate.p;
import com.tencent.mm.pluginsdk.res.downloader.model.j0;
import com.tencent.mm.pluginsdk.res.downloader.model.l0;
import com.tencent.mm.sdk.platformtools.a0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.h0;
import com.tencent.mm.ui.base.preference.r;
import com.tencent.mm.ui.halfscreen.custom.SelectChatroomHalfScreenDialogFragment;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import com.tencent.mm.ui.widget.dialog.g0;
import o10.u;
import pp3.a$$a;
import pp3.b;
import pp3.c;
import pp3.d;
import pp3.e;
import q10.q;
import qw.a;
import tq4.lf;
import tw4.e1;

/* loaded from: classes9.dex */
public class FixSearchUI extends MMPreference {

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f150690i = 0;

    /* renamed from: e, reason: collision with root package name */
    public r f150691e;

    /* renamed from: f, reason: collision with root package name */
    public g0 f150692f;

    /* renamed from: g, reason: collision with root package name */
    public g0 f150693g;

    /* renamed from: h, reason: collision with root package name */
    public g0 f150694h;

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.f50410as;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f150691e = getPreferenceScreen();
        setMMTitle(R.string.fa6);
        SettingsAboutMMHeaderPreference settingsAboutMMHeaderPreference = (SettingsAboutMMHeaderPreference) ((h0) this.f150691e).h("fix_tools_micromsg_header");
        String strA = a0.a(getContext(), lf.f366626g);
        if (lf.f366630k) {
            strA = strA + " " + js4.r.b(this);
        } else {
            String str = z.f182616a;
        }
        settingsAboutMMHeaderPreference.K = strA;
        setBackBtn(new b(this));
        if (m2.k()) {
            return;
        }
        ((h0) this.f150691e).m("fix_tools_chatroom_nickname", true);
        ((h0) this.f150691e).m("fix_tools_setting_ringtone", true);
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(r rVar, Preference preference) {
        if (preference.f186190q.equals("fix_tools_fts")) {
            g0 g0VarG = this.f150692f;
            if (g0VarG == null) {
                g0VarG = e1.G(this, getString(R.string.f47972fa4), "", true, new c(this), null);
                this.f150692f = g0VarG;
            }
            g0VarG.show();
            return true;
        }
        if (preference.f186190q.equals("fix_tools_websearch")) {
            if (this.f150693g == null) {
                this.f150693g = e1.G(this, getString(R.string.fak), "", true, new d(this), null);
            }
            this.f150693g.show();
            return true;
        }
        if (preference.f186190q.equals("fix_tools_topstory")) {
            if (this.f150694h == null) {
                this.f150694h = e1.G(this, getString(R.string.fak), "", true, new e(this), null);
            }
            this.f150694h.show();
            return true;
        }
        if (preference.f186190q.equals("fix_tools_trigger_build_message")) {
            ((u) ((q) n0.c(q.class))).fa(1);
            return true;
        }
        if (preference.f186190q.equals("fix_tools_setting_ringtone")) {
            ((a) ((rw.r) n0.c(rw.r.class))).getClass();
            p.c().getClass();
            String strC = c0.c(96, 1);
            l0 l0Var = j0.f179380a;
            if (l0Var.f179387e) {
                l0Var.f179383a.e(strC);
            }
            m2.j("MicroMsg.ResDownloader.CheckResUpdateHelper", "deleteResDbRecord resType:%s subType:%s", 96, 1);
            int i16 = c4.f198366n;
            b4 b4Var = new b4(this);
            b4Var.f198353c = "\u5df2\u4fee\u590d";
            b4Var.c();
            return true;
        }
        if (!preference.f186190q.equals("fix_tools_chatroom_nickname")) {
            return false;
        }
        es2.p.d(30);
        Intent intent = new Intent();
        intent.setClassName(this, "com.tencent.mm.plugin.sns.ui.SnsSelectChatRoomUI");
        intent.putExtra("titile", getString(R.string.k0l));
        intent.putExtra("key_confirm_menu_name", getString(R.string.f46478x1));
        intent.putExtra("CONTACT_INFO_UI_SOURCE", 82);
        intent.putExtra("max_limit_num", 1);
        j15.c cVar = new j15.c();
        cVar.f276078a.f276079a = this;
        cVar.d(intent);
        cVar.a("com.tencent.mm.plugin.sns.ui.SnsSelectChatRoomUI");
        cVar.b(SelectChatroomHalfScreenDialogFragment.class);
        cVar.h(new a$$a());
        return false;
    }
}
