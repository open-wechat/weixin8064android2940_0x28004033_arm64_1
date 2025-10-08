package com.tencent.mm.plugin.finder.profile.uic;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class x4 extends androidx.recyclerview.widget.t2 {

    /* renamed from: d, reason: collision with root package name */
    public int f117469d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Fragment f117470e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderProfileFeedUIC f117471f;

    public x4(Fragment fragment, FinderProfileFeedUIC finderProfileFeedUIC) {
        this.f117470e = fragment;
        this.f117471f = finderProfileFeedUIC;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/profile/uic/FinderProfileFeedUIC$mHellOnScrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        if (i16 == 0) {
            if (this.f117469d > 0) {
                FinderProfileFeedUIC finderProfileFeedUIC = this.f117471f;
                long longExtra = finderProfileFeedUIC.getIntent().getLongExtra("finder_from_feed_id", 0L);
                String strMd = ((fk2.f3) bv4.n0.c(fk2.f3.class)).Md(longExtra, finderProfileFeedUIC.getIntent().getIntExtra("finder_from_feed_comment_scene", 0));
                lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
                oh5.l[] lVarArr = new oh5.l[5];
                lVarArr[0] = new oh5.l("source_feedid", ah0.v.t(longExtra));
                lVarArr[1] = new oh5.l("source_feed_sessionbuffer", strMd);
                ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
                lVarArr[2] = new oh5.l("finder_tab_context_id", fx1.b.d());
                ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
                lVarArr[3] = new oh5.l("finder_context_id", fx1.b.c());
                AppCompatActivity context = finderProfileFeedUIC.getActivity();
                kotlin.jvm.internal.o.g(context, "context");
                jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
                lVarArr[4] = new oh5.l("comment_scene", jzVar != null ? Integer.valueOf(jzVar.f126830m) : null);
                ((kq1.a) vVar).Qb("page_slide_down", null, ph5.c1.j(lVarArr), 1, true);
            }
            this.f117469d = 0;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileFeedUIC$mHellOnScrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recycleView, int i16, int i17) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recycleView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/profile/uic/FinderProfileFeedUIC$mHellOnScrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        kotlin.jvm.internal.o.g(recycleView, "recycleView");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.ProfileFeedUIC", "profileScroll fromScroll", null);
        Fragment fragment = this.f117470e;
        kotlin.jvm.internal.o.g(fragment, "fragment");
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.b(fragment).a(g4.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        FinderProfileFeedUIC finderProfileFeedUIC = this.f117471f;
        WxRecyclerView recyclerView = finderProfileFeedUIC.getRecyclerView();
        kotlin.jvm.internal.o.f(recyclerView, "access$getRecyclerView(...)");
        ((g4) c1VarA).G3(recyclerView, false, 11);
        pp2.qa qaVar = (pp2.qa) bv4.n0.c(pp2.qa.class);
        WxRecyclerView recyclerView2 = finderProfileFeedUIC.getRecyclerView();
        yc2.u1 u1Var = yc2.u1.f434586f;
        yc2.m1 m1Var = yc2.m1.f434097d;
        ((yc2.h0) qaVar).Ta(recyclerView2, u1Var, "temp_5", yc2.w.f434642d, finderProfileFeedUIC.getFromFeedType(), finderProfileFeedUIC.getFromFeedId(), finderProfileFeedUIC.getFromCommentScene());
        this.f117469d += i17;
        ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileFeedUIC$mHellOnScrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
