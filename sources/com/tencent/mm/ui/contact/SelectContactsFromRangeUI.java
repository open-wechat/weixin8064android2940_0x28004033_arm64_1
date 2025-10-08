package com.tencent.mm.ui.contact;

import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.R;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class SelectContactsFromRangeUI extends MMBaseSelectContactUI implements com.tencent.mm.modelbase.u0 {
    public ra D;
    public sa E;
    public int F;
    public String G;
    public String[] H;

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.pluginsdk.ui.g2
    public void I3(int i16, String str) {
        if (i16 == 1) {
            this.D.t(str);
            if (((LinkedList) this.D.f194218r).size() > 0) {
                updateOptionMenuText(1, getString(R.string.x1) + "(" + ((LinkedList) this.D.f194218r).size() + ")");
                enableOptionMenu(1, true);
            } else {
                updateOptionMenuText(1, getString(R.string.x1));
                enableOptionMenu(1, false);
            }
            if (S6() instanceof sa) {
                P6();
                hideVKB();
            }
        }
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public z4 Q6() {
        return this.D;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public n4 R6() {
        return this.E;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public String X6() {
        return getString(R.string.fx);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public void Y6(AdapterView adapterView, View view, int i16, long j16) throws Resources.NotFoundException {
        int headerViewsCount = i16 - this.f193522e.getHeaderViewsCount();
        if (headerViewsCount < 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectContactsFromRangeUI", "offsetPosition is Smaller than 0, offsetPosition=%d | position=%s", Integer.valueOf(headerViewsCount), Integer.valueOf(i16));
            return;
        }
        com.tencent.mm.ui.contact.item.d item = S6().getItem(headerViewsCount);
        if (item == null || !(item instanceof com.tencent.mm.ui.contact.item.u)) {
            return;
        }
        if (this.F == 16 || !((com.tencent.mm.ui.contact.item.a) item).A.B2()) {
            String strH1 = ((com.tencent.mm.ui.contact.item.a) item).A.h1();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectContactsFromRangeUI", "ClickUser=%s", strH1);
            this.D.t(strH1);
            if (((LinkedList) this.D.f194218r).size() > 0) {
                updateOptionMenuText(1, getString(R.string.x1) + "(" + ((LinkedList) this.D.f194218r).size() + ")");
                enableOptionMenu(1, true);
            } else {
                updateOptionMenuText(1, getString(R.string.x1));
                enableOptionMenu(1, false);
            }
            if (S6() instanceof sa) {
                P6();
                hideVKB();
            }
            this.f193526i.d(strH1);
        }
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public void a7() {
        super.a7();
        this.F = getIntent().getIntExtra("list_type", 0);
        this.G = getIntent().getStringExtra("filter_type");
        this.H = getIntent().getStringArrayExtra("already_select_contact");
        ra raVar = new ra(this, this, getIntent().getIntExtra("max_limit_num", 30));
        this.D = raVar;
        raVar.f194114f = true;
        this.E = new sa(this, this, this.D);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public boolean c7() {
        return false;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public boolean d7() {
        return true;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.contact.k4
    public Activity getActivity() {
        return this;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.contact.k4
    public boolean m5(com.tencent.mm.ui.contact.item.d dVar) {
        return (dVar instanceof com.tencent.mm.ui.contact.item.u) && this.F != 16 && ((com.tencent.mm.ui.contact.item.a) dVar).A.B2();
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setBackBtn(new oa(this));
        addTextOptionMenu(1, getString(R.string.x1), new pa(this), null, this.F == 16 ? com.tencent.mm.ui.xa.RED : com.tencent.mm.ui.xa.GREEN);
        enableOptionMenu(1, false);
        rg0.j1.i();
        rg0.j1.n().f345592b.a(com.tencent.mm.plugin.appbrand.jsapi.pay.x.CTRL_INDEX, this);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        rg0.j1.i();
        rg0.j1.n().f345592b.s(com.tencent.mm.plugin.appbrand.jsapi.pay.x.CTRL_INDEX, this);
        this.D.k();
        super.onDestroy();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectContactsFromRangeUI", "onSceneEnd: errType = " + i16 + " errCode = " + i17 + " errMsg = " + str + " " + n1Var.getType(), null);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.contact.k4
    public boolean t4(com.tencent.mm.ui.contact.item.d dVar) {
        if (!(dVar instanceof com.tencent.mm.ui.contact.item.u)) {
            return false;
        }
        return ((LinkedList) this.D.f194218r).contains(((com.tencent.mm.ui.contact.item.u) dVar).f193896y);
    }
}
