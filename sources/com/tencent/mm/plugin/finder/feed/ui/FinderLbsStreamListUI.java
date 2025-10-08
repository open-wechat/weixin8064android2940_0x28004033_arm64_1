package com.tencent.mm.plugin.finder.feed.ui;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.FinderLbsStreamFeedLoader;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import kotlin.Metadata;
import org.json.JSONException;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0007\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderLbsStreamListUI;", "Lcom/tencent/mm/plugin/finder/feed/ui/FinderLoaderFeedUI;", "Lcom/tencent/mm/plugin/finder/feed/model/FinderLbsStreamFeedLoader;", "Lcom/tencent/mm/plugin/finder/feed/pc;", "Lcom/tencent/mm/plugin/finder/feed/oc;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderLbsStreamListUI extends FinderLoaderFeedUI<FinderLbsStreamFeedLoader, com.tencent.mm.plugin.finder.feed.pc, com.tencent.mm.plugin.finder.feed.oc> {

    /* renamed from: u */
    public com.tencent.mm.plugin.finder.feed.oc f103511u;

    /* renamed from: v */
    public com.tencent.mm.plugin.finder.feed.pc f103512v;

    /* renamed from: w */
    public FinderLbsStreamFeedLoader f103513w;

    /* renamed from: x */
    public boolean f103514x;

    /* renamed from: y */
    public final int f103515y = 2;

    /* renamed from: z */
    public final e7 f103516z = new e7();

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: N6 */
    public int getA() {
        return 16;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    public int P6() {
        return 2;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public BaseFinderFeedLoader U6() {
        FinderLbsStreamFeedLoader finderLbsStreamFeedLoader = this.f103513w;
        if (finderLbsStreamFeedLoader != null) {
            return finderLbsStreamFeedLoader;
        }
        kotlin.jvm.internal.o.o("feedLoader");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public com.tencent.mm.plugin.finder.feed.ji V6() {
        com.tencent.mm.plugin.finder.feed.oc ocVar = this.f103511u;
        if (ocVar != null) {
            return ocVar;
        }
        kotlin.jvm.internal.o.o("presenter");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public com.tencent.mm.plugin.finder.feed.mi X6() {
        com.tencent.mm.plugin.finder.feed.pc pcVar = this.f103512v;
        if (pcVar != null) {
            return pcVar;
        }
        kotlin.jvm.internal.o.o("viewCallback");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public void Y6() {
        String stringExtra = getIntent().getStringExtra("KEY_UI_TITLE");
        if (stringExtra == null) {
            stringExtra = "";
        }
        setTitle(stringExtra);
        setMMTitle(getTitle());
        this.f103514x = getIntent().getBooleanExtra("KEY_SAVE_RESULT", false);
        com.tencent.mm.plugin.finder.feed.oc ocVar = new com.tencent.mm.plugin.finder.feed.oc(this, this.f103515y, 0, 4, null);
        this.f103511u = ocVar;
        this.f103512v = new com.tencent.mm.plugin.finder.feed.pc(this, ocVar, this.f103515y, 16);
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        FinderLbsStreamFeedLoader finderLbsStreamFeedLoader = new FinderLbsStreamFeedLoader(np2.c.e(context), ((jz) d05.z.f207384a.a(this).a(jz.class)).J3());
        finderLbsStreamFeedLoader.initFromCache(getIntent());
        finderLbsStreamFeedLoader.setInitDone(new a7(this, finderLbsStreamFeedLoader));
        finderLbsStreamFeedLoader.f101612e = new c7(this);
        this.f103513w = finderLbsStreamFeedLoader;
        com.tencent.mm.plugin.finder.feed.pc pcVar = this.f103512v;
        if (pcVar == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        pcVar.getRecyclerView().f(this.f103516z);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).sd(this, qq1.a.Finder);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Rd(this, "FinderLbsStreamListUI");
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(this, 40, 24184);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).da(this, new d7(this));
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        if (this.f103514x) {
            com.tencent.mm.plugin.finder.feed.pc pcVar = this.f103512v;
            if (pcVar == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            RecyclerView.LayoutManager layoutManager = pcVar.getRecyclerView().getLayoutManager();
            if (layoutManager instanceof LinearLayoutManager) {
                FinderLbsStreamFeedLoader finderLbsStreamFeedLoader = this.f103513w;
                if (finderLbsStreamFeedLoader == null) {
                    kotlin.jvm.internal.o.o("feedLoader");
                    throw null;
                }
                setResult(-1, finderLbsStreamFeedLoader.createIntentWithCache((LinearLayoutManager) layoutManager));
            }
        }
        super.finish();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.akx;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws JSONException {
        com.tencent.mm.plugin.finder.feed.pc pcVar = this.f103512v;
        if (pcVar == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        pcVar.getRecyclerView().U0(this.f103516z);
        super.onDestroy();
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() throws JSONException {
        super.onPause();
        bv4.m mVarC = bv4.n0.c(pp2.qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa.K3((pp2.qa) mVarC, null, yc2.u1.f434586f, "16", yc2.w.f434644f, 0, 0L, 0, 112, null);
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        bv4.m mVarC = bv4.n0.c(pp2.qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa.K3((pp2.qa) mVarC, null, yc2.u1.f434586f, "16", yc2.w.f434643e, 0, 0L, 0, 112, null);
    }
}
