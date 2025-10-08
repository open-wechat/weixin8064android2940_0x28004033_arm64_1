package com.tencent.mm.plugin.finder.profile.uic;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.FinderProfileFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import com.tencent.mm.plugin.finder.view.refresh.FinderProfileLoaderMoreFooter;
import com.tencent.mm.plugin.finder.view.refresh.FinderProfileLoaderMoreHeader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.n66;
import wq4.n71;
import wq4.o66;

/* loaded from: classes2.dex */
public final class il extends d6 {

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f116942i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f116943m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f116944n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f116945o;

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f116946p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f116947q;

    /* renamed from: r, reason: collision with root package name */
    public final kj2.b f116948r;

    /* renamed from: s, reason: collision with root package name */
    public final kj2.b f116949s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f116950t;

    /* renamed from: u, reason: collision with root package name */
    public int f116951u;

    /* renamed from: v, reason: collision with root package name */
    public long f116952v;

    /* renamed from: w, reason: collision with root package name */
    public final fk f116953w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public il(Fragment fragment) throws Resources.NotFoundException {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f116942i = oh5.h.a(new el(this));
        this.f116943m = oh5.h.a(new bl(this));
        this.f116944n = oh5.h.a(new gk(this));
        this.f116945o = oh5.h.a(new nk(this));
        oh5.h.a(new ik(this));
        this.f116946p = oh5.h.a(new al(this));
        String string = getContext().getResources().getString(R.string.cky);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        this.f116948r = new kj2.b(12, string, false, 0, false, false, null, false, false, null, null, ok.f117211d, 2016, null);
        String string2 = getContext().getResources().getString(R.string.cky);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        this.f116949s = new kj2.b(3, string2, false, 0, false, false, null, false, false, null, null, hk.f116879d, 2016, null);
        this.f116951u = -1;
        this.f116952v = -1L;
        this.f116953w = new fk(this);
    }

    public final ArrayList B3() {
        return (ArrayList) ((oh5.n) this.f116944n).getValue();
    }

    public final FinderRefreshLayout C3() {
        return (FinderRefreshLayout) ((oh5.n) this.f116943m).getValue();
    }

    public final void D3(boolean z16) {
        int i16;
        androidx.recyclerview.widget.c2 adapter;
        List listG = ph5.j0.G(getFeedLoader().getDataList(), BaseFinderFeed.class);
        List listG2 = ph5.j0.G(B3(), BaseFinderFeed.class);
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) listG2).iterator();
        while (true) {
            i16 = 0;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((BaseFinderFeed) next).getFeedObject().getProfileTabScene() == 3) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it5 = ((ArrayList) listG).iterator();
        while (it5.hasNext()) {
            Object next2 = it5.next();
            BaseFinderFeed baseFinderFeed = (BaseFinderFeed) next2;
            Iterator it6 = arrayList.iterator();
            int i17 = 0;
            while (true) {
                if (!it6.hasNext()) {
                    i17 = -1;
                    break;
                } else {
                    if (((BaseFinderFeed) it6.next()).getItemId() == baseFinderFeed.getItemId()) {
                        break;
                    } else {
                        i17++;
                    }
                }
            }
            if (i17 < 0) {
                arrayList2.add(next2);
            }
        }
        Iterator it7 = arrayList2.iterator();
        while (it7.hasNext()) {
            Object next3 = it7.next();
            int i18 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            BaseFinderFeed baseFinderFeed2 = (BaseFinderFeed) next3;
            baseFinderFeed2.getFeedObject().setProfileTabIndex(i16);
            baseFinderFeed2.getFeedObject().setProfileTabScene(12);
            i16 = i18;
        }
        ArrayList arrayList3 = new ArrayList(B3());
        ph5.h0.A(B3(), new fl(arrayList2));
        ph5.h0.A(B3(), new gl(this));
        if (!arrayList2.isEmpty()) {
            B3().add(this.f116948r);
            B3().addAll(arrayList2);
        }
        if (z16) {
            androidx.recyclerview.widget.c0 c0VarA = androidx.recyclerview.widget.h0.a(new hl(arrayList3, this), true);
            RecyclerView recyclerView = C3().getRecyclerView();
            if (recyclerView == null || (adapter = recyclerView.getAdapter()) == null) {
                return;
            }
            c0VarA.b(adapter);
        }
    }

    public final FinderProfileFeedLoader getFeedLoader() {
        return (FinderProfileFeedLoader) ((oh5.n) this.f116945o).getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.plugin.finder.profile.uic.d6, com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        LinkedList list;
        o66 o66Var;
        LinkedList list2;
        super.onCreate(bundle);
        n66 n66Var = null;
        FinderProfileLoaderMoreFooter finderProfileLoaderMoreFooter = new FinderProfileLoaderMoreFooter(getActivity(), null);
        finderProfileLoaderMoreFooter.j(R.layout.bsd);
        FinderProfileLoaderMoreHeader finderProfileLoaderMoreHeader = new FinderProfileLoaderMoreHeader(getActivity(), null);
        finderProfileLoaderMoreHeader.removeAllViews();
        View.inflate(finderProfileLoaderMoreHeader.getContext(), R.layout.f45270dv4, finderProfileLoaderMoreHeader);
        Dispatcher.register$default(getFeedLoader(), this.f116953w, false, 2, null);
        n71 n71Var = (n71) ((oh5.n) this.f116946p).getValue();
        if (n71Var != null && (list2 = n71Var.getList(0)) != null) {
            Iterator it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((n66) next).getInteger(0) == 3) {
                    n66Var = next;
                    break;
                }
            }
            n66Var = n66Var;
        }
        int integer = (n66Var == null || (list = n66Var.getList(1)) == null || (o66Var = (o66) ph5.n0.X(list)) == null) ? 0 : o66Var.getInteger(1);
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        d05.z zVar = d05.z.f207384a;
        int iF3 = integer * ((FinderProfileAllLayoutUIC) zVar.a(activity).a(FinderProfileAllLayoutUIC.class)).F3(sf2.r1.class);
        Fragment fragment = getFragment();
        kotlin.jvm.internal.o.d(fragment);
        androidx.lifecycle.c1 c1VarA = zVar.b(fragment).a(g4.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        g4 g4Var = (g4) c1VarA;
        getFeedLoader().setJustWathcedCallback(new sk(iF3, g4Var, this));
        getFeedLoader().setClickToLoadJustWatch(new tk(g4Var));
        g4Var.C = new uk(this);
        getFeedLoader().setReadFeedId(Long.valueOf(getIntent().getLongExtra("finder_read_feed_id", -1L)));
        getFeedLoader().setPoiInteractionInfo(g4Var.M3());
        getFeedLoader().setJustWatchingCallback(new vk(this));
        getFeedLoader().setFetchEndCallback(new wk(this));
        getFeedLoader().setOnFetchCallback(new xk(this));
        getFeedLoader().setRefreshPullTopStatusCallback(new yk(this));
        C3().D(finderProfileLoaderMoreFooter);
        C3().F(finderProfileLoaderMoreHeader);
        C3().getCommonConfig().f236601c = false;
        C3().setOnSimpleAction(new zk(this));
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        getFeedLoader().unregister(this.f116953w);
    }
}
