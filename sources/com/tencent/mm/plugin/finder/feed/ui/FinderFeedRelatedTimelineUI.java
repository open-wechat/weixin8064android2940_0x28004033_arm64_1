package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.FinderFeedRelTimelineLoader;
import kotlin.Metadata;
import org.json.JSONException;
import wq4.al2;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0007\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderFeedRelatedTimelineUI;", "Lcom/tencent/mm/plugin/finder/feed/ui/FinderLoaderFeedUI;", "Lcom/tencent/mm/plugin/finder/feed/model/FinderFeedRelTimelineLoader;", "Lcom/tencent/mm/plugin/finder/feed/m9;", "Lcom/tencent/mm/plugin/finder/feed/l9;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderFeedRelatedTimelineUI extends FinderLoaderFeedUI<FinderFeedRelTimelineLoader, com.tencent.mm.plugin.finder.feed.m9, com.tencent.mm.plugin.finder.feed.l9> {
    public static final /* synthetic */ int G = 0;
    public boolean C;
    public View E;

    /* renamed from: u, reason: collision with root package name */
    public long f103408u;

    /* renamed from: v, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.feed.l9 f103409v;

    /* renamed from: w, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.feed.m9 f103410w;

    /* renamed from: x, reason: collision with root package name */
    public FinderFeedRelTimelineLoader f103411x;

    /* renamed from: z, reason: collision with root package name */
    public long f103413z;

    /* renamed from: y, reason: collision with root package name */
    public final int f103412y = 2;
    public String A = "";
    public String B = "";
    public final oh5.g D = oh5.h.a(new z2(this));
    public final y2 F = new y2(this);

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: N6 */
    public int getA() {
        if (17 == b7()) {
            return 96;
        }
        return 24 == b7() ? 116 : 40;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    public int P6() {
        return 2;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public BaseFinderFeedLoader U6() {
        FinderFeedRelTimelineLoader finderFeedRelTimelineLoader = this.f103411x;
        if (finderFeedRelTimelineLoader != null) {
            return finderFeedRelTimelineLoader;
        }
        kotlin.jvm.internal.o.o("feedLoader");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public com.tencent.mm.plugin.finder.feed.ji V6() {
        com.tencent.mm.plugin.finder.feed.l9 l9Var = this.f103409v;
        if (l9Var != null) {
            return l9Var;
        }
        kotlin.jvm.internal.o.o("mPresenter");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public com.tencent.mm.plugin.finder.feed.mi X6() {
        com.tencent.mm.plugin.finder.feed.m9 m9Var = this.f103410w;
        if (m9Var != null) {
            return m9Var;
        }
        kotlin.jvm.internal.o.o("mViewCallback");
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x011b  */
    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void Y6() {
        /*
            Method dump skipped, instructions count: 477
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.ui.FinderFeedRelatedTimelineUI.Y6():void");
    }

    public final int b7() {
        return ((Number) ((oh5.n) this.D).getValue()).intValue();
    }

    public final void c7() {
        String string;
        String string2;
        finish();
        if (24 == b7()) {
            rz.p pVar = (rz.p) bv4.n0.c(rz.p.class);
            String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j16 = this.f103408u;
            long j17 = jCurrentTimeMillis - j16;
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            FinderFeedRelTimelineLoader finderFeedRelTimelineLoader = this.f103411x;
            if (finderFeedRelTimelineLoader == null) {
                kotlin.jvm.internal.o.o("feedLoader");
                throw null;
            }
            al2 contextObj = finderFeedRelTimelineLoader.getContextObj();
            if (contextObj == null || (string = contextObj.getString(2)) == null) {
                string = "";
            }
            ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
            String strE = ay1.c.g().e();
            ux1.j[] jVarArr = ux1.j.f376747d;
            FinderFeedRelTimelineLoader finderFeedRelTimelineLoader2 = this.f103411x;
            if (finderFeedRelTimelineLoader2 == null) {
                kotlin.jvm.internal.o.o("feedLoader");
                throw null;
            }
            al2 contextObj2 = finderFeedRelTimelineLoader2.getContextObj();
            ((qz.k) pVar).aa(new vx1.g(strYa, "FinderFeedRelatedTimelineUI", j17, j16, jCurrentTimeMillis2, string, strE, 1, false, rz.m.f350841a, null, (contextObj2 == null || (string2 = contextObj2.getString(1)) == null) ? "" : string2, false, 0, false, 0, 0, null, 259328, null));
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.ai8;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        c7();
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws JSONException {
        com.tencent.mm.plugin.finder.feed.m9 m9Var = this.f103410w;
        if (m9Var == null) {
            kotlin.jvm.internal.o.o("mViewCallback");
            throw null;
        }
        m9Var.getRecyclerView().U0(this.F);
        super.onDestroy();
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() throws JSONException {
        String string;
        String string2;
        super.onPause();
        if (17 == b7()) {
            return;
        }
        bv4.m mVarC = bv4.n0.c(pp2.qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa qaVar = (pp2.qa) mVarC;
        com.tencent.mm.plugin.finder.feed.m9 m9Var = this.f103410w;
        if (m9Var == null) {
            kotlin.jvm.internal.o.o("mViewCallback");
            throw null;
        }
        pp2.qa.K3(qaVar, m9Var.getRecyclerView(), yc2.u1.f434587g, "40", yc2.w.f434644f, 0, 0L, 0, 112, null);
        if (24 == b7()) {
            rz.p pVar = (rz.p) bv4.n0.c(rz.p.class);
            String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
            long jCurrentTimeMillis = System.currentTimeMillis();
            int i16 = rz.p.S0;
            long j16 = jCurrentTimeMillis - rz.o.f350842a;
            long j17 = rz.o.f350842a;
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            FinderFeedRelTimelineLoader finderFeedRelTimelineLoader = this.f103411x;
            if (finderFeedRelTimelineLoader == null) {
                kotlin.jvm.internal.o.o("feedLoader");
                throw null;
            }
            al2 contextObj = finderFeedRelTimelineLoader.getContextObj();
            if (contextObj == null || (string = contextObj.getString(2)) == null) {
                string = "";
            }
            ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
            String strE = ay1.c.g().e();
            ux1.j[] jVarArr = ux1.j.f376747d;
            FinderFeedRelTimelineLoader finderFeedRelTimelineLoader2 = this.f103411x;
            if (finderFeedRelTimelineLoader2 == null) {
                kotlin.jvm.internal.o.o("feedLoader");
                throw null;
            }
            al2 contextObj2 = finderFeedRelTimelineLoader2.getContextObj();
            ((qz.k) pVar).aa(new vx1.g(strYa, "FinderFeedRelatedTimelineUI", j16, j17, jCurrentTimeMillis2, string, strE, 0, false, rz.m.f350841a, null, (contextObj2 == null || (string2 = contextObj2.getString(1)) == null) ? "" : string2, false, 0, false, 0, 0, null, 259328, null));
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (17 == b7()) {
            return;
        }
        bv4.m mVarC = bv4.n0.c(pp2.qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa qaVar = (pp2.qa) mVarC;
        com.tencent.mm.plugin.finder.feed.m9 m9Var = this.f103410w;
        if (m9Var == null) {
            kotlin.jvm.internal.o.o("mViewCallback");
            throw null;
        }
        pp2.qa.K3(qaVar, m9Var.getRecyclerView(), yc2.u1.f434587g, "40", yc2.w.f434643e, 0, 0L, 0, 112, null);
        if (24 == b7()) {
            int i16 = rz.p.S0;
            rz.o.f350842a = System.currentTimeMillis();
        }
    }
}
