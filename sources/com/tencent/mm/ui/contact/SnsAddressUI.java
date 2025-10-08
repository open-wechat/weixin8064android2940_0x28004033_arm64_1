package com.tencent.mm.ui.contact;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes7.dex */
public class SnsAddressUI extends MMBaseSelectContactUI {
    public final ArrayList D = new ArrayList();
    public List E;

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.pluginsdk.ui.g2
    public void I3(int i16, String str) {
        if (i16 == 1) {
            this.D.remove(str);
            S6().notifyDataSetChanged();
            n7();
        }
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public z4 Q6() {
        i0 i0Var = new i0();
        i0Var.f193861b = true;
        i0Var.f193870k = true;
        i0Var.f193872m = getString(R.string.f45888fh);
        String stringExtra = getIntent().getStringExtra("Add_get_from_sns");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (stringExtra == null) {
            stringExtra = "";
        }
        i0Var.f193871l = stringExtra;
        i0Var.f193869j = "@all.contact.without.chatroom.openim.openimfavour.snsblack.black.socialblack";
        return new h0(this, this.E, true, true, i0Var);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public n4 R6() {
        return new e5(this, this.E, true, this.B);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public int[] U6() {
        return new int[]{131072};
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public String X6() {
        String stringExtra = getIntent().getStringExtra("Add_address_titile");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        return stringExtra == null ? "" : stringExtra;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public void Y6(AdapterView adapterView, View view, int i16, long j16) throws Resources.NotFoundException {
        String str;
        o4 o4VarS6 = S6();
        com.tencent.mm.ui.contact.item.d item = o4VarS6.getItem(i16 - this.f193522e.getHeaderViewsCount());
        if (item == null || (str = item.f193927r) == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsAddressUI", "ClickUser=%s", str);
        String str2 = item.f193927r;
        P6();
        ArrayList arrayList = this.D;
        if (arrayList.contains(str2)) {
            arrayList.remove(str2);
            this.f193526i.d(str2);
        } else if (arrayList.size() < com.tencent.mm.storage.x2.f183889a) {
            arrayList.add(str2);
            this.f193526i.d(str2);
        } else {
            co.a.makeText(this, R.string.jco, 0).show();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsAddressUI", "select user size equal max size:%d", Integer.valueOf(com.tencent.mm.storage.x2.f183889a));
        }
        n7();
        o4VarS6.notifyDataSetChanged();
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public void a7() {
        super.a7();
        this.E = new ArrayList();
        String stringExtra = getIntent().getStringExtra("Block_list");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (stringExtra == null) {
            stringExtra = "";
        }
        ArrayList arrayListP1 = com.tencent.mm.sdk.platformtools.x8.P1(stringExtra.split(","));
        HashSet hashSetB = h5.b();
        hashSetB.addAll(arrayListP1);
        this.E.addAll(hashSetB);
        this.E.addAll(nt0.b2.g());
        this.E.addAll(((bw.d0) ((bw.m1) bv4.n0.c(bw.m1.class))).sa());
        String stringExtra2 = getIntent().getStringExtra("Select_Contact");
        String str = stringExtra2 != null ? stringExtra2 : "";
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return;
        }
        this.D.addAll(com.tencent.mm.sdk.platformtools.x8.P1(str.split(",")));
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public boolean c7() {
        return false;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public boolean d7() {
        return true;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public boolean e7() {
        return true;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public void h7(String str) throws ClassNotFoundException {
        Intent intent = new Intent();
        intent.setClassName(this, "com.tencent.mm.ui.contact.SelectLabelContactUI");
        intent.putExtra("label", str);
        HashSet hashSet = new HashSet();
        hashSet.addAll(this.D);
        intent.putExtra("always_select_contact", com.tencent.mm.sdk.platformtools.x8.c1(new ArrayList(hashSet), ","));
        intent.putExtra("list_attr", h5.g(16384, 64));
        startActivityForResult(intent, 3);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.MMActivity
    public void initView() {
        TextView textView;
        super.initView();
        this.f193522e.setBackgroundResource(R.color.f35701jf);
        String stringExtra = getIntent().getStringExtra("address_ui_sub_title");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra) && (textView = (TextView) findViewById(R.id.nrl)) != null) {
            textView.setText(stringExtra);
            textView.setVisibility(0);
        }
        String stringExtra2 = getIntent().getStringExtra("footer_tip");
        if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra2)) {
            return;
        }
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.bse, (ViewGroup) null);
        ((TextView) viewInflate.findViewById(R.id.gcc)).setText(stringExtra2);
        this.f193522e.addFooterView(viewInflate);
    }

    public final void n7() {
        ArrayList arrayList = this.D;
        updateOptionMenuText(1, arrayList.size() == 0 ? String.format("%s", getString(R.string.f46478x1)) : String.format("%s(%d/%d)", getString(R.string.f46478x1), Integer.valueOf(arrayList.size()), Integer.valueOf(com.tencent.mm.storage.x2.f183889a)));
        enableOptionMenu(1, arrayList.size() >= 0);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) throws Resources.NotFoundException {
        super.onActivityResult(i16, i17, intent);
        if (i17 == -1 && i16 == 3) {
            String stringExtra = intent.getStringExtra("Select_Contact");
            if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsAddressUI", "GET_LABEL_USERS return usernames is null or empty", null);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsAddressUI", "GET_LABEL_USERS select username=%s", stringExtra);
            for (String str : stringExtra.split(",")) {
                if (this.D.add(str)) {
                    this.f193526i.d(str);
                }
            }
            n7();
            S6().notifyDataSetChanged();
        }
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsAddressUI", "Create!", null);
        addTextOptionMenu(1, getString(R.string.f46478x1), new ya(this), null, com.tencent.mm.ui.xa.GREEN);
        setBackBtn(new za(this));
        this.f193526i.e(this.D);
        this.f193526i.setOnContactDeselectListener(new ab(this));
        n7();
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        lp1.g.f299044a.j("SnsPublishProcess", "atPageStaytime_", Long.valueOf(getActivityBrowseTimeMs()), jp1.u.f281697e);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.contact.k4
    public boolean t4(com.tencent.mm.ui.contact.item.d dVar) {
        String str;
        if (!dVar.d() || (str = dVar.f193927r) == null) {
            return false;
        }
        return this.D.contains(str);
    }
}
