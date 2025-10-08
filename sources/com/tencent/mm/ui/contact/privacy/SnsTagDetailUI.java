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
import com.tencent.mm.plugin.appbrand.jsapi.audio.a0;
import com.tencent.mm.plugin.appbrand.jsapi.audio.c0;
import com.tencent.mm.plugin.sns.model.e3;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.model.s5;
import com.tencent.mm.plugin.sns.storage.l2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.h7;
import com.tencent.mm.storage.o3;
import com.tencent.mm.ui.contact.AddressUI;
import com.tencent.mm.ui.contact.h5;
import com.tencent.mm.ui.contact.item.d;
import com.tencent.mm.ui.contact.item.u;
import com.tencent.mm.ui.contact.k4;
import com.tencent.mm.ui.widget.dialog.r3;
import gl.d4;
import ht4.y0;
import i05.h0;
import i05.i0;
import i05.j0;
import i05.r0;
import i05.s0;
import i05.t0;
import i05.y;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import nt0.b2;
import nt0.n8;
import nt0.w1;
import oq4.l;
import qp4.c;
import rg0.j1;
import tw4.e1;

/* loaded from: classes7.dex */
public class SnsTagDetailUI extends ContactMgrUIBase {
    public static final /* synthetic */ int L = 0;
    public long H;
    public final List G = new ArrayList();
    public String I = "";

    /* renamed from: J, reason: collision with root package name */
    public String f194180J = "";
    public int K = 0;

    @Override // com.tencent.mm.ui.contact.privacy.ContactMgrUIBase
    public y K6(k4 k4Var) {
        return new t0(this, k4Var);
    }

    @Override // com.tencent.mm.ui.contact.privacy.ContactMgrUIBase
    public void M6() {
        String strC1 = x8.c1(this.f194159e, ",");
        Intent intent = new Intent();
        intent.putExtra("titile", getString(R.string.hl7));
        intent.putExtra("list_type", 1);
        intent.putExtra("KBlockOpenImFav", true);
        h5.e();
        intent.putExtra("list_attr", h5.f193826b);
        intent.putExtra("always_select_contact", strC1);
        intent.putExtra("without_openim", true);
        intent.putExtra("show_too_many_member", false);
        intent.putExtra("filter_type", "@all.contact.without.chatroom.without.openim");
        l.v(this, ".ui.contact.SelectContactUI", intent, 1);
    }

    @Override // com.tencent.mm.ui.contact.privacy.ContactMgrUIBase
    public void N6() throws ClassNotFoundException {
        Intent intent = new Intent(this, (Class<?>) SelectPrivacyContactsFromRangeUI.class);
        intent.putExtra("intent_status_mgr", true);
        intent.putExtra("list_type", 16);
        long j16 = this.H;
        if (j16 == 4) {
            intent.putExtra("filter_type", "@sns.black.android");
        } else if (j16 == 5) {
            intent.putExtra("filter_type", "@sns.unlike.android");
        }
        S6(intent);
        intent.putExtra("titile", getResources().getString(R.string.hla));
        startActivityForResult(intent, 2);
    }

