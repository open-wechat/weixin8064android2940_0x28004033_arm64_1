package com.tencent.mm.plugin.fav.ui;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.R;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes13.dex */
public class FavSelectUI extends FavBaseUI {
    public String N;
    public String P;
    public com.tencent.mm.plugin.fav.ui.adapter.c Q = null;
    public final Set R = new HashSet();
    public final vz1.l2 S = new vz1.l2();
    public final View.OnClickListener T = new p5(this);

    @Override // com.tencent.mm.plugin.fav.ui.FavBaseUI
    public boolean M6() {
        return ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).Ta().getCount() > 0;
    }

    @Override // com.tencent.mm.plugin.fav.ui.FavBaseUI
    public void Q6() {
    }

    @Override // com.tencent.mm.plugin.fav.ui.FavBaseUI
    public void S6() {
    }

    @Override // com.tencent.mm.plugin.fav.ui.FavBaseUI
    public com.tencent.mm.plugin.fav.ui.adapter.b T6() {
        if (this.Q == null) {
            this.Q = new com.tencent.mm.plugin.fav.ui.adapter.c(getContext(), this.f94741u, false);
        }
        return this.Q;
    }

    @Override // com.tencent.mm.plugin.fav.ui.FavBaseUI
    public Set U6() {
        return this.R;
    }

    @Override // com.tencent.mm.plugin.fav.ui.FavBaseUI
    public vz1.p3 V6() {
        return this.S;
    }

    @Override // com.tencent.mm.plugin.fav.ui.FavBaseUI
    public View.OnClickListener W6() {
        return this.T;
    }

    @Override // com.tencent.mm.plugin.fav.ui.FavBaseUI
    public String X6() {
        return is4.a.r(this, R.string.cct);
    }

    @Override // com.tencent.mm.plugin.fav.ui.FavBaseUI
    public void b7() {
    }

    @Override // com.tencent.mm.plugin.fav.ui.FavBaseUI
    public void c7() {
        this.f94733m.setCompoundDrawablesWithIntrinsicBounds(0, R.drawable.bi7, 0, 0);
        this.f94733m.setCompoundDrawablePadding(is4.a.b(getContext(), 10));
        this.f94733m.setText(R.string.ca7);
    }

    @Override // com.tencent.mm.plugin.fav.ui.FavBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (i16 == 0 && -1 == i17) {
            finish();
        } else {
            super.onActivityResult(i16, i17, intent);
        }
    }

    @Override // com.tencent.mm.plugin.fav.ui.FavBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.P = getIntent().getStringExtra("key_to_user");
        String stringExtra = getIntent().getStringExtra("key_fav_item_id");
        this.N = stringExtra;
        Set set = this.R;
        if (stringExtra != null) {
            for (String str : stringExtra.split(",")) {
                int iO = com.tencent.mm.sdk.platformtools.x8.O(str, Integer.MAX_VALUE);
                if (Integer.MAX_VALUE != iO) {
                    ((HashSet) set).add(Integer.valueOf(iO));
                }
            }
        }
        ((HashSet) set).remove(3);
        super.onCreate(bundle);
        com.tencent.mm.plugin.fav.ui.adapter.c cVar = this.Q;
        cVar.f94910f = set;
        vz1.l2 l2Var = this.S;
        l2Var.f387377a = false;
        l2Var.f387378b = false;
        cVar.f94911g = l2Var;
        this.f94736p.post(new j5(this));
        if (!this.E) {
            addIconOptionMenu(0, R.raw.actionbar_icon_dark_search, new k5(this));
        }
        setMMTitle(R.string.cct);
        setBackBtn(new l5(this));
        ((a15.a0) ((vr.y1) bv4.n0.c(vr.y1.class))).getClass();
        d45.y.f208167d.getClass();
        d45.y.f208168e = false;
    }

    @Override // com.tencent.mm.plugin.fav.ui.FavBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ((a15.a0) ((vr.y1) bv4.n0.c(vr.y1.class))).getClass();
        d45.y.f208167d.getClass();
        d45.y.f208168e = true;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) throws Resources.NotFoundException {
        int i17;
        w02.g gVar = (w02.g) view.getTag();
        if (gVar == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavSelectUI", "on item click, holder is null", null);
            return;
        }
        vz1.d2 d2Var = gVar.f388165a;
        if (d2Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavSelectUI", "on item click, info is null", null);
            return;
        }
        vz1.f2.d(d2Var.field_localId, 1, 1, i16 - this.f94732i.getHeaderViewsCount());
        if (d2Var.field_type == 19 && b0.a(d2Var.field_favProto.I)) {
            com.tencent.mm.ui.widget.snackbar.j.b(getString(R.string.c), null, this, null, null);
            return;
        }
        if (d2Var.field_type == 5 && vz1.t2.a(d2Var.field_favProto.f410842m)) {
            com.tencent.mm.ui.widget.snackbar.j.b(getString(R.string.g), null, this, null, null);
            return;
        }
        int i18 = d2Var.field_type;
        if (i18 == 3) {
            com.tencent.mm.ui.widget.snackbar.j.b(getString(R.string.f), null, this, null, null);
            return;
        }
        if (i18 == 8 && nt0.b2.E(this.P)) {
            com.tencent.mm.ui.widget.snackbar.j.b(getString(R.string.d), null, this, null, null);
            return;
        }
        long jI = ho.c.i();
        if (d2Var.field_type == 18) {
            jI = ho.c.h();
            i17 = R.string.c_t;
        } else {
            i17 = R.string.c_u;
        }
        long j17 = d2Var.field_datatotalsize;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavSelectUI", "fav total size:%s, limitSize:%s", Long.valueOf(j17), Long.valueOf(jI));
        if (j17 > jI) {
            com.tencent.mm.ui.widget.snackbar.j.b(getString(i17, com.tencent.mm.sdk.platformtools.x8.e0(jI)), null, this, null, null);
            return;
        }
        ((b12.z) ((vz1.x3) bv4.n0.c(vz1.x3.class))).aa(getContext(), this.P, gVar.f388165a, R.string.ya, true, new o5(this, gVar));
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        r9 r9Var = (r9) d05.z.f207384a.a(this).a(r9.class);
        String toUser = this.P;
        String blockStr = this.N;
        r9Var.getClass();
        kotlin.jvm.internal.o.g(toUser, "toUser");
        kotlin.jvm.internal.o.g(blockStr, "blockStr");
        r9Var.f95732w = true;
        r9Var.f95730u = toUser;
        r9Var.f95731v = blockStr;
        com.tencent.mm.plugin.fav.ui.adapter.c cVar = r9Var.f95722m;
        if (cVar == null) {
            kotlin.jvm.internal.o.o("mResultAdapter");
            throw null;
        }
        vz1.p3 p3Var = r9Var.f95733x;
        cVar.f94911g = p3Var;
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(blockStr);
        HashSet hashSet = r9Var.f95734y;
        if (!zK0) {
            String str = r9Var.f95731v;
            kotlin.jvm.internal.o.d(str);
            for (String str2 : (String[]) new wk5.t(",").e(str, 0).toArray(new String[0])) {
                int iO = com.tencent.mm.sdk.platformtools.x8.O(str2, Integer.MAX_VALUE);
                if (Integer.MAX_VALUE != iO) {
                    hashSet.add(Integer.valueOf(iO));
                }
            }
        }
        com.tencent.mm.plugin.fav.ui.adapter.c cVar2 = r9Var.f95722m;
        if (cVar2 == null) {
            kotlin.jvm.internal.o.o("mResultAdapter");
            throw null;
        }
        cVar2.f94910f = hashSet;
        cVar2.f94911g = p3Var;
    }
}
