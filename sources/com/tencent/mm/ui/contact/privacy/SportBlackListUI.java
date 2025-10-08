package com.tencent.mm.ui.contact.privacy;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import co.a;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.jsapi.pay.x;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.o3;
import com.tencent.mm.ui.contact.h5;
import com.tencent.mm.ui.contact.item.d;
import com.tencent.mm.ui.contact.item.u;
import com.tencent.mm.ui.contact.k4;
import com.tencent.mm.ui.widget.dialog.r3;
import gl.d4;
import ht4.y0;
import i05.u0;
import i05.v0;
import i05.w0;
import i05.x0;
import i05.y;
import java.util.ArrayList;
import java.util.Iterator;
import m14.g;
import nt0.b2;
import nt0.n8;
import nt0.w1;
import oq4.l;
import rg0.j1;
import tw4.e1;

/* loaded from: classes7.dex */
public class SportBlackListUI extends ContactMgrUIBase {
    public String G;

    @Override // com.tencent.mm.ui.contact.privacy.ContactMgrUIBase
    public y K6(k4 k4Var) {
        return new x0(this, k4Var);
    }

    @Override // com.tencent.mm.ui.contact.privacy.ContactMgrUIBase
    public void M6() {
        String strC1 = x8.c1(this.f194159e, ",");
        Intent intent = new Intent();
        intent.putExtra("titile", getString(R.string.hl7));
        intent.putExtra("list_type", 1);
        h5.e();
        intent.putExtra("list_attr", h5.f193826b);
        intent.putExtra("show_too_many_member", false);
        intent.putExtra("without_openim", true);
        intent.putExtra("filter_type", "@all.contact.without.chatroom.without.openim");
        intent.putExtra("always_select_contact", strC1);
        l.v(this, ".ui.contact.SelectContactUI", intent, 1);
    }

    @Override // com.tencent.mm.ui.contact.privacy.ContactMgrUIBase
    public void N6() throws ClassNotFoundException {
        Intent intent = new Intent(this, (Class<?>) SelectPrivacyContactsFromRangeUI.class);
        intent.putExtra("intent_status_mgr", true);
        intent.putExtra("list_type", 16);
        intent.putExtra("filter_type", "@werun.black.android");
        intent.putExtra("titile", getResources().getString(R.string.hla));
        S6(intent);
        startActivityForResult(intent, 2);
    }

    @Override // com.tencent.mm.ui.contact.privacy.ContactMgrUIBase
    public void O6(Intent intent, Context context) {
        ArrayList arrayListP1;
        String stringExtra = intent.getStringExtra("Select_Contact");
        m2.j("MicroMsg.SportBlackListUI", "onAddContact before userNameStr: %s, tagList : %s.", stringExtra, this.f194159e);
        if (x8.K0(stringExtra) || (arrayListP1 = x8.P1(stringExtra.split(","))) == null) {
            return;
        }
        String strS = w1.s();
        Iterator it = arrayListP1.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!this.f194159e.contains(str) && !strS.equals(str)) {
                this.f194159e.add(str);
                b2.t0(((o3) n8.b().r()).n(str, true));
            }
        }
        this.A = true;
        m2.j("MicroMsg.SportBlackListUI", "onAddContact after userNameStr: %s, tagList : %s.", stringExtra, this.f194159e);
        this.f194173v = e1.P(this, getResources().getString(R.string.f46545yv), getResources().getString(R.string.e_), true, false, new v0(this));
        X6();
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
        ArrayList arrayListP1;
        String stringExtra = intent.getStringExtra("Select_Contact");
        m2.j("MicroMsg.SportBlackListUI", "onRemoveContact before userNameStr: %s, tagList : %s.", stringExtra, this.f194159e);
        if (x8.K0(stringExtra) || (arrayListP1 = x8.P1(stringExtra.split(","))) == null) {
            return;
        }
        Iterator it = arrayListP1.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!x8.K0(str)) {
                this.f194159e.remove(str);
                b2.B0(((o3) n8.b().r()).n(str, true));
                g.a(40);
            }
        }
        this.B = true;
        X6();
        this.f194173v = e1.P(this, getResources().getString(R.string.f46545yv), getResources().getString(R.string.f45855ed), true, false, new w0(this));
        m2.j("MicroMsg.SportBlackListUI", "onRemoveContact after userNameStr: %s, tagList : %s.", stringExtra, this.f194159e);
    }

    @Override // com.tencent.mm.ui.contact.privacy.ContactMgrUIBase
    public void Y6() {
        r3 r3Var = this.f194173v;
        if (r3Var != null) {
            r3Var.dismiss();
            this.f194173v = null;
        }
        if (this.B) {
            this.B = false;
            a.makeText(this, getResources().getString(R.string.f45864em), 0).show();
        }
        if (this.A) {
            this.A = false;
            a.makeText(this, getResources().getString(R.string.f45861ej), 0).show();
        }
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
        m2.j("MicroMsg.SportBlackListUI", "onNotifyChange, event: %s, stg: %s, obj: %s.", Integer.valueOf(i16), y0Var, obj);
        if (i16 == 4) {
            X6();
        }
    }

    @Override // com.tencent.mm.ui.contact.privacy.ContactMgrUIBase, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        g.a(39);
        if (this.f194159e == null) {
            this.f194159e = new ArrayList();
        }
        j1.i();
        String str = (String) j1.u().d().l(2, null);
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        Cursor cursorX = ((o3) n8.b().r()).x("@werun.black.android", "", null);
        while (cursorX.moveToNext()) {
            String string = cursorX.getString(cursorX.getColumnIndex(d4.COL_USERNAME));
            if (str.equals(string)) {
                b2.B0(((o3) n8.b().r()).n(string, true));
            } else {
                this.f194159e.add(string);
            }
        }
        cursorX.close();
        String string2 = getString(R.string.hlm);
        this.G = string2;
        setMMTitle(string2);
        setBackBtn(new u0(this));
        this.f194171t = getString(R.string.hll);
        j1.i();
        j1.n().f345592b.a(x.CTRL_INDEX, this);
        W6();
    }

    @Override // com.tencent.mm.ui.contact.privacy.ContactMgrUIBase, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        r3 r3Var = this.f194173v;
        if (r3Var != null) {
            r3Var.dismiss();
            this.f194173v = null;
        }
        j1.i();
        j1.n().f345592b.s(x.CTRL_INDEX, this);
    }
}
