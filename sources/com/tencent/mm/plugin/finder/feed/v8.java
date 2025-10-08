package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.event.recyclerview.FinderRecyclerView;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.finder.ui.FinderShareFeedRelUI;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public class v8 extends mi {

    /* renamed from: r */
    public final boolean f105022r;

    /* renamed from: s */
    public final boolean f105023s;

    /* renamed from: t */
    public final s65.q1 f105024t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v8(MMActivity context, s8 presenter, int i16, int i17, boolean z16, boolean z17) {
        super(context, presenter, i16, i17);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(presenter, "presenter");
        this.f105022r = z16;
        this.f105023s = z17;
        this.f105024t = new t8(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.r0
    public View g() {
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.r0
    public void p(ArrayList data) {
        kotlin.jvm.internal.o.g(data, "data");
        super.p(data);
        RefreshLoadMoreLayout refreshLoadMoreLayoutL = l();
        MMActivity mMActivity = this.f103030d;
        View viewInflate = com.tencent.mm.ui.ad.b(mMActivity).inflate(R.layout.dxa, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        refreshLoadMoreLayoutL.setLoadMoreFooter(viewInflate);
        View viewFindViewById = mMActivity.findViewById(R.id.la3);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById;
        if (recyclerView instanceof FinderRecyclerView) {
            FinderRecyclerView finderRecyclerView = (FinderRecyclerView) recyclerView;
            if (finderRecyclerView.getLayoutManager() instanceof LinearLayoutManager) {
                RecyclerView.LayoutManager layoutManager = finderRecyclerView.getLayoutManager();
                kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                FinderRecyclerView.h1(finderRecyclerView, (LinearLayoutManager) layoutManager, null, 2, null);
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.r0
    public boolean q() {
        return this.f105023s;
    }

    @Override // com.tencent.mm.plugin.finder.feed.r0
    public void r(int i16) {
        MMActivity activity = this.f103030d;
        if (activity instanceof FinderShareFeedRelUI) {
            kotlin.jvm.internal.o.g(activity, "activity");
            ((sk2.u) d05.z.f207384a.a(activity).a(sk2.u.class)).E3("onItemChange");
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.mi, com.tencent.mm.plugin.finder.feed.r0
    public void s() {
        BaseFeedLoader baseFeedLoader;
        RecyclerView recyclerView = getRecyclerView();
        recyclerView.setItemAnimator(new pn2.l0());
        boolean z16 = true;
        recyclerView.setHasFixedSize(true);
        String stringExtra = this.f103030d.getIntent().getStringExtra("FLOAT_BALL_KEY");
        if (stringExtra != null && stringExtra.length() != 0) {
            z16 = false;
        }
        l0 l0Var = this.f103031e;
        if (!z16) {
            s8 s8Var = l0Var instanceof s8 ? (s8) l0Var : null;
            if (((s8Var == null || (baseFeedLoader = s8Var.f101244s) == null) ? null : baseFeedLoader.getCache()) != null) {
                s8 s8Var2 = l0Var instanceof s8 ? (s8) l0Var : null;
                if (s8Var2 != null) {
                    s8Var2.m0();
                    return;
                }
                return;
            }
        }
        kotlin.jvm.internal.o.e(l0Var, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.FinderFeedDetailRelUIContract.Presenter");
        s8 s8Var3 = (s8) l0Var;
        if (s8Var3.E != null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFeedDetailRelUIContract.ViewCallback", "cache exit!,show cache first", null);
            ArrayList arrayListE = s8Var3.e();
            if (arrayListE != null) {
                arrayListE.clear();
            }
            ArrayList arrayListE2 = s8Var3.e();
            if (arrayListE2 != null) {
                BaseFinderFeed baseFinderFeed = s8Var3.E;
                kotlin.jvm.internal.o.d(baseFinderFeed);
                arrayListE2.add(baseFinderFeed);
            }
            e().notifyDataSetChanged();
        }
        super.s();
    }

    @Override // com.tencent.mm.plugin.finder.feed.mi
    public s65.q1 u() {
        return this.f105024t;
    }

    public final void w(boolean z16, boolean z17, String finderMemberUsername, BaseFinderFeed baseFinderFeed) {
        View viewFindViewById;
        FinderItem feedObject;
        kotlin.jvm.internal.o.g(finderMemberUsername, "finderMemberUsername");
        if (finderMemberUsername.length() == 0) {
            if (!((baseFinderFeed == null || (feedObject = baseFinderFeed.getFeedObject()) == null || !feedObject.isMemberFeed()) ? false : true)) {
                return;
            }
        }
        MMActivity activity = this.f103030d;
        View viewFindViewById2 = activity.findViewById(R.id.g2i);
        if (viewFindViewById2 == null || (viewFindViewById = viewFindViewById2.findViewById(R.id.jf3)) == null) {
            return;
        }
        if (!z16) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById2, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderFeedDetailRelUIContract$ViewCallback", "refreshMemberView", "(ZZLjava/lang/String;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/feed/FinderFeedDetailRelUIContract$ViewCallback", "refreshMemberView", "(ZZLjava/lang/String;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/FinderFeedDetailRelUIContract$ViewCallback", "refreshMemberView", "(ZZLjava/lang/String;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/FinderFeedDetailRelUIContract$ViewCallback", "refreshMemberView", "(ZZLjava/lang/String;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            kotlin.jvm.internal.o.g(activity, "activity");
            androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.pg.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            ((com.tencent.mm.plugin.finder.viewmodel.component.pg) c1VarA).K3(true, false);
            return;
        }
        kotlin.jvm.internal.o.g(activity, "activity");
        com.tencent.mm.plugin.finder.viewmodel.component.n2 n2Var = (com.tencent.mm.plugin.finder.viewmodel.component.n2) d05.z.f207384a.a(activity).e(com.tencent.mm.plugin.finder.viewmodel.component.n2.class);
        if (n2Var != null) {
            ah0.v.T(0L, new com.tencent.mm.plugin.finder.viewmodel.component.e2(n2Var));
        }
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(viewFindViewById2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/feed/FinderFeedDetailRelUIContract$ViewCallback", "refreshMemberView", "(ZZLjava/lang/String;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/feed/FinderFeedDetailRelUIContract$ViewCallback", "refreshMemberView", "(ZZLjava/lang/String;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (!z17 || baseFinderFeed == null) {
            return;
        }
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(0);
        Collections.reverse(arrayList4);
        ie0.a.d(viewFindViewById, arrayList4.toArray(), "com/tencent/mm/plugin/finder/feed/FinderFeedDetailRelUIContract$ViewCallback", "refreshMemberView", "(ZZLjava/lang/String;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/FinderFeedDetailRelUIContract$ViewCallback", "refreshMemberView", "(ZZLjava/lang/String;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        kotlin.jvm.internal.o.g(activity, "activity");
        androidx.lifecycle.c1 c1VarA2 = d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.pg.class);
        kotlin.jvm.internal.o.f(c1VarA2, "get(...)");
        ((com.tencent.mm.plugin.finder.viewmodel.component.pg) c1VarA2).K3(false, false);
        b32.s1 contact = baseFinderFeed.getContact();
        ViewGroup viewGroup = (ViewGroup) viewFindViewById.findViewById(R.id.kqg);
        ImageView imageView = (ImageView) viewFindViewById.findViewById(R.id.jew);
        TextView textView = (TextView) viewFindViewById.findViewById(R.id.jfb);
        LinearLayout linearLayout = (LinearLayout) viewFindViewById.findViewById(R.id.jex);
        ImageView imageView2 = (ImageView) viewFindViewById.findViewById(R.id.jeu);
        viewGroup.setPadding(0, com.tencent.mm.ui.nk.h(activity), 0, 0);
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        b32.g1 g1Var = b32.g1.f11555a;
        kotlin.jvm.internal.o.d(imageView2);
        pp2.la.a(g1Var, imageView2, contact != null ? contact.field_authInfo : null, 0, 4, null);
        if (contact != null) {
            oe2.p1 p1Var = oe2.p1.f319052a;
            fj0.d dVarA = p1Var.a();
            String avatarUrl = contact.getAvatarUrl();
            boolean z18 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            oe2.w wVar = new oe2.w(avatarUrl, f40.X);
            kotlin.jvm.internal.o.d(imageView);
            dVarA.c(wVar, imageView, p1Var.h(oe2.o1.f319029h));
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            String strG0 = contact.G0();
            ((w90.e) xVar).getClass();
            textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(activity, strG0));
        }
        linearLayout.setOnClickListener(new u8(baseFinderFeed, this, finderMemberUsername));
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(0);
        Collections.reverse(arrayList5);
        ie0.a.d(viewFindViewById, arrayList5.toArray(), "com/tencent/mm/plugin/finder/feed/FinderFeedDetailRelUIContract$ViewCallback", "refreshMemberView", "(ZZLjava/lang/String;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList5.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/FinderFeedDetailRelUIContract$ViewCallback", "refreshMemberView", "(ZZLjava/lang/String;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
