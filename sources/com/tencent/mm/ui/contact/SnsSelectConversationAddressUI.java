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
import com.tencent.mm.pluginsdk.ui.MultiSelectContactView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes7.dex */
public class SnsSelectConversationAddressUI extends MMBaseSelectContactUI {
    public final ArrayList D = new ArrayList();
    public List E;

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.pluginsdk.ui.g2
    public void I3(int i16, String str) throws Resources.NotFoundException {
        if (i16 == 1) {
            ArrayList arrayList = this.D;
            arrayList.remove(str);
            com.tencent.mm.plugin.sns.statistics.c0.f155083a.k(str);
            MultiSelectContactView multiSelectContactView = this.f193526i;
            if (multiSelectContactView != null) {
                multiSelectContactView.e(arrayList);
            }
            S6().notifyDataSetChanged();
            o7();
        }
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public z4 Q6() {
        i0 i0Var = new i0();
        i0Var.f193861b = true;
        i0Var.f193870k = true;
        i0Var.f193872m = getString(R.string.jhg);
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
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsSelectConversationAddressUI.SnsSelectConversationAddressUI", "ClickUser=%s", str);
        String str2 = item.f193927r;
        P6();
        ArrayList arrayList = this.D;
        if (arrayList.contains(str2)) {
            arrayList.remove(str2);
            com.tencent.mm.plugin.sns.statistics.c0.f155083a.k(str2);
            this.f193526i.d(str2);
        } else {
            if (n7(arrayList.size() + 1)) {
                return;
            }
            arrayList.add(str2);
            com.tencent.mm.plugin.sns.statistics.c0.f155083a.a(str2, 3);
            this.f193526i.d(str2);
        }
        o7();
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
        String stringExtra2 = getIntent().getStringExtra("Select_Conv_User");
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
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.cse, (ViewGroup) null);
        ((TextView) viewInflate.findViewById(R.id.gcc)).setText(stringExtra2);
        this.f193522e.addFooterView(viewInflate);
    }

    public final boolean n7(int i16) {
        if (i16 <= 10) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsSelectConversationAddressUI.SnsSelectConversationAddressUI", "tooManySelection", null);
        tw4.e1.s(getContext(), getString(R.string.jhs, Integer.valueOf(getIntent().getIntExtra("max_limit_num", 10))), "", new nb(this));
        return true;
    }

    public final void o7() {
        enableOptionMenu(1, this.D.size() >= 0);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) throws Resources.NotFoundException {
        super.onActivityResult(i16, i17, intent);
        if (i17 == -1 && i16 == 3) {
            String stringExtra = intent.getStringExtra("Select_Conv_User");
            if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsSelectConversationAddressUI.SnsSelectConversationAddressUI", "GET_LABEL_USERS return usernames is null or empty", null);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsSelectConversationAddressUI.SnsSelectConversationAddressUI", "GET_LABEL_USERS select username=%s", stringExtra);
            for (String str : stringExtra.split(",")) {
                if (this.D.add(str)) {
                    com.tencent.mm.plugin.sns.statistics.c0.f155083a.a(str, 3);
                    this.f193526i.d(str);
                }
            }
            o7();
            S6().notifyDataSetChanged();
        }
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsSelectConversationAddressUI.SnsSelectConversationAddressUI", "Create!", null);
        addTextOptionMenu(1, getString(R.string.f48352gv0), new kb(this), null, com.tencent.mm.ui.xa.GREEN);
        setBackBtn(new lb(this));
        this.f193526i.e(this.D);
        this.f193526i.setOnContactDeselectListener(new mb(this));
        o7();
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
