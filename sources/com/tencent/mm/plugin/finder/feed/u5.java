package com.tencent.mm.plugin.finder.feed;

import android.content.res.Resources;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.view.FinderCommentFooter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes2.dex */
public final class u5 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b7 f103287a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f103288b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f103289c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f103290d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ pj0.r f103291e;

    public u5(b7 b7Var, boolean z16, int i16, long j16, pj0.r rVar) {
        this.f103287a = b7Var;
        this.f103288b = z16;
        this.f103289c = i16;
        this.f103290d = j16;
        this.f103291e = rVar;
    }

    @Override // a65.a
    public Object call(Object obj) throws XmlPullParserException, JSONException, Resources.NotFoundException, IOException {
        RecyclerView recyclerView;
        androidx.recyclerview.widget.c2 adapter;
        RecyclerView recyclerView2;
        int iB0;
        RecyclerView recyclerView3;
        androidx.recyclerview.widget.c2 adapter2;
        v2 v2Var = (v2) obj;
        boolean z16 = v2Var.f105013a;
        b7 b7Var = this.f103287a;
        tn2.n nVar = b7Var.f100482o;
        if (nVar != null) {
            nVar.u();
        }
        boolean z17 = this.f103288b;
        List list = v2Var.f105014b;
        if (z17) {
            b7Var.R();
        } else {
            bv4.m mVarC = bv4.n0.c(ap.i.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            if (((Boolean) a20.f118939a.F().p()).booleanValue()) {
                b7Var.M(false);
            } else {
                tn2.n nVar2 = b7Var.f100482o;
                if (nVar2 != null) {
                    nVar2.s().P(list != null ? list.size() : 0);
                }
            }
            b7Var.f100479l1 = false;
        }
        if (z17) {
            b7.n(b7Var);
        }
        ah0.v.V(new w5(b7Var));
        b7Var.v0();
        com.tencent.mm.plugin.finder.feed.model.y yVar = b7Var.f100476g;
        if (list == null || list.size() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.DrawerPresenter", "refresh header title...", null);
            b7Var.x0();
            if (z17) {
                ArrayList arrayList = yVar.f102602d;
                arrayList.clear();
                sf2.z0 z0Var = yVar.f102601c;
                if (z0Var != null) {
                    yVar.f102601c = z0Var;
                    arrayList.add(z0Var);
                }
                tn2.n nVar3 = b7Var.f100482o;
                if (nVar3 != null && (recyclerView = nVar3.s().getRecyclerView()) != null && (adapter = recyclerView.getAdapter()) != null) {
                    adapter.notifyDataSetChanged();
                }
                if (z16) {
                    tn2.n nVar4 = b7Var.f100482o;
                    if (nVar4 != null) {
                        nVar4.C();
                    }
                } else {
                    tn2.n nVar5 = b7Var.f100482o;
                    if (nVar5 != null) {
                        t5 t5Var = new t5(b7Var);
                        nVar5.p().setVisibility(0);
                        View view = nVar5.f366033t;
                        if (view == null) {
                            kotlin.jvm.internal.o.o("loadingView");
                            throw null;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList2.add(8);
                        Collections.reverse(arrayList2);
                        ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/view/builder/FinderTimelineDrawerBuilder", "showRetryView", "(Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view.setVisibility(((Integer) arrayList2.get(0)).intValue());
                        ie0.a.f(view, "com/tencent/mm/plugin/finder/view/builder/FinderTimelineDrawerBuilder", "showRetryView", "(Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        nVar5.q().setVisibility(8);
                        View viewR = nVar5.r();
                        ArrayList arrayList3 = new ArrayList();
                        arrayList3.add(0);
                        Collections.reverse(arrayList3);
                        ie0.a.d(viewR, arrayList3.toArray(), "com/tencent/mm/plugin/finder/view/builder/FinderTimelineDrawerBuilder", "showRetryView", "(Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewR.setVisibility(((Integer) arrayList3.get(0)).intValue());
                        ie0.a.f(viewR, "com/tencent/mm/plugin/finder/view/builder/FinderTimelineDrawerBuilder", "showRetryView", "(Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        nVar5.r().setOnClickListener(new tn2.m(t5Var));
                    }
                }
            }
        } else {
            ArrayList arrayList4 = yVar.f102602d;
            arrayList4.clear();
            sf2.z0 z0Var2 = yVar.f102601c;
            if (z0Var2 != null) {
                yVar.f102601c = z0Var2;
                arrayList4.add(z0Var2);
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                yVar.a((sf2.y0) it.next());
            }
            tn2.n nVar6 = b7Var.f100482o;
            if (nVar6 != null && (recyclerView3 = nVar6.s().getRecyclerView()) != null && (adapter2 = recyclerView3.getAdapter()) != null) {
                adapter2.notifyDataSetChanged();
            }
            if (b7Var.A != 0 && z17) {
                ArrayList arrayList5 = yVar.f102602d;
                Iterator it5 = arrayList5.iterator();
                int i16 = 0;
                while (true) {
                    if (!it5.hasNext()) {
                        i16 = -1;
                        break;
                    }
                    if (((sf2.y0) it5.next()).getItemId() == b7Var.A) {
                        break;
                    }
                    i16++;
                }
                if (i16 >= 0) {
                    sf2.y0 y0Var = (sf2.y0) arrayList5.get(i16);
                    tn2.n nVar7 = b7Var.f100482o;
                    if (nVar7 != null) {
                        FinderCommentFooter finderCommentFooterN = nVar7.n();
                        String strL0 = b7Var.l0(b7Var.f100473d, b7Var.f100481n);
                        String string = y0Var.f355661f.toString();
                        kotlin.jvm.internal.o.f(string, "toString(...)");
                        finderCommentFooterN.m(strL0, string, y0Var.f355659d);
                    }
                    if (y0Var.f355659d.d1() != 0 && (iB0 = b7Var.b0(y0Var.f355659d.d1())) >= 0) {
                        i16 = iB0;
                    }
                    if (this.f103289c != 2) {
                        tn2.n nVar8 = b7Var.f100482o;
                        RecyclerView.LayoutManager layoutManager = (nVar8 == null || (recyclerView2 = nVar8.s().getRecyclerView()) == null) ? null : recyclerView2.getLayoutManager();
                        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                        if (linearLayoutManager != null) {
                            ArrayList arrayList6 = new ArrayList();
                            ThreadLocal threadLocal2 = je0.c.f279565a;
                            arrayList6.add(0);
                            arrayList6.add(Integer.valueOf(i16));
                            Collections.reverse(arrayList6);
                            LinearLayoutManager linearLayoutManager2 = linearLayoutManager;
                            ie0.a.d(linearLayoutManager2, arrayList6.toArray(), "com/tencent/mm/plugin/finder/feed/FinderCommentDrawerPresenter$refreshFromGetFinderFeedCommentList$2", "call", "(Lcom/tencent/mm/plugin/finder/feed/FinderCommentDrawerPresenter$CommentResp;)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
                            linearLayoutManager.P(((Integer) arrayList6.get(0)).intValue(), ((Integer) arrayList6.get(1)).intValue());
                            ie0.a.f(linearLayoutManager2, "com/tencent/mm/plugin/finder/feed/FinderCommentDrawerPresenter$refreshFromGetFinderFeedCommentList$2", "call", "(Lcom/tencent/mm/plugin/finder/feed/FinderCommentDrawerPresenter$CommentResp;)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
                        }
                    }
                }
            }
        }
        StringBuilder sb6 = new StringBuilder("[refreshData] Cost=");
        sb6.append(System.currentTimeMillis() - this.f103290d);
        sb6.append("ms, succ:");
        sb6.append(list != null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.DrawerPresenter", sb6.toString(), null);
        this.f103291e.b(pj0.u.f327774f);
        return oh5.f0.f319900a;
    }
}
