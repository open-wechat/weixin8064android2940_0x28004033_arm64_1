package com.tencent.mm.ui.contact;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.fragment.app.FragmentManager;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragment;
import com.tencent.mm.ui.ic;
import java.util.LinkedList;
import java.util.List;
import wq4.va3;

/* loaded from: classes7.dex */
public class OpenIMAddressUI extends MMActivity {

    /* renamed from: e, reason: collision with root package name */
    public MMFragment f193591e;

    public static class OpenIMAddressUIFragment extends MMFragment implements com.tencent.mm.modelbase.u0 {

        /* renamed from: v, reason: collision with root package name */
        public static final /* synthetic */ int f193592v = 0;

        /* renamed from: d, reason: collision with root package name */
        public String f193593d;

        /* renamed from: e, reason: collision with root package name */
        public ListView f193594e;

        /* renamed from: f, reason: collision with root package name */
        public a8 f193595f;

        /* renamed from: g, reason: collision with root package name */
        public w45.u f193596g;

        /* renamed from: h, reason: collision with root package name */
        public String f193597h;

        /* renamed from: i, reason: collision with root package name */
        public y45.q1 f193598i;

        /* renamed from: m, reason: collision with root package name */
        public int f193599m;

        /* renamed from: n, reason: collision with root package name */
        public int f193600n;

        /* renamed from: o, reason: collision with root package name */
        public boolean f193601o;

        /* renamed from: p, reason: collision with root package name */
        public boolean f193602p;

        /* renamed from: q, reason: collision with root package name */
        public final Runnable f193603q;

        /* renamed from: r, reason: collision with root package name */
        public final tw4.t4 f193604r;

        /* renamed from: s, reason: collision with root package name */
        public final com.tencent.mm.pluginsdk.ui.b0 f193605s;

        /* renamed from: t, reason: collision with root package name */
        public List f193606t;

        /* renamed from: u, reason: collision with root package name */
        public List f193607u;

        public OpenIMAddressUIFragment() {
            super(true);
            this.f193593d = "";
            this.f193597h = "";
            this.f193602p = true;
            this.f193603q = new z7(this);
            this.f193604r = new k7(this);
            this.f193605s = new com.tencent.mm.pluginsdk.ui.b0(new l7(this));
            this.f193606t = new LinkedList();
            this.f193607u = new LinkedList();
        }

