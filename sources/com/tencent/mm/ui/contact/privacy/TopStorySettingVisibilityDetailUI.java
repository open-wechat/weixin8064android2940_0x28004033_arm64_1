package com.tencent.mm.ui.contact.privacy;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.o3;
import com.tencent.mm.ui.contact.h5;
import com.tencent.mm.ui.contact.item.d;
import com.tencent.mm.ui.contact.item.u;
import com.tencent.mm.ui.contact.k4;
import gl.d4;
import ht4.y0;
import i05.a1;
import i05.b1;
import i05.c1;
import i05.y;
import i05.z0;
import j94.c;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import k94.i;
import nt0.b2;
import nt0.n8;
import nt0.w1;
import oq4.l;
import r53.i3;
import rg0.j1;
import tw4.a;
import wq4.k20;

@a(3)
/* loaded from: classes7.dex */
public class TopStorySettingVisibilityDetailUI extends ContactMgrUIBase {
    public List G = new ArrayList();
    public final List H = new ArrayList();
    public long I;

    /* renamed from: J, reason: collision with root package name */
    public String f194181J;
    public String K;
    public final Set L;

    public TopStorySettingVisibilityDetailUI() {
        new HashSet();
        this.f194181J = "";
        this.K = "";
        this.L = new HashSet();
    }

    @Override // com.tencent.mm.ui.contact.privacy.ContactMgrUIBase
    public y K6(k4 k4Var) {
        return new c1(this, k4Var);
    }

    @Override // com.tencent.mm.ui.contact.privacy.ContactMgrUIBase
    public void M6() {
        String strC1 = x8.c1(this.f194159e, ",");
        Intent intent = new Intent();
        intent.putExtra("titile", getString(R.string.hl7));
        intent.putExtra("list_type", 1);
        intent.putExtra("KBlockOpenImFav", true);
        intent.putExtra("show_too_many_member", false);
        intent.putExtra("without_openim", true);
        intent.putExtra("filter_type", "@all.contact.without.chatroom.without.openim");
        h5.e();
        intent.putExtra("list_attr", h5.f193826b);
        intent.putExtra("always_select_contact", strC1);
        intent.putExtra("topstory_import_type", this.I == 1 ? 1 : 2);
        l.v(this, ".ui.contact.SelectContactUI", intent, 1);
    }

    @Override // com.tencent.mm.ui.contact.privacy.ContactMgrUIBase
    public void N6() throws ClassNotFoundException {
        Intent intent = new Intent(this, (Class<?>) SelectPrivacyContactsFromRangeUI.class);
        intent.putExtra("intent_status_mgr", true);
        intent.putExtra("list_type", 16);
        intent.putExtra("titile", getResources().getString(R.string.hla));
        long j16 = this.I;
        if (j16 == 1) {
            intent.putExtra("filter_type", "@tophistory.unlike.android");
        } else if (j16 == 2) {
            intent.putExtra("filter_type", "@tophistory.black.android");
        }
        S6(intent);
        startActivityForResult(intent, 2);
    }

