package hh2;

import android.view.View;
import androidx.lifecycle.c1;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import bv4.n0;
import cg2.a;
import com.tencent.mm.autogen.events.FeedUpdateEvent;
import com.tencent.mm.autogen.events.FinderNewEntranceNotifyInsertEvent;
import com.tencent.mm.autogen.events.FinderNewSquareDataUpdateEvent;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.NewEntranceItemConvertFactory;
import com.tencent.mm.plugin.finder.nearby.newlivesquare.vertical.fragment.LiveStreamTabFragmentViewCallback$feedUpdateEventListener$1;
import com.tencent.mm.plugin.finder.nearby.newlivesquare.vertical.fragment.LiveStreamTabFragmentViewCallback$finderNearbyInsertEventListener$1;
import com.tencent.mm.plugin.finder.nearby.newlivesquare.vertical.fragment.LiveStreamTabFragmentViewCallback$finderNearbyRefreshEventListener$1;
import com.tencent.mm.plugin.finder.nest.FinderChildRecyclerView;
import com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.MMProcessBar;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import com.tencent.mm.view.refreshLayout.WxRefreshLayout;
import dl.ka;
import dl.qc;
import dl.rc;
import dz0.w6;
import fg2.i0;
import hh2.c;
import hh2.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import ph5.c0;
import ph5.j0;
import rg2.i2;
import rg2.v2;
import rg2.y2;
import sf2.f1;
import sf2.j5;
import tg2.h;
import vg2.b;
import wq4.ac2;
import wq4.al2;
import wq4.ay1;
import wq4.d22;
import wq4.i52;
import wq4.jp1;
import wq4.p22;
import xb5.d;

/* loaded from: classes9.dex */
public final class z {
    public final y2 A;
    public final dh2.b B;
    public yf2.e C;
    public i0 D;
    public ac2 E;
    public final oh5.g F;
    public final LiveStreamTabFragmentViewCallback$finderNearbyInsertEventListener$1 G;
    public final LiveStreamTabFragmentViewCallback$finderNearbyRefreshEventListener$1 H;
    public final LiveStreamTabFragmentViewCallback$feedUpdateEventListener$1 I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f261690J;
    public final x K;

    /* renamed from: a, reason: collision with root package name */
    public final MMActivity f261691a;

    /* renamed from: b, reason: collision with root package name */
    public final View f261692b;

    /* renamed from: c, reason: collision with root package name */
    public final ih2.a f261693c;

    /* renamed from: d, reason: collision with root package name */
    public final int f261694d;

    /* renamed from: e, reason: collision with root package name */
    public final String f261695e;

    /* renamed from: f, reason: collision with root package name */
    public final int f261696f;

    /* renamed from: g, reason: collision with root package name */
    public final eh2.a f261697g;

    /* renamed from: h, reason: collision with root package name */
    public final x0 f261698h;

    /* renamed from: i, reason: collision with root package name */
    public final x0 f261699i;

    /* renamed from: j, reason: collision with root package name */
    public FinderChildRecyclerView f261700j;

    /* renamed from: k, reason: collision with root package name */
    public View f261701k;

    /* renamed from: l, reason: collision with root package name */
    public WxRecyclerView f261702l;

    /* renamed from: m, reason: collision with root package name */
    public WxRefreshLayout f261703m;

    /* renamed from: n, reason: collision with root package name */
    public final al2 f261704n;

    /* renamed from: o, reason: collision with root package name */
    public jh2.c f261705o;

    /* renamed from: p, reason: collision with root package name */
    public final ArrayList f261706p;

    /* renamed from: q, reason: collision with root package name */
    public tg2.h f261707q;

    /* renamed from: r, reason: collision with root package name */
    public NewEntranceItemConvertFactory f261708r;

    /* renamed from: s, reason: collision with root package name */
    public ac2 f261709s;

    /* renamed from: t, reason: collision with root package name */
    public final yc2.d f261710t;

    /* renamed from: u, reason: collision with root package name */
    public MMProcessBar f261711u;

    /* renamed from: v, reason: collision with root package name */
    public final oh5.g f261712v;

    /* renamed from: w, reason: collision with root package name */
    public final sg2.e f261713w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f261714x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f261715y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f261716z;

