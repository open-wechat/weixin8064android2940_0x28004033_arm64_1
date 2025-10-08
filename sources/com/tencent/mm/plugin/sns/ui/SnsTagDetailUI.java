package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.applet.ContactListExpandPreference;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.PreferenceTitleCategory;
import com.tencent.mm.ui.contact.ModRemarkNameUI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes7.dex */
public class SnsTagDetailUI extends MMPreference implements com.tencent.mm.modelbase.u0, ht4.x0 {

    /* renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ int f157655r = 0;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.ui.base.preference.r f157657f;

    /* renamed from: g, reason: collision with root package name */
    public ContactListExpandPreference f157658g;

    /* renamed from: i, reason: collision with root package name */
    public long f157660i;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.r3 f157656e = null;

    /* renamed from: h, reason: collision with root package name */
    public List f157659h = new ArrayList();

    /* renamed from: m, reason: collision with root package name */
    public String f157661m = "";

    /* renamed from: n, reason: collision with root package name */
    public String f157662n = "";

    /* renamed from: o, reason: collision with root package name */
    public boolean f157663o = false;

    /* renamed from: p, reason: collision with root package name */
    public int f157664p = 0;

    /* renamed from: q, reason: collision with root package name */
    public final xp4.c2 f157665q = new gp(this);

