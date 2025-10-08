package com.tencent.mm.plugin.finder.profile.uic;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class pk extends androidx.recyclerview.widget.t2 {

    /* renamed from: d, reason: collision with root package name */
    public int f117240d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g4 f117241e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ il f117242f;

    public pk(g4 g4Var, il ilVar) {
        this.f117241e = g4Var;
        this.f117242f = ilVar;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/profile/uic/FinderProfileUnlimitedFlowUIC$onAttachAllData$1$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        if (i16 == 0) {
            if (this.f117240d > 0) {
                il ilVar = this.f117242f;
                long longExtra = ilVar.getIntent().getLongExtra("finder_from_feed_id", 0L);
                String strMd = ((fk2.f3) bv4.n0.c(fk2.f3.class)).Md(longExtra, ilVar.getIntent().getIntExtra("finder_from_feed_comment_scene", 0));
                lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
                oh5.l[] lVarArr = new oh5.l[5];
                lVarArr[0] = new oh5.l("source_feedid", ah0.v.t(longExtra));
                lVarArr[1] = new oh5.l("source_feed_sessionbuffer", strMd);
                ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
                lVarArr[2] = new oh5.l("finder_tab_context_id", fx1.b.d());
                ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
                lVarArr[3] = new oh5.l("finder_context_id", fx1.b.c());
                AppCompatActivity context = ilVar.getActivity();
                kotlin.jvm.internal.o.g(context, "context");
                jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
                lVarArr[4] = new oh5.l("comment_scene", jzVar != null ? Integer.valueOf(jzVar.f126830m) : null);
                ((kq1.a) vVar).Qb("page_slide_down", null, ph5.c1.j(lVarArr), 1, true);
            }
            this.f117240d = 0;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileUnlimitedFlowUIC$onAttachAllData$1$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/profile/uic/FinderProfileUnlimitedFlowUIC$onAttachAllData$1$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        this.f117241e.G3(recyclerView, false, 10);
        this.f117240d += i17;
        ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileUnlimitedFlowUIC$onAttachAllData$1$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
