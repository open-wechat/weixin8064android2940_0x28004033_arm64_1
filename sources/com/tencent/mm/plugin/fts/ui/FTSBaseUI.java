package com.tencent.mm.plugin.fts.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.search.FTSSearchView;
import java.util.List;

/* loaded from: classes9.dex */
public abstract class FTSBaseUI extends MMSecDataActivity implements t0, q35.v, q35.m, a0 {

    /* renamed from: e */
    public ListView f129591e;

    /* renamed from: f */
    public c0 f129592f;

    /* renamed from: g */
    public TextView f129593g;

    /* renamed from: i */
    public FTSSearchView f129595i;

    /* renamed from: h */
    public boolean f129594h = false;

    /* renamed from: m */
    public String f129596m = null;

    /* renamed from: n */
    public String f129597n = "";

    /* renamed from: o */
    public final q3 f129598o = new s0(this);

    @Override // q35.m
    public void A0() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSBaseUI", "on tap search key", null);
    }

    public boolean G0() {
        hideVKB();
        this.f129595i.getFtsEditText().d();
        return false;
    }

    public abstract c0 L6(t0 t0Var);

    public void M6(String str) {
        if (x8.K0(str)) {
            V6();
            return;
        }
        this.f129597n = str;
        q3 q3Var = this.f129598o;
        q3Var.removeMessages(1);
        q3Var.sendEmptyMessageDelayed(1, 300L);
    }

    public String N6() {
        String str = this.f129596m;
        return str != null ? str : getString(R.string.y8);
    }

    public void O4(View view, js2.g gVar, boolean z16) {
    }

    public void O6() {
    }

    public void P6() {
        FTSSearchView fTSSearchView = new FTSSearchView((Context) this, false);
        this.f129595i = fTSSearchView;
        fTSSearchView.setSearchViewListener(this);
        this.f129595i.getFtsEditText().setHint(N6());
        this.f129595i.getFtsEditText().g();
        this.f129595i.getFtsEditText().setFtsEditTextListener(this);
        this.f129595i.getFtsEditText().setCanDeleteTag(false);
        getSupportActionBar().y(this.f129595i);
        this.f129591e = (ListView) findViewById(R.id.mfg);
        if (getFooterView() != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSBaseUI", "searchResultLV addFooterView", null);
            this.f129591e.addFooterView(getFooterView());
        }
        c0 c0VarL6 = L6(this);
        this.f129592f = c0VarL6;
        c0VarL6.f129719o = this;
        this.f129591e.setAdapter((ListAdapter) c0VarL6);
        this.f129591e.setOnScrollListener(this.f129592f);
        this.f129591e.setOnItemClickListener(this.f129592f);
        this.f129591e.setOnTouchListener(new q0(this));
        this.f129593g = (TextView) findViewById(R.id.kcl);
        setBackBtn(new r0(this));
    }

    @Override // com.tencent.mm.plugin.fts.ui.a0
    public void Q3(int i16, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSBaseUI", "onEnd resultCount=%d | isFinished=%b", Integer.valueOf(i16), Boolean.valueOf(z16));
        if (z16) {
            if (i16 > 0) {
                R6();
            } else {
                S6();
            }
        } else if (i16 > 0) {
            R6();
        } else {
            T6();
        }
        if (this.f129594h) {
            this.f129594h = false;
            this.f129591e.setSelection(0);
        }
    }

    public void Q6() {
        this.f129593g.setVisibility(8);
        this.f129591e.setVisibility(8);
    }

    @Override // q35.m
    public void R1(boolean z16) {
    }

    public void R6() {
        this.f129593g.setVisibility(8);
        this.f129591e.setVisibility(0);
    }

    public void S6() {
        this.f129593g.setVisibility(0);
        this.f129593g.setText(es2.q.m(getString(R.string.icq), getString(R.string.icp), this.f129597n));
        this.f129591e.setVisibility(8);
    }

    public void T6() {
        this.f129593g.setVisibility(8);
        this.f129591e.setVisibility(8);
    }

    public void U6() {
        c0 c0Var = this.f129592f;
        if (c0Var == null) {
            return;
        }
        this.f129594h = true;
        c0Var.q(this.f129597n, false, false);
        T6();
    }

    public void V6() {
        this.f129597n = "";
        this.f129598o.removeMessages(1);
        this.f129594h = false;
        this.f129592f.r();
        this.f129595i.getFtsEditText().setHint(N6());
        Q6();
    }

    @Override // q35.m
    public void X4(int i16, q35.w wVar) {
    }

    @Override // com.tencent.mm.plugin.fts.ui.t0
    public /* bridge */ /* synthetic */ Context getContext() {
        return super.getContext();
    }

    public View getFooterView() {
        return null;
    }

    @Override // com.tencent.mm.plugin.fts.ui.t0
    public ListView getListView() {
        return this.f129591e;
    }

    public void onClickBackBtn(View view) {
        hideVKB();
        finish();
    }

    public void onClickCancelBtn(View view) {
    }

    public void onClickClearTextBtn(View view) {
        V6();
        if (this.f129595i.getFtsEditText().k()) {
            showVKB();
        } else {
            this.f129595i.getFtsEditText().m();
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        showMMLogo();
        setMMTitle("");
        setActionbarColor(getContext().getResources().getColor(R.color.a));
        O6();
        P6();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        this.f129598o.removeMessages(1);
        this.f129592f.g();
        super.onDestroy();
    }

    public void p2(String str, String str2, List list, q35.n nVar) {
        if (nVar == q35.n.UserInput) {
            String strO = es2.n.o(str);
            if (x8.K0(this.f129597n) || !this.f129597n.equals(strO)) {
                M6(strO);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSBaseUI", "Same query %s %s", this.f129597n, strO);
            }
        }
    }
}
