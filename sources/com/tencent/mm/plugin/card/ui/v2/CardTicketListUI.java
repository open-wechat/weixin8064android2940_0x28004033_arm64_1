package com.tencent.mm.plugin.card.ui.v2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.i0;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.plugin.appbrand.widget.recyclerview.LoadMoreRecyclerView;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.widget.dialog.r3;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import jm1.j;
import jm1.r;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import rg0.j1;
import rm1.a1;
import rm1.b1;
import rm1.c1;
import rm1.d1;
import rm1.e1;
import rm1.f1;
import rm1.g1;
import rm1.n1;
import rm1.o1;
import rm1.v0;
import rm1.w0;
import wk5.c;
import wq4.os4;
import wq4.ps4;
import wq4.qs4;
import wq4.rs4;
import wq4.ss4;
import wq4.u84;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/card/ui/v2/CardTicketListUI;", "Lcom/tencent/mm/plugin/card/ui/v2/CardNewBaseUI;", "<init>", "()V", "rm1/a1", "plugin-card_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class CardTicketListUI extends CardNewBaseUI {
    public static final /* synthetic */ int C = 0;
    public r B;

    /* renamed from: m */
    public LoadMoreRecyclerView f89839m;

    /* renamed from: n */
    public v0 f89840n;

    /* renamed from: o */
    public int f89841o;

    /* renamed from: q */
    public boolean f89843q;

    /* renamed from: r */
    public boolean f89844r;

    /* renamed from: x */
    public w0 f89850x;

    /* renamed from: y */
    public boolean f89851y;

    /* renamed from: z */
    public r3 f89852z;

    /* renamed from: p */
    public final int f89842p = 10;

    /* renamed from: s */
    public boolean f89845s = true;

    /* renamed from: t */
    public int f89846t = 1;

    /* renamed from: u */
    public final ArrayList f89847u = new ArrayList();

    /* renamed from: v */
    public final ArrayList f89848v = new ArrayList();

    /* renamed from: w */
    public final ArrayList f89849w = new ArrayList();
    public final o1 A = new o1(this);

    @Override // com.tencent.mm.plugin.card.ui.v2.CardNewBaseUI
    public void K6(int i16, boolean z16) {
        m2.j("MicroMsg.CardTicketListUI", "location finish: [%s, %s], ret: %s, isOk: %s", Float.valueOf(this.f89834e), Float.valueOf(this.f89835f), Integer.valueOf(i16), Boolean.valueOf(z16));
    }

    public final void O6(String str) {
        m2.j("MicroMsg.CardTicketListUI", "do delete ticket: %s", str);
        Q6(Boolean.TRUE);
        new j(str).j().s(new b1(this, str));
    }

    public final void P6(boolean z16) {
        Integer numValueOf = Integer.valueOf(this.f89841o);
        int i16 = this.f89842p;
        m2.j("MicroMsg.CardTicketListUI", "do get ticket: %s, %s, %s, %s", numValueOf, Integer.valueOf(i16), Boolean.valueOf(this.f89843q), Boolean.valueOf(this.f89844r));
        if (z16 || !(this.f89843q || this.f89844r)) {
            this.f89844r = true;
            if (z16) {
                int i17 = this.f89841o;
                if (i17 * 2 >= i16) {
                    i16 = i17 * 2;
                }
                this.f89841o = 0;
            }
            r rVar = new r(this.f89841o, i16, this.f89834e, this.f89835f);
            this.B = rVar;
            rVar.j().s(new c1(this, z16));
        }
    }

    public final void Q6(Boolean bool) {
        if (bool == null) {
            return;
        }
        r3 r3VarG = null;
        if (bool.booleanValue()) {
            r3VarG = r3.g(getContext(), getString(R.string.zq), true, 3, null);
        } else {
            r3 r3Var = this.f89852z;
            if (r3Var != null) {
                r3Var.dismiss();
            }
        }
        this.f89852z = r3VarG;
    }

    public final void R6(qs4 qs4Var, rs4 rs4Var, rs4 rs4Var2, ss4 ss4Var) {
        u84 u84Var;
        ArrayList arrayList = this.f89849w;
        if (qs4Var != null) {
            arrayList.clear();
            LinkedList page_ticket_jump_element = qs4Var.f408481d;
            o.f(page_ticket_jump_element, "page_ticket_jump_element");
            if (!page_ticket_jump_element.isEmpty()) {
                Iterator it = qs4Var.f408481d.iterator();
                while (it.hasNext()) {
                    ps4 ps4Var = (ps4) it.next();
                    w0 w0Var = new w0();
                    w0Var.f347103c = ps4Var;
                    w0Var.f347101a = 1;
                    arrayList.add(w0Var);
                }
            }
        }
        ArrayList arrayList2 = this.f89847u;
        if (rs4Var != null) {
            LinkedList page_ticket_element = rs4Var.f409250d;
            o.f(page_ticket_element, "page_ticket_element");
            if (!page_ticket_element.isEmpty()) {
                Iterator it5 = rs4Var.f409250d.iterator();
                while (it5.hasNext()) {
                    os4 os4Var = (os4) it5.next();
                    w0 w0Var2 = new w0();
                    w0Var2.f347104d = os4Var;
                    w0Var2.f347101a = 2;
                    arrayList2.add(w0Var2);
                }
            }
        }
        ArrayList arrayList3 = this.f89848v;
        if (rs4Var2 != null) {
            LinkedList page_ticket_element2 = rs4Var2.f409250d;
            o.f(page_ticket_element2, "page_ticket_element");
            if (!page_ticket_element2.isEmpty()) {
                Iterator it6 = rs4Var2.f409250d.iterator();
                while (it6.hasNext()) {
                    os4 os4Var2 = (os4) it6.next();
                    w0 w0Var3 = new w0();
                    w0Var3.f347104d = os4Var2;
                    w0Var3.f347101a = 2;
                    arrayList3.add(w0Var3);
                }
            }
        }
        if (ss4Var != null && (u84Var = ss4Var.f410148d) != null) {
            w0 w0Var4 = new w0();
            this.f89850x = w0Var4;
            w0Var4.f347101a = 3;
            w0Var4.f347105e = u84Var;
        }
        if (((!arrayList.isEmpty()) || (!arrayList2.isEmpty())) && ((!arrayList3.isEmpty()) || this.f89850x != null)) {
            v0 v0Var = this.f89840n;
            if (v0Var == null) {
                o.o("mTicketAdapter");
                throw null;
            }
            String string = getString(R.string.aw2);
            o.f(string, "getString(...)");
            v0Var.A(string);
            v0 v0Var2 = this.f89840n;
            if (v0Var2 == null) {
                o.o("mTicketAdapter");
                throw null;
            }
            String string2 = getString(R.string.atj);
            o.f(string2, "getString(...)");
            v0Var2.y(string2);
        } else {
            v0 v0Var3 = this.f89840n;
            if (v0Var3 == null) {
                o.o("mTicketAdapter");
                throw null;
            }
            v0Var3.A("");
            v0 v0Var4 = this.f89840n;
            if (v0Var4 == null) {
                o.o("mTicketAdapter");
                throw null;
            }
            v0Var4.y("");
        }
        v0 v0Var5 = this.f89840n;
        if (v0Var5 == null) {
            o.o("mTicketAdapter");
            throw null;
        }
        w0 w0Var5 = this.f89850x;
        v0Var5.f347095f = arrayList;
        v0Var5.f347093d = arrayList2;
        v0Var5.f347094e = arrayList3;
        v0Var5.f347098i = w0Var5;
        v0Var5.notifyDataSetChanged();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.rj;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        View viewFindViewById = findViewById(R.id.cnr);
        o.f(viewFindViewById, "findViewById(...)");
        this.f89839m = (LoadMoreRecyclerView) viewFindViewById;
        v0 v0Var = new v0(false);
        this.f89840n = v0Var;
        v0Var.setHasStableIds(true);
        LoadMoreRecyclerView loadMoreRecyclerView = this.f89839m;
        if (loadMoreRecyclerView == null) {
            o.o("mTicketRv");
            throw null;
        }
        v0 v0Var2 = this.f89840n;
        if (v0Var2 == null) {
            o.o("mTicketAdapter");
            throw null;
        }
        loadMoreRecyclerView.setAdapter(v0Var2);
        LoadMoreRecyclerView loadMoreRecyclerView2 = this.f89839m;
        if (loadMoreRecyclerView2 == null) {
            o.o("mTicketRv");
            throw null;
        }
        loadMoreRecyclerView2.setLayoutManager(new LinearLayoutManager(getContext()));
        i0 i0Var = new i0(this, 1);
        i0Var.h(getResources().getDrawable(R.drawable.kz));
        LoadMoreRecyclerView loadMoreRecyclerView3 = this.f89839m;
        if (loadMoreRecyclerView3 == null) {
            o.o("mTicketRv");
            throw null;
        }
        loadMoreRecyclerView3.N(i0Var);
        LoadMoreRecyclerView loadMoreRecyclerView4 = this.f89839m;
        if (loadMoreRecyclerView4 == null) {
            o.o("mTicketRv");
            throw null;
        }
        loadMoreRecyclerView4.setLoadingView(R.layout.pw);
        View viewFindViewById2 = findViewById(R.id.bv1);
        o.f(viewFindViewById2, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewFindViewById2;
        LoadMoreRecyclerView loadMoreRecyclerView5 = this.f89839m;
        if (loadMoreRecyclerView5 == null) {
            o.o("mTicketRv");
            throw null;
        }
        loadMoreRecyclerView5.setEmptyView(viewGroup);
        LoadMoreRecyclerView loadMoreRecyclerView6 = this.f89839m;
        if (loadMoreRecyclerView6 == null) {
            o.o("mTicketRv");
            throw null;
        }
        loadMoreRecyclerView6.setOnLoadingStateChangedListener(new d1(this));
        LoadMoreRecyclerView loadMoreRecyclerView7 = this.f89839m;
        if (loadMoreRecyclerView7 == null) {
            o.o("mTicketRv");
            throw null;
        }
        loadMoreRecyclerView7.setOnItemClickListener(new e1(this));
        LoadMoreRecyclerView loadMoreRecyclerView8 = this.f89839m;
        if (loadMoreRecyclerView8 != null) {
            loadMoreRecyclerView8.setOnItemLongClickListener(new f1(this));
        } else {
            o.o("mTicketRv");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.card.ui.v2.CardNewBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (i16 == 256 && i17 == -1) {
            Integer numValueOf = intent != null ? Integer.valueOf(intent.getIntExtra("key_finish_action", -1)) : null;
            if ((numValueOf != null && numValueOf.intValue() == 1) || (numValueOf != null && numValueOf.intValue() == 2)) {
                String stringExtra = intent != null ? intent.getStringExtra("key_card_id") : null;
                o.d(stringExtra);
                O6(stringExtra);
            }
        }
        super.onActivityResult(i16, i17, intent);
    }

    @Override // com.tencent.mm.plugin.card.ui.v2.CardNewBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        fixStatusbar(true);
        super.onCreate(bundle);
        hideActionbarLine();
        initView();
        if (this.f89845s) {
            m2.j("MicroMsg.CardTicketListUI", "firstLoad doGetTicketHomePage", null);
            P6(false);
        }
        N6();
        qs4 qs4Var = new qs4();
        rs4 rs4Var = new rs4();
        rs4 rs4Var2 = new rs4();
        ss4 ss4Var = new ss4();
        String str = (String) j1.u().d().m(y2.USERINFO_CARD_JUMP_LIST_STRING_SYNC, null);
        if (str != null) {
            byte[] bytes = str.getBytes(c.f393262c);
            o.f(bytes, "getBytes(...)");
            qs4Var.parseFrom(bytes);
        }
        String str2 = (String) j1.u().d().m(y2.USERINFO_CARD_TICKET_LIST_STRING_SYNC, null);
        if (str2 != null) {
            byte[] bytes2 = str2.getBytes(c.f393262c);
            o.f(bytes2, "getBytes(...)");
            rs4Var.parseFrom(bytes2);
        }
        String str3 = (String) j1.u().d().m(y2.USERINFO_CARD_LICENSE_LIST_STRING_SYNC, null);
        if (str3 != null) {
            byte[] bytes3 = str3.getBytes(c.f393262c);
            o.f(bytes3, "getBytes(...)");
            rs4Var2.parseFrom(bytes3);
        }
        String str4 = (String) j1.u().d().m(y2.USERINFO_CARD_UNDER_TICKET_LIST_STRING_SYNC, null);
        if (str4 != null) {
            byte[] bytes4 = str4.getBytes(c.f393262c);
            o.f(bytes4, "getBytes(...)");
            ss4Var.parseFrom(bytes4);
        }
        R6(qs4Var, rs4Var, rs4Var2, ss4Var);
        setMMTitle(R.string.jxu);
        setBackBtn(new g1(this));
        addIconOptionMenu(0, R.raw.icons_outlined_more, new n1(this));
        if (getIntent().getBooleanExtra("key_ticket_page_is_from_jsapi", false)) {
            this.f89846t = 2;
        } else {
            this.f89846t = 1;
        }
        g0.INSTANCE.c(16322, 6);
    }

    @Override // com.tencent.mm.plugin.card.ui.v2.CardNewBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        r rVar = this.B;
        if (rVar != null) {
            rVar.e();
        }
        ((oc) ((b5) n0.c(b5.class))).Na(this.A);
        m2.j("MicroMsg.CardTicketListUI", "do save snapshot", null);
        qs4 qs4Var = new qs4();
        qs4Var.f408481d = new LinkedList();
        Iterator it = this.f89849w.iterator();
        while (it.hasNext()) {
            ps4 ps4Var = ((w0) it.next()).f347103c;
            if (ps4Var != null) {
                qs4Var.f408481d.add(ps4Var);
            }
        }
        rs4 rs4Var = new rs4();
        rs4Var.f409250d = new LinkedList();
        Iterator it5 = this.f89847u.iterator();
        while (it5.hasNext()) {
            os4 os4Var = ((w0) it5.next()).f347104d;
            if (os4Var != null) {
                rs4Var.f409250d.add(os4Var);
            }
        }
        rs4 rs4Var2 = new rs4();
        rs4Var2.f409250d = new LinkedList();
        Iterator it6 = this.f89848v.iterator();
        while (it6.hasNext()) {
            os4 os4Var2 = ((w0) it6.next()).f347104d;
            if (os4Var2 != null) {
                rs4Var2.f409250d.add(os4Var2);
            }
        }
        ss4 ss4Var = new ss4();
        w0 w0Var = this.f89850x;
        if (w0Var != null) {
            ss4Var.f410148d = w0Var.f347105e;
        }
        byte[] byteArray = qs4Var.toByteArray();
        o.f(byteArray, "toByteArray(...)");
        Charset charset = c.f393262c;
        j1.u().d().x(y2.USERINFO_CARD_JUMP_LIST_STRING_SYNC, new String(byteArray, charset));
        byte[] byteArray2 = rs4Var.toByteArray();
        o.f(byteArray2, "toByteArray(...)");
        j1.u().d().x(y2.USERINFO_CARD_TICKET_LIST_STRING_SYNC, new String(byteArray2, charset));
        byte[] byteArray3 = rs4Var2.toByteArray();
        o.f(byteArray3, "toByteArray(...)");
        j1.u().d().x(y2.USERINFO_CARD_LICENSE_LIST_STRING_SYNC, new String(byteArray3, charset));
        byte[] byteArray4 = ss4Var.toByteArray();
        o.f(byteArray4, "toByteArray(...)");
        j1.u().d().x(y2.USERINFO_CARD_UNDER_TICKET_LIST_STRING_SYNC, new String(byteArray4, charset));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        if (this.f89851y) {
            P6(true);
            this.f89851y = false;
        }
        super.onResume();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        o.g(set, "set");
        super.superImportUIComponents(set);
        set.add(a1.class);
    }
}
