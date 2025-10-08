package com.tencent.mm.plugin.masssend.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.x0;
import com.tencent.mm.modelbase.y0;
import com.tencent.mm.sdk.platformtools.SensorController;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.s7;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.o3;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.base.MMPullDownView;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.y9;
import h43.y;
import j43.a1;
import j43.b1;
import j43.k0;
import j43.m0;
import j43.n0;
import j43.o0;
import j43.t0;
import j43.u0;
import j43.v0;
import j43.w0;
import j43.z0;
import nf1.f;
import nh5.a;
import nt0.n8;
import tw4.u7;
import vk.j;

/* loaded from: classes7.dex */
public class MassSendHistoryUI extends MMActivity implements s7, x0, y0 {

    /* renamed from: r */
    public static SensorController f139749r;

    /* renamed from: e */
    public MassSendHistoryListView f139750e;

    /* renamed from: g */
    public k0 f139752g;

    /* renamed from: h */
    public MMPullDownView f139753h;

    /* renamed from: i */
    public j f139754i;

    /* renamed from: n */
    public View f139756n;

    /* renamed from: o */
    public LinearLayout f139757o;

    /* renamed from: f */
    public String f139751f = null;

    /* renamed from: m */
    public boolean f139755m = true;

    /* renamed from: p */
    public boolean f139758p = false;

    /* renamed from: q */
    public final AdapterView.OnItemLongClickListener f139759q = new o0(this);

    public final boolean K6(String str) {
        a.g(null, str != null);
        f139749r.b(this);
        y yVarQ0 = h43.k0.da().q0(str);
        if (!n8.b().F() && !x8.K0(yVarQ0.d())) {
            u7.k(this, null);
            return false;
        }
        if (this.f139754i == null) {
            this.f139754i = new j(this, 0);
        }
        this.f139754i.g(false);
        if (!this.f139754i.f(yVarQ0.d(), this.f139755m, false, -1)) {
            co.a.makeText(this, getString(R.string.b58), 0).show();
            return false;
        }
        f.da("music").z(this.f139755m);
        j jVar = this.f139754i;
        jVar.f383675p = this;
        jVar.f383674o = this;
        return true;
    }

    public final void L6() {
        f139749r.a();
        this.f139754i.g(false);
        k0 k0Var = this.f139752g;
        k0Var.f276709q = "";
        k0Var.notifyDataSetChanged();
        this.f139750e.setKeepScreenOn(false);
    }

    @Override // com.tencent.mm.modelbase.y0
    public void a() {
        L6();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bwz;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        getIntent().getBooleanExtra("finish_direct", false);
        this.f139757o = (LinearLayout) findViewById(R.id.jcw);
        MassSendHistoryListView massSendHistoryListView = (MassSendHistoryListView) findViewById(R.id.jcf);
        this.f139750e = massSendHistoryListView;
        massSendHistoryListView.setTranscriptMode(0);
        MMPullDownView mMPullDownView = (MMPullDownView) findViewById(R.id.jcg);
        this.f139753h = mMPullDownView;
        mMPullDownView.setOnTopLoadDataListener(new v0(this));
        this.f139753h.setTopViewVisible(true);
        this.f139753h.setAtBottomCallBack(new w0(this));
        this.f139753h.setAtTopCallBack(new j43.x0(this));
        this.f139753h.setIsBottomShowAll(true);
        k0 k0Var = new k0(this, this.f139751f);
        this.f139752g = k0Var;
        k0Var.f196428h = new j43.y0(this);
        this.f139756n = findViewById(R.id.jce);
        this.f139750e.setAdapter((ListAdapter) this.f139752g);
        this.f139750e.setOnTouchListener(new z0(this));
        this.f139750e.setOnItemLongClickListener(this.f139759q);
        TextView textView = (TextView) findViewById(R.id.jcv);
        if (textView != null) {
            oj.p0(textView.getPaint());
        }
        this.f139757o.setOnClickListener(new a1(this));
        ((Button) findViewById(R.id.jcx)).setOnClickListener(new b1(this));
        setBackBtn(new m0(this));
        addIconOptionMenu(0, R.string.ye, R.raw.actionbar_setting_icon, new n0(this));
    }

    @Override // com.tencent.mm.sdk.platformtools.s7
    public void l1(boolean z16) {
        j jVar = this.f139754i;
        if (jVar == null) {
            return;
        }
        if (!jVar.b()) {
            this.f139754i.e(true);
            f.da("music").z(true);
            this.f139755m = true;
            return;
        }
        this.f139754i.e(z16);
        f.da("music").z(z16);
        this.f139755m = z16;
        if (z16) {
            return;
        }
        if (K6(this.f139752g.f276709q)) {
            k0 k0Var = this.f139752g;
            k0Var.f276709q = k0Var.f276709q;
            k0Var.notifyDataSetChanged();
        } else {
            k0 k0Var2 = this.f139752g;
            k0Var2.f276709q = "";
            k0Var2.notifyDataSetChanged();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        m2.j("MicroMsg.MassSendHistoryUI", "onActivityResult requestCode:%s", Integer.valueOf(i16));
        if (i16 == 1) {
            this.f139758p = true;
        }
    }

    @Override // com.tencent.mm.modelbase.x0
    public void onCompletion() {
        L6();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.gt9);
        this.f139758p = true;
        if (f139749r == null) {
            f139749r = new SensorController(getApplicationContext());
        }
        this.f139751f = getIntent().getStringExtra("INTENT_POSITION_MASS_INFO");
        m2.j("MicroMsg.MassSendHistoryUI", "getIntent enterHighLightMsgId:" + this.f139751f, null);
        initView();
        j jVar = new j(this, 0);
        this.f139754i = jVar;
        jVar.f383675p = this;
        jVar.f383674o = this;
        this.f139752g.f276713u = new u0(this);
        y9 y9Var = this.mController;
        if (y9Var != null) {
            y9Var.f199232e0 = 3;
            y9Var.f199236g0 = false;
        }
        this.f139750e.postDelayed(new t0(this), 200L);
    }

    @Override // android.app.Activity, android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        super.onCreateContextMenu(contextMenu, view, contextMenuInfo);
        AdapterView.AdapterContextMenuInfo adapterContextMenuInfo = (AdapterView.AdapterContextMenuInfo) contextMenuInfo;
        String[] strArrSplit = ((y) this.f139752g.getItem(adapterContextMenuInfo.position)).e().split(";");
        StringBuilder sb6 = new StringBuilder();
        for (String str : strArrSplit) {
            d3 d3VarN = ((o3) n8.b().r()).n(str, true);
            if (d3VarN != null) {
                sb6.append(d3VarN.l2() + ";");
            }
        }
        contextMenu.setHeaderTitle(sb6.toString());
        contextMenu.add(adapterContextMenuInfo.position, 1, 0, getString(R.string.b3p));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        L6();
        j jVar = this.f139754i;
        if (jVar != null) {
            jVar.f383675p = null;
            jVar.f383674o = null;
            jVar.f383672m.getClass();
            f.f310832h.m("music");
            this.f139754i = null;
        }
        this.f139752g.c();
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        h43.k0.da().remove(this.f139752g);
        f139749r.a();
        j jVar = this.f139754i;
        if (jVar != null && jVar.b()) {
            L6();
        }
        this.f139758p = false;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        h43.k0.da().add(this.f139752g);
        this.f139752g.f();
        if (this.f139758p) {
            this.f139750e.setSelection(this.f139752g.getCount() - 1);
        }
    }
}
