package com.tencent.mm.ui.contact;

import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.MultiSelectContactView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes7.dex */
public class SnsSelectConversationMemberUI extends MMBaseSelectContactUI {
    public List D;
    public String E;
    public String F;
    public ArrayList G = new ArrayList();
    public List H = new ArrayList();

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.pluginsdk.ui.g2
    public void I3(int i16, String str) throws Resources.NotFoundException {
        if (i16 == 1) {
            this.G.remove(str);
            com.tencent.mm.plugin.sns.statistics.c0.f155083a.k(str);
            MultiSelectContactView multiSelectContactView = this.f193526i;
            if (multiSelectContactView != null) {
                multiSelectContactView.e(this.G);
            }
            S6().notifyDataSetChanged();
            o7();
        }
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public z4 Q6() {
        return new k3(this, true, this.H, this.D);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public n4 R6() {
        return null;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public int[] U6() {
        return new int[]{131072};
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public String X6() {
        return getResources().getString(R.string.jho, Integer.valueOf(this.H.size()));
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public void Y6(AdapterView adapterView, View view, int i16, long j16) throws Resources.NotFoundException {
        String str;
        o4 o4VarS6 = S6();
        com.tencent.mm.ui.contact.item.d item = o4VarS6.getItem(i16 - this.f193522e.getHeaderViewsCount());
        if (item == null || (str = item.f193927r) == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsSelectConversationMemberUI", "ClickUser=%s", str);
        String str2 = item.f193927r;
        P6();
        if (this.G.contains(str2)) {
            this.G.remove(str2);
            com.tencent.mm.plugin.sns.statistics.c0.f155083a.k(str2);
            MultiSelectContactView multiSelectContactView = this.f193526i;
            if (multiSelectContactView != null) {
                multiSelectContactView.d(str2);
            }
        } else {
            if (n7(this.G.size() + 1)) {
                return;
            }
            this.G.add(str2);
            com.tencent.mm.plugin.sns.statistics.c0.f155083a.a(str2, 2);
            MultiSelectContactView multiSelectContactView2 = this.f193526i;
            if (multiSelectContactView2 != null) {
                multiSelectContactView2.d(str2);
            }
        }
        o7();
        o4VarS6.notifyDataSetChanged();
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public void a7() {
        super.a7();
        String stringExtra = getIntent().getStringExtra("select_chatroom_name");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.E = stringExtra;
        this.G = new ArrayList();
        String stringExtra2 = getIntent().getStringExtra("Select_Conv_User");
        this.F = stringExtra2;
        if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra2)) {
            this.G.addAll(com.tencent.mm.sdk.platformtools.x8.P1(this.F.split(",")));
        }
        String stringExtra3 = getIntent().getStringExtra("Block_list");
        ArrayList arrayListP1 = com.tencent.mm.sdk.platformtools.x8.P1((stringExtra3 != null ? stringExtra3 : "").split(","));
        HashSet hashSetB = h5.b();
        hashSetB.addAll(arrayListP1);
        ArrayList arrayList = new ArrayList();
        this.D = arrayList;
        arrayList.addAll(hashSetB);
        this.D.addAll(nt0.b2.g());
        this.H = new LinkedList();
        List listD1 = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().d1(this.E);
        lt4.i0 i0Var = gl.b2.G1;
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        LinkedList linkedList3 = new LinkedList();
        linkedList.add(gl.b2.I1);
        lt4.i iVarD = gl.b2.I1.l(listD1).d(gl.b2.M1.g(1, 1));
        lt4.d0 d0VarG = gl.b2.G1.g(linkedList);
        d0VarG.f300465d = iVarD;
        d0VarG.d(linkedList2);
        d0VarG.b(linkedList3);
        lt4.g0 g0VarA = d0VarG.a();
        xu4.a0 a0Var = rg0.j1.u().f345459f;
        if (!a0Var.z()) {
            a0Var = null;
        }
        List listK = g0VarA.k(a0Var, com.tencent.mm.storage.d3.class);
        String strS = nt0.w1.s();
        Iterator it = ((ArrayList) listK).iterator();
        while (it.hasNext()) {
            com.tencent.mm.storage.d3 d3Var = (com.tencent.mm.storage.d3) it.next();
            if (!strS.equals(d3Var.h1()) && !TextUtils.isEmpty(d3Var.h1()) && !d3Var.h1().contains("openim")) {
                this.H.add(d3Var.h1());
            }
        }
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public boolean c7() {
        return false;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public boolean d7() {
        return false;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.MMActivity
    public void initView() {
        super.initView();
        this.f193522e.setBackgroundResource(R.color.f35701jf);
    }

    public final boolean n7(int i16) {
        if (i16 <= 10) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsSelectConversationMemberUI", "tooManySelection", null);
        tw4.e1.s(getContext(), getString(R.string.jhs, Integer.valueOf(getIntent().getIntExtra("max_limit_num", 10))), "", new rb(this));
        return true;
    }

    public final void o7() {
        updateOptionMenuText(1, getResources().getString(R.string.f48352gv0));
        enableOptionMenu(1, this.G.size() >= 0);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsSelectConversationMemberUI", "Create!", null);
        addTextOptionMenu(1, getResources().getString(R.string.f48352gv0), new pb(this), null, com.tencent.mm.ui.xa.GREEN);
        setBackBtn(new qb(this));
        MultiSelectContactView multiSelectContactView = this.f193526i;
        if (multiSelectContactView != null) {
            multiSelectContactView.e(this.G);
        }
        o7();
        S6().notifyDataSetChanged();
        o7();
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.contact.k4
    public boolean t4(com.tencent.mm.ui.contact.item.d dVar) {
        String str;
        if (!dVar.d() || (str = dVar.f193927r) == null) {
            return false;
        }
        return this.G.contains(str);
    }
}