    @Override // com.tencent.mm.ui.contact.privacy.ContactMgrUIBase
    public void O6(Intent intent, Context context) {
        ArrayList arrayListP1;
        d3 d3VarN;
        m2.j("MicroMsg.TopStory.TopStorySettingVisibilityDetailUI", "onAddContact.", null);
        String stringExtra = intent.getStringExtra("Select_Contact");
        m2.j("MicroMsg.TopStory.TopStorySettingVisibilityDetailUI", "onAddContact %s", stringExtra);
        if (stringExtra == null || (arrayListP1 = x8.P1(stringExtra.split(","))) == null) {
            return;
        }
        String stringExtra2 = intent.getStringExtra("App_MsgId");
        j1.i();
        o3 o3VarFa = ((u1) ((i3) j1.s(i3.class))).fa();
        String strS = w1.s();
        if (x8.K0(stringExtra2) || !stringExtra2.equals("fromSns")) {
            Iterator it = arrayListP1.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (!this.f194159e.contains(str) && !strS.equals(str) && (d3VarN = o3VarFa.n(str, true)) != null && d3VarN.u2()) {
                    this.f194159e.add(str);
                }
            }
        } else {
            Iterator it5 = arrayListP1.iterator();
            while (it5.hasNext()) {
                String str2 = (String) it5.next();
                if (!this.f194159e.contains(str2) && !strS.equals(str2)) {
                    this.f194159e.add(str2);
                }
            }
        }
        m2.j("MicroMsg.TopStory.TopStorySettingVisibilityDetailUI", "onAddContact tagList = %s.", this.f194159e);
        this.A = true;
        c7();
        if (((HashSet) this.L).size() > 0) {
            this.E.a(new z0(this));
        }
    }

    @Override // com.tencent.mm.ui.contact.privacy.ContactMgrUIBase
    public boolean P6(AdapterView adapterView, View view, int i16, long j16) {
        return false;
    }

    @Override // com.tencent.mm.ui.contact.privacy.ContactMgrUIBase
    public void Q6(AdapterView adapterView, View view, int i16, long j16) {
        d item = this.f194162h.getItem(i16);
        if (item == null || !(item instanceof u)) {
            return;
        }
        String str = ((u) item).f193896y;
        Intent intent = new Intent();
        intent.putExtra("Contact_User", str);
        l.j(this, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
    }

    @Override // com.tencent.mm.ui.contact.privacy.ContactMgrUIBase
    public void R6(Intent intent, Context context) {
        String stringExtra = intent.getStringExtra("Select_Contact");
        m2.j("MicroMsg.TopStory.TopStorySettingVisibilityDetailUI", "onRemoveContact %s", stringExtra);
        ArrayList arrayListP1 = x8.P1(stringExtra.split(","));
        if (arrayListP1 == null) {
            return;
        }
        this.E.b(new a1(this, arrayListP1), new b1(this));
    }

    @Override // com.tencent.mm.ui.contact.privacy.ContactMgrUIBase
    public void Z6() {
        y yVar = this.f194162h;
        if (yVar == null || yVar.u() <= 0) {
            setMMTitle(this.f194181J);
            return;
        }
        setMMTitle(this.f194181J + "(" + this.f194162h.u() + ")");
    }

    public final void a7(i iVar, boolean z16) {
        m2.j("MicroMsg.TopStory.TopStorySettingVisibilityDetailUI", "updateDataBaseFailContactStatus", null);
        if (iVar == null || iVar.f287864g == null || iVar.f287865h == null) {
            m2.j("MicroMsg.TopStory.TopStorySettingVisibilityDetailUI", "updateDataBaseFailContactStatus\uff0c netScene is null.", null);
            return;
        }
        for (int i16 = 0; i16 < iVar.f287864g.size(); i16++) {
            String str = (String) iVar.f287864g.get(i16);
            if (!x8.K0(str)) {
                m2.j("MicroMsg.TopStory.TopStorySettingVisibilityDetailUI", "updateDataBaseFailContactStatus\uff0csnsTagId is %s,  name is %s, .", Long.valueOf(this.I), str);
                long j16 = this.I;
                if (j16 == 1) {
                    if (((Integer) iVar.f287865h.get(i16)).intValue() == 3) {
                        this.f194159e.remove(str);
                        ((ArrayList) this.G).remove(str);
                    } else if (((Integer) iVar.f287865h.get(i16)).intValue() == 4) {
                        this.f194159e.add(str);
                        ((ArrayList) this.G).add(str);
                    }
                } else if (j16 == 2) {
                    if (((Integer) iVar.f287865h.get(i16)).intValue() == 1) {
                        this.f194159e.remove(str);
                        ((ArrayList) this.G).remove(str);
                    } else if (((Integer) iVar.f287865h.get(i16)).intValue() == 2) {
                        this.f194159e.add(str);
                        ((ArrayList) this.G).add(str);
                    }
                }
            }
        }
        b7();
        X6();
        if (z16) {
            T6();
        }
        m2.j("MicroMsg.TopStory.TopStorySettingVisibilityDetailUI", "updateDataBaseFailContactStatus, snsTamd5gName: %s, tagList: %s, origList : %s.", this.K, this.f194159e, this.G);
    }

    public final void b7() {
        this.K = this.f194181J + " " + x8.c1(this.f194159e, ",");
        if (this.I == 1) {
            c.b().f278691e.clear();
            c.b().f278691e.addAll(this.f194159e);
            c.b().d();
        } else {
            c.b().f278690d.clear();
            c.b().f278690d.addAll(this.f194159e);
            c.b().c();
        }
    }

    public void c7() {
        String str = this.f194181J + " " + x8.c1(this.f194159e, ",");
        m2.j("MicroMsg.TopStory.TopStorySettingVisibilityDetailUI", "writeNow newMd5 = %s, md5 = %s, origList = %s.", str, this.K, this.G);
        if (!str.equals(this.K) || this.I == 0) {
            b7();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (String str2 : this.f194159e) {
                if (!((ArrayList) this.G).contains(str2)) {
                    arrayList.add(str2);
                    if (this.I == 1) {
                        arrayList2.add(3);
                    } else {
                        arrayList2.add(1);
                    }
                }
            }
            Iterator it = ((ArrayList) this.G).iterator();
            while (it.hasNext()) {
                String str3 = (String) it.next();
                if (!this.f194159e.contains(str3)) {
                    arrayList.add(str3);
                    if (this.I == 1) {
                        arrayList2.add(4);
                    } else {
                        arrayList2.add(2);
                    }
                }
            }
            Set set = this.L;
            ((HashSet) set).clear();
            int i16 = 0;
            while (i16 < arrayList.size()) {
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                for (int i17 = 0; i16 < arrayList.size() && i17 < 50; i17++) {
                    arrayList3.add((String) arrayList.get(i16));
                    arrayList4.add((Integer) arrayList2.get(i16));
                    i16++;
                }
                ((HashSet) set).add(new i(arrayList3, arrayList4));
            }
            m2.j("MicroMsg.TopStory.TopStorySettingVisibilityDetailUI", "batch doNetscene, size: %s", Integer.valueOf(((HashSet) set).size()));
            ((ArrayList) this.G).clear();
            ((ArrayList) this.G).addAll(this.f194159e);
            if (((HashSet) set).size() == 0) {
                this.E.c();
                return;
            }
            Iterator it5 = ((HashSet) set).iterator();
            while (it5.hasNext()) {
                j1.n().f345592b.g((i) it5.next());
            }
        }
    }

    @Override // com.tencent.mm.ui.contact.privacy.ContactMgrUIBase, ht4.x0
    public void g(int i16, y0 y0Var, Object obj) {
        m2.j("MicroMsg.TopStory.TopStorySettingVisibilityDetailUI", "onNotifyChange, event: %s, stg: %s, obj: %s.", Integer.valueOf(i16), y0Var, obj);
        if (i16 == 4) {
            X6();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        getIntent().getIntExtra("k_sns_from_settings_about_sns", 0);
        setBackBtn(new i05.y0(this));
    }

    @Override // com.tencent.mm.ui.contact.privacy.ContactMgrUIBase, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.I = getIntent().getIntExtra("k_topstory_type", 0);
        super.onCreate(bundle);
        if (this.I == 1) {
            this.f194181J = getString(R.string.hlk);
        } else {
            this.f194181J = getString(R.string.hl9);
        }
        m2.j("MicroMsg.TopStory.TopStorySettingVisibilityDetailUI", "initBlackList, before md5: %s, tagList: %s, origList : %s.", this.K, this.f194159e, this.G);
        String stringExtra = getIntent().getStringExtra("k_topstory_user_list");
        if (!x8.K0(stringExtra)) {
            ArrayList arrayListP1 = x8.P1(stringExtra.split(","));
            this.G = arrayListP1;
            Iterator it = arrayListP1.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (!x8.K0(str) && !this.f194159e.contains(str)) {
                    this.f194159e.add(str);
                }
            }
        }
        List list = this.H;
        ArrayList arrayList = (ArrayList) list;
        arrayList.clear();
        j1.i();
        String str2 = (String) j1.u().d().l(2, null);
        if (str2 == null) {
            str2 = "";
        }
        long j16 = this.I;
        if (j16 == 1) {
            Cursor cursorX = ((o3) n8.b().r()).x("@tophistory.unlike.android", "", null);
            while (cursorX.moveToNext()) {
                arrayList.add(cursorX.getString(cursorX.getColumnIndex(d4.COL_USERNAME)));
            }
            cursorX.close();
            m2.j("MicroMsg.TopStory.TopStorySettingVisibilityDetailUI", "initBlackList, localContactTagList: %s.", list);
            for (int i16 = 0; i16 < arrayList.size(); i16++) {
                String str3 = (String) arrayList.get(i16);
                if (!x8.K0(str3) && !this.f194159e.contains(str3)) {
                    b2.A0(((o3) n8.b().r()).n(str3, true));
                    m2.j("MicroMsg.TopStory.TopStorySettingVisibilityDetailUI", "initBlackList tag no container db tagName: %s", str3);
                }
            }
            for (int i17 = 0; i17 < this.f194159e.size(); i17++) {
                String str4 = (String) this.f194159e.get(i17);
                if (!x8.K0(str4)) {
                    b2.s0(((o3) n8.b().r()).n(str4, true));
                    m2.j("MicroMsg.TopStory.TopStorySettingVisibilityDetailUI", "initBlackList db no container tag tagName: %s", str4);
                }
            }
            if (this.f194159e.contains(str2)) {
                this.f194159e.remove(str2);
                b2.A0(((o3) n8.b().r()).n(str2, true));
            }
        } else if (j16 == 2) {
            Cursor cursorX2 = ((o3) n8.b().r()).x("@tophistory.black.android", "", null);
            while (cursorX2.moveToNext()) {
                arrayList.add(cursorX2.getString(cursorX2.getColumnIndex(d4.COL_USERNAME)));
            }
            cursorX2.close();
            m2.j("MicroMsg.TopStory.TopStorySettingVisibilityDetailUI", "initBlackList, localContactTagList: %s.", list);
            for (int i18 = 0; i18 < arrayList.size(); i18++) {
                String str5 = (String) arrayList.get(i18);
                if (!x8.K0(str5) && !this.f194159e.contains(str5)) {
                    b2.z0(((o3) n8.b().r()).n(str5, true));
                }
            }
            for (int i19 = 0; i19 < this.f194159e.size(); i19++) {
                String str6 = (String) this.f194159e.get(i19);
                if (!x8.K0(str6)) {
                    b2.r0(((o3) n8.b().r()).n(str6, true));
                }
            }
            if (this.f194159e.contains(str2)) {
                this.f194159e.remove(str2);
                b2.z0(((o3) n8.b().r()).n(str2, true));
            }
        }
        m2.j("MicroMsg.TopStory.TopStorySettingVisibilityDetailUI", "initBlackList, after md5: %s, tagList: %s, origList : %s.", this.K, this.f194159e, this.G);
        initView();
        j1.d().a(2859, this);
        enableOptionMenu(false);
        this.K = this.f194181J + " " + x8.c1(this.f194159e, ",");
        if (this.I == 1) {
            this.f194171t = getString(R.string.hli);
        } else {
            this.f194171t = getString(R.string.hlj);
        }
        W6();
    }

    @Override // com.tencent.mm.ui.contact.privacy.ContactMgrUIBase, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        j1.d().s(2859, this);
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.contact.privacy.ContactMgrUIBase, com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        int i18;
        super.onSceneEnd(i16, i17, str, n1Var);
        if (n1Var instanceof i) {
            i iVar = (i) n1Var;
            boolean z16 = i16 == 0 && i17 == 0;
            if (z16 && (i18 = ((k20) iVar.f287863f.f66621b.f66604a).BaseResponse.f403044d) != 0) {
                m2.j("MicroMsg.TopStory.TopStorySettingVisibilityDetailUI", "onSceneEnd ret:%s", Integer.valueOf(i18));
                z16 = false;
            }
            m2.j("MicroMsg.TopStory.TopStorySettingVisibilityDetailUI", "onSceneEnd succ:%s", Boolean.valueOf(z16));
            Set set = this.L;
            if (!z16) {
                int i19 = iVar.f287866i + 1;
                iVar.f287866i = i19;
                m2.j("MicroMsg.TopStory.TopStorySettingVisibilityDetailUI", "onSceneEnd, netScene.retryTimes: %s.", Integer.valueOf(i19));
                if (iVar.f287866i < 2) {
                    i iVar2 = new i(iVar);
                    j1.n().f345592b.g(iVar2);
                    ((HashSet) set).add(iVar2);
                } else {
                    a7(iVar, true);
                    m2.j("MicroMsg.TopStory.TopStorySettingVisibilityDetailUI", "onSceneEnd, isAddingContact: %s, isRemovingContact: %s.", Boolean.valueOf(this.A), Boolean.valueOf(this.B));
                }
            }
            HashSet hashSet = (HashSet) set;
            if (hashSet.contains(n1Var)) {
                hashSet.remove(n1Var);
                m2.j("MicroMsg.TopStory.TopStorySettingVisibilityDetailUI", "onSceneEnd netSceneSet remove, size:%s", Integer.valueOf(hashSet.size()));
                if (z16) {
                    m2.j("MicroMsg.TopStory.TopStorySettingVisibilityDetailUI", "updateDataBaseSuccessContactStatus", null);
                    for (int i26 = 0; i26 < iVar.f287864g.size(); i26++) {
                        String str2 = (String) iVar.f287864g.get(i26);
                        if (!x8.K0(str2)) {
                            m2.j("MicroMsg.TopStory.TopStorySettingVisibilityDetailUI", "updateDataBaseSuccessContactStatus\uff0csnsTagId is %s,  name is %s, .", Long.valueOf(this.I), str2);
                            long j16 = this.I;
                            if (j16 == 1) {
                                d3 d3VarN = ((o3) n8.b().r()).n(str2, true);
                                if (((Integer) iVar.f287865h.get(i26)).intValue() == 3) {
                                    b2.s0(d3VarN);
                                } else if (((Integer) iVar.f287865h.get(i26)).intValue() == 4) {
                                    b2.A0(d3VarN);
                                }
                            } else if (j16 == 2) {
                                d3 d3VarN2 = ((o3) n8.b().r()).n(str2, true);
                                if (((Integer) iVar.f287865h.get(i26)).intValue() == 1) {
                                    b2.r0(d3VarN2);
                                } else if (((Integer) iVar.f287865h.get(i26)).intValue() == 2) {
                                    b2.z0(d3VarN2);
                                }
                            }
                        }
                    }
                    X6();
                    m2.j("MicroMsg.TopStory.TopStorySettingVisibilityDetailUI", "updateDataBaseFailContactStatus, snsTamd5gName: %s, tagList: %s, origList : %s.", this.K, this.f194159e, this.G);
                }
                if (hashSet.isEmpty()) {
                    m2.j("MicroMsg.TopStory.TopStorySettingVisibilityDetailUI", " onSceneEnd, isEmpty, isAddingContact: %s, isRemovingContact: %s, succ : %s.", Boolean.valueOf(this.A), Boolean.valueOf(this.B), Boolean.valueOf(z16));
                    this.E.c();
                    this.B = false;
                    this.A = false;
                    if (z16) {
                        U6();
                    }
                }
            }
        }
    }
}
