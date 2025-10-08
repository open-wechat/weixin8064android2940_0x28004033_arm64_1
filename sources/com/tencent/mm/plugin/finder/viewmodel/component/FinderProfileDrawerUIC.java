package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FinderProfileChangeFeedEvent;
import com.tencent.mm.plugin.finder.feed.model.FinderProfileFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.ui.FinderProfileTimeLineUI;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.view.drawer.FinderDraggableLayout;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.vas.VASActivity;
import com.tencent.mm.ui.vas.VASCommonFragment;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import wq4.al2;

/* loaded from: classes2.dex */
public final class FinderProfileDrawerUIC extends UIComponent implements pp2.t8 {

    /* renamed from: d, reason: collision with root package name */
    public VASCommonFragment f125608d;

    /* renamed from: e, reason: collision with root package name */
    public int f125609e;

    /* renamed from: f, reason: collision with root package name */
    public bo2.q f125610f;

    /* renamed from: g, reason: collision with root package name */
    public FrameLayout f125611g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f125612h;

    /* renamed from: i, reason: collision with root package name */
    public String f125613i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f125614m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f125615n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f125616o;

    /* renamed from: p, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.r3 f125617p;

    /* renamed from: q, reason: collision with root package name */
    public final CopyOnWriteArrayList f125618q;