    @Override // com.tencent.mm.ui.contact.privacy.ContactMgrUIBase
    public void O6(Intent intent, Context context) {
        long j16 = this.H;
        if (j16 == 4) {
            d7(true, intent);
        } else if (j16 == 5) {
            c7(true, intent);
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
        y yVar = this.f194162h;
        if (yVar.f194114f) {
            LinkedList linkedList = (LinkedList) yVar.f266069r;
            if (linkedList.contains(str)) {
                linkedList.remove(str);
            } else {
                linkedList.add(str);
            }
            yVar.notifyDataSetChanged();
            if (((LinkedList) this.f194162h.f266069r).size() <= 0) {
                this.f194170s.setText(getString(R.string.f45854ec));
                this.f194170s.setEnabled(false);
                return;
            }
            this.f194170s.setText(getString(R.string.f45854ec) + "(" + ((LinkedList) this.f194162h.f266069r).size() + ")");
            this.f194170s.setEnabled(true);
            return;
        }
        if (d3.b4(str)) {
            Intent intent = new Intent(getContext(), (Class<?>) AddressUI.class);
            intent.putExtra("Contact_GroupFilter_Type", "@biz.contact");
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            a.d(this, arrayList.toArray(), "com/tencent/mm/ui/contact/privacy/SnsTagDetailUI", "onListViewItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList.get(0));
            a.f(this, "com/tencent/mm/ui/contact/privacy/SnsTagDetailUI", "onListViewItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return;
        }
        Intent intent2 = new Intent();
        long j17 = this.H;
        if (j17 == 4) {
            intent2.putExtra("CONTACT_INFO_UI_SOURCE", 18);
        } else if (j17 == 5) {
            intent2.putExtra("CONTACT_INFO_UI_SOURCE", 19);
        }
        intent2.putExtra("Contact_User", str);
        if (str == null || str.length() <= 0) {
            return;
        }
        l.j(getContext(), Scopes.PROFILE, ".ui.ContactInfoUI", intent2, null);
    }

    @Override // com.tencent.mm.ui.contact.privacy.ContactMgrUIBase
    public void R6(Intent intent, Context context) {
        long j16 = this.H;
        if (j16 == 4) {
            d7(false, intent);
        } else if (j16 == 5) {
            c7(false, intent);
        }
    }

    @Override // com.tencent.mm.ui.contact.privacy.ContactMgrUIBase
    public void Y6() {
        if (this.H == 4) {
            this.E.c();
            U6();
        }
    }

    @Override // com.tencent.mm.ui.contact.privacy.ContactMgrUIBase
    public void Z6() {
        y yVar = this.f194162h;
        if (yVar == null || yVar.u() <= 0) {
            setMMTitle(this.I);
            return;
        }
        setMMTitle(this.I + "(" + this.f194162h.u() + ")");
    }

    public List a7() {
        LinkedList linkedList = new LinkedList();
        if (this.H == 4) {
            new LinkedList();
            return c.b();
        }
        l2 l2VarO0 = l4.Mc().O0(this.H);
        String str = l2VarO0.field_memberList;
        return (str == null || str.equals("")) ? linkedList : x8.P1(l2VarO0.field_memberList.split(","));
    }

    public final void b7() {
        long j16 = this.H;
        List list = this.f194160f;
        List list2 = this.G;
        if (j16 == 5) {
            ((ArrayList) list2).clear();
            j1.i();
            String str = (String) j1.u().d().l(2, null);
            boolean z16 = x8.f182599a;
            if (str == null) {
                str = "";
            }
            Cursor cursorX = ((o3) n8.b().r()).x("@sns.unlike.android", "", null);
            while (cursorX.moveToNext()) {
                ((ArrayList) list2).add(cursorX.getString(cursorX.getColumnIndex(d4.COL_USERNAME)));
            }
            cursorX.close();
            m2.j("MicroMsg.SnsTagDetailUI", "initTagList before localContactTagList: %s, tagList : %s.", list2, this.f194159e);
            for (int i16 = 0; i16 < ((ArrayList) list2).size(); i16++) {
                String str2 = (String) ((ArrayList) list2).get(i16);
                if (!this.f194159e.contains(str2) && !x8.K0(str2)) {
                    b2.x0(((o3) n8.b().r()).n(str2, true));
                    m2.j("MicroMsg.SnsTagDetailUI", "initTagList tag no container db tagName: %s", str2);
                }
            }
            for (int i17 = 0; i17 < this.f194159e.size(); i17++) {
                String str3 = (String) this.f194159e.get(i17);
                if (!x8.K0(str3) && !((ArrayList) list2).contains(str3)) {
                    b2.p0(((o3) n8.b().r()).n(str3, true));
                    m2.j("MicroMsg.SnsTagDetailUI", "initTagList db no container tag tagName: %s", str3);
                }
            }
            if (this.f194159e.contains(str)) {
                this.f194159e.remove(str);
                b2.x0(((o3) n8.b().r()).n(str, true));
            }
            ((ArrayList) list).clear();
            ((ArrayList) list).addAll(this.f194159e);
        }
        m2.j("MicroMsg.SnsTagDetailUI", "initTagList after localContactTagList: %s, tagList : %s, orginTagList: %s.", list2, this.f194159e, list);
    }

    public final boolean c7(boolean z16, Intent intent) {
        ArrayList arrayListP1 = x8.P1(intent.getStringExtra("Select_Contact").split(","));
        if (arrayListP1 == null) {
            return false;
        }
        h7 h7VarTa = l4.Ta();
        String strS = w1.s();
        m2.j("MicroMsg.SnsTagDetailUI", "noSeeHimDataOp , before memBerList: %s, tagList : %s, md5: %s.", arrayListP1, this.f194159e, this.f194180J);
        if (z16) {
            Iterator it = arrayListP1.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (!x8.K0(str) && ((o3) h7VarTa).n(str, true).u2() && !strS.equals(str) && !this.f194159e.contains(str)) {
                    this.f194159e.add(str);
                }
            }
        } else {
            Iterator it5 = arrayListP1.iterator();
            while (it5.hasNext()) {
                String str2 = (String) it5.next();
                if (!x8.K0(str2) && ((o3) h7VarTa).n(str2, true).u2() && !strS.equals(str2) && this.f194159e.contains(str2)) {
                    this.f194159e.remove(str2);
                }
            }
        }
        if ((this.I + " " + x8.c1(this.f194159e, ",")).equals(this.f194180J) && this.H != 0) {
            return false;
        }
        this.f194180J = this.I + " " + x8.c1(this.f194159e, ",");
        if (z16) {
            this.A = true;
        } else {
            this.B = true;
        }
        e3 e3Var = new e3(3, this.H, this.I, this.f194159e.size(), this.f194159e, this.K);
        j1.i();
        j1.n().f345592b.g(e3Var);
        this.f194173v = e1.P(getContext(), getString(R.string.f46545yv), getString(z16 ? R.string.e_ : R.string.f45855ed), true, false, new s0(this, e3Var));
        return true;
    }

    public final boolean d7(boolean z16, Intent intent) {
        ArrayList arrayListP1 = x8.P1(intent.getStringExtra("Select_Contact").split(","));
        if (arrayListP1 == null) {
            return false;
        }
        String strS = w1.s();
        h7 h7VarTa = l4.Ta();
        if (z16) {
            Iterator it = arrayListP1.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (!x8.K0(str) && ((o3) h7VarTa).n(str, true).u2() && !strS.equals(str) && !this.f194159e.contains(str)) {
                    this.f194159e.add(str);
                }
            }
        } else {
            Iterator it5 = arrayListP1.iterator();
            while (it5.hasNext()) {
                String str2 = (String) it5.next();
                if (!x8.K0(str2) && ((o3) h7VarTa).n(str2, true).u2() && !strS.equals(str2) && this.f194159e.contains(str2)) {
                    this.f194159e.remove(str2);
                }
            }
        }
        String str3 = this.I + " " + x8.c1(this.f194159e, ",");
        if (str3.equals(this.f194180J) && this.H != 0) {
            return false;
        }
        String str4 = this.I + " " + x8.c1(this.f194159e, ",");
        this.f194180J = str4;
        m2.j("MicroMsg.SnsTagDetailUI", "noSeeHimDataOp , md5: %s, tagList : %s, newMd5: %s, add : %s, memBerList: %s..", str4, this.f194159e, str3, Boolean.valueOf(z16), arrayListP1);
        List<String> listA7 = a7();
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        for (String str5 : listA7) {
            if (!this.f194159e.contains(str5)) {
                linkedList.add(str5);
            }
        }
        for (String str6 : this.f194159e) {
            if (!listA7.contains(str6)) {
                linkedList2.add(str6);
            }
        }
        j0 j0Var = this.E;
        if (z16) {
            this.A = true;
            Context context = j0Var.f266030a;
            j0Var.f266031b = e1.P(context, context.getResources().getString(R.string.f46545yv), j0Var.f266030a.getResources().getString(R.string.e_), true, false, new h0(j0Var));
        } else {
            this.B = true;
            Context context2 = j0Var.f266030a;
            j0Var.f266031b = e1.P(context2, context2.getResources().getString(R.string.f46545yv), j0Var.f266030a.getResources().getString(R.string.f45855ed), true, false, new i0(j0Var));
        }
        Iterator it6 = linkedList.iterator();
        while (it6.hasNext()) {
            b2.j0((String) it6.next(), false);
        }
        Iterator it7 = linkedList2.iterator();
        while (it7.hasNext()) {
            b2.j0((String) it7.next(), true);
        }
        X6();
        m2.j("MicroMsg.SnsTagDetailUI", "noSeeHimDataOp  memBerList: %s, tagList : %s, md5: %s\uff0c delContact\uff1a %s, addContact: %s.", arrayListP1, this.f194159e, this.f194180J, linkedList, linkedList2);
        return true;
    }

    public final void e7() {
        m2.j("MicroMsg.SnsTagDetailUI", "revertFailData , 1, md5: %s, tagList : %s, isRemovingContact: %s, isAddingContact: %s.", this.f194180J, this.f194159e, Boolean.valueOf(this.B), Boolean.valueOf(this.A));
        if (this.B && this.A) {
            m2.j("MicroMsg.SnsTagDetailUI", "revertFailData , error happen.", null);
        }
        h7 h7VarTa = l4.Ta();
        String strS = w1.s();
        if (this.H == 5) {
            boolean z16 = this.B;
            List list = this.f194160f;
            if (z16) {
                this.B = false;
                Iterator it = ((ArrayList) list).iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    if (!x8.K0(str) && ((o3) h7VarTa).n(str, true).u2() && !strS.equals(str) && !this.f194159e.contains(str)) {
                        this.f194159e.add(str);
                    }
                }
            }
            if (this.A) {
                this.A = false;
                ArrayList arrayList = new ArrayList();
                for (String str2 : this.f194159e) {
                    if (!x8.K0(str2) && ((o3) h7VarTa).n(str2, true).u2() && !strS.equals(str2) && !((ArrayList) list).contains(str2)) {
                        arrayList.add(str2);
                    }
                }
                this.f194159e.removeAll(arrayList);
            }
            ((ArrayList) list).clear();
            ((ArrayList) list).addAll(this.f194159e);
            this.f194180J = this.I + " " + x8.c1(this.f194159e, ",");
        }
        m2.j("MicroMsg.SnsTagDetailUI", "revertFailData , 2, md5: %s, tagList : %s, isRemovingContact: %s, isAddingContact: %s.", this.f194180J, this.f194159e, Boolean.valueOf(this.B), Boolean.valueOf(this.A));
        W6();
    }