    /* JADX WARN: Type inference failed for: r12v10, types: [com.tencent.mm.plugin.finder.nearby.newlivesquare.vertical.fragment.LiveStreamTabFragmentViewCallback$finderNearbyRefreshEventListener$1] */
    /* JADX WARN: Type inference failed for: r12v11, types: [com.tencent.mm.plugin.finder.nearby.newlivesquare.vertical.fragment.LiveStreamTabFragmentViewCallback$feedUpdateEventListener$1] */
    /* JADX WARN: Type inference failed for: r12v9, types: [com.tencent.mm.plugin.finder.nearby.newlivesquare.vertical.fragment.LiveStreamTabFragmentViewCallback$finderNearbyInsertEventListener$1] */
    public z(final MMActivity context, View rootView, MMFinderFragment fragment, ih2.a params) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(rootView, "rootView");
        kotlin.jvm.internal.o.g(fragment, "fragment");
        kotlin.jvm.internal.o.g(params, "params");
        this.f261691a = context;
        this.f261692b = rootView;
        this.f261693c = params;
        int i16 = params.f270040b;
        this.f261694d = i16;
        String str = "LiveStreamTabFragmentViewCallback_" + i16 + '_' + params.f270039a;
        this.f261695e = str;
        this.f261696f = params.f270043e;
        this.f261697g = params.f270045g;
        this.f261698h = y0.b();
        this.f261699i = y0.a(p1.f293216c);
        d05.u uVar = d05.u.f207372a;
        al2 al2VarJ3 = ((jz) uVar.c(context).a(jz.class)).J3();
        this.f261704n = al2VarJ3;
        this.f261706p = new ArrayList();
        this.f261710t = new yc2.d();
        this.f261712v = oh5.h.a(new d(this));
        this.f261713w = new sg2.e(al2VarJ3, context, fragment, 0, null, 16, null);
        this.f261715y = true;
        this.A = new y2();
        c1 c1VarA = uVar.e(w6.class).a(dh2.b.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        this.B = (dh2.b) c1VarA;
        this.F = oh5.h.a(new b(this));
        this.G = new IListener<FinderNewSquareDataUpdateEvent>(context) { // from class: com.tencent.mm.plugin.finder.nearby.newlivesquare.vertical.fragment.LiveStreamTabFragmentViewCallback$finderNearbyInsertEventListener$1
            {
                this.__eventId = -893920992;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                LinkedList<p22> list;
                FinderNewSquareDataUpdateEvent event = (FinderNewSquareDataUpdateEvent) iEvent;
                o.g(event, "event");
                z zVar = this.f115152d;
                String str2 = zVar.f261695e;
                StringBuilder sb6 = new StringBuilder(" receive FinderNewEntranceNotifyInsertEvent objectId = ");
                rc rcVar = event.f51658g;
                sb6.append(rcVar.f213987a);
                sb6.append(" recomRsp: ");
                sb6.append(zVar.E);
                m2.j(str2, sb6.toString(), null);
                long j16 = rcVar.f213987a;
                boolean z16 = false;
                int i17 = 0;
                z16 = false;
                if (j16 != 0 && zVar.E != null) {
                    boolean z17 = rcVar.f213988b;
                    ArrayList arrayList = zVar.f261706p;
                    Iterator it = arrayList.iterator();
                    int i18 = -1;
                    int i19 = -1;
                    while (it.hasNext()) {
                        Object next = it.next();
                        int i26 = i17 + 1;
                        if (i17 < 0) {
                            c0.p();
                            throw null;
                        }
                        j5 j5Var = (j5) next;
                        if (j5Var instanceof b) {
                            b bVar = (b) j5Var;
                            if (bVar.f381531o.f406997e == 13) {
                                if (i19 == -1) {
                                    i19 = i17;
                                }
                                if (bVar.getFeedObject().getFeedObject().getId() == j16) {
                                    i18 = i17;
                                }
                            }
                        }
                        i17 = i26;
                    }
                    int i27 = (i18 == -1 || z17) ? i19 : (i18 - i19) % 2 == 0 ? i18 + 2 : i18 + 1;
                    String str3 = zVar.f261695e;
                    m2.j(str3, "withInsertAfterWatchLive curObjectIndex: " + i18 + " firstRecomIndex: " + i19 + " isFromRedRecom: " + z17 + " targetInsertPosition: " + i27, null);
                    z16 = true;
                    z16 = true;
                    if (i27 != -1) {
                        ac2 ac2Var = zVar.E;
                        boolean z18 = ac2Var != null ? ac2Var.getBoolean(8) : true;
                        ac2 ac2Var2 = zVar.E;
                        if (ac2Var2 != null && (list = ac2Var2.getList(1)) != null) {
                            for (p22 p22Var : list) {
                                m2.j(str3, "#transResponseToListData container.type=" + p22Var.f406997e + " container.container_id=" + p22Var.f406996d + " container.card_list.size=" + p22Var.f407000h.size(), null);
                                if (p22Var.f406997e == 13) {
                                    Iterator it5 = v2.f345840a.a(p22Var, z18, zVar.f261704n).iterator();
                                    while (it5.hasNext()) {
                                        arrayList.add((j5) it5.next());
                                        h hVar = zVar.f261707q;
                                        if (hVar != null) {
                                            hVar.notifyItemInserted(arrayList.size() - 1);
                                        }
                                    }
                                }
                            }
                        }
                        zVar.E = null;
                    }
                }
                return z16;
            }
        };
        this.H = new IListener<FinderNewEntranceNotifyInsertEvent>(context) { // from class: com.tencent.mm.plugin.finder.nearby.newlivesquare.vertical.fragment.LiveStreamTabFragmentViewCallback$finderNearbyRefreshEventListener$1
            {
                this.__eventId = -94191624;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FinderNewEntranceNotifyInsertEvent event = (FinderNewEntranceNotifyInsertEvent) iEvent;
                o.g(event, "event");
                String str2 = this.f115153d.f261695e;
                StringBuilder sb6 = new StringBuilder(" receive FinderNewEntranceNotifyInsertEvent objectId = ");
                qc qcVar = event.f51657g;
                sb6.append(qcVar.f213910a);
                m2.j(str2, sb6.toString(), null);
                long j16 = qcVar.f213910a;
                if (j16 == 0) {
                    return true;
                }
                z.g(this.f115153d, false, 16, j16, null, null, 24, null);
                return true;
            }
        };
        this.I = new IListener<FeedUpdateEvent>(context) { // from class: com.tencent.mm.plugin.finder.nearby.newlivesquare.vertical.fragment.LiveStreamTabFragmentViewCallback$feedUpdateEventListener$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context);
                o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                this.__eventId = 439877283;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FeedUpdateEvent event = (FeedUpdateEvent) iEvent;
                o.g(event, "event");
                ka kaVar = event.f51600g;
                int i17 = kaVar.f213390b;
                z zVar = this.f115151d;
                if (i17 != 8) {
                    if (i17 == 28) {
                        m2.j(zVar.f261695e, "TYPE_CHARGE_LIVE_PAY_SUCCESS charge_live id=" + kaVar.f213389a, null);
                        long j16 = kaVar.f213389a;
                        if (j16 != 0) {
                            try {
                                f1 f1VarD = d(j16);
                                if (f1VarD != null) {
                                    jp1 liveInfo = f1VarD.getFeedObject().getLiveInfo();
                                    ay1 ay1Var = liveInfo != null ? (ay1) liveInfo.getCustom(28) : null;
                                    if (ay1Var != null) {
                                        ay1Var.set(1, Boolean.TRUE);
                                    }
                                }
                            } catch (Exception e16) {
                                m2.e(zVar.f261695e, e16.getMessage(), null);
                            }
                        }
                    }
                } else if (a.f23646b) {
                    long j17 = kaVar.f213389a;
                    if (j17 != 0 && kaVar.f213392d == 1) {
                        try {
                            f1 f1VarD2 = d(j17);
                            if (f1VarD2 != null) {
                                e("\u666e\u901afeed", f1VarD2);
                            }
                        } catch (Exception e17) {
                            m2.e(zVar.f261695e, e17.getMessage(), null);
                        }
                    }
                }
                return true;
            }

            public final f1 d(long j16) {
                Object next;
                Iterator it = j0.G(this.f115151d.f261706p, f1.class).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    jp1 liveInfo = ((f1) next).getFeedObject().getLiveInfo();
                    boolean z16 = false;
                    if (liveInfo != null && liveInfo.getLong(0) == j16) {
                        z16 = true;
                    }
                    if (z16) {
                        break;
                    }
                }
                return (f1) next;
            }

