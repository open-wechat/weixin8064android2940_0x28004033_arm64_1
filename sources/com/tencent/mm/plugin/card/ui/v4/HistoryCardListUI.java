package com.tencent.mm.plugin.card.ui.v4;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.k1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.i0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.widget.recyclerview.LoadMoreRecyclerView;
import com.tencent.mm.plugin.card.ui.v2.CardNewBaseUI;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import sm1.a1;
import sm1.b1;
import sm1.c1;
import sm1.f1;
import sm1.j;
import sm1.k;
import sm1.n0;
import sm1.o1;
import sm1.u0;
import sm1.v0;
import sm1.w0;
import sm1.x0;
import sm1.y0;
import sm1.z0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/card/ui/v4/HistoryCardListUI;", "Lcom/tencent/mm/plugin/card/ui/v2/CardNewBaseUI;", "<init>", "()V", "sm1/u0", "plugin-card_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class HistoryCardListUI extends CardNewBaseUI {

    /* renamed from: s */
    public static final /* synthetic */ int f90041s = 0;

    /* renamed from: m */
    public LoadMoreRecyclerView f90042m;

    /* renamed from: n */
    public ViewGroup f90043n;

    /* renamed from: o */
    public k f90044o;

    /* renamed from: p */
    public j f90045p;

    /* renamed from: q */
    public int f90046q = 1;

    /* renamed from: r */
    public r3 f90047r;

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
        this.f90042m = (LoadMoreRecyclerView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.bv1);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f90043n = (ViewGroup) viewFindViewById2;
        TextView textView = (TextView) findViewById(R.id.bv2);
        WeImageView weImageView = (WeImageView) findViewById(R.id.bv0);
        weImageView.setImageResource(R.raw.icon_history_card_empty);
        weImageView.setIconColor(getResources().getColor(R.color.FG_2));
        LoadMoreRecyclerView loadMoreRecyclerView = this.f90042m;
        if (loadMoreRecyclerView == null) {
            o.o("mHistoryCardListRv");
            throw null;
        }
        boolean z16 = true;
        loadMoreRecyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        j jVar = new j(true);
        this.f90045p = jVar;
        jVar.setHasStableIds(true);
        LoadMoreRecyclerView loadMoreRecyclerView2 = this.f90042m;
        if (loadMoreRecyclerView2 == null) {
            o.o("mHistoryCardListRv");
            throw null;
        }
        j jVar2 = this.f90045p;
        if (jVar2 == null) {
            o.o("mHistoryCardListAdapter");
            throw null;
        }
        loadMoreRecyclerView2.setAdapter(jVar2);
        i0 i0Var = new i0(getContext(), 1);
        i0Var.h(getResources().getDrawable(R.drawable.l6));
        LoadMoreRecyclerView loadMoreRecyclerView3 = this.f90042m;
        if (loadMoreRecyclerView3 == null) {
            o.o("mHistoryCardListRv");
            throw null;
        }
        loadMoreRecyclerView3.N(i0Var);
        LoadMoreRecyclerView loadMoreRecyclerView4 = this.f90042m;
        if (loadMoreRecyclerView4 == null) {
            o.o("mHistoryCardListRv");
            throw null;
        }
        loadMoreRecyclerView4.setLoadingView(R.layout.pw);
        LoadMoreRecyclerView loadMoreRecyclerView5 = this.f90042m;
        if (loadMoreRecyclerView5 == null) {
            o.o("mHistoryCardListRv");
            throw null;
        }
        ViewGroup viewGroup = this.f90043n;
        if (viewGroup == null) {
            o.o("mEmptyView");
            throw null;
        }
        loadMoreRecyclerView5.setEmptyView(viewGroup);
        textView.setText(R.string.asz);
        String stringExtra = getIntent().getStringExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        this.f90046q = getIntent().getIntExtra("card_type", 2);
        if (stringExtra != null && stringExtra.length() != 0) {
            z16 = false;
        }
        if (z16) {
            setMMTitle(R.string.jxt);
        } else {
            setMMTitle(stringExtra);
        }
        setActionbarColor(getResources().getColor(R.color.a));
        hideActionbarLine();
        setBackBtn(new f1(this));
    }

    @Override // com.tencent.mm.plugin.card.ui.v2.CardNewBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        k kVar;
        super.onCreate(bundle);
        initView();
        LoadMoreRecyclerView loadMoreRecyclerView = this.f90042m;
        if (loadMoreRecyclerView == null) {
            o.o("mHistoryCardListRv");
            throw null;
        }
        loadMoreRecyclerView.setOnLoadingStateChangedListener(new a1(this));
        LoadMoreRecyclerView loadMoreRecyclerView2 = this.f90042m;
        if (loadMoreRecyclerView2 == null) {
            o.o("mHistoryCardListRv");
            throw null;
        }
        loadMoreRecyclerView2.setOnItemClickListener(new b1(this));
        LoadMoreRecyclerView loadMoreRecyclerView3 = this.f90042m;
        if (loadMoreRecyclerView3 == null) {
            o.o("mHistoryCardListRv");
            throw null;
        }
        loadMoreRecyclerView3.setOnItemLongClickListener(new c1(this));
        int i16 = this.f90046q;
        if (i16 == 2) {
            androidx.lifecycle.c1 c1VarA = k1.a(this, null).a(n0.class);
            o.d(c1VarA);
            kVar = (k) c1VarA;
        } else if (i16 != 3) {
            androidx.lifecycle.c1 c1VarA2 = k1.a(this, null).a(n0.class);
            o.d(c1VarA2);
            kVar = (k) c1VarA2;
        } else {
            androidx.lifecycle.c1 c1VarA3 = k1.a(this, null).a(o1.class);
            o.d(c1VarA3);
            kVar = (k) c1VarA3;
        }
        this.f90044o = kVar;
        kVar.f357378d.observe(this, new v0(this));
        k kVar2 = this.f90044o;
        if (kVar2 == null) {
            o.o("mViewModel");
            throw null;
        }
        kVar2.f357379e.observe(this, new w0(this));
        k kVar3 = this.f90044o;
        if (kVar3 == null) {
            o.o("mViewModel");
            throw null;
        }
        kVar3.f357380f.observe(this, new x0(this));
        k kVar4 = this.f90044o;
        if (kVar4 == null) {
            o.o("mViewModel");
            throw null;
        }
        kVar4.f357381g.observe(this, new y0(this));
        k kVar5 = this.f90044o;
        if (kVar5 == null) {
            o.o("mViewModel");
            throw null;
        }
        kVar5.f357382h.observe(this, new z0(this));
        k kVar6 = this.f90044o;
        if (kVar6 == null) {
            o.o("mViewModel");
            throw null;
        }
        kVar6.B3();
        k kVar7 = this.f90044o;
        if (kVar7 != null) {
            kVar7.A3(this);
        } else {
            o.o("mViewModel");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.card.ui.v2.CardNewBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        k kVar = this.f90044o;
        if (kVar != null) {
            kVar.E3();
        } else {
            o.o("mViewModel");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        o.g(set, "set");
        super.superImportUIComponents(set);
        set.add(u0.class);
    }
}
