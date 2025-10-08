package com.tencent.mm.ui.contact;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.SnsShowStoryHeadViewEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.HomeUI;
import com.tencent.mm.ui.LauncherUI;
import com.tencent.mm.ui.MMFragment;
import com.tencent.mm.ui.base.AlphabetScrollBar;
import com.tencent.mm.ui.contact.address.BaseAddressUIFragment;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import nt0.kc;

/* loaded from: classes7.dex */
public class AddressUI extends FragmentActivity {

    /* renamed from: d */
    public MMFragment f193375d;

    public static class AddressUIFragment extends BaseAddressUIFragment {
        public static final /* synthetic */ int Y = 0;
        public g0 A;
        public g0 B;
        public g0 C;
        public g0 D;
        public ContactCountView E;
        public f8 F;
        public p3 G;
        public o55.r H;
        public int I;

        /* renamed from: J */
        public int f193376J;
        public boolean K;
        public LinearLayout M;
        public Animation Q;
        public Animation R;

        /* renamed from: o */
        public ListView f193377o;

        /* renamed from: p */
        public TextView f193378p;

        /* renamed from: q */
        public e f193379q;

        /* renamed from: r */
        public w45.u f193380r;

        /* renamed from: s */
        public String f193381s;

        /* renamed from: t */
        public String f193382t;

        /* renamed from: v */
        public int f193384v;

        /* renamed from: w */
        public AlphabetScrollBar f193385w;

        /* renamed from: y */
        public z3 f193387y;

        /* renamed from: z */
        public BizContactEntranceView f193388z;

        /* renamed from: u */
        public String f193383u = "";

        /* renamed from: x */
        public boolean f193386x = false;
        public boolean L = true;
        public final h05.d0 N = new h05.d0();
        public final IListener P = new IListener<SnsShowStoryHeadViewEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.ui.contact.AddressUI.AddressUIFragment.1
            public AnonymousClass1(androidx.lifecycle.y yVar) {
                super(yVar);
                this.__eventId = 1693113157;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsShowStoryHeadViewEvent snsShowStoryHeadViewEvent = (SnsShowStoryHeadViewEvent) iEvent;
                AddressUIFragment addressUIFragment = AddressUIFragment.this;
                if (addressUIFragment.getContext() == null || addressUIFragment.getContext().isFinishing()) {
                    return false;
                }
                snsShowStoryHeadViewEvent.f52179g.getClass();
                if (addressUIFragment.f193379q == null) {
                    return false;
                }
                ((p14.e) ((q14.f) bv4.n0.c(q14.f.class))).getClass();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavourUserChecker", "setFavourStoryRead:%s", Integer.valueOf(v14.i.f377855b));
                if (v14.i.f377855b != 0) {
                    v14.i.f377855b = 2;
                }
                addressUIFragment.f193379q.notifyDataSetChanged();
                return false;
            }
        };
        public final tw4.t4 S = new k(this);
        public final tw4.o9 T = new l(this);
        public final com.tencent.mm.pluginsdk.ui.b0 U = new com.tencent.mm.pluginsdk.ui.b0(new m(this));
        public List V = new LinkedList();
        public List W = new LinkedList();
        public final Runnable X = new t(this);

        /* renamed from: com.tencent.mm.ui.contact.AddressUI$AddressUIFragment$1 */
        /* loaded from: classes4.dex */
        public class AnonymousClass1 extends IListener<SnsShowStoryHeadViewEvent> {
            public AnonymousClass1(androidx.lifecycle.y yVar) {
                super(yVar);
                this.__eventId = 1693113157;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsShowStoryHeadViewEvent snsShowStoryHeadViewEvent = (SnsShowStoryHeadViewEvent) iEvent;
                AddressUIFragment addressUIFragment = AddressUIFragment.this;
                if (addressUIFragment.getContext() == null || addressUIFragment.getContext().isFinishing()) {
                    return false;
                }
                snsShowStoryHeadViewEvent.f52179g.getClass();
                if (addressUIFragment.f193379q == null) {
                    return false;
                }
                ((p14.e) ((q14.f) bv4.n0.c(q14.f.class))).getClass();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavourUserChecker", "setFavourStoryRead:%s", Integer.valueOf(v14.i.f377855b));
                if (v14.i.f377855b != 0) {
                    v14.i.f377855b = 2;
                }
                addressUIFragment.f193379q.notifyDataSetChanged();
                return false;
            }
        }

