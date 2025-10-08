package bg2;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.plugin.finder.feed.kr;
import com.tencent.mm.plugin.finder.nearby.live.NearbyLivePresenter$createFeedLoader$1;
import com.tencent.mm.plugin.finder.nearby.live.square.page.NearbyLiveSquareTabFragment;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import dz0.w6;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONException;
import sf2.e4;
import sf2.j5;
import to2.l2;
import to2.q2;
import wq4.i52;
import wq4.jp1;

/* loaded from: classes9.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f15512d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v0 f15513e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f15514f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ NearbyLivePresenter$createFeedLoader$1 f15515g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(kotlin.jvm.internal.c0 c0Var, v0 v0Var, int i16, NearbyLivePresenter$createFeedLoader$1 nearbyLivePresenter$createFeedLoader$1) {
        super(0);
        this.f15512d = c0Var;
        this.f15513e = v0Var;
        this.f15514f = i16;
        this.f15515g = nearbyLivePresenter$createFeedLoader$1;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        LinkedList<j5> linkedList;
        LinkedList list;
        LinkedList list2;
        c2 adapter;
        i52 i52Var;
        v0 v0Var = this.f15513e;
        boolean zD3 = v0Var.f15651q.D3(v0Var.t());
        LinkedList linkedList2 = new LinkedList(((q2) d05.u.f207372a.e(w6.class).a(q2.class)).B3(v0Var.t()).f366287b);
        Iterator it = linkedList2.iterator();
        int itemCount = 0;
        int i16 = 0;
        while (true) {
            if (!it.hasNext()) {
                i16 = -1;
                break;
            }
            if (((j5) it.next()) instanceof kr) {
                break;
            }
            i16++;
        }
        Iterator it5 = linkedList2.iterator();
        int i17 = 0;
        while (true) {
            if (!it5.hasNext()) {
                i17 = -1;
                break;
            }
            j5 j5Var = (j5) it5.next();
            if ((j5Var instanceof e4) && ((e4) j5Var).f355332e > i16) {
                break;
            }
            i17++;
        }
        LinkedList<j5> linkedList3 = (i16 == -1 || i16 >= linkedList2.size()) ? new LinkedList() : new LinkedList(linkedList2.subList(0, i16));
        if (i16 == -1 || i17 >= linkedList2.size() || !(linkedList2.get(i16) instanceof kr)) {
            linkedList = new LinkedList();
        } else {
            Object obj = linkedList2.get(i16);
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.FinderStreamCardFeed");
            linkedList = new LinkedList(((kr) obj).f101354f);
        }
        for (j5 j5Var2 : linkedList3) {
            if (j5Var2 instanceof sf2.f1) {
                sf2.f1 f1Var = (sf2.f1) j5Var2;
                jp1 liveInfo = f1Var.getFeedObject().getLiveInfo();
                if (!(liveInfo != null && liveInfo.getInteger(2) == 1)) {
                    m2.j("Finder.NearbyLivePresenter", "canTimelineRefresh isHardRefresh for beforeFollowDataList feed:".concat(ah0.v.t(f1Var.getFeedObject().getFeedObject().getId())), null);
                    zD3 = true;
                }
            }
        }
        for (j5 j5Var3 : linkedList) {
            if (j5Var3 instanceof sf2.f1) {
                sf2.f1 f1Var2 = (sf2.f1) j5Var3;
                jp1 liveInfo2 = f1Var2.getFeedObject().getLiveInfo();
                if (!(liveInfo2 != null && liveInfo2.getInteger(2) == 1)) {
                    m2.j("Finder.NearbyLivePresenter", "canTimelineRefresh isHardRefresh for followDataList feed:".concat(ah0.v.t(f1Var2.getFeedObject().getFeedObject().getId())), null);
                    zD3 = true;
                }
            }
        }
        kotlin.jvm.internal.c0 c0Var = this.f15512d;
        c0Var.f292771d = zD3;
        StringBuilder sb6 = new StringBuilder("[initData] canTimelineRefresh=");
        sb6.append(c0Var.f292771d);
        sb6.append(" targetPageForceRefreshFlag:");
        sb6.append(v0Var.f15646i);
        sb6.append(", incrementCount=");
        int i18 = this.f15514f;
        sb6.append(i18);
        sb6.append(" memoryCacheFlag:");
        sb6.append(v0Var.t());
        m2.j("Finder.NearbyLivePresenter", sb6.toString(), null);
        if (c0Var.f292771d || v0Var.f15646i) {
            v0Var.f15645h = 0;
            v0Var.c(0L, false);
        } else {
            v0Var.f15645h = 1;
            int iT = v0Var.t();
            q2 q2Var = v0Var.f15651q;
            l2 l2VarB3 = q2Var.B3(iT);
            int i19 = l2VarB3.f366288c;
            int i26 = l2VarB3.f366289d;
            NearbyLivePresenter$createFeedLoader$1 nearbyLivePresenter$createFeedLoader$1 = this.f15515g;
            m2.j(nearbyLivePresenter$createFeedLoader$1.getF116508d(), "[initData] canTimelineRefresh " + c0Var.f292771d + " fromPreload:" + l2VarB3.f366293h + " lastPos=" + i19 + " fromTopPixel=" + i26, null);
            yf2.e eVar = v0Var.f15653s;
            if (eVar != null) {
                eVar.f435360b = i19;
                eVar.f435361c = i26;
            }
            WxRecyclerView wxRecyclerViewE = ((q1) v0Var.x()).e();
            RecyclerView.LayoutManager layoutManager = wxRecyclerViewE != null ? wxRecyclerViewE.getLayoutManager() : null;
            if (layoutManager instanceof StaggeredGridLayoutManager) {
                StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(i26));
                arrayList.add(Integer.valueOf(i19));
                Collections.reverse(arrayList);
                ie0.a.d(staggeredGridLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/finder/nearby/live/NearbyLivePresenter$createFeedLoader$3$1$call$1", "invoke", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
                staggeredGridLayoutManager.O(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
                ie0.a.f(staggeredGridLayoutManager, "com/tencent/mm/plugin/finder/nearby/live/NearbyLivePresenter$createFeedLoader$3$1$call$1", "invoke", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
                wxRecyclerViewE.post(new d0(layoutManager, i19, i26, v0Var));
            }
            v0Var.n(l2VarB3.f366295j);
            int i27 = q2Var.B3(v0Var.t()).f366294i;
            Fragment fragment = v0Var.f15647m;
            NearbyLiveSquareTabFragment nearbyLiveSquareTabFragment = fragment instanceof NearbyLiveSquareTabFragment ? (NearbyLiveSquareTabFragment) fragment : null;
            LinkedList list3 = (nearbyLiveSquareTabFragment == null || (i52Var = nearbyLiveSquareTabFragment.f114605s) == null) ? null : i52Var.getList(6);
            if (list3 == null) {
                list3 = new LinkedList();
            }
            if (i27 != 0 && list3.size() > 0) {
                i52 i52Var2 = new i52();
                int i28 = 0;
                i52 i52Var3 = i52Var2;
                int i29 = -1;
                for (Object obj2 : list3) {
                    int i36 = i28 + 1;
                    if (i28 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    i52 i52Var4 = (i52) obj2;
                    if (i52Var4.getInteger(0) == i27) {
                        i29 = i28;
                        i52Var3 = i52Var4;
                    }
                    i28 = i36;
                }
                int i37 = i29 + 1;
                m2.j(nearbyLivePresenter$createFeedLoader$1.getF116508d(), "init subTab position subTabId:" + i27 + " subIndex:" + i29 + " realIndex:" + i37, null);
                RecyclerView recyclerViewJ = ((q1) v0Var.x()).j();
                if (i37 > 0) {
                    if (recyclerViewJ != null && (adapter = recyclerViewJ.getAdapter()) != null) {
                        itemCount = adapter.getItemCount();
                    }
                    if (i37 < itemCount) {
                        i52 i52Var5 = v0Var.f15648n;
                        if (i52Var5 != null && (list2 = i52Var5.getList(6)) != null) {
                            list2.clear();
                        }
                        i52 i52Var6 = v0Var.f15648n;
                        if (i52Var6 != null && (list = i52Var6.getList(6)) != null) {
                            list.add(i52Var3);
                        }
                        Fragment fragment2 = v0Var.f15647m;
                        NearbyLiveSquareTabFragment nearbyLiveSquareTabFragment2 = fragment2 instanceof NearbyLiveSquareTabFragment ? (NearbyLiveSquareTabFragment) fragment2 : null;
                        if (nearbyLiveSquareTabFragment2 != null) {
                            nearbyLiveSquareTabFragment2.f114606t = i52Var3;
                        }
                        if (recyclerViewJ != null) {
                            recyclerViewJ.post(new e0(v0Var, i37, recyclerViewJ));
                        }
                    }
                }
            }
            if (i18 <= 0) {
                v0Var.f(null);
            }
            if (l2VarB3.f366293h) {
                v0Var.o("fromPreload");
                sh2.d.f356473a.b("onHitPreloadEnd");
            } else {
                sh2.d.f356473a.b("onHitCache");
            }
        }
        ph2.b bVar = v0Var.f15652r;
        if (bVar != null) {
            bVar.f327332g = true;
        }
        return oh5.f0.f319900a;
    }
}
