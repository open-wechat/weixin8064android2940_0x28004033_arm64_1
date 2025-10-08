package com.tencent.mm.ui.contact.privacy;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.contact.AddressUI;
import com.tencent.mm.ui.contact.h5;
import com.tencent.mm.ui.contact.item.d;
import com.tencent.mm.ui.contact.item.u;
import com.tencent.mm.ui.contact.k4;
import com.tencent.mm.ui.widget.dialog.r1;
import com.tencent.mm.ui.widget.dialog.r3;
import dv0.j0;
import ht4.y0;
import i05.e;
import i05.f;
import i05.g;
import i05.h;
import i05.i;
import i05.y;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import nt0.w1;
import oq4.l;
import rg0.j1;
import tw4.e1;

/* loaded from: classes7.dex */
public class ContactMgrOnlyChatUI extends ContactMgrUIBase {
    public String G;

    @Override // com.tencent.mm.ui.contact.privacy.ContactMgrUIBase
    public y K6(k4 k4Var) {
        return new i(this, k4Var);
    }

    @Override // com.tencent.mm.ui.contact.privacy.ContactMgrUIBase
    public CharSequence L6() {
        return getResources().getString(R.string.f45847e5);
    }

    @Override // com.tencent.mm.ui.contact.privacy.ContactMgrUIBase, com.tencent.mm.ui.contact.k4
    public ListView M3() {
        return null;
    }

    @Override // com.tencent.mm.ui.contact.privacy.ContactMgrUIBase
    public void M6() {
        Intent intent = new Intent();
        intent.putExtra("titile", getString(R.string.hl7));
        intent.putExtra("list_type", 1);
        intent.putExtra("KBlockOpenImFav", true);
        intent.putExtra("without_openim", true);
        intent.putExtra("show_too_many_member", false);
        h5.e();
        int iG = h5.g(h5.g(h5.f193826b, 536870912), 131072);
        intent.putExtra("max_limit_num", this.f194175x);
        String strC1 = x8.c1(this.f194159e, ",");
        intent.putExtra("list_attr", iG);
        intent.putExtra("always_select_contact", strC1);
        l.v(this, ".ui.contact.SelectContactUI", intent, 1);
    }

    @Override // com.tencent.mm.ui.contact.privacy.ContactMgrUIBase
    public void N6() throws ClassNotFoundException {
        Intent intent = new Intent(this, (Class<?>) SelectPrivacyContactsFromRangeUI.class);
        intent.putExtra("intent_status_mgr", true);
        intent.putExtra("list_type", 16);
        intent.putExtra("filter_type", "@social.black.android");
        intent.putExtra("titile", getResources().getString(R.string.hla));
        S6(intent);
        startActivityForResult(intent, 2);
    }

