package com.tencent.mm.plugin.finder.feed.ui;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.FinderFavFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.FinderInteractionSearchFeedLoader;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.ui.fav.FinderGlobalFavLoader;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderBulletUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.j70;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Set;
import kotlin.Metadata;
import org.json.JSONException;
import wq4.al2;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0007\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderFavTimelineUI;", "Lcom/tencent/mm/plugin/finder/feed/ui/FinderLoaderFeedUI;", "Lcom/tencent/mm/plugin/finder/feed/model/BaseFinderFeedLoader;", "Lcom/tencent/mm/plugin/finder/feed/i8;", "Lcom/tencent/mm/plugin/finder/feed/h8;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderFavTimelineUI extends FinderLoaderFeedUI<BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.i8, com.tencent.mm.plugin.finder.feed.h8> {

    /* renamed from: u */
    public com.tencent.mm.plugin.finder.feed.h8 f103392u;

    /* renamed from: v */
    public com.tencent.mm.plugin.finder.feed.i8 f103393v;

    /* renamed from: w */
    public BaseFinderFeedLoader f103394w;

    /* renamed from: z */
    public boolean f103397z;

    /* renamed from: x */
    public String f103395x = "";

    /* renamed from: y */
    public String f103396y = "";
    public final LinkedList A = new LinkedList();
    public final int B = 2;
    public final o2 C = new o2();

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: N6 */
    public int getA() {
        if (getIntent().getBooleanExtra("KEY_COLLECTION", false)) {
            return 166;
        }
        a20 a20Var = a20.f118939a;
        return ((Boolean) ((o32.g) ((oh5.n) a20.B6).getValue()).p()).booleanValue() ? 165 : 21;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    public int P6() {
        return 2;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public BaseFinderFeedLoader U6() {
        BaseFinderFeedLoader baseFinderFeedLoader = this.f103394w;
        if (baseFinderFeedLoader != null) {
            return baseFinderFeedLoader;
        }
        kotlin.jvm.internal.o.o("feedLoader");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public com.tencent.mm.plugin.finder.feed.ji V6() {
        com.tencent.mm.plugin.finder.feed.h8 h8Var = this.f103392u;
        if (h8Var != null) {
            return h8Var;
        }
        kotlin.jvm.internal.o.o("presenter");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public com.tencent.mm.plugin.finder.feed.mi X6() {
        com.tencent.mm.plugin.finder.feed.i8 i8Var = this.f103393v;
        if (i8Var != null) {
            return i8Var;
        }
        kotlin.jvm.internal.o.o("viewCallback");
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public void Y6() {
        FinderInteractionSearchFeedLoader finderInteractionSearchFeedLoader;
        String stringExtra = getIntent().getStringExtra("KEY_FAV_QUERY");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f103395x = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("KEY_REQUEST_ID");
        this.f103396y = stringExtra2 != null ? stringExtra2 : "";
        this.f103397z = getIntent().getBooleanExtra("KEY_COLLECTION", false);
        LinkedList linkedList = this.A;
        ArrayList<String> stringArrayListExtra = getIntent().getStringArrayListExtra("KEY_TAGS");
        if (stringArrayListExtra == null) {
            stringArrayListExtra = new ArrayList<>();
        }
        linkedList.addAll(stringArrayListExtra);
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        qq1.c cVar = qq1.c.FinderFavTimelineUI;
        ((kq1.a) vVar).Ld(this, cVar);
        int i16 = this.B;
        com.tencent.mm.plugin.finder.feed.h8 h8Var = new com.tencent.mm.plugin.finder.feed.h8(this, i16);
        this.f103392u = h8Var;
        this.f103393v = new com.tencent.mm.plugin.finder.feed.i8(this, h8Var, i16, getA());
        al2 al2VarJ3 = ((jz) d05.z.f207384a.a(this).a(jz.class)).J3();
        if (this.f103397z) {
            FinderGlobalFavLoader finderGlobalFavLoader = new FinderGlobalFavLoader(al2VarJ3, true);
            finderGlobalFavLoader.initFromCache(getIntent());
            finderGlobalFavLoader.setInitDone(new i2(this, finderGlobalFavLoader));
            finderGlobalFavLoader.f121457e = new j2(this);
            finderInteractionSearchFeedLoader = finderGlobalFavLoader;
        } else if (com.tencent.mm.sdk.platformtools.x8.K0(this.f103395x) && com.tencent.mm.sdk.platformtools.x8.L0(linkedList)) {
            AppCompatActivity context = getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            FinderFavFeedLoader finderFavFeedLoader = new FinderFavFeedLoader(np2.c.e(context), al2VarJ3, true);
            finderFavFeedLoader.initFromCache(getIntent());
            finderFavFeedLoader.f101547m = getIntent().getLongExtra("key_active_topic_id", 0L);
            finderFavFeedLoader.setInitDone(new k2(this, finderFavFeedLoader));
            finderFavFeedLoader.f101543f = new l2(this);
            finderInteractionSearchFeedLoader = finderFavFeedLoader;
        } else {
            FinderInteractionSearchFeedLoader finderInteractionSearchFeedLoader2 = new FinderInteractionSearchFeedLoader(al2VarJ3, true, this.f103395x, this.f103396y, linkedList, 2);
            finderInteractionSearchFeedLoader2.initFromCache(getIntent());
            finderInteractionSearchFeedLoader2.setInitDone(new m2(this, finderInteractionSearchFeedLoader2));
            finderInteractionSearchFeedLoader2.f101607i = new n2(this);
            finderInteractionSearchFeedLoader = finderInteractionSearchFeedLoader2;
        }
        this.f103394w = finderInteractionSearchFeedLoader;
        com.tencent.mm.plugin.finder.feed.i8 i8Var = this.f103393v;
        if (i8Var == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        i8Var.getRecyclerView().f(this.C);
        ((WeImageView) findViewById(R.id.aa4)).setIconColor(getResources().getColor(R.color.u4));
        ((kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, cVar)).sd(this, qq1.a.Finder);
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public boolean Z6() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.agy;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI, com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        HashSet hashSetO0 = ph5.n0.O0(super.importUIComponents());
        hashSetO0.add(j70.class);
        hashSetO0.add(xo2.f.class);
        hashSetO0.add(com.tencent.mm.plugin.finder.viewmodel.component.f4.class);
        hashSetO0.add(FinderBulletUIC.class);
        return hashSetO0;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws JSONException {
        com.tencent.mm.plugin.finder.feed.i8 i8Var = this.f103393v;
        if (i8Var == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        i8Var.getRecyclerView().U0(this.C);
        super.onDestroy();
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() throws JSONException {
        super.onPause();
        bv4.m mVarC = bv4.n0.c(pp2.qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa qaVar = (pp2.qa) mVarC;
        com.tencent.mm.plugin.finder.feed.i8 i8Var = this.f103393v;
        if (i8Var != null) {
            pp2.qa.K3(qaVar, i8Var.getRecyclerView(), yc2.u1.f434587g, "21", yc2.w.f434644f, 0, 0L, 0, 112, null);
        } else {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        bv4.m mVarC = bv4.n0.c(pp2.qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa qaVar = (pp2.qa) mVarC;
        com.tencent.mm.plugin.finder.feed.i8 i8Var = this.f103393v;
        if (i8Var != null) {
            pp2.qa.K3(qaVar, i8Var.getRecyclerView(), yc2.u1.f434587g, "21", yc2.w.f434643e, 0, 0L, 0, 112, null);
        } else {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
    }
}
