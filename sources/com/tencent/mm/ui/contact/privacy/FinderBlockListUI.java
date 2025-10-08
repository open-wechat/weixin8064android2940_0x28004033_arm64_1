package com.tencent.mm.ui.contact.privacy;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.AdapterView;
import android.widget.TextView;
import bv4.n0;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.finder.storage.b50;
import com.tencent.mm.plugin.finder.storage.g50;
import com.tencent.mm.plugin.finder.storage.id0;
import com.tencent.mm.plugin.finder.view.CollapsibleTextView;
import com.tencent.mm.plugin.zero.a;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.contact.h5;
import com.tencent.mm.ui.contact.item.d;
import com.tencent.mm.ui.contact.item.u;
import com.tencent.mm.ui.contact.k4;
import dv0.j0;
import dz0.w6;
import eo4.e;
import ht4.y0;
import i05.a0;
import i05.b0;
import i05.c0;
import i05.d0;
import i05.y;
import i05.z;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.o;
import m14.g;
import nt0.w1;
import oq4.l;
import pp2.f5;
import qp4.c;
import rg0.j1;
import wq4.vc4;
import wq4.wc4;

/* loaded from: classes7.dex */
public class FinderBlockListUI extends ContactMgrUIBase {
    public CharSequence I;

    /* renamed from: J, reason: collision with root package name */
    public LinkedList f194178J;
    public TextView L;
    public int G = 0;
    public id0 H = null;
    public Set K = new HashSet();

    @Override // com.tencent.mm.ui.contact.privacy.ContactMgrUIBase
    public y K6(k4 k4Var) {
        return new d0(this, k4Var);
    }

    @Override // com.tencent.mm.ui.contact.privacy.ContactMgrUIBase
    public void M6() throws ClassNotFoundException {
        m2.j("MicroMsg.FinderBlockListUI", "doCallSelectContactUIForMultiRetransmit", null);
        Intent intent = new Intent();
        intent.setClassName(this, "com.tencent.mm.ui.contact.SelectContactUI");
        intent.putExtra("list_type", 1);
        intent.putExtra("titile", getString(R.string.eol));
        intent.putExtra("always_select_contact", x8.c1(this.f194159e, ","));
        h5.e();
        intent.putExtra("list_attr", h5.f193826b);
        intent.putExtra("block_contact", w1.s());
        intent.putExtra("max_limit_num", 20);
        intent.putExtra("Forbid_SelectChatRoom", true);
        intent.putExtra("show_too_many_member", false);
        intent.putExtra("without_openim", true);
        intent.putExtra("filter_type", "@all.contact.without.chatroom.without.openim");
        startActivityForResult(intent, 1);
    }

    @Override // com.tencent.mm.ui.contact.privacy.ContactMgrUIBase
    public void N6() throws ClassNotFoundException {
        Intent intent = new Intent(this, (Class<?>) SelectPrivacyContactsFromRangeUI.class);
        intent.putExtra("intent_status_mgr", true);
        intent.putExtra("list_type", 16);
        int i16 = this.G;
        if (i16 == 2) {
            intent.putExtra("filter_type", "@finder.block.my.liked.android");
        } else if (i16 == 1) {
            intent.putExtra("filter_type", "@finder.block.his.liked.android");
        }
        S6(intent);
        intent.putExtra("titile", getResources().getString(R.string.hla));
        startActivityForResult(intent, 2);
    }

    @Override // com.tencent.mm.ui.contact.privacy.ContactMgrUIBase
    public void O6(Intent intent, Context context) {
        ArrayList arrayListP1;
        String stringExtra = intent.getStringExtra("Select_Contact");
        if (x8.K0(stringExtra) || (arrayListP1 = x8.P1(stringExtra.split(","))) == null) {
            return;
        }
        this.K.clear();
        int iB = ((a) ((e) j1.s(e.class))).b().b("MMBatchModContactTypeMaxNumForServer", 30);
        int i16 = 0;
        while (i16 < arrayListP1.size()) {
            ArrayList arrayList = new ArrayList();
            for (int i17 = 0; i16 < arrayListP1.size() && i17 < iB; i17++) {
                arrayList.add((String) arrayListP1.get(i16));
                i16++;
            }
            this.K.add(this.H.b(arrayList));
        }
        this.A = true;
        this.E.a(new a0(this));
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
        if (x8.K0(stringExtra) || (arrayListP1 = x8.P1(stringExtra.split(","))) == null) {
            return;
        }
        this.E.b(new b0(this, arrayListP1), new c0(this));
    }

    @Override // com.tencent.mm.ui.contact.privacy.ContactMgrUIBase
    public void Y6() {
        TextView textView;
        y yVar = this.f194162h;
        if (yVar == null || yVar.u() != 0 || (textView = this.L) == null) {
            this.L.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
    }

    @Override // com.tencent.mm.ui.contact.privacy.ContactMgrUIBase
    public void Z6() {
        CharSequence charSequence;
        y yVar = this.f194162h;
        if (yVar == null || yVar.u() <= 0) {
            setMMTitle(this.I);
            return;
        }
        CharSequence charSequence2 = this.I;
        int iU = this.f194162h.u();
        if ((charSequence2 instanceof SpannableString) || (charSequence2 instanceof SpannableStringBuilder)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence2);
            spannableStringBuilder.append('(').append((CharSequence) (iU + "")).append(')');
            charSequence = spannableStringBuilder;
        } else {
            charSequence = ((Object) charSequence2) + "(" + this.f194162h.u() + ")";
        }
        setMMTitle(charSequence);
    }

