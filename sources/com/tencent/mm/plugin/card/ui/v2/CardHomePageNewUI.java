package com.tencent.mm.plugin.card.ui.v2;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.c2;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.widget.recyclerview.LoadMoreRecyclerView;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.widget.dialog.i1;
import d73.g;
import fm1.f0;
import is4.a;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import jm1.p;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import lq1.v;
import rg0.a2;
import rg0.j1;
import rm1.a0;
import rm1.b0;
import rm1.c;
import rm1.d0;
import rm1.q;
import rm1.r;
import rm1.s;
import rm1.w;
import rm1.x;
import tw4.e1;
import wq4.er;
import wq4.fr;
import wq4.ir;
import wq4.jr;
import wq4.lr;
import wq4.mr;
import wq4.yr;
import wq4.zr;

@a2
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/plugin/card/ui/v2/CardHomePageNewUI;", "Lcom/tencent/mm/plugin/card/ui/v2/CardNewBaseUI;", "<init>", "()V", "rm1/a", "rm1/b", "rm1/c", "rm1/m", "plugin-card_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class CardHomePageNewUI extends CardNewBaseUI {
    public static final int P = a.b(a3.f181960a, 40);
    public static final int Q;
    public boolean B;
    public boolean C;
    public int E;
    public int F;
    public boolean H;

    /* renamed from: J */
    public int f89805J;
    public er K;
    public boolean L;
    public Dialog M;
    public p N;

    /* renamed from: m */
    public LoadMoreRecyclerView f89806m;

    /* renamed from: n */
    public c f89807n;

    /* renamed from: o */
    public ViewGroup f89808o;

    /* renamed from: p */
    public ViewGroup f89809p;

    /* renamed from: q */
    public int f89810q;

    /* renamed from: s */
    public boolean f89812s;

    /* renamed from: x */
    public rm1.a f89817x;

    /* renamed from: y */
    public rm1.a f89818y;

    /* renamed from: z */
    public rm1.a f89819z;

    /* renamed from: r */
    public int f89811r = 10;

    /* renamed from: t */
    public String f89813t = "";

    /* renamed from: u */
    public final ArrayList f89814u = new ArrayList();

    /* renamed from: v */
    public final ArrayList f89815v = new ArrayList();

    /* renamed from: w */
    public final ArrayList f89816w = new ArrayList();
    public boolean A = true;
    public int D = -1;
    public final ArrayList G = new ArrayList();
    public fr I = new fr();

    static {
        a.b(a3.f181960a, 1);
        Q = a.b(a3.f181960a, 16);
    }

    public static final void O6(CardHomePageNewUI cardHomePageNewUI) {
        if (cardHomePageNewUI.G != null) {
            i1 i1Var = new i1((Context) cardHomePageNewUI.getContext(), 1, false);
            i1Var.f198461i = new b0(cardHomePageNewUI);
            i1Var.f198469q = new d0(cardHomePageNewUI);
            i1Var.u();
        }
    }

    @Override // com.tencent.mm.plugin.card.ui.v2.CardNewBaseUI
    public void K6(int i16, boolean z16) {
        m2.j("MicroMsg.CardHomePageNewUI", "location finish: [%s, %s], ret: %s, isOk: %s", Float.valueOf(this.f89834e), Float.valueOf(this.f89835f), Integer.valueOf(i16), Boolean.valueOf(z16));
        if (!this.A) {
            if (z16) {
                return;
            }
            N6();
            return;
        }
        if (this.E == 1 && i16 < 0 && this.F == 1) {
            this.F = 0;
            if (i16 == -2) {
                g0.INSTANCE.c(16322, 30);
            }
        }
        P6();
    }

    public final void P6() {
        m2.j("MicroMsg.CardHomePageNewUI", "do get card Home page: %s, %s", Boolean.valueOf(this.f89812s), Boolean.valueOf(this.B));
        boolean z16 = this.L;
        if (z16 || !(this.f89812s || this.B)) {
            this.B = true;
            yr yrVar = null;
            if (z16) {
                ViewGroup viewGroup = this.f89809p;
                if (viewGroup == null) {
                    o.o("mLoadingView2");
                    throw null;
                }
                viewGroup.setVisibility(0);
            }
            Iterator it = this.G.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                yr yrVar2 = (yr) it.next();
                if (yrVar2.f415437d == this.F) {
                    yrVar = yrVar2;
                    break;
                }
            }
            this.f89811r = yrVar != null ? yrVar.f415438e : 10;
            Dialog dialog = this.M;
            if (dialog != null) {
                dialog.dismiss();
            }
            if (this.f89815v.isEmpty()) {
                this.M = e1.P(getContext(), getContext().getString(R.string.tj), getContext().getString(R.string.ggc), false, true, null);
            }
            p pVar = new p(this.f89810q, this.f89811r, this.f89834e, this.f89835f, 1, this.F);
            this.N = pVar;
            pVar.f66560i = true;
            pVar.j().s(new rm1.o(this)).m(this);
        }
    }

    public final void Q6() {
        fr frVar = this.I;
        if (frVar == null || x8.K0(frVar.f399314d)) {
            return;
        }
        removeAllOptionMenu();
        addIconOptionMenu(0, 0, R.raw.icons_outlined_more, new a0(this, frVar));
    }

    public final void R6(ir irVar, mr mrVar, lr lrVar) {
        int i16 = 0;
        ArrayList arrayList = this.f89815v;
        if (irVar != null) {
            LinkedList card_home_page_element = irVar.f401819d;
            o.f(card_home_page_element, "card_home_page_element");
            if (!card_home_page_element.isEmpty()) {
                Iterator it = irVar.f401819d.iterator();
                while (it.hasNext()) {
                    er erVar = (er) it.next();
                    rm1.a aVar = new rm1.a(this);
                    aVar.f346961a = erVar;
                    aVar.f346962b = 0;
                    arrayList.add(aVar);
                }
            }
        }
        ArrayList arrayList2 = this.f89816w;
        if (mrVar != null) {
            LinkedList card_home_page_element2 = mrVar.f405107d;
            o.f(card_home_page_element2, "card_home_page_element");
            if (!card_home_page_element2.isEmpty()) {
                if (x8.K0(mrVar.f405108e)) {
                    mrVar.f405108e = getString(R.string.asr);
                }
                if (this.f89818y == null) {
                    rm1.a aVar2 = new rm1.a(this);
                    this.f89818y = aVar2;
                    aVar2.f346962b = 1;
                }
                rm1.a aVar3 = this.f89818y;
                o.d(aVar3);
                String section_title = mrVar.f405108e;
                o.f(section_title, "section_title");
                aVar3.f346963c = section_title;
                Iterator it5 = mrVar.f405107d.iterator();
                while (it5.hasNext()) {
                    er erVar2 = (er) it5.next();
                    rm1.a aVar4 = new rm1.a(this);
                    aVar4.f346961a = erVar2;
                    aVar4.f346962b = 2;
                    arrayList2.add(aVar4);
                }
            }
        }
        ArrayList arrayList3 = this.f89814u;
        if (lrVar != null) {
            LinkedList card_home_page_top_cell = lrVar.f404336d;
            o.f(card_home_page_top_cell, "card_home_page_top_cell");
            if (!card_home_page_top_cell.isEmpty()) {
                Iterator it6 = card_home_page_top_cell.iterator();
                while (it6.hasNext()) {
                    int i17 = i16 + 1;
                    jr jrVar = (jr) it6.next();
                    rm1.a aVar5 = new rm1.a(this);
                    aVar5.f346966f = jrVar;
                    aVar5.f346962b = 6;
                    if (i16 == card_home_page_top_cell.size() - 1) {
                        aVar5.f346967g = true;
                    }
                    arrayList3.add(aVar5);
                    i16 = i17;
                }
            }
        }
        rm1.a aVar6 = new rm1.a(this);
        this.f89819z = aVar6;
        aVar6.f346962b = 5;
        if (!arrayList.isEmpty() || !arrayList2.isEmpty() || !(!arrayList3.isEmpty())) {
            this.f89817x = null;
            return;
        }
        rm1.a aVar7 = new rm1.a(this);
        this.f89817x = aVar7;
        aVar7.f346962b = 7;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.pz;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        View viewFindViewById = findViewById(R.id.bvz);
        o.f(viewFindViewById, "findViewById(...)");
        LoadMoreRecyclerView loadMoreRecyclerView = (LoadMoreRecyclerView) viewFindViewById;
        this.f89806m = loadMoreRecyclerView;
        loadMoreRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        c cVar = new c(this);
        this.f89807n = cVar;
        LoadMoreRecyclerView loadMoreRecyclerView2 = this.f89806m;
        if (loadMoreRecyclerView2 == null) {
            o.o("mRecyclerView");
            throw null;
        }
        loadMoreRecyclerView2.setAdapter(cVar);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this);
        LoadMoreRecyclerView loadMoreRecyclerView3 = this.f89806m;
        if (loadMoreRecyclerView3 == null) {
            o.o("mRecyclerView");
            throw null;
        }
        boolean z16 = false;
        View viewInflate = layoutInflaterFrom.inflate(R.layout.pw, (ViewGroup) loadMoreRecyclerView3, false);
        o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        this.f89808o = (ViewGroup) viewInflate;
        View viewFindViewById2 = findViewById(R.id.bvy);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f89809p = (ViewGroup) viewFindViewById2;
        LoadMoreRecyclerView loadMoreRecyclerView4 = this.f89806m;
        if (loadMoreRecyclerView4 == null) {
            o.o("mRecyclerView");
            throw null;
        }
        ViewGroup viewGroup = this.f89808o;
        if (viewGroup == null) {
            o.o("mLoadingView");
            throw null;
        }
        loadMoreRecyclerView4.setLoadingView(viewGroup);
        q qVar = new q(this);
        LoadMoreRecyclerView loadMoreRecyclerView5 = this.f89806m;
        if (loadMoreRecyclerView5 == null) {
            o.o("mRecyclerView");
            throw null;
        }
        loadMoreRecyclerView5.N(qVar);
        LoadMoreRecyclerView loadMoreRecyclerView6 = this.f89806m;
        if (loadMoreRecyclerView6 == null) {
            o.o("mRecyclerView");
            throw null;
        }
        loadMoreRecyclerView6.setOnLoadingStateChangedListener(new r(this));
        LoadMoreRecyclerView loadMoreRecyclerView7 = this.f89806m;
        if (loadMoreRecyclerView7 == null) {
            o.o("mRecyclerView");
            throw null;
        }
        loadMoreRecyclerView7.setOnItemClickListener(new s(this));
        LoadMoreRecyclerView loadMoreRecyclerView8 = this.f89806m;
        if (loadMoreRecyclerView8 == null) {
            o.o("mRecyclerView");
            throw null;
        }
        loadMoreRecyclerView8.setOnItemLongClickListener(new w(this));
        ir irVar = new ir();
        mr mrVar = new mr();
        lr lrVar = new lr();
        zr zrVar = new zr();
        fr frVar = this.I;
        m2.j("MicroMsg.CardSnapshotMgr", "load home page snapshot", null);
        String str = (String) j1.u().d().m(y2.USERINFO_CARD_STORE_LIST_STRING_SYNC, null);
        boolean z17 = true;
        if (str != null) {
            byte[] bytes = str.getBytes(wk5.c.f393262c);
            o.f(bytes, "getBytes(...)");
            irVar.parseFrom(bytes);
            z16 = true;
        }
        String str2 = (String) j1.u().d().m(y2.USERINFO_CARD_UNDER_LIST_STRING_SYNC, null);
        if (str2 != null) {
            byte[] bytes2 = str2.getBytes(wk5.c.f393262c);
            o.f(bytes2, "getBytes(...)");
            mrVar.parseFrom(bytes2);
            z16 = true;
        }
        String str3 = (String) j1.u().d().m(y2.USERINFO_CARD_TOP_LIST_STRING_SYNC, null);
        if (str3 != null) {
            byte[] bytes3 = str3.getBytes(wk5.c.f393262c);
            o.f(bytes3, "getBytes(...)");
            lrVar.parseFrom(bytes3);
            z16 = true;
        }
        String str4 = (String) j1.u().d().m(y2.USERINFO_CARD_SORT_INFO_LIST_STRING_SYNC, null);
        if (str4 != null) {
            byte[] bytes4 = str4.getBytes(wk5.c.f393262c);
            o.f(bytes4, "getBytes(...)");
            zrVar.parseFrom(bytes4);
            z16 = true;
        }
        String str5 = (String) j1.u().d().m(y2.USERINFO_CARD_FAQ_ITEM_STRING_SYNC, null);
        if (str5 == null) {
            z17 = z16;
        } else if (frVar != null) {
            byte[] bytes5 = str5.getBytes(wk5.c.f393262c);
            o.f(bytes5, "getBytes(...)");
            frVar.parseFrom(bytes5);
        }
        ArrayList arrayList = this.G;
        arrayList.clear();
        arrayList.addAll(zrVar.f416345d);
        R6(irVar, mrVar, lrVar);
        if (!z17) {
            ArrayList arrayList2 = this.f89815v;
            if (arrayList2.isEmpty() && this.f89816w.isEmpty()) {
                m2.j("MicroMsg.CardHomePageNewUI", "show init view", null);
                rm1.a aVar = new rm1.a(this);
                aVar.f346962b = 3;
                rm1.a aVar2 = new rm1.a(this);
                aVar2.f346962b = 3;
                arrayList2.add(aVar);
                arrayList2.add(aVar2);
            }
        }
        Q6();
        LoadMoreRecyclerView loadMoreRecyclerView9 = this.f89806m;
        if (loadMoreRecyclerView9 == null) {
            o.o("mRecyclerView");
            throw null;
        }
        c2 adapter = loadMoreRecyclerView9.getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
    }

    @Override // com.tencent.mm.plugin.card.ui.v2.CardNewBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        fixStatusbar(true);
        super.onCreate(bundle);
        hideActionbarLine();
        setMMTitle(R.string.at5);
        this.f89805J = getIntent().getIntExtra("key_home_page_from_scene", 0);
        initView();
        this.E = 1;
        int iR = j1.u().d().r(y2.USERINFO_CARD_ENTRANCE_SORT_TYPE_INT_SYNC, 1);
        this.F = iR;
        if (iR == 0) {
            this.F = 1;
        }
        if (this.E == 1) {
            g0.INSTANCE.c(16322, 14);
        }
        m2.j("MicroMsg.CardHomePageNewUI", "on create, scene: %s", Integer.valueOf(this.f89805J));
        setBackBtn(new x(this));
        g0.INSTANCE.c(16322, 4);
        ((g) ((mq4.r) n0.c(mq4.r.class))).ma(this, 8, 2);
        ((kq1.a) ((kq1.a) ((v) n0.c(v.class))).Ld(this, qq1.c.CardHomePageNewUI)).sd(this, qq1.a.Cards);
    }

    @Override // com.tencent.mm.plugin.card.ui.v2.CardNewBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        String str;
        super.onDestroy();
        j1.u().d().x(y2.USERINFO_CARD_ENTRANCE_SORT_TYPE_INT_SYNC, Integer.valueOf(this.F));
        p pVar = this.N;
        if (pVar != null) {
            pVar.e();
            this.N = null;
        }
        f0.a();
        m2.j("MicroMsg.CardHomePageNewUI", "do save snap shot", null);
        ir irVar = new ir();
        irVar.f401819d = new LinkedList();
        Iterator it = this.f89815v.iterator();
        while (it.hasNext()) {
            er erVar = ((rm1.a) it.next()).f346961a;
            if (erVar != null) {
                irVar.f401819d.add(erVar);
            }
        }
        mr mrVar = new mr();
        rm1.a aVar = this.f89818y;
        if (aVar != null) {
            str = aVar.f346963c;
            if (str == null) {
                o.o("sectionTitle");
                throw null;
            }
        } else {
            str = null;
        }
        mrVar.f405108e = str;
        mrVar.f405107d = new LinkedList();
        Iterator it5 = this.f89816w.iterator();
        while (it5.hasNext()) {
            er erVar2 = ((rm1.a) it5.next()).f346961a;
            if (erVar2 != null) {
                mrVar.f405107d.add(erVar2);
            }
        }
        lr lrVar = new lr();
        Iterator it6 = this.f89814u.iterator();
        while (it6.hasNext()) {
            jr jrVar = ((rm1.a) it6.next()).f346966f;
            if (jrVar != null) {
                lrVar.f404336d.add(jrVar);
            }
        }
        zr zrVar = new zr();
        zrVar.f416345d.addAll(this.G);
        fr frVar = this.I;
        m2.j("MicroMsg.CardSnapshotMgr", "save home page snapshot", null);
        byte[] byteArray = irVar.toByteArray();
        o.f(byteArray, "toByteArray(...)");
        Charset charset = wk5.c.f393262c;
        j1.u().d().x(y2.USERINFO_CARD_STORE_LIST_STRING_SYNC, new String(byteArray, charset));
        byte[] byteArray2 = mrVar.toByteArray();
        o.f(byteArray2, "toByteArray(...)");
        j1.u().d().x(y2.USERINFO_CARD_UNDER_LIST_STRING_SYNC, new String(byteArray2, charset));
        byte[] byteArray3 = lrVar.toByteArray();
        o.f(byteArray3, "toByteArray(...)");
        j1.u().d().x(y2.USERINFO_CARD_TOP_LIST_STRING_SYNC, new String(byteArray3, charset));
        byte[] byteArray4 = zrVar.toByteArray();
        o.f(byteArray4, "toByteArray(...)");
        j1.u().d().x(y2.USERINFO_CARD_SORT_INFO_LIST_STRING_SYNC, new String(byteArray4, charset));
        if (frVar != null) {
            byte[] byteArray5 = frVar.toByteArray();
            o.f(byteArray5, "toByteArray(...)");
            j1.u().d().x(y2.USERINFO_CARD_FAQ_ITEM_STRING_SYNC, new String(byteArray5, charset));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        er erVar;
        super.onResume();
        if (!this.C || (erVar = this.K) == null || this.D == -1) {
            if (this.H) {
                this.L = true;
                this.f89810q = 0;
                this.H = false;
                P6();
                return;
            }
            return;
        }
        o.d(erVar);
        String card_pack_merchant_id = erVar.f398414d;
        o.f(card_pack_merchant_id, "card_pack_merchant_id");
        er erVar2 = this.K;
        o.d(erVar2);
        long j16 = erVar2.f398431x;
        m2.j("MicroMsg.CardHomePageNewUI", "do get mch infoset: %s", card_pack_merchant_id);
        new jm1.o(card_pack_merchant_id, j16, this.f89834e, this.f89835f, this.F, 0).j().s(new rm1.p(this, card_pack_merchant_id));
        this.C = false;
        this.K = null;
    }
}