    @Override // com.tencent.mm.ui.contact.privacy.ContactMgrUIBase, ht4.x0
    public void g(int i16, y0 y0Var, Object obj) {
        m2.j("MicroMsg.SnsTagDetailUI", "onNotifyChange: event = " + i16 + " stg = " + y0Var + " obj = " + obj, null);
        if (this.H == 4 && i16 == 4) {
            X6();
        }
        if (this.H == 5 && i16 == 4) {
            X6();
        }
    }

    @Override // com.tencent.mm.ui.contact.privacy.ContactMgrUIBase, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.H = getIntent().getLongExtra("k_sns_tag_id", 0L);
        this.K = getIntent().getIntExtra("k_tag_detail_sns_block_scene", 0);
        super.onCreate(bundle);
        j1.i();
        j1.n().f345592b.a(a0.CTRL_INDEX, this);
        j1.i();
        j1.n().f345592b.a(291, this);
        j1.i();
        j1.n().f345592b.a(292, this);
        j1.i();
        j1.n().f345592b.a(c0.CTRL_INDEX, this);
        if (((ArrayList) l4.Mc().G0()).size() == 0) {
            j1.i();
            j1.n().f345592b.g(new com.tencent.mm.plugin.sns.model.d3(1));
        }
        m2.j("MicroMsg.SnsTagDetailUI", "onCreate snsTagId: %s, scene : %s.", Long.valueOf(this.H), Integer.valueOf(this.K));
        long j16 = this.H;
        if (j16 == 4) {
            this.I = getString(R.string.hlq);
        } else if (j16 == 5) {
            this.I = getString(R.string.hlp);
        } else {
            this.I = l4.Mc().O0(this.H).field_tagName;
        }
        long j17 = this.H;
        if (j17 == 4) {
            this.f194171t = getString(R.string.hlg);
        } else if (j17 == 5) {
            this.f194171t = getString(R.string.hlh);
        }
        if (this.H == 0) {
            String stringExtra = getIntent().getStringExtra("k_sns_tag_list");
            String stringExtra2 = getIntent().getStringExtra("k_sns_tag_name");
            if (stringExtra2 == null) {
                stringExtra2 = "";
            }
            this.I = stringExtra2;
            h7 h7VarTa = l4.Ta();
            String strS = w1.s();
            ArrayList arrayListP1 = x8.P1(stringExtra.split(","));
            if (arrayListP1 != null) {
                Iterator it = arrayListP1.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    if (!x8.K0(str) && !this.f194159e.contains(str) && ((o3) h7VarTa).n(str, true).u2() && !strS.equals(str)) {
                        this.f194159e.add(str);
                    }
                }
            }
        } else {
            this.f194159e = a7();
        }
        b7();
        String str2 = this.I;
        if (str2 == null || str2.equals("")) {
            this.I = getString(R.string.jfq);
            this.I = s5.g(getString(R.string.jfq));
        }
        setBackBtn(new r0(this));
        if (this.H == 0) {
            enableOptionMenu(true);
        } else {
            enableOptionMenu(false);
        }
        this.f194180J = this.I + " " + x8.c1(this.f194159e, ",");
        W6();
    }

    @Override // com.tencent.mm.ui.contact.privacy.ContactMgrUIBase, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        r3 r3Var = this.f194173v;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        this.E.c();
        j1.i();
        j1.n().f345592b.s(a0.CTRL_INDEX, this);
        j1.i();
        j1.n().f345592b.s(291, this);
        j1.i();
        j1.n().f345592b.s(292, this);
        j1.i();
        j1.n().f345592b.s(c0.CTRL_INDEX, this);
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // com.tencent.mm.ui.contact.privacy.ContactMgrUIBase, com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        super.onSceneEnd(i16, i17, str, n1Var);
        int type = n1Var.getType();
        j0 j0Var = this.E;
        switch (type) {
            case a0.CTRL_INDEX /* 290 */:
                finish();
                break;
            case 291:
                r3 r3Var = this.f194173v;
                if (r3Var != null) {
                    r3Var.dismiss();
                    this.f194173v = null;
                }
                j0Var.c();
                if (n1Var instanceof e3) {
                    m2.j("MicroMsg.SnsTagDetailUI", "onSceneEnd 1, md5: %s, tagList : %s.", this.f194180J, this.f194159e);
                    if (i16 == 0 && i17 == 0) {
                        String str2 = this.I + " " + x8.c1(this.f194159e, ",");
                        this.f194180J = str2;
                        m2.j("MicroMsg.SnsTagDetailUI", "updateSuccessData , 1, md5: %s, tagList : %s, isRemovingContact: %s, isAddingContact: %s.", str2, this.f194159e, Boolean.valueOf(this.B), Boolean.valueOf(this.A));
                        if (this.B && this.A) {
                            m2.j("MicroMsg.SnsTagDetailUI", "updateSuccessData , error happen.", null);
                        }
                        h7 h7VarTa = l4.Ta();
                        String strS = w1.s();
                        if (this.H == 5) {
                            boolean z16 = this.B;
                            List list = this.f194160f;
                            if (z16) {
                                this.B = false;
                                Iterator it = ((ArrayList) list).iterator();
                                while (it.hasNext()) {
                                    String str3 = (String) it.next();
                                    if (!x8.K0(str3) && ((o3) h7VarTa).n(str3, true).u2() && !strS.equals(str3) && !this.f194159e.contains(str3)) {
                                        b2.x0(((o3) n8.b().r()).n(str3, true));
                                    }
                                }
                            }
                            if (this.A) {
                                this.A = false;
                                ArrayList arrayList = new ArrayList();
                                for (String str4 : this.f194159e) {
                                    if (!x8.K0(str4) && ((o3) h7VarTa).n(str4, true).u2() && !strS.equals(str4) && !((ArrayList) list).contains(str4)) {
                                        arrayList.add(str4);
                                        b2.p0(((o3) n8.b().r()).n(str4, true));
                                    }
                                }
                            }
                            ArrayList arrayList2 = (ArrayList) list;
                            arrayList2.clear();
                            arrayList2.addAll(this.f194159e);
                            this.f194180J = this.I + " " + x8.c1(this.f194159e, ",");
                        }
                        m2.j("MicroMsg.SnsTagDetailUI", "updateSuccessData , 2, md5: %s, tagList : %s, isRemovingContact: %s, isAddingContact: %s.", this.f194180J, this.f194159e, Boolean.valueOf(this.B), Boolean.valueOf(this.A));
                        X6();
                        U6();
                    } else {
                        e7();
                        T6();
                    }
                    m2.j("MicroMsg.SnsTagDetailUI", "onSceneEnd 2, md5: %s, tagList : %s.", this.f194180J, this.f194159e);
                    break;
                }
                break;
            case 292:
                r3 r3Var2 = this.f194173v;
                if (r3Var2 != null) {
                    r3Var2.dismiss();
                    this.f194173v = null;
                }
                j0Var.c();
                m2.j("MicroMsg.SnsTagDetailUI", "onSceneEnd update form net 1, md5: %s, tagList : %s.", this.f194180J, this.f194159e);
                com.tencent.mm.plugin.sns.model.d3 d3Var = (com.tencent.mm.plugin.sns.model.d3) n1Var;
                ArrayList arrayList3 = new ArrayList();
                if (!x8.L0(d3Var.K(this.H))) {
                    for (int i18 = 0; i18 < ((LinkedList) d3Var.K(this.H)).size(); i18++) {
                        String str5 = (String) ((LinkedList) d3Var.K(this.H)).get(i18);
                        if (str5 != null) {
                            arrayList3.add(str5);
                        }
                    }
                }
                new LinkedList();
                List<String> list2 = this.f194159e;
                this.f194159e = a7();
                if (list2 != null) {
                    for (String str6 : list2) {
                        if (!this.f194159e.contains(str6)) {
                            this.f194159e.add(str6);
                        }
                    }
                }
                b7();
                this.f194180J = this.I + " " + x8.c1(this.f194159e, ",");
                X6();
                m2.j("MicroMsg.SnsTagDetailUI", "onSceneEnd update form net 2, md5: %s, tagList : %s.", this.f194180J, this.f194159e);
                break;
        }
    }
}