    @Override // com.tencent.mm.ui.contact.privacy.ContactMgrUIBase
    public void O6(Intent intent, Context context) {
        ArrayList arrayListP1 = x8.P1(intent.getStringExtra("Select_Contact").split(","));
        if (arrayListP1 == null || arrayListP1.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        String strS = w1.s();
        if (this.f194159e != null) {
            Iterator it = arrayListP1.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (!this.f194159e.contains(str) && !strS.equals(str) && !x8.K0(str)) {
                    arrayList.add(str);
                }
            }
        } else {
            Iterator it5 = arrayListP1.iterator();
            while (it5.hasNext()) {
                String str2 = (String) it5.next();
                if (!strS.equals(str2) && !x8.K0(str2)) {
                    arrayList.add(str2);
                }
            }
        }
        m2.j("MicroMsg.ContactMgrOnlyChatUI", "onAddContact , memBerList: %s, tagList : %s, memBerListTmp = %s.", arrayListP1, this.f194159e, arrayList);
        if (arrayList.size() == 0) {
            m2.j("MicroMsg.ContactMgrOnlyChatUI", "onAddContact , memBerList.isEmpty.", null);
            return;
        }
        j0 j0Var = new j0(arrayList, 8388608, 1, this.f194174w);
        j1.n().f345592b.g(j0Var);
        this.f194173v = e1.P(getContext(), getString(R.string.f46545yv), getString(R.string.e_), true, true, new e(this, j0Var));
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
            a.d(this, arrayList.toArray(), "com/tencent/mm/ui/contact/privacy/ContactMgrOnlyChatUI", "onListViewItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList.get(0));
            a.f(this, "com/tencent/mm/ui/contact/privacy/ContactMgrOnlyChatUI", "onListViewItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return;
        }
        Intent intent2 = new Intent();
        intent2.putExtra("Contact_User", str);
        intent2.putExtra("Contact_Scene", 3);
        intent2.putExtra("CONTACT_INFO_UI_SOURCE", 4);
        if (str == null || str.length() <= 0) {
            return;
        }
        l.j(getContext(), Scopes.PROFILE, ".ui.ContactInfoUI", intent2, null);
    }

    @Override // com.tencent.mm.ui.contact.privacy.ContactMgrUIBase
    public void R6(Intent intent, Context context) {
        ArrayList arrayListP1 = x8.P1(intent.getStringExtra("Select_Contact").split(","));
        if (arrayListP1 == null || arrayListP1.isEmpty()) {
            return;
        }
        m2.j("MicroMsg.ContactMgrOnlyChatUI", "onAddContact , memBerList: %s, tagList : %s.", arrayListP1, this.f194159e);
        j0 j0Var = new j0(arrayListP1, 8388608, 2, this.f194174w);
        j1.n().f345592b.g(j0Var);
        this.f194173v = e1.P(getContext(), getString(R.string.f46545yv), getString(R.string.f45855ed), true, true, new f(this, j0Var));
    }

    @Override // com.tencent.mm.ui.contact.privacy.ContactMgrUIBase
    public void Z6() {
        y yVar = this.f194162h;
        if (yVar == null || yVar.u() <= 0) {
            setMMTitle(this.G);
            return;
        }
        setMMTitle(this.G + "(" + this.f194162h.u() + ")");
    }

    @Override // com.tencent.mm.ui.contact.privacy.ContactMgrUIBase, ht4.x0
    public void g(int i16, y0 y0Var, Object obj) {
        m2.j("MicroMsg.ContactMgrOnlyChatUI", "onNotifyChange: event = " + i16 + " stg = " + y0Var + " obj = " + obj, null);
        if (i16 == 4) {
            X6();
        }
    }

    @Override // com.tencent.mm.ui.contact.privacy.ContactMgrUIBase, com.tencent.mm.ui.contact.k4
    public Activity getActivity() {
        return this;
    }

    @Override // com.tencent.mm.ui.contact.privacy.ContactMgrUIBase, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.c_x;
    }

    @Override // com.tencent.mm.ui.contact.privacy.ContactMgrUIBase, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(L6());
        this.f194162h.s();
        V6();
        this.f194171t = getString(R.string.f45853eb);
        this.G = getResources().getString(R.string.f45847e5);
        Z6();
    }

    @Override // com.tencent.mm.ui.contact.privacy.ContactMgrUIBase, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.contact.privacy.ContactMgrUIBase, com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        String errMsg;
        super.onSceneEnd(i16, i17, str, n1Var);
        if (n1Var instanceof j0) {
            r3 r3Var = this.f194173v;
            if (r3Var != null) {
                r3Var.dismiss();
                this.f194173v = null;
            }
            j0 j0Var = (j0) n1Var;
            int i18 = j0Var.f216348g;
            if (i16 == 0 && i17 == 0) {
                co.a.makeText(this, getString(i18 == 1 ? R.string.f45861ej : R.string.f45864em), 0).show();
                return;
            }
            int i19 = R.string.f45859eh;
            if (i17 == -3503) {
                r1 r1Var = new r1(this);
                String errMsg2 = n1Var.getReqResp().getRespObj().getErrMsg();
                String string = getString(R.string.f45859eh);
                boolean z16 = x8.f182599a;
                if (errMsg2 == null) {
                    errMsg2 = string;
                }
                r1Var.g(errMsg2);
                r1Var.a(true);
                r1Var.j(getString(R.string.hmr));
                r1Var.m(R.string.hms);
                r1Var.b(new g(this));
                r1Var.o();
                return;
            }
            r1 r1Var2 = new r1(this);
            if (i17 == -3500) {
                errMsg = getString(i18 == 1 ? R.string.f45860ei : R.string.f45863el, Integer.valueOf(j0Var.f216352n - ((LinkedList) j0Var.f216346e).size()));
            } else {
                errMsg = n1Var.getReqResp().getRespObj().getErrMsg();
                if (x8.K0(errMsg)) {
                    if (i18 != 1) {
                        i19 = R.string.f45862ek;
                    }
                    errMsg = getString(i19);
                }
            }
            r1Var2.g(errMsg);
            r1Var2.m(R.string.f46478x1);
            r1Var2.l(new h(this));
            r1Var2.o();
        }
    }

    @Override // com.tencent.mm.ui.contact.privacy.ContactMgrUIBase, com.tencent.mm.ui.contact.k4
    public boolean t4(d dVar) {
        return false;
    }
}
