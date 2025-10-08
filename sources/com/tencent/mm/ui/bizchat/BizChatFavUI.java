package com.tencent.mm.ui.bizchat;

import android.os.Bundle;
import android.view.ContextMenu;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import bu0.d2;
import bu0.x2;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.tools.m5;
import com.tencent.mm.ui.widget.dialog.r3;
import cu0.l0;
import ht4.t0;
import nt0.n8;
import r53.i3;
import rg0.j1;
import tw4.c6;
import tw4.t4;
import xw4.t;
import xw4.u;
import xw4.v;
import xw4.w;
import xw4.x;
import xw4.y;

/* loaded from: classes7.dex */
public class BizChatFavUI extends MMActivity implements d2 {

    /* renamed from: e, reason: collision with root package name */
    public TextView f186324e;

    /* renamed from: f, reason: collision with root package name */
    public ListView f186325f;

    /* renamed from: g, reason: collision with root package name */
    public xw4.o f186326g;

    /* renamed from: h, reason: collision with root package name */
    public t4 f186327h;

    /* renamed from: i, reason: collision with root package name */
    public String f186328i;

    /* renamed from: m, reason: collision with root package name */
    public long f186329m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f186330n;

    /* renamed from: o, reason: collision with root package name */
    public cu0.f f186331o;

    /* renamed from: p, reason: collision with root package name */
    public cu0.l f186332p;

    /* renamed from: q, reason: collision with root package name */
    public r3 f186333q;

    @Override // bu0.d2
    public void I1(int i16, n1 n1Var) {
        r3 r3Var = this.f186333q;
        if (r3Var != null) {
            r3Var.dismiss();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.a97;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f186325f = (ListView) findViewById(R.id.odk);
        TextView textView = (TextView) findViewById(R.id.dfo);
        this.f186324e = textView;
        textView.setText(R.string.f46749ao2);
        this.f186325f.setOnScrollListener(new w(this));
        this.f186326g = new xw4.o(this, new x(this), this.f186328i);
        this.f186326g.getClass();
        this.f186325f.setAdapter((ListAdapter) this.f186326g);
        this.f186327h = new y(this);
        this.f186325f.setOnItemLongClickListener(new xw4.p(this, new m5(this)));
        this.f186325f.setOnItemClickListener(new xw4.q(this));
        setBackBtn(new v(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f186328i = getIntent().getStringExtra("Contact_User");
        m2.j("MicroMsg.BizChatFavUI", "[registerListener]", null);
        this.f186331o = new t(this);
        this.f186332p = new u(this);
        cu0.g gVarFa = x2.Fa();
        gVarFa.f206035e.a(this.f186331o, getMainLooper());
        cu0.m mVarYa = x2.ya();
        mVarYa.f206064e.a(this.f186332p, getMainLooper());
        initView();
        cu0.y yVarMa = x2.ma();
        String str = this.f186328i;
        yVarMa.getClass();
        j1.n().f345592b.g(new l0(str));
    }

    @Override // android.app.Activity, android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        AdapterView.AdapterContextMenuInfo adapterContextMenuInfo = (AdapterView.AdapterContextMenuInfo) contextMenuInfo;
        this.f186329m = ((cu0.h) this.f186326g.getItem(adapterContextMenuInfo.position)).field_bizChatLocalId;
        contextMenu.add(adapterContextMenuInfo.position, 0, 1, R.string.f46750ao3);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        m2.j("MicroMsg.BizChatFavUI", "[unRegitListener]", null);
        cu0.g gVarFa = x2.Fa();
        cu0.f fVar = this.f186331o;
        t0 t0Var = gVarFa.f206035e;
        if (t0Var != null) {
            t0Var.j(fVar);
        }
        cu0.m mVarYa = x2.ya();
        cu0.l lVar = this.f186332p;
        t0 t0Var2 = mVarYa.f206064e;
        if (t0Var2 != null) {
            t0Var2.j(lVar);
        }
        this.f186326g.c();
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        c6 c6Var = this.f186326g.f428108q;
        if (c6Var != null) {
            c6Var.c();
        }
        this.f186330n = false;
        ((com.tencent.mm.booter.notification.x) n8.f()).f60610b = "";
        super.onPause();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(this.f186328i, true);
        if (d3VarN == null || !d3VarN.u2()) {
            finish();
            return;
        }
        setTitleMuteIconVisibility(8);
        this.f186330n = true;
        this.f186326g.f();
        ((com.tencent.mm.booter.notification.x) n8.f()).f60610b = this.f186328i;
    }
}