    @Override // com.tencent.mm.ui.contact.privacy.ContactMgrUIBase, ht4.x0
    public void g(int i16, y0 y0Var, Object obj) {
        m2.j("MicroMsg.FinderBlockListUI", "onNotifyChange: event = " + i16 + " stg = " + y0Var + " obj = " + obj, null);
        if (i16 == 4) {
            X6();
        }
    }

    @Override // com.tencent.mm.ui.contact.privacy.ContactMgrUIBase, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.c_z;
    }

    @Override // com.tencent.mm.ui.contact.privacy.ContactMgrUIBase, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        int intExtra = getIntent().getIntExtra("BLOCK_LIST_TYPE", 0);
        this.G = intExtra;
        if (intExtra == 1) {
            ((f5) n0.c(f5.class)).getClass();
            this.H = new b50();
        } else if (intExtra == 2) {
            ((f5) n0.c(f5.class)).getClass();
            this.H = new g50();
        }
        if (this.H == null) {
            finish();
        }
        super.onCreate(bundle);
        TextView textView = (TextView) findViewById(R.id.ogl);
        this.L = textView;
        if (textView != null) {
            textView.setText(this.H.e(this, true));
            f5 f5Var = (f5) n0.c(f5.class);
            TextView tv5 = this.L;
            ((w6) f5Var).getClass();
            o.g(tv5, "tv");
            CollapsibleTextView.f123041x.a(tv5);
        }
        int i16 = this.G;
        if (i16 == 1) {
            this.f194171t = this.H.n().toString();
        } else if (i16 == 2) {
            this.f194171t = this.H.m().toString();
        }
        g.a(39);
        CharSequence charSequenceI = this.H.i();
        this.I = charSequenceI;
        setMMTitle(charSequenceI);
        TextView textView2 = this.f194163i;
        if (textView2 != null) {
            textView2.setText(this.H.e(this, true));
            f5 f5Var2 = (f5) n0.c(f5.class);
            TextView tv6 = this.f194163i;
            ((w6) f5Var2).getClass();
            o.g(tv6, "tv");
            CollapsibleTextView.f123041x.a(tv6);
        }
        setBackBtn(new z(this));
        this.f194178J = this.H.g();
        this.f194159e.clear();
        List listA = c.a();
        for (int i17 = 0; i17 < this.f194178J.size(); i17++) {
            FinderContact finderContact = (FinderContact) this.f194178J.get(i17);
            if (finderContact != null) {
                if (!((ArrayList) listA).contains(finderContact.getUsername())) {
                    this.f194159e.add(finderContact.getUsername());
                }
            }
        }
        W6();
    }

    @Override // com.tencent.mm.ui.contact.privacy.ContactMgrUIBase, com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        super.onSceneEnd(i16, i17, str, n1Var);
        this.E.c();
        j0 j0Var = (j0) n1Var;
        if (i16 == 0 && i17 == 0) {
            int i18 = j0Var.f216348g;
            if (i18 == 1) {
                if (j0Var.K() != null && j0Var.K().f399017e != null) {
                    Iterator it = j0Var.K().f399017e.iterator();
                    while (it.hasNext()) {
                        wc4 wc4Var = (wc4) it.next();
                        vc4 vc4Var = wc4Var.f413288e;
                        if (vc4Var != null && !x8.K0(vc4Var.f412404d) && !this.f194159e.contains(wc4Var.f413288e.f412404d)) {
                            this.f194159e.add(wc4Var.f413288e.f412404d);
                        }
                    }
                }
                X6();
            }
            if (i18 == 2) {
                if (j0Var.K() != null && j0Var.K().f399017e != null) {
                    Iterator it5 = j0Var.K().f399017e.iterator();
                    while (it5.hasNext()) {
                        wc4 wc4Var2 = (wc4) it5.next();
                        vc4 vc4Var2 = wc4Var2.f413288e;
                        if (vc4Var2 != null && !x8.K0(vc4Var2.f412404d) && this.f194159e.contains(wc4Var2.f413288e.f412404d)) {
                            this.f194159e.remove(wc4Var2.f413288e.f412404d);
                        }
                    }
                }
                X6();
            }
            if (this.K.contains(n1Var)) {
                this.K.remove(n1Var);
                if (this.K.isEmpty()) {
                    U6();
                    X6();
                }
            }
        } else if (this.K.contains(n1Var)) {
            this.K.remove(n1Var);
            if (this.K.isEmpty()) {
                T6();
            }
            X6();
        }
        this.A = false;
        this.B = false;
    }
}
