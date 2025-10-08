package com.tencent.mm.plugin.card.ui.v3;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.card.ui.CardDetailUI;
import com.tencent.mm.plugin.card.ui.v2.CardNewBaseUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import wq4.br;
import wq4.h93;
import wq4.kd;
import wq4.oh5;
import wq4.qr;
import wq4.yr;
import wq4.zr;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/plugin/card/ui/v3/VipCardListUI;", "Lcom/tencent/mm/plugin/card/ui/v2/CardNewBaseUI;", "<init>", "()V", "com/tencent/mm/plugin/card/ui/v3/t0", "com/tencent/mm/plugin/card/ui/v3/c1", "com/tencent/mm/plugin/card/ui/v3/f1", "plugin-card_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class VipCardListUI extends CardNewBaseUI {
    public static final /* synthetic */ int T = 0;
    public boolean A;
    public boolean B;
    public qr D;
    public String E;
    public zr F;
    public qr G;
    public String H;
    public String I;

    /* renamed from: J */
    public List f89888J;
    public int L;
    public int M;
    public boolean N;
    public int P;
    public int Q;
    public r3 S;

    /* renamed from: n */
    public WxRecyclerView f89890n;

    /* renamed from: o */
    public RefreshLoadMoreLayout f89891o;

    /* renamed from: p */
    public ViewGroup f89892p;

    /* renamed from: q */
    public ViewGroup f89893q;

    /* renamed from: r */
    public ViewGroup f89894r;

    /* renamed from: s */
    public TextView f89895s;

    /* renamed from: t */
    public ViewGroup f89896t;

    /* renamed from: u */
    public TextView f89897u;

    /* renamed from: v */
    public WxRecyclerAdapter f89898v;

    /* renamed from: x */
    public int f89900x;

    /* renamed from: z */
    public boolean f89902z;

    /* renamed from: m */
    public final String f89889m = "MicroMsg.VipCardListUI";

    /* renamed from: w */
    public final ArrayList f89899w = new ArrayList();

    /* renamed from: y */
    public int f89901y = 10;
    public int C = 1;
    public String K = "";
    public boolean R = true;

    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a8\u0006\u0006"}, d2 = {"com/tencent/mm/plugin/card/ui/v3/VipCardListUI$initView$1", "Lc75/s;", "", "type", "Lc75/r;", "getItemConvert", "plugin-card_release"}, k = 1, mv = {1, 9, 0})
    /* renamed from: com.tencent.mm.plugin.card.ui.v3.VipCardListUI$initView$1 */
    public final class AnonymousClass1 implements c75.s {
        public AnonymousClass1() {
        }

        @Override // c75.s
        public c75.r getItemConvert(int type) {
            return new c1(VipCardListUI.this);
        }
    }

    public static final void O6(VipCardListUI vipCardListUI, String str) {
        m2.j(vipCardListUI.f89889m, "go to card detail ui", null);
        Intent intent = new Intent(vipCardListUI.getContext(), (Class<?>) CardDetailUI.class);
        intent.putExtra("key_card_id", str);
        intent.addFlags(131072);
        intent.putExtra("key_from_scene", 3);
        AppCompatActivity context = vipCardListUI.getContext();
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/card/ui/v3/VipCardListUI", "gotoCardDetailUI", "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/card/ui/v3/VipCardListUI", "gotoCardDetailUI", "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public static final void P6(VipCardListUI vipCardListUI, MenuItem menuItem) {
        vipCardListUI.M = vipCardListUI.L;
        vipCardListUI.L = 1;
        vipCardListUI.K = String.valueOf(menuItem.getTitle());
        vipCardListUI.T6();
        vipCardListUI.Q6(true);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(19747, 1, 5);
    }

    @Override // com.tencent.mm.plugin.card.ui.v2.CardNewBaseUI
    public void K6(int i16, boolean z16) {
        if (this.R && this.L == 1) {
            Q6(true);
        } else {
            if (z16) {
                return;
            }
            N6();
        }
    }

    public final void Q6(boolean z16) {
        int i16;
        String str = "do load vip card list: " + this.N + ", " + this.f89900x + ", " + this.L;
        String str2 = this.f89889m;
        m2.j(str2, str, null);
        if (this.f89902z && !z16) {
            m2.s(str2, "already load complete", null);
            RefreshLoadMoreLayout refreshLoadMoreLayout = this.f89891o;
            if (refreshLoadMoreLayout != null) {
                refreshLoadMoreLayout.N(0);
                return;
            } else {
                kotlin.jvm.internal.o.o("mRefreshLayout");
                throw null;
            }
        }
        if (this.N) {
            m2.s(str2, "is loading", null);
            return;
        }
        this.N = true;
        int i17 = this.f89900x;
        if (z16) {
            RefreshLoadMoreLayout refreshLoadMoreLayout2 = this.f89891o;
            if (refreshLoadMoreLayout2 == null) {
                kotlin.jvm.internal.o.o("mRefreshLayout");
                throw null;
            }
            refreshLoadMoreLayout2.setHasBottomMore(true);
            i16 = 0;
        } else {
            i16 = i17;
        }
        km1.b bVar = new km1.b(i16, this.f89901y, this.f89834e, this.f89835f, this.L);
        bVar.f66560i = true;
        ma5.g gVarJ = bVar.j();
        kotlin.jvm.internal.o.f(gVarJ, "run(...)");
        ah0.v.S(gVarJ, new h1(this, z16)).m(this);
    }

    public final void R6(Boolean bool) {
        if (bool == null) {
            return;
        }
        r3 r3VarG = null;
        if (bool.booleanValue()) {
            r3VarG = r3.g(getContext(), getString(R.string.zq), true, 3, null);
        } else {
            r3 r3Var = this.S;
            if (r3Var != null) {
                r3Var.dismiss();
            }
        }
        this.S = r3VarG;
    }

    public final void S6() {
        List list = this.f89888J;
        if (!(list == null || list.isEmpty())) {
            List list2 = this.f89888J;
            if (list2 != null) {
                removeAllOptionMenu();
                addIconOptionMenu(0, 0, R.raw.icons_outlined_more, new u1(this, list2, list2));
                return;
            }
            return;
        }
        kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
        kotlin.jvm.internal.c0 c0Var2 = new kotlin.jvm.internal.c0();
        if (this.G != null) {
            String str = this.I;
            if (!(str == null || str.length() == 0)) {
                c0Var.f292771d = true;
            }
        }
        if (this.D != null) {
            c0Var2.f292771d = true;
        }
        if (c0Var.f292771d || c0Var2.f292771d) {
            removeAllOptionMenu();
            addIconOptionMenu(0, 0, R.raw.icons_outlined_more, new r1(this, c0Var, c0Var2));
        }
    }

    public final void T6() {
        boolean z16;
        boolean z17 = true;
        if (this.L <= 0 || !(!this.f89899w.isEmpty()) || this.F == null) {
            ViewGroup viewGroup = this.f89894r;
            if (viewGroup == null) {
                kotlin.jvm.internal.o.o("mSortLayout");
                throw null;
            }
            viewGroup.setVisibility(8);
            z16 = false;
        } else {
            TextView textView = this.f89895s;
            if (textView == null) {
                kotlin.jvm.internal.o.o("mSortTv");
                throw null;
            }
            textView.setText(this.K);
            ViewGroup viewGroup2 = this.f89894r;
            if (viewGroup2 == null) {
                kotlin.jvm.internal.o.o("mSortLayout");
                throw null;
            }
            viewGroup2.setVisibility(0);
            ViewGroup viewGroup3 = this.f89894r;
            if (viewGroup3 == null) {
                kotlin.jvm.internal.o.o("mSortLayout");
                throw null;
            }
            viewGroup3.setOnClickListener(new v1(this));
            z16 = true;
        }
        String str = this.H;
        if ((str == null || str.length() == 0) || this.G == null) {
            ViewGroup viewGroup4 = this.f89896t;
            if (viewGroup4 == null) {
                kotlin.jvm.internal.o.o("mTopPhoneVipCardLayout");
                throw null;
            }
            viewGroup4.setVisibility(8);
            z17 = z16;
        } else {
            ViewGroup viewGroup5 = this.f89896t;
            if (viewGroup5 == null) {
                kotlin.jvm.internal.o.o("mTopPhoneVipCardLayout");
                throw null;
            }
            viewGroup5.setVisibility(0);
            TextView textView2 = this.f89897u;
            if (textView2 == null) {
                kotlin.jvm.internal.o.o("mTopPhoneVipCardTv");
                throw null;
            }
            textView2.setText(this.H);
            ViewGroup viewGroup6 = this.f89896t;
            if (viewGroup6 == null) {
                kotlin.jvm.internal.o.o("mTopPhoneVipCardLayout");
                throw null;
            }
            viewGroup6.setOnClickListener(new w1(this));
        }
        if (z17) {
            WxRecyclerAdapter wxRecyclerAdapter = this.f89898v;
            if (wxRecyclerAdapter == null) {
                kotlin.jvm.internal.o.o("mVipCardListAdapter");
                throw null;
            }
            ViewGroup viewGroup7 = this.f89893q;
            if (viewGroup7 != null) {
                wxRecyclerAdapter.P(viewGroup7, 2, false);
                return;
            } else {
                kotlin.jvm.internal.o.o("mHeaderView");
                throw null;
            }
        }
        WxRecyclerAdapter wxRecyclerAdapter2 = this.f89898v;
        if (wxRecyclerAdapter2 == null) {
            kotlin.jvm.internal.o.o("mVipCardListAdapter");
            throw null;
        }
        if (this.f89893q != null) {
            wxRecyclerAdapter2.e0(r1.hashCode(), false);
        } else {
            kotlin.jvm.internal.o.o("mHeaderView");
            throw null;
        }
    }

    public final void U6(h93 h93Var) {
        ArrayList arrayList;
        this.F = h93Var.f400633i;
        Iterator it = h93Var.f400632h.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            arrayList = this.f89899w;
            if (!zHasNext) {
                break;
            }
            br brVar = (br) it.next();
            t0 t0Var = new t0();
            kotlin.jvm.internal.o.d(brVar);
            t0Var.f89995d = brVar;
            arrayList.add(t0Var);
        }
        if (arrayList.isEmpty()) {
            ViewGroup viewGroup = this.f89892p;
            if (viewGroup == null) {
                kotlin.jvm.internal.o.o("mEmptyView");
                throw null;
            }
            viewGroup.setVisibility(0);
        } else {
            ViewGroup viewGroup2 = this.f89892p;
            if (viewGroup2 == null) {
                kotlin.jvm.internal.o.o("mEmptyView");
                throw null;
            }
            viewGroup2.setVisibility(8);
        }
        WxRecyclerAdapter wxRecyclerAdapter = this.f89898v;
        if (wxRecyclerAdapter != null) {
            wxRecyclerAdapter.notifyDataSetChanged();
        } else {
            kotlin.jvm.internal.o.o("mVipCardListAdapter");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.q9;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        View viewFindViewById = findViewById(R.id.bw_);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f89890n = (WxRecyclerView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.bw8);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f89891o = (RefreshLoadMoreLayout) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.bw6);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f89892p = (ViewGroup) viewFindViewById3;
        WxRecyclerView wxRecyclerView = this.f89890n;
        if (wxRecyclerView == null) {
            kotlin.jvm.internal.o.o("mVipCardListRv");
            throw null;
        }
        wxRecyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.card.ui.v3.VipCardListUI.initView.1
            public AnonymousClass1() {
            }

            @Override // c75.s
            public c75.r getItemConvert(int type) {
                return new c1(VipCardListUI.this);
            }
        }, this.f89899w, false);
        this.f89898v = wxRecyclerAdapter;
        wxRecyclerAdapter.setHasStableIds(true);
        WxRecyclerView wxRecyclerView2 = this.f89890n;
        if (wxRecyclerView2 == null) {
            kotlin.jvm.internal.o.o("mVipCardListRv");
            throw null;
        }
        WxRecyclerAdapter wxRecyclerAdapter2 = this.f89898v;
        if (wxRecyclerAdapter2 == null) {
            kotlin.jvm.internal.o.o("mVipCardListAdapter");
            throw null;
        }
        wxRecyclerView2.setAdapter(wxRecyclerAdapter2);
        androidx.recyclerview.widget.i0 i0Var = new androidx.recyclerview.widget.i0(getContext(), 1);
        i0Var.h(getResources().getDrawable(R.drawable.l6));
        WxRecyclerView wxRecyclerView3 = this.f89890n;
        if (wxRecyclerView3 == null) {
            kotlin.jvm.internal.o.o("mVipCardListRv");
            throw null;
        }
        wxRecyclerView3.N(i0Var);
        LayoutInflater layoutInflater = getLayoutInflater();
        WxRecyclerView wxRecyclerView4 = this.f89890n;
        if (wxRecyclerView4 == null) {
            kotlin.jvm.internal.o.o("mVipCardListRv");
            throw null;
        }
        View viewInflate = layoutInflater.inflate(R.layout.q7, (ViewGroup) wxRecyclerView4, false);
        kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        this.f89893q = viewGroup;
        View viewFindViewById4 = viewGroup.findViewById(R.id.bwb);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f89895s = (TextView) viewFindViewById4;
        ViewGroup viewGroup2 = this.f89893q;
        if (viewGroup2 == null) {
            kotlin.jvm.internal.o.o("mHeaderView");
            throw null;
        }
        View viewFindViewById5 = viewGroup2.findViewById(R.id.bwa);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f89894r = (ViewGroup) viewFindViewById5;
        ViewGroup viewGroup3 = this.f89893q;
        if (viewGroup3 == null) {
            kotlin.jvm.internal.o.o("mHeaderView");
            throw null;
        }
        View viewFindViewById6 = viewGroup3.findViewById(R.id.bwd);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f89896t = (ViewGroup) viewFindViewById6;
        ViewGroup viewGroup4 = this.f89893q;
        if (viewGroup4 == null) {
            kotlin.jvm.internal.o.o("mHeaderView");
            throw null;
        }
        View viewFindViewById7 = viewGroup4.findViewById(R.id.bwe);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f89897u = (TextView) viewFindViewById7;
        WxRecyclerAdapter wxRecyclerAdapter3 = this.f89898v;
        if (wxRecyclerAdapter3 == null) {
            kotlin.jvm.internal.o.o("mVipCardListAdapter");
            throw null;
        }
        ViewGroup viewGroup5 = this.f89893q;
        if (viewGroup5 == null) {
            kotlin.jvm.internal.o.o("mHeaderView");
            throw null;
        }
        wxRecyclerAdapter3.P(viewGroup5, 2, false);
        RefreshLoadMoreLayout refreshLoadMoreLayout = this.f89891o;
        if (refreshLoadMoreLayout == null) {
            kotlin.jvm.internal.o.o("mRefreshLayout");
            throw null;
        }
        refreshLoadMoreLayout.setEnableRefresh(false);
        RefreshLoadMoreLayout refreshLoadMoreLayout2 = this.f89891o;
        if (refreshLoadMoreLayout2 != null) {
            refreshLoadMoreLayout2.setActionCallback(new j1(this));
        } else {
            kotlin.jvm.internal.o.o("mRefreshLayout");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.card.ui.v2.CardNewBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        h93 h93Var;
        super.onCreate(bundle);
        initView();
        setMMTitle(R.string.au3);
        setActionbarColor(getResources().getColor(R.color.a));
        hideActionbarLine();
        setBackBtn(new k1(this));
        if (getIntent().getBooleanExtra("key_membercard_page_is_from_jsapi", false)) {
            this.C = 2;
        } else {
            this.C = 1;
        }
        String str = (String) rg0.j1.u().d().m(y2.USERINFO_CARD_VIPCARD_LIST_STRING_SYNC, "");
        yr yrVar = null;
        if (str == null || str.length() == 0) {
            h93Var = null;
        } else {
            h93Var = new h93();
            byte[] bytes = str.getBytes(wk5.c.f393262c);
            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
            try {
                h93Var.parseFrom(bytes);
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
            }
        }
        if (h93Var != null) {
            this.f89900x = h93Var.f400630f;
            this.F = h93Var.f400633i;
            this.D = h93Var.f400636o;
            this.f89888J = h93Var.f400641t;
            this.E = h93Var.f400637p;
            this.G = h93Var.f400638q;
            this.H = h93Var.f400640s;
            this.I = h93Var.f400639r;
            S6();
            U6(h93Var);
        }
        String str2 = (String) rg0.j1.u().d().m(y2.USERINFO_CARD_VIPCARD_SORTINFO_STRING_SYNC, "");
        if (!(str2 == null || str2.length() == 0)) {
            yr yrVar2 = new yr();
            byte[] bytes2 = str2.getBytes(wk5.c.f393262c);
            kotlin.jvm.internal.o.f(bytes2, "getBytes(...)");
            try {
                yrVar2.parseFrom(bytes2);
                yrVar = yrVar2;
            } catch (Exception e17) {
                m2.m("safeParser", "", e17);
            }
        }
        if (yrVar != null) {
            this.L = yrVar.f415437d;
            String sort_wording = yrVar.f415439f;
            kotlin.jvm.internal.o.f(sort_wording, "sort_wording");
            this.K = sort_wording;
            this.f89901y = yrVar.f415438e;
            this.M = this.L;
        }
        T6();
        if (this.L != 1) {
            Q6(true);
        }
    }

    @Override // com.tencent.mm.plugin.card.ui.v2.CardNewBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (!this.A) {
            m2.j(this.f89889m, "no data to save snapshot", null);
            return;
        }
        h93 h93Var = new h93();
        kd kdVar = new kd();
        h93Var.BaseResponse = kdVar;
        kdVar.f403045e = new oh5();
        Iterator it = this.f89899w.iterator();
        while (it.hasNext()) {
            t0 t0Var = (t0) it.next();
            t0Var.a();
            h93Var.f400632h.add(t0Var.a());
        }
        h93Var.f400633i = this.F;
        h93Var.f400630f = this.f89900x;
        h93Var.f400637p = this.E;
        h93Var.f400636o = this.D;
        h93Var.f400641t = (LinkedList) this.f89888J;
        h93Var.f400638q = this.G;
        h93Var.f400639r = this.I;
        h93Var.f400640s = this.H;
        ah0.v.J(null, new jm1.g(h93Var));
        yr yrVar = new yr();
        yrVar.f415437d = this.L;
        yrVar.f415439f = this.K;
        yrVar.f415438e = this.f89901y;
        ah0.v.J(null, new jm1.h(yrVar));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        if (this.B) {
            Q6(true);
            this.B = false;
        }
        super.onResume();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
        super.superImportUIComponents(set);
        set.add(f1.class);
    }
}