        public static void O(OpenIMAddressUIFragment openIMAddressUIFragment, String str, boolean z16) {
            openIMAddressUIFragment.getClass();
            ((ht4.y0) nt0.n8.b().r()).e(openIMAddressUIFragment.f193595f);
            com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.storage.o3) nt0.n8.b().r()).n(str, true);
            d3VarN.s3();
            nt0.b2.e0(d3VarN, true);
            ((com.tencent.mm.storage.o3) nt0.n8.b().r()).o0(str, d3VarN);
            a8 a8Var = openIMAddressUIFragment.f193595f;
            a8Var.T.add(str);
            a8Var.s(str, 5);
            ((ht4.y0) nt0.n8.b().r()).a(openIMAddressUIFragment.f193595f);
        }

        public final void P() {
            this.f193606t = new LinkedList();
            this.f193607u = new LinkedList();
            ((LinkedList) this.f193606t).add("tmessage");
            ((LinkedList) this.f193607u).addAll(this.f193606t);
            if (!((LinkedList) this.f193606t).contains("officialaccounts")) {
                ((LinkedList) this.f193606t).add("officialaccounts");
            }
            ((LinkedList) this.f193606t).add("helper_entry");
            a8 a8Var = this.f193595f;
            if (a8Var != null) {
                a8Var.L(this.f193606t);
            }
            w45.u uVar = this.f193596g;
            if (uVar != null) {
                uVar.x(new w45.m(uVar, this.f193607u));
            }
        }

        public final synchronized void S() {
            long jCurrentTimeMillis = System.currentTimeMillis();
            P();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenIMAddressUI", "KEVIN updateBlockList() LAST" + (System.currentTimeMillis() - jCurrentTimeMillis), null);
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            if (this.f193595f != null) {
                com.tencent.mm.sdk.platformtools.x3.h(new m7(this));
            }
            if (this.f193596g != null) {
                com.tencent.mm.sdk.platformtools.x3.h(new n7(this));
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenIMAddressUI", "KEVIN doRefresh() LAST" + (System.currentTimeMillis() - jCurrentTimeMillis2), null);
        }

        @Override // com.tencent.mm.ui.MMFragment
        public int getLayoutId() {
            return R.layout.c8o;
        }

        @Override // com.tencent.mm.ui.MMFragment
        public View getLayoutView() {
            return LayoutInflater.from(getContext()).inflate(R.layout.c8o, (ViewGroup) null);
        }

        @Override // androidx.fragment.app.Fragment
        public void onActivityCreated(Bundle bundle) {
            super.onActivityCreated(bundle);
            nt0.n8.e().a(138, this);
            rg0.j1.i();
            rg0.j1.n().f345592b.a(453, this);
            this.f193593d = getStringExtra("key_openim_acctype_id");
            setMMTitle(((ox0.i2) ((mx0.b0) bv4.n0.c(mx0.b0.class))).sa(this.f193593d, "openim_acct_type_title", mx0.a0.TYPE_WORDING));
            setBackBtn(new s7(this));
            setTitleBarDoubleClickListener(this.f193603q);
            getResources().getDisplayMetrics();
            ListView listView = (ListView) findViewById(R.id.f39476mf);
            this.f193594e = listView;
            listView.setScrollingCacheEnabled(false);
            a8 a8Var = new a8(getContext(), "@openim.contact", null, 2, true, this.f193593d);
            this.f193595f = a8Var;
            a8Var.f195898i = new t7(this);
            a8Var.L = true;
            a8Var.W = this;
            a8Var.E = new u7(this);
            a8Var.D = new v7(this);
            w45.u uVar = new w45.u(getContext(), 1);
            this.f193596g = uVar;
            uVar.x(new w45.n(uVar, true));
            this.f193598i = new y45.q1(getContext());
            this.f193594e.setOnItemClickListener(new w7(this));
            this.f193594e.setOnItemLongClickListener(new x7(this));
            this.f193594e.setOnTouchListener(new y7(this));
            this.f193594e.setOnScrollListener(this.f193605s);
            this.f193594e.setDrawingCacheEnabled(false);
            ((ht4.y0) nt0.n8.b().r()).a(this.f193595f);
            ((kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.OpenIMAddressUI)).sd(this, qq1.a.WorkWxContacts);
        }

        @Override // androidx.fragment.app.Fragment
        public void onActivityResult(int i16, int i17, Intent intent) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenIMAddressUI", "onAcvityResult requestCode: %d", Integer.valueOf(i16));
            if (i16 == 6 && i17 == -1) {
                setResult(-1);
                finish();
            } else if (i17 == -1 && i16 == 4) {
                setResult(-1, intent);
                finish();
            }
        }

        @Override // androidx.fragment.app.Fragment, android.view.View.OnCreateContextMenuListener
        public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
            super.onCreateContextMenu(contextMenu, view, contextMenuInfo);
            AdapterView.AdapterContextMenuInfo adapterContextMenuInfo = (AdapterView.AdapterContextMenuInfo) contextMenuInfo;
            com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.storage.o3) nt0.n8.b().r()).n(this.f193597h, true);
            if (d3VarN == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenIMAddressUI", "onCreateContextMenu, contact is null, username = " + this.f193597h, null);
                return;
            }
            if (nt0.w1.s().equals(d3VarN.h1())) {
                return;
            }
            if (nt0.b2.K(this.f193597h)) {
                x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                Context context = view.getContext();
                String strL2 = d3VarN.l2();
                ((w90.e) xVar).getClass();
                contextMenu.setHeaderTitle(com.tencent.mm.pluginsdk.ui.span.a0.i(context, strL2));
                contextMenu.add(adapterContextMenuInfo.position, 2, 0, R.string.f45866eq);
                return;
            }
            if (com.tencent.mm.storage.d3.q4(this.f193597h) || com.tencent.mm.storage.d3.K3(this.f193597h)) {
                return;
            }
            x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
            Context context2 = view.getContext();
            String strL22 = d3VarN.l2();
            ((w90.e) xVar2).getClass();
            contextMenu.setHeaderTitle(com.tencent.mm.pluginsdk.ui.span.a0.i(context2, strL22));
            if (!d3VarN.u2() || d3VarN.L0() == 1) {
                return;
            }
            contextMenu.add(adapterContextMenuInfo.position, 7, 0, R.string.bf9);
        }

        @Override // com.tencent.mm.ui.MMFragment, com.tencent.mm.ui.FragmentActivitySupport, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
        public void onDestroy() {
            super.onDestroy();
            nt0.n8.e().s(138, this);
            rg0.j1.i();
            rg0.j1.n().f345592b.s(453, this);
            a8 a8Var = this.f193595f;
            if (a8Var != null) {
                a8Var.d(true);
                this.f193595f.getClass();
                this.f193595f.f195898i = null;
            }
            w45.u uVar = this.f193596g;
            if (uVar != null) {
                rw4.g gVar = uVar.f388962z;
                if (gVar != null) {
                    gVar.a();
                    uVar.f388962z = null;
                }
                this.f193596g.c();
            }
            if (!rg0.j1.a() || this.f193595f == null) {
                return;
            }
            ((ht4.y0) nt0.n8.b().r()).e(this.f193595f);
        }

        @Override // com.tencent.mm.ui.MMFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
        public void onPause() {
            super.onPause();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenIMAddressUI", "AddressUI on Pause", null);
            w45.u uVar = this.f193596g;
            if (uVar != null) {
                nt0.n8.e().s(106, uVar);
            }
            this.f193595f.F.b();
            com.tencent.mm.sdk.platformtools.x3.h(new r7(this));
        }

        @Override // com.tencent.mm.ui.MMFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
        public void onResume() {
            super.onResume();
            if (this.f193602p) {
                this.f193602p = false;
                this.f193601o = false;
                P();
                this.f193594e.setAdapter((ListAdapter) this.f193595f);
                this.f193594e.post(new o7(this));
                this.f193596g.y(false);
            } else if (this.f193601o) {
                this.f193601o = false;
                ot4.d.c(new p7(this), "AddressUI_updateUIData", 4);
            }
            w45.u uVar = this.f193596g;
            if (uVar != null) {
                nt0.n8.e().a(106, uVar);
            }
            this.f193595f.f195901o = false;
            com.tencent.mm.sdk.platformtools.x3.h(new q7(this));
        }

        @Override // com.tencent.mm.modelbase.u0
        public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
            if (n1Var.getType() != 453) {
                if (com.tencent.mm.sdk.platformtools.x8.U0(getContext())) {
                    ic.a(getContext(), i16, i17, str, 4);
                }
            } else if (i16 == 0 && i17 == 0 && !((va3) ((ox0.z) n1Var).f322996e.f66621b.f66604a).f412378f.isEmpty()) {
                S();
            }
        }

        @Override // com.tencent.mm.ui.MMFragment
        public boolean supportNavigationSwipeBack() {
            return false;
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.c8k;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        if (supportFragmentManager.findFragmentById(android.R.id.content) == null) {
            OpenIMAddressUIFragment openIMAddressUIFragment = new OpenIMAddressUIFragment();
            this.f193591e = openIMAddressUIFragment;
            openIMAddressUIFragment.setArguments(getIntent().getExtras());
            androidx.fragment.app.i2 i2VarBeginTransaction = supportFragmentManager.beginTransaction();
            i2VarBeginTransaction.h(R.id.f41793hd4, this.f193591e, null, 1);
            i2VarBeginTransaction.d();
        }
        ((kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.OpenIMAddressUI)).sd(this, qq1.a.WorkWxContacts);
    }
}