        public static void d0(AddressUIFragment addressUIFragment, String str, boolean z16) {
            addressUIFragment.getClass();
            ((ht4.y0) nt0.n8.b().r()).e(addressUIFragment.f193379q);
            com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.storage.o3) nt0.n8.b().r()).n(str, true);
            d3VarN.s3();
            nt0.b2.e0(d3VarN, true);
            if (com.tencent.mm.storage.d3.E4(str)) {
                ((com.tencent.mm.storage.o3) nt0.n8.b().r()).k(str);
                ((com.tencent.mm.storage.f2) nt0.n8.b().m()).x0(str);
            } else {
                ((com.tencent.mm.storage.o3) nt0.n8.b().r()).o0(str, d3VarN);
            }
            e eVar = addressUIFragment.f193379q;
            eVar.T.add(str);
            eVar.s(str, 5);
            ((ht4.y0) nt0.n8.b().r()).a(addressUIFragment.f193379q);
        }

        @Override // com.tencent.mm.ui.contact.address.BaseAddressUIFragment, com.tencent.mm.ui.p7
        public void H() {
        }

        @Override // com.tencent.mm.ui.contact.address.BaseAddressUIFragment, com.tencent.mm.ui.p7
        public void K() {
            e eVar = this.f193379q;
            if (eVar != null) {
                eVar.Q.clear();
                eVar.N.clear();
                eVar.P = false;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.INIT", "KEVIN Address turnTobg", null);
            BizContactEntranceView bizContactEntranceView = this.f193388z;
            if (bizContactEntranceView != null) {
                bizContactEntranceView.destroyDrawingCache();
            }
            g0 g0Var = this.A;
            if (g0Var != null) {
                g0Var.destroyDrawingCache();
            }
            g0 g0Var2 = this.C;
            if (g0Var2 != null) {
                g0Var2.destroyDrawingCache();
            }
            g0 g0Var3 = this.D;
            if (g0Var3 != null) {
                g0Var3.destroyDrawingCache();
            }
            ContactCountView contactCountView = this.E;
            if (contactCountView != null) {
                contactCountView.destroyDrawingCache();
            }
            z3 z3Var = this.f193387y;
            if (z3Var != null) {
                z3Var.destroyDrawingCache();
            }
        }

        @Override // com.tencent.mm.ui.contact.address.BaseAddressUIFragment, com.tencent.mm.ui.AbstractTabChildActivity.AbStractTabFragment
        public void O(Bundle bundle) {
            h05.d0 d0Var = this.N;
            d0Var.getClass();
            d0Var.f257284a = kc.c();
            d0Var.f257285b = "MvvmAddressUI";
            String string = UUID.randomUUID().toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            d0Var.f257286c = string;
            this.f193386x = false;
            this.f193382t = null;
            this.f193381s = "@all.contact.without.chatroom.without.openim";
            this.f193382t = getStringExtra("Contact_GroupFilter_Str");
            getString(R.string.ftj);
            this.f193384v = getIntExtra("List_Type", 2);
            c0();
            getResources().getDisplayMetrics();
            ListView listView = this.f193377o;
            if (listView != null) {
                z3 z3Var = this.f193387y;
                if (z3Var != null) {
                    listView.removeHeaderView(z3Var);
                }
                BizContactEntranceView bizContactEntranceView = this.f193388z;
                if (bizContactEntranceView != null) {
                    this.f193377o.removeHeaderView(bizContactEntranceView);
                }
                g0 g0Var = this.A;
                if (g0Var != null) {
                    this.f193377o.removeHeaderView(g0Var);
                }
                g0 g0Var2 = this.D;
                if (g0Var2 != null) {
                    this.f193377o.removeHeaderView(g0Var2);
                }
                g0 g0Var3 = this.C;
                if (g0Var3 != null) {
                    this.f193377o.removeHeaderView(g0Var3);
                }
            }
            ListView listView2 = (ListView) findViewById(R.id.mf);
            this.f193377o = listView2;
            listView2.setScrollingCacheEnabled(false);
            TextView textView = (TextView) findViewById(R.id.df4);
            this.f193378p = textView;
            textView.setText(R.string.et);
            ((TextView) findViewById(R.id.dg6)).setText(R.string.ev);
            ((TextView) findViewById(R.id.dgv)).setOnClickListener(new v(this));
            this.f193379q = new e(getContext(), this.f193381s, this.f193382t, this.f193384v, true);
            this.f193377o.setAdapter((ListAdapter) null);
            e eVar = this.f193379q;
            eVar.f195898i = new w(this);
            eVar.L = true;
            eVar.G = this;
            eVar.E = new x(this);
            eVar.D = new y(this);
            w45.u uVar = new w45.u(getContext(), 1);
            this.f193380r = uVar;
            uVar.x(new w45.n(uVar, true));
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.M = linearLayout;
            linearLayout.setOrientation(1);
            this.f193377o.addHeaderView(this.M);
            g0 g0Var4 = new g0(getContext(), f0.ContactIpCall);
            this.B = g0Var4;
            this.M.addView(g0Var4);
            ((Boolean) nt0.n8.b().q().m(com.tencent.mm.storage.y2.USERFINO_IPCALL_HAS_ENTRY_BOOLEAN, Boolean.FALSE)).booleanValue();
            this.B.setVisible(false);
            z3 z3Var2 = new z3(getContext());
            this.f193387y = z3Var2;
            this.M.addView(z3Var2);
            g0 g0Var5 = new g0(getContext(), f0.OnlyChat);
            this.D = g0Var5;
            this.M.addView(g0Var5);
            boolean zO = rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_CHATONLY_ENTRANCE_BOOLEAN, false);
            if (!zO) {
                ((rd5.t0) rd5.t0.f344539d).p(new a0(this));
            }
            this.D.setVisible(zO);
            g0 g0Var6 = new g0(getContext(), f0.Chatromm);
            this.A = g0Var6;
            this.M.addView(g0Var6);
            this.A.setVisible(true);
            g0 g0Var7 = new g0(getContext(), f0.ContactLabel);
            this.C = g0Var7;
            this.M.addView(g0Var7);
            this.C.setVisible(true);
            ListView listView3 = this.f193377o;
            ContactCountView contactCountView = new ContactCountView(getContext());
            this.E = contactCountView;
            listView3.addFooterView(contactCountView, null, false);
            oq4.l.g("brandservice");
            BizContactEntranceView bizContactEntranceView2 = new BizContactEntranceView(getContext(), 251658241);
            this.f193388z = bizContactEntranceView2;
            this.M.addView(bizContactEntranceView2);
            this.f193388z.setVisible(true);
            b0 b0Var = new b0(this);
            f8 f8Var = new f8(getContext(), new c0(this));
            this.F = f8Var;
            f8Var.setOnVisibilityChangeListener(b0Var);
            if (this.F.getOpenIMCount() <= 0) {
                b0Var.a(false);
                this.F.setVisibility(8);
            } else {
                b0Var.a(true);
            }
            this.M.addView(this.F);
            p3 p3Var = new p3(getContext(), new f(this));
            this.G = p3Var;
            if (p3Var.getEnterpriseFriendCount() <= 0) {
                this.G.setVisibility(8);
            }
            this.M.addView(this.G);
            this.H = new o55.r(getContext());
            this.f193379q.getClass();
            this.f193377o.setOnItemClickListener(new g(this));
            this.f193377o.setOnItemLongClickListener(new h(this));
            this.f193377o.setOnTouchListener(new i(this));
            this.f193377o.setOnScrollListener(this.U);
            this.f193377o.setDrawingCacheEnabled(false);
            AlphabetScrollBar alphabetScrollBar = (AlphabetScrollBar) findViewById(R.id.mx);
            this.f193385w = alphabetScrollBar;
            alphabetScrollBar.setOnScrollBarTouchListener(this.T);
            ((ht4.y0) nt0.n8.b().r()).a(this.f193379q);
            if (this.G != null) {
                bu0.x xVarKa = bu0.x2.Ka();
                xVarKa.f17969d.a(this.G, null);
            }
        }

        @Override // com.tencent.mm.ui.contact.address.BaseAddressUIFragment, com.tencent.mm.ui.AbstractTabChildActivity.AbStractTabFragment
        public void P() {
            AlphabetScrollBar alphabetScrollBar = this.f193385w;
            if (alphabetScrollBar != null) {
                alphabetScrollBar.f186118q = null;
            }
            e eVar = this.f193379q;
            if (eVar != null) {
                eVar.d(true);
                this.f193379q.getClass();
                this.f193379q.f195898i = null;
            }
            w45.u uVar = this.f193380r;
            if (uVar != null) {
                rw4.g gVar = uVar.f388962z;
                if (gVar != null) {
                    gVar.a();
                    uVar.f388962z = null;
                }
                this.f193380r.c();
            }
            if (rg0.j1.a() && this.f193379q != null) {
                ((ht4.y0) nt0.n8.b().r()).e(this.f193379q);
            }
            if (rg0.j1.a() && this.G != null) {
                bu0.x xVarKa = bu0.x2.Ka();
                p3 p3Var = this.G;
                ht4.t0 t0Var = xVarKa.f17969d;
                if (t0Var != null) {
                    t0Var.j(p3Var);
                }
            }
            z3 z3Var = this.f193387y;
            if (z3Var != null) {
                if (rg0.j1.a()) {
                    yv0.w.aa().remove(z3Var.f194325i);
                }
                this.f193387y = null;
            }
            if (this.f193388z != null) {
                this.f193388z = null;
            }
            if (this.A != null) {
                this.A = null;
            }
            if (this.D != null) {
                this.D = null;
            }
            if (this.C != null) {
                this.C = null;
            }
            if (this.G != null) {
                this.G = null;
            }
        }

        @Override // com.tencent.mm.ui.contact.address.BaseAddressUIFragment, com.tencent.mm.ui.AbstractTabChildActivity.AbStractTabFragment
        public void S() {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AddressUI", "AddressUI on Pause", null);
            nt0.n8.b().q().w(340226, Long.valueOf(System.currentTimeMillis()));
            nt0.n8.b().q().w(12296, Boolean.valueOf(this.f193386x));
            w45.u uVar = this.f193380r;
            if (uVar != null) {
                nt0.n8.e().s(106, uVar);
            }
            this.f193379q.F.b();
            com.tencent.mm.sdk.platformtools.x3.h(new u(this));
            z3 z3Var = this.f193387y;
            if (z3Var != null) {
                z3Var.setFrontGround(false);
            }
            LauncherUI launcherUI = (LauncherUI) getContext();
            if (launcherUI != null) {
                HomeUI homeUI = launcherUI.getHomeUI();
                homeUI.S.remove(this.X);
            }
        }

        @Override // com.tencent.mm.ui.contact.address.BaseAddressUIFragment, com.tencent.mm.ui.AbstractTabChildActivity.AbStractTabFragment
        public void T() {
            if (System.currentTimeMillis() - com.tencent.mm.sdk.platformtools.x8.k1((Long) nt0.n8.b().q().l(340226, null), 0L) >= 180000) {
                Z();
            }
            if (this.L) {
                this.L = false;
                this.K = false;
                e0();
                ((rd5.t0) rd5.t0.f344539d).g(new q(this));
            } else if (this.K) {
                this.K = false;
                ot4.d.c(new r(this), "AddressUI_updateUIData", 4);
                this.E.a();
            }
            BizContactEntranceView bizContactEntranceView = this.f193388z;
            if (bizContactEntranceView != null) {
                bizContactEntranceView.b(true);
            }
            p3 p3Var = this.G;
            if (p3Var != null) {
                if (p3Var.getEnterpriseFriendCount() <= 0) {
                    this.G.setVisibility(8);
                } else {
                    this.G.setVisibility(0);
                }
            }
            this.f193386x = ((Boolean) nt0.n8.b().q().l(12296, Boolean.FALSE)).booleanValue();
            if (this.f193384v == 2) {
                com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.storage.o3) nt0.n8.b().r()).n(nt0.w1.s(), true);
                if (d3VarN != null && (!d3VarN.u2() || !com.tencent.mm.sdk.platformtools.x8.K0(d3VarN.F0()) || !com.tencent.mm.sdk.platformtools.x8.K0(d3VarN.G0()) || !com.tencent.mm.sdk.platformtools.x8.K0(d3VarN.I0()))) {
                    d3VarN.Q2();
                    d3VarN.y1("");
                    d3VarN.A1("");
                    d3VarN.C1("");
                    ((com.tencent.mm.storage.o3) nt0.n8.b().r()).o0(nt0.w1.s(), d3VarN);
                }
            }
            w45.u uVar = this.f193380r;
            if (uVar != null) {
                nt0.n8.e().a(106, uVar);
            }
            this.f193379q.f195901o = false;
            com.tencent.mm.sdk.platformtools.x3.h(new s(this));
            z3 z3Var = this.f193387y;
            if (z3Var != null) {
                z3Var.setFrontGround(true);
                this.f193387y.b();
            }
            LauncherUI launcherUI = (LauncherUI) getContext();
            if (launcherUI != null) {
                HomeUI homeUI = launcherUI.getHomeUI();
                Runnable runnable = this.X;
                LinkedList linkedList = homeUI.S;
                if (linkedList.contains(runnable)) {
                    return;
                }
                linkedList.add(runnable);
            }
        }

        @Override // com.tencent.mm.ui.contact.address.BaseAddressUIFragment, com.tencent.mm.ui.AbstractTabChildActivity.AbStractTabFragment
        public void U() {
        }

        @Override // com.tencent.mm.ui.contact.address.BaseAddressUIFragment, com.tencent.mm.ui.AbstractTabChildActivity.AbStractTabFragment
        public void V() {
        }

        @Override // com.tencent.mm.ui.contact.address.BaseAddressUIFragment, com.tencent.mm.ui.AbstractTabChildActivity.AbStractTabFragment
        public void W() {
            ListView listView = this.f193377o;
            if (listView != null) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(listView);
                Object obj = new Object();
                Collections.reverse(arrayList);
                ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/ui/contact/AddressUI$AddressUIFragment", "requestToTop", "()V", "com/tencent/mm/sdk/platformtools/BackwardSupportUtil$SmoothScrollFactory_EXEC_", "scrollToTop", "(Landroid/widget/ListView;)V");
                com.tencent.mm.sdk.platformtools.m.a((ListView) arrayList.get(0));
                ie0.a.f(obj, "com/tencent/mm/ui/contact/AddressUI$AddressUIFragment", "requestToTop", "()V", "com/tencent/mm/sdk/platformtools/BackwardSupportUtil$SmoothScrollFactory_EXEC_", "scrollToTop", "(Landroid/widget/ListView;)V");
            }
        }

        @Override // com.tencent.mm.ui.contact.address.BaseAddressUIFragment
        public String X() {
            return "MicroMsg.AddressUI";
        }

        @Override // com.tencent.mm.ui.contact.address.BaseAddressUIFragment
        public void Z() {
            ListView listView = this.f193377o;
            if (listView != null) {
                listView.setSelection(0);
            }
        }

        @Override // com.tencent.mm.ui.contact.address.BaseAddressUIFragment
        public void b0(boolean z16) throws Resources.NotFoundException {
            if (this.f193385w != null) {
                if (this.Q == null) {
                    Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), R.anim.b7);
                    this.Q = animationLoadAnimation;
                    animationLoadAnimation.setDuration(200L);
                }
                if (this.R == null) {
                    Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(getContext(), R.anim.b7);
                    this.R = animationLoadAnimation2;
                    animationLoadAnimation2.setDuration(200L);
                }
                if (z16) {
                    if (this.f193385w.getVisibility() != 0) {
                        this.f193385w.setVisibility(0);
                        this.f193385w.startAnimation(this.Q);
                        return;
                    }
                    return;
                }
                if (4 != this.f193385w.getVisibility()) {
                    this.f193385w.setVisibility(8);
                    this.f193385w.startAnimation(this.R);
                }
            }
        }

        public final void e0() {
            this.V = new LinkedList();
            this.W = new LinkedList();
            ((LinkedList) this.V).add("tmessage");
            ((LinkedList) this.W).addAll(this.V);
            if (!((LinkedList) this.V).contains("officialaccounts")) {
                ((LinkedList) this.V).add("officialaccounts");
            }
            ((LinkedList) this.V).add("helper_entry");
            e eVar = this.f193379q;
            if (eVar != null) {
                eVar.L(this.V);
            }
            w45.u uVar = this.f193380r;
            if (uVar != null) {
                uVar.x(new w45.m(uVar, this.W));
            }
        }

        @Override // com.tencent.mm.ui.AbstractTabChildActivity.AbStractTabFragment, com.tencent.mm.ui.MMFragment
        public int getLayoutId() {
            return R.layout.db;
        }

        @Override // com.tencent.mm.ui.MMFragment
        public View getLayoutView() {
            return LayoutInflater.from(getContext()).inflate(R.layout.db, (ViewGroup) null);
        }

        @Override // com.tencent.mm.ui.contact.address.BaseAddressUIFragment, com.tencent.mm.ui.p7
        public void m() {
            z3 z3Var = this.f193387y;
            if (z3Var != null) {
                z3Var.b();
            }
        }

        @Override // androidx.fragment.app.Fragment
        public void onActivityResult(int i16, int i17, Intent intent) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AddressUI", "onAcvityResult requestCode: %d", Integer.valueOf(i16));
            if (i16 == 6 && i17 == -1) {
                setResult(-1);
                finish();
            } else if (i17 == -1 && i16 == 4) {
                setResult(-1, intent);
                finish();
            }
        }

        @Override // com.tencent.mm.ui.MMFragment, com.tencent.mm.ui.FragmentActivitySupport, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
        public void onCreate(Bundle bundle) {
            super.onCreate(bundle);
            this.P.alive();
        }

        @Override // androidx.fragment.app.Fragment, android.view.View.OnCreateContextMenuListener
        public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
            super.onCreateContextMenu(contextMenu, view, contextMenuInfo);
            AdapterView.AdapterContextMenuInfo adapterContextMenuInfo = (AdapterView.AdapterContextMenuInfo) contextMenuInfo;
            com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.storage.o3) nt0.n8.b().r()).n(this.f193383u, true);
            if (d3VarN == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AddressUI", "onCreateContextMenu, contact is null, username = " + this.f193383u, null);
                return;
            }
            if (nt0.w1.s().equals(d3VarN.h1())) {
                return;
            }
            if (nt0.b2.K(this.f193383u)) {
                x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                Context context = view.getContext();
                String strL2 = d3VarN.l2();
                ((w90.e) xVar).getClass();
                contextMenu.setHeaderTitle(com.tencent.mm.pluginsdk.ui.span.a0.i(context, strL2));
                contextMenu.add(adapterContextMenuInfo.position, 2, 0, R.string.eq);
                return;
            }
            if (com.tencent.mm.storage.d3.q4(this.f193383u) || com.tencent.mm.storage.d3.K3(this.f193383u)) {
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

        @Override // com.tencent.mm.ui.AbstractTabChildActivity.AbStractTabFragment, com.tencent.mm.ui.MMFragment, com.tencent.mm.ui.FragmentActivitySupport, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
        public void onDestroy() {
            super.onDestroy();
            this.P.dead();
        }

        @Override // com.tencent.mm.ui.contact.address.BaseAddressUIFragment, com.tencent.mm.ui.p7
        public void t() {
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        if (supportFragmentManager.findFragmentById(android.R.id.content) == null) {
            AddressUIFragment addressUIFragment = new AddressUIFragment();
            this.f193375d = addressUIFragment;
            addressUIFragment.setArguments(getIntent().getExtras());
            androidx.fragment.app.i2 i2VarBeginTransaction = supportFragmentManager.beginTransaction();
            i2VarBeginTransaction.h(android.R.id.content, this.f193375d, null, 1);
            i2VarBeginTransaction.d();
        }
        ql3.f.INSTANCE.idkeyStat(1728L, 2L, 1L, false);
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
    }
}