    /* renamed from: r, reason: collision with root package name */
    public final FinderProfileDrawerUIC$changeFeedListener$1 f125619r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.tencent.mm.plugin.finder.viewmodel.component.FinderProfileDrawerUIC$changeFeedListener$1] */
    public FinderProfileDrawerUIC(final AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f125612h = true;
        this.f125613i = "";
        this.f125614m = true;
        this.f125618q = new CopyOnWriteArrayList();
        this.f125619r = new IListener<FinderProfileChangeFeedEvent>(activity) { // from class: com.tencent.mm.plugin.finder.viewmodel.component.FinderProfileDrawerUIC$changeFeedListener$1
            {
                this.__eventId = 363516633;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) throws Resources.NotFoundException {
                FinderProfileChangeFeedEvent event = (FinderProfileChangeFeedEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                dl.vc vcVar = event.f51662g;
                if (vcVar == null) {
                    return true;
                }
                StringBuilder sb6 = new StringBuilder("[changeFeedListener], ");
                sb6.append(vcVar.f214349a);
                sb6.append(", ");
                sb6.append(vcVar.f214350b);
                sb6.append(", ");
                FinderProfileDrawerUIC finderProfileDrawerUIC = this;
                sb6.append(finderProfileDrawerUIC.f125614m);
                sb6.append(", ");
                sb6.append(finderProfileDrawerUIC.f125613i);
                sb6.append(", ");
                sb6.append(finderProfileDrawerUIC);
                com.tencent.mm.sdk.platformtools.m2.j("FinderProfileDrawerUIC", sb6.toString(), null);
                if (!finderProfileDrawerUIC.f125614m) {
                    return true;
                }
                bo2.q qVar = finderProfileDrawerUIC.f125610f;
                if (qVar != null) {
                    FinderDraggableLayout.b(qVar, false, null, false, null, 15, null);
                }
                finderProfileDrawerUIC.F3(vcVar.f214349a, 30, null);
                return true;
            }
        };
    }

    public final void B3(int i16) {
        bo2.q qVar = this.f125610f;
        if (qVar != null) {
            if (i16 <= 0 || qVar == null) {
                return;
            }
            qVar.setExpandHeight(i16);
            return;
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        frameLayout.setId(R.id.g3v);
        frameLayout.setBackgroundColor(frameLayout.getContext().getResources().getColor(R.color.a9e));
        this.f125611g = frameLayout;
        float fK = i16 > 0 ? i16 : (is4.a.k(getContext()) + com.tencent.mm.ui.oj.p(getContext())) * eo2.a.f222480a.a(getContext());
        bo2.a aVar = new bo2.a();
        aVar.f17177d = fK;
        aVar.f17178e = new co2.g(getContext(), 0, 0, 0, false, false, 62, null);
        FrameLayout frameLayout2 = this.f125611g;
        kotlin.jvm.internal.o.d(frameLayout2);
        aVar.f17179f = new co2.c(frameLayout2);
        aVar.a(new xv(this));
        aVar.f17180g = new co2.b(getContext(), false, 2, null);
        bo2.q qVarC = aVar.c(j45.t.a(getActivity()));
        this.f125610f = qVarC;
        qVarC.setOnDrawerDetach(new yv(this));
        bo2.q qVar2 = this.f125610f;
        if (qVar2 == null) {
            return;
        }
        qVar2.setOnDrawerWillClose(new zv(this));
    }

    public final boolean C3() {
        bo2.q qVar = this.f125610f;
        if (qVar != null) {
            return qVar.isDrawerOpen;
        }
        return false;
    }

    public final void D3(Intent intent, int i16) {
        VASActivity vASActivity;
        Intent intent2;
        VASActivity vASActivity2;
        Intent intent3;
        VASActivity vASActivity3;
        Intent intent4;
        kotlin.jvm.internal.o.g(intent, "intent");
        if (((Boolean) com.tencent.mm.plugin.finder.storage.a20.f118939a.V().p()).booleanValue()) {
            B3(0);
        }
        String stringExtra = intent.getStringExtra("finder_username");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f125613i = stringExtra;
        int iHashCode = this.f125613i.hashCode() ^ Long.hashCode(intent.getLongExtra("finder_read_feed_id", 0L));
        if (this.f125609e != iHashCode) {
            B3(i16);
            intent.putExtra("key_is_auto_report", false);
            androidx.fragment.app.i2 i2VarBeginTransaction = getActivity().getSupportFragmentManager().beginTransaction();
            kotlin.jvm.internal.o.f(i2VarBeginTransaction, "beginTransaction(...)");
            FrameLayout frameLayout = this.f125611g;
            if (frameLayout != null) {
                frameLayout.removeAllViews();
            }
            VASCommonFragment vASCommonFragmentB = j45.o0.b("com.tencent.mm.plugin.finder.feed.ui.FinderProfileUI", intent, false, 4, null);
            this.f125608d = vASCommonFragmentB;
            vASCommonFragmentB.setMenuVisibility(false);
            VASCommonFragment vASCommonFragment = this.f125608d;
            if (vASCommonFragment != null) {
                vASCommonFragment.V(new cw(this));
            }
            bo2.q qVar = this.f125610f;
            if (qVar != null) {
                qVar.setContentReachTop(new dw(this));
            }
            VASCommonFragment vASCommonFragment2 = this.f125608d;
            kotlin.jvm.internal.o.d(vASCommonFragment2);
            i2VarBeginTransaction.k(R.id.g3v, vASCommonFragment2, null);
            i2VarBeginTransaction.f();
            this.f125609e = iHashCode;
            return;
        }
        int intExtra = intent.getIntExtra("key_click_avatar_type", 0);
        VASCommonFragment vASCommonFragment3 = this.f125608d;
        if (vASCommonFragment3 != null && (vASActivity3 = vASCommonFragment3.f197740p) != null && (intent4 = vASActivity3.getIntent()) != null) {
            intent4.putExtra("key_click_avatar_type", intExtra);
        }
        boolean booleanExtra = intent.getBooleanExtra("key_if_living", false);
        VASCommonFragment vASCommonFragment4 = this.f125608d;
        if (vASCommonFragment4 != null && (vASActivity2 = vASCommonFragment4.f197740p) != null && (intent3 = vASActivity2.getIntent()) != null) {
            intent3.putExtra("key_if_living", booleanExtra);
        }
        long longExtra = intent.getLongExtra("finder_from_feed_id", 0L);
        VASCommonFragment vASCommonFragment5 = this.f125608d;
        if (vASCommonFragment5 != null && (vASActivity = vASCommonFragment5.f197740p) != null && (intent2 = vASActivity.getIntent()) != null) {
            intent2.putExtra("finder_from_feed_id", longExtra);
        }
        this.f125616o = true;
        bo2.q qVar2 = this.f125610f;
        if (qVar2 != null) {
            FinderDraggableLayout.m(qVar2, false, 1, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v2, types: [boolean] */
    public final void E3(boolean z16) {
        VASActivity vASActivity;
        VASCommonFragment vASCommonFragment = this.f125608d;
        Intent intent = null;
        VASActivity vASActivity2 = vASCommonFragment != null ? vASCommonFragment.f197740p : null;
        com.tencent.mm.sdk.platformtools.m2.j("FinderProfileDrawerUIC", "reportPageEvent isExit:" + z16, null);
        if (vASActivity2 != null) {
            VASCommonFragment vASCommonFragment2 = this.f125608d;
            if (vASCommonFragment2 != null && (vASActivity = vASCommonFragment2.f197740p) != null) {
                intent = vASActivity.getIntent();
            }
            long longExtra = intent != null ? intent.getLongExtra("finder_from_feed_id", 0L) : 0L;
            int intExtra = intent != null ? intent.getIntExtra("key_click_avatar_type", 0) : 0;
            int booleanExtra = intent != null ? intent.getBooleanExtra("key_if_living", false) : 0;
            gu guVar = (gu) d05.z.f207384a.a(vASActivity2).a(gu.class);
            guVar.C3("source_feedid", ah0.v.t(longExtra));
            guVar.B3("click_avatar_type", intExtra);
            guVar.B3("if_living", booleanExtra);
            guVar.E3(z16);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v19, types: [java.lang.Object] */
    public final void F3(long j16, int i16, sf2.j5 j5Var) {
        sf2.j5 j5Var2;
        Integer numValueOf;
        int i17;
        sf2.j5 next;
        if (i16 == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderProfileDrawerUIC", "tryScrollToFeed feedId=" + j16 + ", maxFindPage=0, return", null);
            com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f125617p;
            if (r3Var != null) {
                r3Var.dismiss();
            }
            this.f125617p = null;
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderProfileDrawerUIC", "tryScrollToFeed feedId=" + ah0.v.t(j16) + ", maxFindPage=" + i16, null);
        Activity context = getContext();
        FinderProfileTimeLineUI finderProfileTimeLineUI = context instanceof FinderProfileTimeLineUI ? (FinderProfileTimeLineUI) context : null;
        if (finderProfileTimeLineUI == null) {
            return;
        }
        com.tencent.mm.plugin.finder.feed.gp gpVar = finderProfileTimeLineUI.f103729r;
        if (gpVar == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        FinderProfileFeedLoader finderProfileFeedLoaderN = gpVar.n();
        if (j5Var == null) {
            Iterator it = finderProfileFeedLoaderN.getDataList().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = 0;
                    break;
                } else {
                    next = it.next();
                    if (((sf2.j5) next).getItemId() == j16) {
                        break;
                    }
                }
            }
            j5Var2 = next;
        } else {
            j5Var2 = j5Var;
        }
        AppCompatActivity context2 = getActivity();
        kotlin.jvm.internal.o.g(context2, "context");
        jz jzVar = context2 instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context2).a(jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        if (al2VarJ3 != null) {
            al2VarJ3.getInteger(5);
        }
        if (j5Var2 instanceof BaseFinderFeed) {
            int i18 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).Qd().I;
        }
        com.tencent.mm.plugin.finder.feed.tp tpVar = finderProfileTimeLineUI.f103734w;
        if (tpVar != null) {
            com.tencent.mm.plugin.finder.feed.gp gpVar2 = tpVar.f103244f;
            Iterator it5 = gpVar2.n().getDataListJustForAdapter().iterator();
            kotlin.jvm.internal.o.f(it5, "iterator(...)");
            while (it5.hasNext()) {
                Object next2 = it5.next();
                kotlin.jvm.internal.o.f(next2, "next(...)");
                sf2.j5 j5Var3 = (sf2.j5) next2;
                BaseFinderFeed baseFinderFeed = j5Var3 instanceof BaseFinderFeed ? (BaseFinderFeed) j5Var3 : null;
                if (baseFinderFeed != null && baseFinderFeed.getIsProfileAdFeed()) {
                    Iterator it6 = gpVar2.n().getDataList().iterator();
                    int i19 = 0;
                    while (true) {
                        if (!it6.hasNext()) {
                            i17 = -1;
                            break;
                        }
                        if (((sf2.j5) it6.next()).getItemId() == j5Var3.getItemId()) {
                            i17 = i19;
                            break;
                        }
                        i19++;
                    }
                    it5.remove();
                    ((com.tencent.mm.plugin.finder.feed.hp) tpVar.f103248m).onItemRangeRemoved(i17, 1);
                }
            }
            Iterator it7 = gpVar2.n().getDataList().iterator();
            int i26 = 0;
            while (true) {
                if (!it7.hasNext()) {
                    i26 = -1;
                    break;
                } else {
                    if (((sf2.j5) it7.next()).getItemId() == j16) {
                        break;
                    } else {
                        i26++;
                    }
                }
            }
            RecyclerView recyclerView = tpVar.f103246h;
            if (recyclerView == null) {
                kotlin.jvm.internal.o.o("recyclerView");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i26));
            Collections.reverse(arrayList);
            ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderProfileTimelineContract$ProfileTimelineViewCallback", "scrollToFeed", "(J)I", "Undefined", "scrollToPosition", "(I)V");
            recyclerView.Z0(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(recyclerView, "com/tencent/mm/plugin/finder/feed/FinderProfileTimelineContract$ProfileTimelineViewCallback", "scrollToFeed", "(J)I", "Undefined", "scrollToPosition", "(I)V");
            com.tencent.mm.sdk.platformtools.m2.j(tpVar.f103243e, "scrollToFeed index:" + i26 + " insertIndex:" + tpVar.a(i26) + " feed:" + ah0.v.t(j16), null);
            numValueOf = Integer.valueOf(i26);
        } else {
            numValueOf = null;
        }
        if (numValueOf == null || numValueOf.intValue() != -1) {
            com.tencent.mm.ui.widget.dialog.r3 r3Var2 = this.f125617p;
            if (r3Var2 != null) {
                r3Var2.dismiss();
            }
            this.f125617p = null;
            return;
        }
        if (finderProfileFeedLoaderN.getHasMore()) {
            if (this.f125617p == null) {
                this.f125617p = tw4.e1.P(getContext(), "", getString(R.string.ggc), false, false, null);
            }
            finderProfileFeedLoaderN.callOnNextFetch(new ew(this, j16, i16));
            BaseFeedLoader.requestLoadMore$default(finderProfileFeedLoaderN, false, 1, null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderProfileDrawerUIC", "tryScrollToFeed feedId=" + j16 + ", hasMore=false, return", null);
        com.tencent.mm.ui.widget.dialog.r3 r3Var3 = this.f125617p;
        if (r3Var3 != null) {
            r3Var3.dismiss();
        }
        this.f125617p = null;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onBackPressed() throws Resources.NotFoundException {
        if (!C3()) {
            return super.onBackPressed();
        }
        bo2.q qVar = this.f125610f;
        if (qVar == null) {
            return true;
        }
        FinderDraggableLayout.b(qVar, false, null, false, null, 15, null);
        return true;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        if (!((Boolean) com.tencent.mm.plugin.finder.storage.a20.f118939a.V().p()).booleanValue()) {
            B3(0);
        }
        alive();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        dead();
        this.f125610f = null;
        this.f125608d = null;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        bo2.q qVar;
        VASActivity vASActivity;
        Intent intent;
        VASActivity vASActivity2;
        Intent intent2;
        super.onPause();
        boolean z16 = false;
        this.f125614m = false;
        com.tencent.mm.sdk.platformtools.m2.j("FinderProfileDrawerUIC", "onPause isOpen:" + this.f125615n + " toOpen:" + this.f125616o, null);
        if (this.f125615n) {
            E3(true);
            return;
        }
        if (this.f125616o) {
            VASCommonFragment vASCommonFragment = this.f125608d;
            int intExtra = (vASCommonFragment == null || (vASActivity2 = vASCommonFragment.f197740p) == null || (intent2 = vASActivity2.getIntent()) == null) ? 0 : intent2.getIntExtra("key_click_avatar_type", 0);
            VASCommonFragment vASCommonFragment2 = this.f125608d;
            boolean booleanExtra = (vASCommonFragment2 == null || (vASActivity = vASCommonFragment2.f197740p) == null || (intent = vASActivity.getIntent()) == null) ? false : intent.getBooleanExtra("key_if_living", false);
            if (intExtra == 1 && booleanExtra) {
                z16 = true;
            }
            if (!z16 || (qVar = this.f125610f) == null) {
                return;
            }
            qVar.postDelayed(new aw(this), 1000L);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() throws Resources.NotFoundException {
        this.f125614m = true;
        if (this.f125612h) {
            this.f125612h = false;
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderProfileDrawerUIC", "onResume isOpen:" + this.f125615n + " toOpen:" + this.f125616o, null);
        bo2.q qVar = this.f125610f;
        if (qVar != null) {
            FinderDraggableLayout.p(qVar, 0, false, null, false, null, 31, null);
        }
        if (this.f125615n) {
            E3(false);
        }
    }
}
