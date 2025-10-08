package com.tencent.mm.plugin.card.ui.v3;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.card.ui.CardDetailUI;
import com.tencent.mm.plugin.card.ui.v2.CardNewBaseUI;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import kotlin.Metadata;
import wq4.er;
import wq4.ir;
import wq4.kd;
import wq4.oh5;
import wq4.qr;
import wq4.t43;
import wq4.yr;
import wq4.zr;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/plugin/card/ui/v3/CouponCardListUI;", "Lcom/tencent/mm/plugin/card/ui/v2/CardNewBaseUI;", "<init>", "()V", "com/tencent/mm/plugin/card/ui/v3/v", "com/tencent/mm/plugin/card/ui/v3/w", "com/tencent/mm/plugin/card/ui/v3/g0", "plugin-card_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class CouponCardListUI extends CardNewBaseUI {
    public static final /* synthetic */ int M = 0;
    public long A;
    public qr B;
    public String C;
    public zr D;
    public int F;
    public int G;
    public boolean H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public int f89873J;
    public int L;

    /* renamed from: n, reason: collision with root package name */
    public WxRecyclerView f89875n;

    /* renamed from: o, reason: collision with root package name */
    public RefreshLoadMoreLayout f89876o;

    /* renamed from: p, reason: collision with root package name */
    public ViewGroup f89877p;

    /* renamed from: q, reason: collision with root package name */
    public ViewGroup f89878q;

    /* renamed from: r, reason: collision with root package name */
    public TextView f89879r;

    /* renamed from: s, reason: collision with root package name */
    public WxRecyclerAdapter f89880s;

    /* renamed from: u, reason: collision with root package name */
    public int f89882u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f89883v;

    /* renamed from: x, reason: collision with root package name */
    public boolean f89885x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f89886y;

    /* renamed from: m, reason: collision with root package name */
    public final String f89874m = "MicroMsg.CouponCardListUI";

    /* renamed from: t, reason: collision with root package name */
    public final ArrayList f89881t = new ArrayList();

    /* renamed from: w, reason: collision with root package name */
    public int f89884w = 10;

    /* renamed from: z, reason: collision with root package name */
    public String f89887z = "";
    public String E = "";
    public boolean K = true;

    public static final void O6(CouponCardListUI couponCardListUI, String str) {
        m2.j(couponCardListUI.f89874m, "go to card detail ui", null);
        Intent intent = new Intent(couponCardListUI.getContext(), (Class<?>) CardDetailUI.class);
        intent.putExtra("key_card_id", str);
        intent.addFlags(131072);
        intent.putExtra("key_from_scene", 3);
        AppCompatActivity context = couponCardListUI.getContext();
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/card/ui/v3/CouponCardListUI", "gotoCardDetailUI", "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/card/ui/v3/CouponCardListUI", "gotoCardDetailUI", "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    @Override // com.tencent.mm.plugin.card.ui.v2.CardNewBaseUI
    public void K6(int i16, boolean z16) {
        if (this.K && this.F == 1) {
            P6(true);
        } else {
            if (z16) {
                return;
            }
            N6();
        }
    }

    public final void P6(boolean z16) {
        int i16;
        String str = "do load vip card list: " + this.H + ", " + this.f89882u + ", " + this.F;
        String str2 = this.f89874m;
        m2.j(str2, str, null);
        if (this.f89883v && !z16) {
            m2.s(str2, "already load complete", null);
            RefreshLoadMoreLayout refreshLoadMoreLayout = this.f89876o;
            if (refreshLoadMoreLayout != null) {
                refreshLoadMoreLayout.N(0);
                return;
            } else {
                kotlin.jvm.internal.o.o("mRefreshLayout");
                throw null;
            }
        }
        if (this.H) {
            m2.s(str2, "is loading", null);
            return;
        }
        this.H = true;
        int i17 = this.f89882u;
        if (z16) {
            RefreshLoadMoreLayout refreshLoadMoreLayout2 = this.f89876o;
            if (refreshLoadMoreLayout2 == null) {
                kotlin.jvm.internal.o.o("mRefreshLayout");
                throw null;
            }
            refreshLoadMoreLayout2.setHasBottomMore(true);
            i16 = 0;
        } else {
            i16 = i17;
        }
        km1.a aVar = new km1.a(i16, this.f89884w, this.f89834e, this.f89835f, 1, this.F);
        aVar.f66560i = true;
        ma5.g gVarJ = aVar.j();
        kotlin.jvm.internal.o.f(gVarJ, "run(...)");
        ah0.v.S(gVarJ, new i0(this, z16)).m(this);
    }

    public final void Q6() {
        if (this.F <= 0 || !(!this.f89881t.isEmpty())) {
            WxRecyclerAdapter wxRecyclerAdapter = this.f89880s;
            if (wxRecyclerAdapter == null) {
                kotlin.jvm.internal.o.o("mCouponCardListAdapter");
                throw null;
            }
            if (this.f89878q == null) {
                kotlin.jvm.internal.o.o("mHeaderView");
                throw null;
            }
            wxRecyclerAdapter.e0(r5.hashCode(), false);
        } else {
            TextView textView = this.f89879r;
            if (textView == null) {
                kotlin.jvm.internal.o.o("mSortTv");
                throw null;
            }
            textView.setText(this.E);
            WxRecyclerAdapter wxRecyclerAdapter2 = this.f89880s;
            if (wxRecyclerAdapter2 == null) {
                kotlin.jvm.internal.o.o("mCouponCardListAdapter");
                throw null;
            }
            ViewGroup viewGroup = this.f89878q;
            if (viewGroup == null) {
                kotlin.jvm.internal.o.o("mHeaderView");
                throw null;
            }
            wxRecyclerAdapter2.P(viewGroup, 2, false);
        }
        WxRecyclerAdapter wxRecyclerAdapter3 = this.f89880s;
        if (wxRecyclerAdapter3 != null) {
            wxRecyclerAdapter3.notifyDataSetChanged();
        } else {
            kotlin.jvm.internal.o.o("mCouponCardListAdapter");
            throw null;
        }
    }

    public final void R6(t43 t43Var) {
        ArrayList arrayList;
        ir irVar = t43Var.f410460h;
        if (irVar == null || irVar.f401819d.isEmpty()) {
            return;
        }
        Iterator it = t43Var.f410460h.f401819d.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            arrayList = this.f89881t;
            if (!zHasNext) {
                break;
            }
            er erVar = (er) it.next();
            w wVar = new w(this);
            kotlin.jvm.internal.o.d(erVar);
            wVar.f90010d = erVar;
            arrayList.add(wVar);
        }
        if (arrayList.isEmpty()) {
            ViewGroup viewGroup = this.f89877p;
            if (viewGroup == null) {
                kotlin.jvm.internal.o.o("mEmptyView");
                throw null;
            }
            viewGroup.setVisibility(0);
        } else {
            ViewGroup viewGroup2 = this.f89877p;
            if (viewGroup2 == null) {
                kotlin.jvm.internal.o.o("mEmptyView");
                throw null;
            }
            viewGroup2.setVisibility(8);
        }
        WxRecyclerAdapter wxRecyclerAdapter = this.f89880s;
        if (wxRecyclerAdapter != null) {
            wxRecyclerAdapter.notifyDataSetChanged();
        } else {
            kotlin.jvm.internal.o.o("mCouponCardListAdapter");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44421q2;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        View viewFindViewById = findViewById(R.id.bw_);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f89875n = (WxRecyclerView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.bw8);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f89876o = (RefreshLoadMoreLayout) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.bw6);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f89877p = (ViewGroup) viewFindViewById3;
        WxRecyclerView wxRecyclerView = this.f89875n;
        if (wxRecyclerView == null) {
            kotlin.jvm.internal.o.o("mCouponCardListRv");
            throw null;
        }
        wxRecyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.card.ui.v3.CouponCardListUI.initView.1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                return new g0(CouponCardListUI.this);
            }
        }, this.f89881t, false);
        this.f89880s = wxRecyclerAdapter;
        WxRecyclerView wxRecyclerView2 = this.f89875n;
        if (wxRecyclerView2 == null) {
            kotlin.jvm.internal.o.o("mCouponCardListRv");
            throw null;
        }
        wxRecyclerView2.setAdapter(wxRecyclerAdapter);
        LayoutInflater layoutInflater = getLayoutInflater();
        WxRecyclerView wxRecyclerView3 = this.f89875n;
        if (wxRecyclerView3 == null) {
            kotlin.jvm.internal.o.o("mCouponCardListRv");
            throw null;
        }
        View viewInflate = layoutInflater.inflate(R.layout.f44426q7, (ViewGroup) wxRecyclerView3, false);
        kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        this.f89878q = viewGroup;
        viewGroup.setPadding(0, viewGroup.getPaddingTop(), 0, is4.a.b(getContext(), 12));
        ViewGroup viewGroup2 = this.f89878q;
        if (viewGroup2 == null) {
            kotlin.jvm.internal.o.o("mHeaderView");
            throw null;
        }
        View viewFindViewById4 = viewGroup2.findViewById(R.id.bwb);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f89879r = (TextView) viewFindViewById4;
        ViewGroup viewGroup3 = this.f89878q;
        if (viewGroup3 == null) {
            kotlin.jvm.internal.o.o("mHeaderView");
            throw null;
        }
        viewGroup3.setOnClickListener(new j0(this));
        WxRecyclerAdapter wxRecyclerAdapter2 = this.f89880s;
        if (wxRecyclerAdapter2 == null) {
            kotlin.jvm.internal.o.o("mCouponCardListAdapter");
            throw null;
        }
        ViewGroup viewGroup4 = this.f89878q;
        if (viewGroup4 == null) {
            kotlin.jvm.internal.o.o("mHeaderView");
            throw null;
        }
        wxRecyclerAdapter2.P(viewGroup4, 2, false);
        RefreshLoadMoreLayout refreshLoadMoreLayout = this.f89876o;
        if (refreshLoadMoreLayout == null) {
            kotlin.jvm.internal.o.o("mRefreshLayout");
            throw null;
        }
        refreshLoadMoreLayout.setEnableRefresh(false);
        RefreshLoadMoreLayout refreshLoadMoreLayout2 = this.f89876o;
        if (refreshLoadMoreLayout2 != null) {
            refreshLoadMoreLayout2.setActionCallback(new l0(this));
        } else {
            kotlin.jvm.internal.o.o("mRefreshLayout");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.card.ui.v2.CardNewBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        t43 t43Var;
        super.onCreate(bundle);
        initView();
        String stringExtra = getIntent().getStringExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        if (stringExtra == null || stringExtra.length() == 0) {
            setMMTitle(R.string.f46771as3);
        } else {
            setMMTitle(stringExtra);
        }
        setActionbarColor(getResources().getColor(R.color.f35330a));
        hideActionbarLine();
        setBackBtn(new m0(this));
        this.L = getIntent().getIntExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
        String str = (String) rg0.j1.u().d().m(y2.USERINFO_CARD_COUPON_LIST_STRING_SYNC, "");
        yr yrVar = null;
        if (str == null || str.length() == 0) {
            t43Var = null;
        } else {
            t43Var = new t43();
            byte[] bytes = str.getBytes(wk5.c.f393262c);
            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
            try {
                t43Var.parseFrom(bytes);
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
            }
        }
        if (t43Var != null) {
            this.f89882u = t43Var.f410458f;
            this.D = t43Var.f410465p;
            qr qrVar = t43Var.f410461i;
            this.B = qrVar;
            this.C = t43Var.f410462m;
            if (qrVar != null) {
                removeAllOptionMenu();
                addIconOptionMenu(0, 0, R.raw.icons_outlined_more, new s0(this, qrVar));
            }
            R6(t43Var);
        }
        String str2 = (String) rg0.j1.u().d().m(y2.USERINFO_CARD_COUPON_LIST_SORTINFO_STRING_SYNC, "");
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
            this.F = yrVar.f415437d;
            String sort_wording = yrVar.f415439f;
            kotlin.jvm.internal.o.f(sort_wording, "sort_wording");
            this.E = sort_wording;
            this.f89884w = yrVar.f415438e;
            this.G = this.F;
        }
        zr zrVar = this.D;
        if (zrVar != null && this.L == 1) {
            Iterator it = zrVar.f416345d.iterator();
            while (it.hasNext()) {
                yr yrVar3 = (yr) it.next();
                if (yrVar3.f415437d == 2) {
                    this.F = 2;
                    String sort_wording2 = yrVar3.f415439f;
                    kotlin.jvm.internal.o.f(sort_wording2, "sort_wording");
                    this.E = sort_wording2;
                }
            }
        }
        Q6();
        Q6();
        if (this.F != 1) {
            P6(true);
        }
    }

    @Override // com.tencent.mm.plugin.card.ui.v2.CardNewBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (!this.f89885x) {
            m2.j(this.f89874m, "no data to save snapshot", null);
            return;
        }
        t43 t43Var = new t43();
        kd kdVar = new kd();
        t43Var.BaseResponse = kdVar;
        kdVar.f403045e = new oh5();
        t43Var.f410460h = new ir();
        Iterator it = this.f89881t.iterator();
        while (it.hasNext()) {
            t43Var.f410460h.f401819d.add(((w) it.next()).a());
        }
        t43Var.f410465p = this.D;
        t43Var.f410458f = this.f89882u;
        t43Var.f410462m = this.C;
        t43Var.f410461i = this.B;
        ah0.v.J(null, new jm1.b(t43Var));
        yr yrVar = new yr();
        yrVar.f415437d = this.F;
        yrVar.f415439f = this.E;
        yrVar.f415438e = this.f89884w;
        ah0.v.J(null, new jm1.d(yrVar));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m2.j(this.f89874m, "do get mch infoset: %s", Boolean.valueOf(this.f89886y));
        if (this.f89886y) {
            jm1.o oVar = new jm1.o(this.f89887z, this.A, this.f89834e, this.f89835f, this.F, 1);
            oVar.f66560i = true;
            oVar.j().s(new h0(this)).m(this);
        }
    }
}
