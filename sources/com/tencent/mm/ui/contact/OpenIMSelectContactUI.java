package com.tencent.mm.ui.contact;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.R;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.lk;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public class OpenIMSelectContactUI extends MMBaseSelectContactUI {
    public String D;
    public String F;
    public List G;
    public HashSet H;
    public HashSet I;

    /* renamed from: J, reason: collision with root package name */
    public HashSet f193608J;
    public int L;
    public int M;
    public boolean E = false;
    public int K = 0;
    public final boolean N = true;
    public final ka P = new ka();

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.pluginsdk.ui.g2
    public void I3(int i16, String str) {
        if (i16 == 1) {
            this.I.remove(str);
            S6().notifyDataSetChanged();
            o7();
        }
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public z4 Q6() {
        return new k8(this.D, this, this.G, h5.d(this.M, 64), null);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public n4 R6() {
        return new e5(this, this.G, h5.d(this.M, 64), this.B);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public int[] U6() {
        return new int[]{131081};
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public String X6() {
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.F)) {
            this.F = ((ox0.i2) ((mx0.b0) bv4.n0.c(mx0.b0.class))).ma(this.D, "openim_acct_type_title", mx0.a0.TYPE_WORDING);
        }
        if (!this.E) {
            return this.F;
        }
        return getString(R.string.f46323sk) + this.F;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public void Y6(AdapterView adapterView, View view, int i16, long j16) {
        com.tencent.mm.ui.contact.item.a aVar;
        com.tencent.mm.storage.d3 d3Var;
        int i17;
        int headerViewsCount = i16 - this.f193522e.getHeaderViewsCount();
        if (headerViewsCount < 0) {
            com.tencent.mm.sdk.platformtools.m2.j("OpenIMSelectContactUI", "offsetPosition is Smaller than 0, offsetPosition=%d | position=%s", Integer.valueOf(headerViewsCount), Integer.valueOf(i16));
            return;
        }
        com.tencent.mm.ui.contact.item.d item = S6().getItem(headerViewsCount);
        if (item == null || !(item instanceof com.tencent.mm.ui.contact.item.a) || (d3Var = (aVar = (com.tencent.mm.ui.contact.item.a) item).A) == null || d3Var.L0() == 1) {
            return;
        }
        String strH1 = aVar.A.h1();
        com.tencent.mm.sdk.platformtools.m2.j("OpenIMSelectContactUI", "ClickUser=%s", strH1);
        if (!h5.d(this.M, 64)) {
            n7(com.tencent.mm.sdk.platformtools.x8.P1(new String[]{strH1}), new ArrayList(0));
            return;
        }
        if (!h5.d(this.M, 131072) || this.K + this.I.size() < getIntent().getIntExtra("max_limit_num", Integer.MAX_VALUE)) {
            if (!this.H.contains(strH1)) {
                P6();
                if (this.I.contains(strH1)) {
                    this.I.remove(strH1);
                } else {
                    this.I.add(strH1);
                }
            }
        } else if (!this.H.contains(strH1)) {
            P6();
            if (this.I.contains(strH1)) {
                this.I.remove(strH1);
            } else {
                String stringExtra = getIntent().getStringExtra("too_many_member_tip_string");
                if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
                    stringExtra = getString(R.string.ifp, Integer.valueOf(getIntent().getIntExtra("max_limit_num", 10)));
                }
                tw4.e1.s(getContext(), stringExtra, "", new m8(this));
            }
        }
        o7();
        if (this.N && ((i17 = this.L) == 1 || i17 == 0)) {
            HashSet hashSet = this.H;
            int size = hashSet != null ? hashSet.size() : 0;
            HashSet hashSet2 = this.I;
            this.P.a(this, size + (hashSet2 != null ? hashSet2.size() : 0), com.tencent.mm.sdk.platformtools.x8.D1(((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("ChatRoomInviteStartCount"), 0));
        }
        this.f193524g.notifyDataSetChanged();
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public void a7() {
        super.a7();
        this.D = getIntent().getStringExtra("openim_appid");
        this.F = getIntent().getStringExtra("titile");
        this.E = getIntent().getBooleanExtra("open_half_screen", false);
        this.L = getIntent().getIntExtra("list_type", -1);
        Intent intent = getIntent();
        h5.e();
        this.M = intent.getIntExtra("list_attr", h5.f193825a);
        this.K = getIntent().getIntExtra("AlreadySelectOtherUserCount", 0);
        this.G = new ArrayList();
        this.I = new HashSet();
        this.f193608J = new HashSet();
        this.H = new HashSet();
        String stringExtra = getIntent().getStringExtra("always_select_contact");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
            this.H.addAll(com.tencent.mm.sdk.platformtools.x8.P1(stringExtra.split(",")));
        }
        String stringExtra2 = getIntent().getStringExtra("already_select_contact");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra2)) {
            this.I.addAll(com.tencent.mm.sdk.platformtools.x8.P1(stringExtra2.split(",")));
            this.f193608J.addAll(this.I);
        }
        HashSet hashSet = new HashSet();
        String stringExtra3 = getIntent().getStringExtra("block_contact");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra3)) {
            hashSet.addAll(com.tencent.mm.sdk.platformtools.x8.P1(stringExtra3.split(",")));
        }
        HashSet hashSet2 = new HashSet(hashSet);
        hashSet2.addAll(h5.b());
        hashSet2.addAll(nt0.b2.g());
        ((ArrayList) this.G).addAll(hashSet2);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public boolean b7() {
        return true;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public boolean c7() {
        return false;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public boolean d7() {
        return false;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.contact.k4
    public boolean m5(com.tencent.mm.ui.contact.item.d dVar) {
        String str;
        if (!dVar.d() || (str = dVar.f193927r) == null) {
            return false;
        }
        return this.H.contains(str);
    }

    public final boolean n7(List list, List list2) {
        com.tencent.mm.sdk.platformtools.m2.j("OpenIMSelectContactUI", "handleSelect %s, cancel %s", list, list2);
        Intent intent = new Intent();
        intent.putExtra("Select_Contact", com.tencent.mm.sdk.platformtools.x8.c1(list, ","));
        intent.putExtra("Cancel_Select_Contact", com.tencent.mm.sdk.platformtools.x8.c1(list2, ","));
        setResult(-1, intent);
        finish();
        return true;
    }

    public final void o7() {
        if (!h5.d(this.M, 64) || this.I.size() <= 0) {
            updateOptionMenuText(1, getString(R.string.f46323sk));
            enableOptionMenu(1, false);
            return;
        }
        updateOptionMenuText(1, getString(R.string.f46323sk) + "(" + this.I.size() + ")");
        int intExtra = getIntent().getIntExtra("min_limit_num", 0);
        if (!h5.d(this.M, 262144)) {
            enableOptionMenu(1, true);
        } else if (this.I.size() >= intExtra) {
            enableOptionMenu(1, true);
        } else {
            enableOptionMenu(1, false);
        }
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        setActionbarColor(getResources().getColor(R.color.f35332c));
        hideActionbarLine();
        if (this.E) {
            int iE = lk.e(getContext(), R.dimen.f36518cz);
            getController().Q0(gk.d(getContext(), R.raw.icons_outlined_arrow_down, getResources().getColor(R.color.FG_0), lk.e(getContext(), R.dimen.f36511cs), lk.e(getContext(), R.dimen.f36489c8), getResources().getColor(R.color.BW_0_Alpha_0_0_3), iE, 0.5f * iE));
        }
        if (h5.d(this.M, 64)) {
            addTextOptionMenu(1, getString(R.string.f46478x1), new l8(this), null, com.tencent.mm.ui.xa.GREEN);
        }
        o7();
        Iterator it = this.I.iterator();
        while (it.hasNext()) {
        }
        this.f193526i.findViewById(R.id.m7g).setBackground(null);
        this.f193526i.findViewById(R.id.f42421k12).setBackgroundResource(R.drawable.ahm);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.contact.k4
    public boolean t4(com.tencent.mm.ui.contact.item.d dVar) {
        String str;
        String str2;
        if (dVar.d() && (str2 = dVar.f193927r) != null) {
            return this.I.contains(str2);
        }
        if (dVar.f193917h && (str = dVar.f193927r) != null) {
            return this.I.contains(str);
        }
        if (dVar instanceof com.tencent.mm.ui.contact.item.d1) {
            return this.I.isEmpty();
        }
        return false;
    }
}
