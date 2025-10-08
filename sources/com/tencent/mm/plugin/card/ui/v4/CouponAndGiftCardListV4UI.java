package com.tencent.mm.plugin.card.ui.v4;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.c1;
import androidx.lifecycle.k1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.i0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.widget.recyclerview.LoadMoreRecyclerView;
import com.tencent.mm.plugin.card.ui.v2.CardNewBaseUI;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.ui.widget.dialog.r3;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import sm1.j;
import sm1.j0;
import sm1.p;
import sm1.q;
import sm1.r;
import sm1.s;
import sm1.t;
import sm1.u;
import sm1.v;
import sm1.w;
import sm1.x;
import sm1.y;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/card/ui/v4/CouponAndGiftCardListV4UI;", "Lcom/tencent/mm/plugin/card/ui/v2/CardNewBaseUI;", "<init>", "()V", "sm1/p", "plugin-card_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class CouponAndGiftCardListV4UI extends CardNewBaseUI {

    /* renamed from: t */
    public static final /* synthetic */ int f90033t = 0;

    /* renamed from: m */
    public final String f90034m = "MicroMsg.CouponAndGiftCardListV4UI";

    /* renamed from: n */
    public LoadMoreRecyclerView f90035n;

    /* renamed from: o */
    public ViewGroup f90036o;

    /* renamed from: p */
    public j0 f90037p;

    /* renamed from: q */
    public j f90038q;

    /* renamed from: r */
    public boolean f90039r;

    /* renamed from: s */
    public r3 f90040s;

    @Override // com.tencent.mm.plugin.card.ui.v2.CardNewBaseUI
    public void K6(int i16, boolean z16) {
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.a34;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        View viewFindViewById = findViewById(R.id.cnr);
        o.f(viewFindViewById, "findViewById(...)");
        this.f90035n = (LoadMoreRecyclerView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.bv1);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f90036o = (ViewGroup) viewFindViewById2;
        LoadMoreRecyclerView loadMoreRecyclerView = this.f90035n;
        if (loadMoreRecyclerView == null) {
            o.o("mCouponCardListRv");
            throw null;
        }
        boolean z16 = true;
        loadMoreRecyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        j jVar = new j(false);
        this.f90038q = jVar;
        jVar.setHasStableIds(true);
        LoadMoreRecyclerView loadMoreRecyclerView2 = this.f90035n;
        if (loadMoreRecyclerView2 == null) {
            o.o("mCouponCardListRv");
            throw null;
        }
        j jVar2 = this.f90038q;
        if (jVar2 == null) {
            o.o("mCardsCardListAdapter");
            throw null;
        }
        loadMoreRecyclerView2.setAdapter(jVar2);
        i0 i0Var = new i0(getContext(), 1);
        i0Var.h(getResources().getDrawable(R.drawable.l6));
        LoadMoreRecyclerView loadMoreRecyclerView3 = this.f90035n;
        if (loadMoreRecyclerView3 == null) {
            o.o("mCouponCardListRv");
            throw null;
        }
        loadMoreRecyclerView3.N(i0Var);
        LoadMoreRecyclerView loadMoreRecyclerView4 = this.f90035n;
        if (loadMoreRecyclerView4 == null) {
            o.o("mCouponCardListRv");
            throw null;
        }
        loadMoreRecyclerView4.setLoadingView(R.layout.pw);
        LoadMoreRecyclerView loadMoreRecyclerView5 = this.f90035n;
        if (loadMoreRecyclerView5 == null) {
            o.o("mCouponCardListRv");
            throw null;
        }
        ViewGroup viewGroup = this.f90036o;
        if (viewGroup == null) {
            o.o("mEmptyView");
            throw null;
        }
        loadMoreRecyclerView5.setEmptyView(viewGroup);
        String stringExtra = getIntent().getStringExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        if (stringExtra != null && stringExtra.length() != 0) {
            z16 = false;
        }
        if (z16) {
            setMMTitle(R.string.as3);
        } else {
            setMMTitle(stringExtra);
        }
        setActionbarColor(getResources().getColor(R.color.a));
        hideActionbarLine();
        setBackBtn(new y(this));
    }

    @Override // com.tencent.mm.plugin.card.ui.v2.CardNewBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
        LoadMoreRecyclerView loadMoreRecyclerView = this.f90035n;
        if (loadMoreRecyclerView == null) {
            o.o("mCouponCardListRv");
            throw null;
        }
        loadMoreRecyclerView.setOnLoadingStateChangedListener(new v(this));
        LoadMoreRecyclerView loadMoreRecyclerView2 = this.f90035n;
        if (loadMoreRecyclerView2 == null) {
            o.o("mCouponCardListRv");
            throw null;
        }
        loadMoreRecyclerView2.setOnItemClickListener(new w(this));
        LoadMoreRecyclerView loadMoreRecyclerView3 = this.f90035n;
        if (loadMoreRecyclerView3 == null) {
            o.o("mCouponCardListRv");
            throw null;
        }
        loadMoreRecyclerView3.setOnItemLongClickListener(new x(this));
        c1 c1VarA = k1.a(this, null).a(j0.class);
        o.f(c1VarA, "get(...)");
        j0 j0Var = (j0) c1VarA;
        this.f90037p = j0Var;
        j0Var.f357378d.observe(this, new q(this));
        j0 j0Var2 = this.f90037p;
        if (j0Var2 == null) {
            o.o("mViewModel");
            throw null;
        }
        j0Var2.f357379e.observe(this, new r(this));
        j0 j0Var3 = this.f90037p;
        if (j0Var3 == null) {
            o.o("mViewModel");
            throw null;
        }
        j0Var3.f357380f.observe(this, new s(this));
        j0 j0Var4 = this.f90037p;
        if (j0Var4 == null) {
            o.o("mViewModel");
            throw null;
        }
        j0Var4.f357381g.observe(this, new t(this));
        j0 j0Var5 = this.f90037p;
        if (j0Var5 == null) {
            o.o("mViewModel");
            throw null;
        }
        j0Var5.f357382h.observe(this, new u(this));
        j0 j0Var6 = this.f90037p;
        if (j0Var6 == null) {
            o.o("mViewModel");
            throw null;
        }
        j0Var6.B3();
        j0 j0Var7 = this.f90037p;
        if (j0Var7 != null) {
            j0Var7.A3(this);
        } else {
            o.o("mViewModel");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.card.ui.v2.CardNewBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        j0 j0Var = this.f90037p;
        if (j0Var != null) {
            j0Var.E3();
        } else {
            o.o("mViewModel");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        if (this.f90039r) {
            j0 j0Var = this.f90037p;
            if (j0Var == null) {
                o.o("mViewModel");
                throw null;
            }
            j0Var.A3(this);
            this.f90039r = false;
        }
        super.onResume();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        o.g(set, "set");
        super.superImportUIComponents(set);
        set.add(p.class);
    }
}