            public final void e(String prefixTag, f1 feed) {
                o.g(prefixTag, "prefixTag");
                o.g(feed, "feed");
                z zVar = this.f115151d;
                String str2 = zVar.f261695e;
                StringBuilder sb6 = new StringBuilder();
                sb6.append(prefixTag);
                sb6.append("-refreshLiveStatus ");
                sb6.append(feed.getFeedObject().getNickName());
                sb6.append('(');
                jp1 liveInfo = feed.getFeedObject().getLiveInfo();
                sb6.append(liveInfo != null ? Long.valueOf(liveInfo.getLong(0)) : null);
                sb6.append(')');
                m2.j(str2, sb6.toString(), null);
                s00.x0 x0Var = (s00.x0) n0.c(s00.x0.class);
                jp1 liveInfo2 = feed.getFeedObject().getLiveInfo();
                long j16 = liveInfo2 != null ? liveInfo2.getLong(0) : 0L;
                MMActivity mMActivity = zVar.f261691a;
                o.e(mMActivity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                c cVar = new c(feed, zVar);
                d dVar = d.f422270e;
                ((v4) x0Var).Fd(j16, 2, 10000L, mMActivity, cVar, 7);
            }
        };
        m2.j(str, "#init", null);
        this.K = new x(this);
    }

    public static void g(z zVar, boolean z16, int i16, long j16, di5.l lVar, di5.l lVar2, int i17, Object obj) {
        long j17 = (i17 & 4) != 0 ? 0L : j16;
        di5.l lVar3 = (i17 & 8) != 0 ? null : lVar;
        di5.l lVar4 = (i17 & 16) != 0 ? null : lVar2;
        zVar.getClass();
        m2.j(zVar.f261695e, "#loadData fromHead=" + z16 + " containerId=" + zVar.f261696f + " pullType:" + i16 + " tabId: " + zVar.f261694d + " relatedObjectId: " + j17, null);
        kotlinx.coroutines.l.d(zVar.f261699i, null, null, new t(zVar, z16, i16, j17, lVar3, lVar4, null), 3, null);
    }

    public final void a(int i16) {
        NewEntranceItemConvertFactory newEntranceItemConvertFactory;
        m2.j(this.f261695e, "adjustSquareStyle styleInfo: " + i16, null);
        if (i16 != 0) {
            if (i16 == 1 && (newEntranceItemConvertFactory = this.f261708r) != null) {
                newEntranceItemConvertFactory.setAspectRatio(1.3333334f);
                return;
            }
            return;
        }
        NewEntranceItemConvertFactory newEntranceItemConvertFactory2 = this.f261708r;
        if (newEntranceItemConvertFactory2 == null) {
            return;
        }
        newEntranceItemConvertFactory2.setAspectRatio(1.7777778f);
    }

    public final void b(int i16) {
        MMProcessBar mMProcessBar = this.f261711u;
        if (mMProcessBar == null) {
            kotlin.jvm.internal.o.o("loadingView");
            throw null;
        }
        boolean zIsShown = mMProcessBar.isShown();
        qh2.o.f337059a.d(5, zIsShown);
        g(this, true, i16, 0L, null, new a(this, System.currentTimeMillis(), zIsShown), 12, null);
    }

    public final void c(String source) {
        i0 i0Var;
        kotlin.jvm.internal.o.g(source, "source");
        boolean z16 = ((fh2.j) this.f261697g).f229343i == 0;
        m2.j(this.f261695e, "checkTabAutoPlay: source=" + source + ", isUserVisibleFocused=" + this.f261714x + ", isViewPagerIdle=" + z16, null);
        if (this.f261714x && z16 && (i0Var = this.D) != null) {
            i0Var.g();
        }
    }

    public final List d() {
        ArrayList arrayList = new ArrayList();
        for (j5 j5Var : this.f261706p) {
            if ((j5Var instanceof vg2.a) && !(j5Var instanceof ug2.o)) {
                arrayList.addAll(((vg2.a) j5Var).g());
            }
        }
        return arrayList;
    }

    public final int e() {
        i52 i52Var;
        jh2.c cVar = this.f261705o;
        if (cVar == null || (i52Var = (i52) ph5.n0.Y(cVar.f280040f, cVar.f280039e)) == null) {
            return 0;
        }
        return i52Var.getInteger(0);
    }

    public final boolean f(int i16) {
        Object next;
        dh2.a aVarA3 = this.B.A3(this.f261694d, i16);
        if (aVarA3.f211487a.isEmpty()) {
            return false;
        }
        ArrayList arrayList = this.f261706p;
        arrayList.clear();
        arrayList.addAll(aVarA3.f211487a);
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((j5) next) instanceof ug2.j) {
                break;
            }
        }
        if (next != null) {
            MMActivity activity = this.f261691a;
            kotlin.jvm.internal.o.g(activity, "activity");
            ((i2) d05.z.f207384a.a(activity).a(i2.class)).B3();
        }
        int i17 = aVarA3.f211489c;
        Integer numValueOf = Integer.valueOf(aVarA3.f211490d);
        if (!(numValueOf.intValue() < 0)) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : -1;
        this.f261709s = aVarA3.f211492f;
        yf2.e eVar = this.C;
        if (eVar != null) {
            eVar.f435360b = i17;
            eVar.f435361c = iIntValue;
        }
        FinderChildRecyclerView finderChildRecyclerView = this.f261700j;
        if (finderChildRecyclerView == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        RecyclerView.LayoutManager layoutManager = finderChildRecyclerView.getLayoutManager();
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            m2.j(this.f261695e, "scrollToPositionWithOffset lastPos: " + i17 + " fromTopPixel: " + iIntValue, null);
            StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(Integer.valueOf(iIntValue));
            arrayList2.add(Integer.valueOf(i17));
            Collections.reverse(arrayList2);
            ie0.a.d(staggeredGridLayoutManager, arrayList2.toArray(), "com/tencent/mm/plugin/finder/nearby/newlivesquare/vertical/fragment/LiveStreamTabFragmentViewCallback", "loadCacheData", "(I)Z", "Undefined", "scrollToPositionWithOffset", "(II)V");
            staggeredGridLayoutManager.O(((Integer) arrayList2.get(0)).intValue(), ((Integer) arrayList2.get(1)).intValue());
            ie0.a.f(staggeredGridLayoutManager, "com/tencent/mm/plugin/finder/nearby/newlivesquare/vertical/fragment/LiveStreamTabFragmentViewCallback", "loadCacheData", "(I)Z", "Undefined", "scrollToPositionWithOffset", "(II)V");
        }
        return true;
    }

    public final void h() {
        d22 d22Var;
        ArrayList arrayList = this.f261706p;
        if (!arrayList.isEmpty()) {
            ac2 ac2Var = this.f261709s;
            if (ac2Var != null && (d22Var = (d22) ac2Var.getCustom(12)) != null) {
                a(d22Var.getInteger(0));
            }
            tg2.h hVar = this.f261707q;
            if (hVar != null) {
                hVar.notifyItemInserted(arrayList.size() - 1);
            }
            m2.j(this.f261695e, "notifyCacheUse isUserVisibleFocused: " + this.f261714x, null);
            if (this.f261714x) {
                kotlinx.coroutines.l.d(this.f261698h, null, null, new v(this, null), 3, null);
            }
        }
    }

    public final void i(boolean z16, String str, boolean z17) {
        String str2 = this.f261695e;
        m2.j(str2, "#onRvRefreshOrLoadMoreCall isRefresh=" + z16 + " source=" + str, null);
        if (this.f261690J) {
            m2.j(str2, "#onRvRefreshOrLoadMoreCall isRefresh=" + z16 + " but is running! Get out.", null);
            return;
        }
        this.f261690J = true;
        if (z17) {
            b(0);
            return;
        }
        if (z16) {
            g(this, true, 1, 0L, null, new y(this), 12, null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        qh2.o oVar = qh2.o.f337059a;
        View view = this.f261701k;
        if (view == null) {
            kotlin.jvm.internal.o.o("bottomLayout");
            throw null;
        }
        boolean zB = oVar.b(view);
        oVar.d(4, zB);
        if (zB) {
            qh2.o.f337068j = true;
        }
        g(this, false, 2, 0L, null, new u(this, jCurrentTimeMillis, zB), 12, null);
    }

    public final void j(String source, boolean z16) {
        kotlin.jvm.internal.o.g(source, "source");
        boolean z17 = ((fh2.j) this.f261697g).f229343i == 0;
        m2.j(this.f261695e, "stopTabCurrentView: source=" + source + ", force=" + z16 + ", isUserVisibleFocused=" + this.f261714x + ", isViewPagerIdle=" + z17, null);
        if (z16 || (z17 && !this.f261714x)) {
            i0 i0Var = this.D;
            if (i0Var != null) {
                i0Var.m();
            }
            i0 i0Var2 = this.D;
            if (i0Var2 != null) {
                y00.i0.a(i0Var2, null, 1, null);
            }
        }
    }

    public final void k() {
        ArrayList arrayList = this.f261706p;
        if (arrayList.size() == 0) {
            return;
        }
        yf2.e eVar = this.C;
        int i16 = eVar != null ? eVar.f435360b : 0;
        int i17 = eVar != null ? eVar.f435361c : 0;
        m2.j(this.f261695e, "onDestroy storeCacheData position: " + i16 + " offset: " + i17, null);
        dh2.b bVar = this.B;
        int i18 = this.f261694d;
        int iE = e();
        jh2.c cVar = this.f261705o;
        int i19 = cVar != null ? cVar.f280039e : 0;
        ac2 ac2Var = this.f261709s;
        bVar.B3(i18, iE, i19, i16, i17, arrayList, ac2Var != null ? ac2Var.getByteString(6) : null, this.f261709s);
    }
}
