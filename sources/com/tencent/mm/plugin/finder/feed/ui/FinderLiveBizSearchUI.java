package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.MMLiveFinderUI;
import com.tencent.mm.ui.search.FTSSearchView;
import com.tencent.mm.view.refreshLayout.WxRefreshLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import wq4.jp1;
import wq4.q52;
import wq4.vk5;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007\u00a2\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\u0012\u0010\b\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\u0012\u0010\t\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016\u00a8\u0006\f"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderLiveBizSearchUI;", "Lcom/tencent/mm/plugin/finder/ui/MMLiveFinderUI;", "Lq35/v;", "Lq35/m;", "Landroid/view/View;", "view", "Loh5/f0;", "onClickBackBtn", "onClickClearTextBtn", "onClickCancelBtn", "<init>", "()V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class FinderLiveBizSearchUI extends MMLiveFinderUI implements q35.v, q35.m {
    public String A;

    /* renamed from: s, reason: collision with root package name */
    public WxRefreshLayout f103548s;

    /* renamed from: t, reason: collision with root package name */
    public RecyclerView f103549t;

    /* renamed from: u, reason: collision with root package name */
    public FTSSearchView f103550u;

    /* renamed from: v, reason: collision with root package name */
    public View f103551v;

    /* renamed from: w, reason: collision with root package name */
    public View f103552w;

    /* renamed from: x, reason: collision with root package name */
    public View f103553x;

    /* renamed from: y, reason: collision with root package name */
    public final od2.z1 f103554y = new od2.z1();

    /* renamed from: z, reason: collision with root package name */
    public int f103555z;

    @Override // q35.m
    public boolean G0() {
        hideVKB();
        FTSSearchView fTSSearchView = this.f103550u;
        if (fTSSearchView != null) {
            V6(fTSSearchView.getFtsEditText().getEditText().getText().toString());
            return true;
        }
        kotlin.jvm.internal.o.o("searchView");
        throw null;
    }

    @Override // q35.m
    public void R1(boolean z16) {
    }

    public final void U6(String str, di5.q qVar) {
        jp1 jp1Var;
        qb2.nc ncVar = qb2.nc.f334681a;
        zd2.d dVar = (zd2.d) ncVar.i(zd2.d.class);
        String str2 = dVar != null ? dVar.f443677g : null;
        if (str2 == null || str2.length() == 0) {
            zd2.v0 v0Var = (zd2.v0) ncVar.i(zd2.v0.class);
            str2 = v0Var != null ? v0Var.f444159h5 : null;
        }
        zd2.v0 v0Var2 = (zd2.v0) ncVar.i(zd2.v0.class);
        String str3 = v0Var2 != null ? v0Var2.f444185n : null;
        zd2.x0 x0Var = (zd2.x0) ncVar.i(zd2.x0.class);
        long j16 = 0;
        long j17 = x0Var != null ? x0Var.f444313m : 0L;
        zd2.x0 x0Var2 = (zd2.x0) ncVar.i(zd2.x0.class);
        if (x0Var2 != null && (jp1Var = x0Var2.f444317q) != null) {
            j16 = jp1Var.getLong(0);
        }
        com.tencent.mm.sdk.platformtools.m2.j("finder_live_biz_list", "username = " + str3 + ", objectId = " + ah0.v.t(j17) + ", liveId = " + j16 + ", biz username = " + str2, null);
        q52 q52Var = new q52();
        q52Var.set(2, 1);
        q52Var.set(3, str3);
        q52Var.set(0, Long.valueOf(j17));
        q52Var.set(1, Long.valueOf(j16));
        vk5 vk5Var = new vk5();
        vk5Var.set(0, str2);
        vk5Var.set(1, Integer.valueOf(this.f103555z));
        vk5Var.set(4, this.A);
        vk5Var.set(2, 15);
        vk5Var.set(3, str);
        ma5.g gVarJ = new i62.k0("/cgi-bin/mmbiz-bin/finderlivesearchscreencastappmsg", 11675, vk5Var, q52Var, null).j();
        gVarJ.K(new r8(this, qVar));
        gVarJ.m(this);
    }

    public final void V6(String str) {
        this.f103555z = 0;
        this.A = null;
        View view = this.f103551v;
        if (view == null) {
            kotlin.jvm.internal.o.o("retryView");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderLiveBizSearchUI", oa.a.SEARCH, "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/ui/FinderLiveBizSearchUI", oa.a.SEARCH, "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f103552w;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("noResultView");
            throw null;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderLiveBizSearchUI", oa.a.SEARCH, "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/feed/ui/FinderLiveBizSearchUI", oa.a.SEARCH, "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = this.f103553x;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("loadingView");
            throw null;
        }
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderLiveBizSearchUI", oa.a.SEARCH, "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/finder/feed/ui/FinderLiveBizSearchUI", oa.a.SEARCH, "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        U6(str, new s8(this));
    }

    @Override // q35.m
    public void X4(int i16, q35.w wVar) {
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.aop;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        return null;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        Bundle extras;
        String string;
        if (i16 != 5 || i17 != -1 || intent == null || (extras = intent.getExtras()) == null || (string = extras.getString("finder_biz_live_article_url")) == null) {
            return;
        }
        Intent intent2 = new Intent();
        intent2.putExtra("finder_biz_live_article_url", string);
        setResult(-1, intent2);
        finish();
    }

    @Override // q35.v
    public void onClickBackBtn(View view) {
        hideVKB();
        finish();
    }

    public void onClickCancelBtn(View view) {
        hideVKB();
        finish();
    }

    @Override // q35.m
    public void onClickClearTextBtn(View view) {
        FTSSearchView fTSSearchView = this.f103550u;
        if (fTSSearchView != null) {
            fTSSearchView.getFtsEditText().e();
        } else {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View viewFindViewById = findViewById(R.id.m2d);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f103551v = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.kcj);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f103552w = viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.imn);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f103553x = viewFindViewById3;
        View view = this.f103551v;
        if (view == null) {
            kotlin.jvm.internal.o.o("retryView");
            throw null;
        }
        view.setOnClickListener(new o8(this));
        FTSSearchView fTSSearchView = new FTSSearchView((Context) this, false);
        this.f103550u = fTSSearchView;
        fTSSearchView.setSearchViewListener(this);
        FTSSearchView fTSSearchView2 = this.f103550u;
        if (fTSSearchView2 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView2.getFtsEditText().setHint(getString(R.string.f46521y8));
        FTSSearchView fTSSearchView3 = this.f103550u;
        if (fTSSearchView3 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView3.getFtsEditText().setFtsEditTextListener(this);
        FTSSearchView fTSSearchView4 = this.f103550u;
        if (fTSSearchView4 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView4.getFtsEditText().setCanDeleteTag(false);
        FTSSearchView fTSSearchView5 = this.f103550u;
        if (fTSSearchView5 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView5.getFtsEditText().g();
        androidx.appcompat.app.b supportActionBar = getSupportActionBar();
        kotlin.jvm.internal.o.d(supportActionBar);
        FTSSearchView fTSSearchView6 = this.f103550u;
        if (fTSSearchView6 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        supportActionBar.y(fTSSearchView6);
        FTSSearchView fTSSearchView7 = this.f103550u;
        if (fTSSearchView7 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView7.getFtsEditText().m();
        FTSSearchView fTSSearchView8 = this.f103550u;
        if (fTSSearchView8 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView8.getFtsEditText().s();
        View viewFindViewById4 = findViewById(R.id.akl);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById4;
        this.f103549t = recyclerView;
        recyclerView.setAdapter(this.f103554y);
        RecyclerView recyclerView2 = this.f103549t;
        if (recyclerView2 == null) {
            kotlin.jvm.internal.o.o("bizList");
            throw null;
        }
        recyclerView2.setLayoutManager(new LinearLayoutManager(this));
        View viewFindViewById5 = findViewById(R.id.lr8);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        WxRefreshLayout wxRefreshLayout = (WxRefreshLayout) viewFindViewById5;
        this.f103548s = wxRefreshLayout;
        g75.a aVar = new g75.a();
        aVar.f236599a = 0.5f;
        aVar.f236600b = 300;
        aVar.f236601c = false;
        aVar.f236603e = true;
        aVar.f236604f = true;
        aVar.f236605g = true;
        aVar.f236606h = true;
        aVar.f236607i = false;
        aVar.f236608j = true;
        aVar.f236609k = true;
        aVar.f236610l = true;
        aVar.f236611m = false;
        aVar.f236612n = false;
        aVar.f236613o = true;
        aVar.f236614p = false;
        aVar.f236615q = false;
        wxRefreshLayout.setCommonConfig(aVar);
        WxRefreshLayout wxRefreshLayout2 = this.f103548s;
        if (wxRefreshLayout2 == null) {
            kotlin.jvm.internal.o.o("refreshLayout");
            throw null;
        }
        wxRefreshLayout2.setOnSimpleAction(new n8(this));
        setBackBtn(new m8(this));
    }

    @Override // q35.l
    public void p2(String str, String str2, List list, q35.n nVar) {
    }
}
