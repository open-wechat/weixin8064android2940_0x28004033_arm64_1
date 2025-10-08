package com.tencent.mm.plugin.nearby.ui;

import android.content.ContentValues;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.w7;
import com.tencent.mm.storage.x7;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.tools.m5;
import com.tencent.mm.ui.widget.dialog.r3;
import r53.i3;
import tw4.t4;

/* loaded from: classes7.dex */
public class NearbySayHiListUI extends MMActivity implements com.tencent.mm.modelbase.u0 {

    /* renamed from: f */
    public n1 f143284f;

    /* renamed from: g */
    public ListView f143285g;

    /* renamed from: p */
    public sb3.f f143291p;

    /* renamed from: q */
    public View f143292q;

    /* renamed from: r */
    public boolean f143293r;

    /* renamed from: s */
    public long f143294s;

    /* renamed from: e */
    public x7 f143283e = null;

    /* renamed from: h */
    public int f143286h = 0;

    /* renamed from: i */
    public int f143287i = 0;

    /* renamed from: m */
    public int f143288m = 0;

    /* renamed from: n */
    public int f143289n = 0;

    /* renamed from: o */
    public r3 f143290o = null;

    /* renamed from: t */
    public final t4 f143295t = new x0(this);

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bps;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        int i16;
        this.f143285g = (ListView) findViewById(R.id.m_0);
        if (!oo4.a.c()) {
            View viewInflate = getLayoutInflater().inflate(R.layout.chj, (ViewGroup) null);
            viewInflate.setOnClickListener(new z0(this, viewInflate));
            int i17 = this.f143287i;
            if (i17 > 0 && this.f143286h < i17) {
                this.f143285g.addFooterView(viewInflate);
            }
        }
        addTextOptionMenu(0, getString(R.string.sl), new c1(this));
        if (this.f143287i == 0) {
            TextView textView = (TextView) findViewById(R.id.dfo);
            textView.setText(R.string.i8k);
            textView.setVisibility(0);
            enableOptionMenu(false);
        }
        if (this.f143293r && (i16 = this.f143289n) != 0 && this.f143288m >= i16 && x8.P0(this)) {
            CleanLocationHeaderView cleanLocationHeaderView = new CleanLocationHeaderView(this);
            this.f143292q = cleanLocationHeaderView;
            cleanLocationHeaderView.setOnClickListener(new e1(this));
            this.f143285g.addHeaderView(this.f143292q);
        }
        n1 n1Var = new n1(this, this, this.f143283e, this.f143286h);
        this.f143284f = n1Var;
        n1Var.f143363s = new f1(this);
        n1Var.f143362r = new g1(this);
        n1Var.f143364t = new h1(this);
        this.f143285g.setAdapter((ListAdapter) n1Var);
        this.f143285g.setOnItemLongClickListener(new i1(this, new m5(this)));
        this.f143285g.setOnItemClickListener(new j1(this));
        setBackBtn(new k1(this));
        setToTop(new w0(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        setResult(0);
        super.onBackPressed();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f143289n = x8.D1(((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("ThresholdToCleanLocation"), 0);
        this.f143293r = getIntent().getBooleanExtra("show_clear_header", false);
        rg0.j1.b().c();
        this.f143283e = (x7) ((u1) ((i3) rg0.j1.s(i3.class))).Ca();
        setMMTitle(R.string.i8h);
        this.f143288m = this.f143283e.e1();
        this.f143287i = this.f143283e.getCount();
        if (oo4.a.c()) {
            this.f143286h = this.f143287i;
        } else {
            int i16 = this.f143288m;
            if (i16 == 0) {
                i16 = 8;
            }
            this.f143286h = i16;
        }
        x7 x7Var = this.f143283e;
        x7Var.getClass();
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Integer) 4);
        if (x7Var.f183896d.e(x7Var.getTableName(), contentValues, "status!=? ", new String[]{"4"}) != 0) {
            x7Var.doNotify();
        }
        initView();
    }

    @Override // android.app.Activity, android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        AdapterView.AdapterContextMenuInfo adapterContextMenuInfo = (AdapterView.AdapterContextMenuInfo) contextMenuInfo;
        w7 w7Var = (w7) this.f143284f.getItem(adapterContextMenuInfo.position);
        if (w7Var != null) {
            contextMenu.add(0, 0, 0, R.string.t0);
            this.f143294s = w7Var.field_svrid;
        } else {
            m2.e("MicroMsg.SayHiListUI", "onItemLongClick, item is null, pos = " + adapterContextMenuInfo.position, null);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        this.f143284f.c();
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        return super.onKeyDown(i16, keyEvent);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        rg0.j1.d().s(148, this);
        super.onPause();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.f143287i != this.f143283e.getCount()) {
            int count = this.f143283e.getCount();
            this.f143287i = count;
            if (count == 0) {
                TextView textView = (TextView) findViewById(R.id.dfo);
                textView.setText(R.string.i8k);
                textView.setVisibility(0);
                enableOptionMenu(false);
            }
            this.f143284f.q();
        }
        this.f143284f.notifyDataSetChanged();
        rg0.j1.d().a(148, this);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        m2.j("MicroMsg.SayHiListUI", "onSceneEnd: errType=%d, errCode=%d, errMsg=%s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        r3 r3Var = this.f143290o;
        if (r3Var != null) {
            r3Var.dismiss();
            this.f143290o = null;
        }
        if (i16 != 0 || i17 != 0) {
            m2.s("MicroMsg.SayHiListUI", "[cpan] clear location failed.", null);
        } else if (((sb3.f) n1Var).L() == 2) {
            tw4.e1.s(getContext(), getString(R.string.h5y), "", new y0(this));
            this.f143291p = null;
        }
    }
}