    public void M6(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("__onCreate", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI");
        rg0.j1.i();
        rg0.j1.n().f345592b.a(com.tencent.mm.plugin.appbrand.jsapi.audio.a0.CTRL_INDEX, this);
        rg0.j1.i();
        rg0.j1.n().f345592b.a(291, this);
        rg0.j1.i();
        rg0.j1.n().f345592b.a(292, this);
        rg0.j1.i();
        rg0.j1.n().f345592b.a(com.tencent.mm.plugin.appbrand.jsapi.audio.c0.CTRL_INDEX, this);
        rg0.j1.i();
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().a(this);
        if (((ArrayList) com.tencent.mm.plugin.sns.model.l4.Mc().G0()).size() == 0) {
            rg0.j1.i();
            rg0.j1.n().f345592b.g(new com.tencent.mm.plugin.sns.model.d3(1));
            this.f157663o = true;
        }
        SnsMethodCalculate.markEndTimeMs("__onCreate", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI");
    }

    public void N6() {
        SnsMethodCalculate.markStartTimeMs("__onDestroy", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI");
        rg0.j1.i();
        rg0.j1.n().f345592b.s(com.tencent.mm.plugin.appbrand.jsapi.audio.a0.CTRL_INDEX, this);
        rg0.j1.i();
        rg0.j1.n().f345592b.s(291, this);
        rg0.j1.i();
        rg0.j1.n().f345592b.s(292, this);
        rg0.j1.i();
        rg0.j1.n().f345592b.s(com.tencent.mm.plugin.appbrand.jsapi.audio.c0.CTRL_INDEX, this);
        rg0.j1.i();
        if (rg0.j1.b().m()) {
            rg0.j1.i();
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().e(this);
        }
        SnsMethodCalculate.markEndTimeMs("__onDestroy", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI");
    }

    public void O6() {
        SnsMethodCalculate.markStartTimeMs("dealBack", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI");
        if ((this.f157661m + " " + com.tencent.mm.sdk.platformtools.x8.c1(this.f157659h, ",")).equals(this.f157662n) && this.f157660i != 0) {
            finish();
            SnsMethodCalculate.markEndTimeMs("dealBack", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI");
        } else {
            if (com.tencent.mm.plugin.sns.model.l4.Mc().e1(this.f157660i, this.f157661m)) {
                tw4.e1.r(this, getString(R.string.jfg, this.f157661m), getString(R.string.f46545yv));
                SnsMethodCalculate.markEndTimeMs("dealBack", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI");
                return;
            }
            com.tencent.mm.plugin.sns.model.e3 e3Var = new com.tencent.mm.plugin.sns.model.e3(3, this.f157660i, this.f157661m, this.f157659h.size(), this.f157659h, this.f157664p);
            rg0.j1.i();
            rg0.j1.n().f345592b.g(e3Var);
            this.f157656e = tw4.e1.P(this, getString(R.string.f46545yv), getString(R.string.jfx), true, true, new fp(this, e3Var));
            SnsMethodCalculate.markEndTimeMs("dealBack", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI");
        }
    }

    public void P6(String str) {
        ContactListExpandPreference contactListExpandPreference;
        SnsMethodCalculate.markStartTimeMs("dealDelChatRoomMember", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI");
        if (str == null || str.equals("")) {
            SnsMethodCalculate.markEndTimeMs("dealDelChatRoomMember", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI");
            return;
        }
        this.f157659h.remove(str);
        ContactListExpandPreference contactListExpandPreference2 = this.f157658g;
        if (contactListExpandPreference2 != null) {
            contactListExpandPreference2.Z(this.f157659h);
            this.f157658g.E();
        }
        if (this.f157659h.size() != 0 || (contactListExpandPreference = this.f157658g) == null) {
            ContactListExpandPreference contactListExpandPreference3 = this.f157658g;
            if (contactListExpandPreference3 != null) {
                contactListExpandPreference3.a0(true);
                contactListExpandPreference3.b0(true);
            }
        } else {
            contactListExpandPreference.V();
            ContactListExpandPreference contactListExpandPreference4 = this.f157658g;
            contactListExpandPreference4.a0(true);
            contactListExpandPreference4.b0(false);
            ((com.tencent.mm.ui.base.preference.h0) this.f157657f).notifyDataSetChanged();
        }
        U6();
        SnsMethodCalculate.markEndTimeMs("dealDelChatRoomMember", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI");
    }

    public void Q6(List list) {
        SnsMethodCalculate.markStartTimeMs("dealOnAddContact", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI");
        com.tencent.mm.storage.h7 h7VarTa = com.tencent.mm.plugin.sns.model.l4.Ta();
        String strS = nt0.w1.s();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!this.f157659h.contains(str) && ((com.tencent.mm.storage.o3) h7VarTa).n(str, true) != null && ((com.tencent.mm.storage.o3) h7VarTa).n(str, true).u2() && !strS.equals(str)) {
                this.f157659h.add(str);
            }
        }
        ContactListExpandPreference contactListExpandPreference = this.f157658g;
        if (contactListExpandPreference != null) {
            contactListExpandPreference.Z(this.f157659h);
            this.f157658g.E();
        }
        if (this.f157659h.size() > 0) {
            ContactListExpandPreference contactListExpandPreference2 = this.f157658g;
            contactListExpandPreference2.a0(true);
            contactListExpandPreference2.b0(true);
        } else {
            ContactListExpandPreference contactListExpandPreference3 = this.f157658g;
            contactListExpandPreference3.a0(true);
            contactListExpandPreference3.b0(false);
        }
        U6();
        SnsMethodCalculate.markEndTimeMs("dealOnAddContact", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI");
    }

    public void R6() {
        SnsMethodCalculate.markStartTimeMs("deleteTag", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI");
        if (this.f157660i != 0) {
            rg0.j1.i();
            rg0.j1.n().f345592b.g(new com.tencent.mm.plugin.sns.model.f3(3, this.f157660i, this.f157661m));
        }
        this.f157656e = tw4.e1.P(this, getString(R.string.f46545yv), getString(R.string.jfx), true, true, new zo(this));
        SnsMethodCalculate.markEndTimeMs("deleteTag", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI");
    }

    public List S6() {
        SnsMethodCalculate.markStartTimeMs("getListUserName", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI");
        List linkedList = new LinkedList();
        com.tencent.mm.plugin.sns.storage.l2 l2VarO0 = com.tencent.mm.plugin.sns.model.l4.Mc().O0(this.f157660i);
        String str = l2VarO0.field_memberList;
        if (str != null && !str.equals("")) {
            linkedList = com.tencent.mm.sdk.platformtools.x8.P1(l2VarO0.field_memberList.split(","));
        }
        SnsMethodCalculate.markEndTimeMs("getListUserName", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI");
        return linkedList;
    }

    public final void T6() {
        SnsMethodCalculate.markStartTimeMs("updateTagName", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI");
        Preference preferenceH = ((com.tencent.mm.ui.base.preference.h0) this.f157657f).h("settings_tag_name");
        if (preferenceH != null) {
            if (this.f157661m.length() > 20) {
                this.f157661m = this.f157661m.substring(0, 20);
            }
            preferenceH.P(this.f157661m);
            ((com.tencent.mm.ui.base.preference.h0) this.f157657f).notifyDataSetChanged();
        }
        SnsMethodCalculate.markEndTimeMs("updateTagName", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI");
    }

    public void U6() {
        SnsMethodCalculate.markStartTimeMs("updateTitle", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI");
        setMMTitle(this.f157661m + "(" + this.f157659h.size() + ")");
        SnsMethodCalculate.markEndTimeMs("updateTitle", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI");
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        SnsMethodCalculate.markStartTimeMs("dispatchKeyEvent", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI");
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 0) {
            boolean zDispatchKeyEvent = super.dispatchKeyEvent(keyEvent);
            SnsMethodCalculate.markEndTimeMs("dispatchKeyEvent", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI");
            return zDispatchKeyEvent;
        }
        if (!(this.f157661m + " " + com.tencent.mm.sdk.platformtools.x8.c1(this.f157659h, ",")).equals(this.f157662n) || this.f157660i == 0) {
            tw4.e1.n(this, R.string.jff, R.string.f46545yv, new ep(this), null);
        } else {
            finish();
        }
        SnsMethodCalculate.markEndTimeMs("dispatchKeyEvent", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI");
        return true;
    }

    @Override // ht4.x0
    public void g(int i16, ht4.y0 y0Var, Object obj) {
        SnsMethodCalculate.markStartTimeMs("onNotifyChange", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI");
        SnsMethodCalculate.markEndTimeMs("onNotifyChange", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI");
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        SnsMethodCalculate.markStartTimeMs("getResourceId", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI");
        SnsMethodCalculate.markEndTimeMs("getResourceId", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI");
        return R.xml.f50481cs;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        SnsMethodCalculate.markStartTimeMs("initView", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI");
        this.f157657f = getPreferenceScreen();
        SnsMethodCalculate.markStartTimeMs("__initView", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI");
        ContactListExpandPreference contactListExpandPreference = (ContactListExpandPreference) ((com.tencent.mm.ui.base.preference.h0) this.f157657f).h("roominfo_contact_anchor");
        this.f157658g = contactListExpandPreference;
        if (contactListExpandPreference != null) {
            contactListExpandPreference.Y(this.f157657f, contactListExpandPreference.f186190q);
            ContactListExpandPreference contactListExpandPreference2 = this.f157658g;
            contactListExpandPreference2.a0(true);
            contactListExpandPreference2.b0(true);
            this.f157658g.X(this.f157659h);
            ContactListExpandPreference contactListExpandPreference3 = this.f157658g;
            ap apVar = new ap(this);
            zw.f fVar = contactListExpandPreference3.L;
            if (fVar != null) {
                ((xp4.t1) fVar).f426120g = apVar;
            }
            contactListExpandPreference3.f0(this.f157665q);
        }
        if (s44.r1.f()) {
            PreferenceTitleCategory preferenceTitleCategory = (PreferenceTitleCategory) ((com.tencent.mm.ui.base.preference.h0) this.f157657f).h("outside");
            if (preferenceTitleCategory != null) {
                preferenceTitleCategory.R(R.string.jfp);
            }
            PreferenceTitleCategory preferenceTitleCategory2 = (PreferenceTitleCategory) ((com.tencent.mm.ui.base.preference.h0) this.f157657f).h("black");
            if (preferenceTitleCategory2 != null) {
                preferenceTitleCategory2.R(R.string.jfn);
            }
        }
        SnsMethodCalculate.markEndTimeMs("__initView", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI");
        getIntent().getIntExtra("k_sns_from_settings_about_sns", 0);
        setBackBtn(new cp(this));
        addTextOptionMenu(0, getString(R.string.f46412v5), new dp(this), null, com.tencent.mm.ui.xa.GREEN);
        SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI");
        super.onActivityResult(i16, i17, intent);
        if (i17 != -1) {
            SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI");
            return;
        }
        if (i16 != 1) {
            if (i16 != 2) {
                SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI");
                return;
            }
            String stringExtra = intent.getStringExtra("k_sns_tag_name");
            if (stringExtra != null) {
                this.f157661m = stringExtra;
            }
            U6();
        } else {
            if (intent == null) {
                SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI");
                return;
            }
            String stringExtra2 = intent.getStringExtra("Select_Contact");
            SnsMethodCalculate.markStartTimeMs("isContactExit", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI");
            String strS = nt0.w1.s();
            boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (strS == null) {
                strS = "";
            }
            if (strS.equals(stringExtra2)) {
                SnsMethodCalculate.markEndTimeMs("isContactExit", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI");
                z16 = true;
            } else {
                List list = this.f157659h;
                if (list == null) {
                    SnsMethodCalculate.markEndTimeMs("isContactExit", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI");
                    z16 = false;
                } else {
                    Iterator it = list.iterator();
                    z16 = false;
                    while (it.hasNext()) {
                        if (((String) it.next()).equals(stringExtra2)) {
                            z16 = true;
                        }
                    }
                    SnsMethodCalculate.markEndTimeMs("isContactExit", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI");
                }
            }
            if (z16) {
                tw4.e1.r(this, getString(R.string.f45813d8, 0, 0), getString(R.string.f46545yv));
                SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI");
                return;
            } else {
                ArrayList arrayListP1 = com.tencent.mm.sdk.platformtools.x8.P1(stringExtra2.split(","));
                if (arrayListP1 == null) {
                    SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI");
                    return;
                }
                Q6(arrayListP1);
            }
        }
        if (!(this.f157661m + " " + com.tencent.mm.sdk.platformtools.x8.c1(this.f157659h, ",")).equals(this.f157662n) || this.f157660i == 0) {
            enableOptionMenu(true);
        } else {
            enableOptionMenu(false);
        }
        SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI");
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI");
        super.onCreate(bundle);
        M6(bundle);
        this.f157664p = getIntent().getIntExtra("k_tag_detail_sns_block_scene", 0);
        long longExtra = getIntent().getLongExtra("k_sns_tag_id", 0L);
        this.f157660i = longExtra;
        if (longExtra == 4) {
            this.f157661m = getString(R.string.jfr);
        } else if (longExtra == 5) {
            this.f157661m = getString(R.string.jfz);
        } else {
            this.f157661m = com.tencent.mm.plugin.sns.model.l4.Mc().O0(this.f157660i).field_tagName;
        }
        if (this.f157660i == 0) {
            String stringExtra = getIntent().getStringExtra("k_sns_tag_list");
            String stringExtra2 = getIntent().getStringExtra("k_sns_tag_name");
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (stringExtra2 == null) {
                stringExtra2 = "";
            }
            this.f157661m = stringExtra2;
            com.tencent.mm.storage.h7 h7VarTa = com.tencent.mm.plugin.sns.model.l4.Ta();
            String strS = nt0.w1.s();
            ArrayList arrayListP1 = com.tencent.mm.sdk.platformtools.x8.P1(stringExtra.split(","));
            if (arrayListP1 != null) {
                Iterator it = arrayListP1.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    if (!this.f157659h.contains(str) && ((com.tencent.mm.storage.o3) h7VarTa).n(str, true).u2() && !strS.equals(str)) {
                        this.f157659h.add(str);
                    }
                }
            }
        } else {
            this.f157659h = S6();
        }
        String str2 = this.f157661m;
        if (str2 == null || str2.equals("")) {
            this.f157661m = getString(R.string.jfq);
            this.f157661m = com.tencent.mm.plugin.sns.model.s5.g(getString(R.string.jfq));
        }
        initView();
        T6();
        U6();
        if (this.f157660i < 6) {
            ((com.tencent.mm.ui.base.preference.h0) this.f157657f).w("delete_tag_name");
            ((com.tencent.mm.ui.base.preference.h0) this.f157657f).w("delete_tag_name_category");
            if (this.f157660i > 0) {
                ((com.tencent.mm.ui.base.preference.h0) this.f157657f).w("settings_tag_name");
                ((com.tencent.mm.ui.base.preference.h0) this.f157657f).w("settings_tag_name_category");
            }
        }
        long j16 = this.f157660i;
        if (j16 == 4) {
            ((com.tencent.mm.ui.base.preference.h0) this.f157657f).w("black");
            ((com.tencent.mm.ui.base.preference.h0) this.f157657f).w("group");
        } else if (j16 == 5) {
            ((com.tencent.mm.ui.base.preference.h0) this.f157657f).w("outside");
            ((com.tencent.mm.ui.base.preference.h0) this.f157657f).w("group");
        } else {
            ((com.tencent.mm.ui.base.preference.h0) this.f157657f).w("black");
            ((com.tencent.mm.ui.base.preference.h0) this.f157657f).w("outside");
        }
        if (this.f157660i == 0) {
            enableOptionMenu(true);
        } else {
            enableOptionMenu(false);
        }
        this.f157662n = this.f157661m + " " + com.tencent.mm.sdk.platformtools.x8.c1(this.f157659h, ",");
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI");
        ContactListExpandPreference contactListExpandPreference = this.f157658g;
        if (contactListExpandPreference != null) {
            contactListExpandPreference.getClass();
        }
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f157656e;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        N6();
        super.onDestroy();
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI");
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) {
        SnsMethodCalculate.markStartTimeMs("onPreferenceTreeClick", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI");
        String str = preference.f186190q;
        if (str.equals("settings_tag_name")) {
            long j16 = this.f157660i;
            if (j16 >= 6 || j16 == 0) {
                Intent intent = new Intent();
                intent.putExtra("Contact_mode_name_type", 3);
                String str2 = this.f157661m;
                boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                if (str2 == null) {
                    str2 = " ";
                }
                intent.putExtra("Contact_Nick", str2);
                ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.getClass();
                intent.setClass(this, ModRemarkNameUI.class);
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(2);
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.k(this, arrayList.toArray(), "com/tencent/mm/app/WorkerUICallbackImpl", "startRemarkUIForResult", "(Landroid/content/Intent;Landroid/app/Activity;I)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
            }
        }
        if (str.equals("delete_tag_name")) {
            tw4.e1.n(this, R.string.iiy, R.string.f46545yv, new xo(this), new yo(this));
        }
        SnsMethodCalculate.markEndTimeMs("onPreferenceTreeClick", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI");
        return false;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI");
        super.onResume();
        T6();
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI");
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        SnsMethodCalculate.markStartTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTagDetailUI", "onSceneEnd: errType = " + i16 + " errCode = " + i17 + " errMsg = " + str, null);
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f157656e;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        switch (n1Var.getType()) {
            case com.tencent.mm.plugin.appbrand.jsapi.audio.a0.CTRL_INDEX /* 290 */:
                finish();
                break;
            case 291:
                finish();
                break;
            case 292:
                if (this.f157658g != null && this.f157663o && !(this instanceof SnsBlackDetailUI)) {
                    com.tencent.mm.plugin.sns.model.d3 d3Var = (com.tencent.mm.plugin.sns.model.d3) n1Var;
                    ArrayList arrayList = new ArrayList();
                    if (!com.tencent.mm.sdk.platformtools.x8.L0(d3Var.K(this.f157660i))) {
                        for (int i18 = 0; i18 < ((LinkedList) d3Var.K(this.f157660i)).size(); i18++) {
                            String str2 = (String) ((LinkedList) d3Var.K(this.f157660i)).get(i18);
                            if (str2 != null) {
                                arrayList.add(str2);
                            }
                        }
                    }
                    this.f157662n = this.f157661m + " " + com.tencent.mm.sdk.platformtools.x8.c1(arrayList, ",");
                    new LinkedList();
                    List<String> list = this.f157659h;
                    this.f157659h = S6();
                    if (list != null) {
                        for (String str3 : list) {
                            if (!this.f157659h.contains(str3)) {
                                this.f157659h.add(str3);
                            }
                        }
                    }
                    this.f157658g.Z(this.f157659h);
                    this.f157658g.E();
                    break;
                }
                break;
        }
        SnsMethodCalculate.markEndTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI");
    }
}
