package bg2;

import android.os.SystemClock;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.autogen.mmdata.rpt.FinderBroadcastEidClickStruct;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.plugin.finder.feed.kr;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment;
import com.tencent.mm.plugin.finder.nearby.live.NearbyLiveFeedLoader;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import dz0.i7;
import dz0.l7;
import dz0.ta;
import java.util.ArrayList;
import java.util.LinkedList;
import md2.j4;
import sf2.j5;
import wq4.al2;
import wq4.i52;

/* loaded from: classes9.dex */
public final class u1 {

    /* renamed from: a */
    public final MMActivity f15634a;

    /* renamed from: b */
    public final AbsNearByFragment f15635b;

    /* renamed from: c */
    public final int f15636c;

    /* renamed from: d */
    public final c f15637d;

    /* renamed from: e */
    public int f15638e;

    /* renamed from: f */
    public ArrayList f15639f;

    public u1(MMActivity baseContext, AbsNearByFragment absNearByFragment, int i16, c cVar) {
        kotlin.jvm.internal.o.g(baseContext, "baseContext");
        this.f15634a = baseContext;
        this.f15635b = absNearByFragment;
        this.f15636c = i16;
        this.f15637d = cVar;
        this.f15638e = -1;
    }

    public static void d(u1 u1Var, j5 feed, int i16, int i17, View view, ArrayList data, String contextId, String clickTabContextId, RecyclerView recyclerView, long j16, int i18, Object obj) {
        boolean z16;
        fg2.i0 i0Var;
        String strX;
        long jElapsedRealtime = (i18 & 256) != 0 ? SystemClock.elapsedRealtime() : j16;
        u1Var.getClass();
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(contextId, "contextId");
        kotlin.jvm.internal.o.g(clickTabContextId, "clickTabContextId");
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - q52.i.f333220a >= 500) {
            z16 = false;
        } else {
            m2.j("FinderFastClickHandler", "[isFastClick] true, currentClickTime:" + jCurrentTimeMillis + ", lastClickTime:" + q52.i.f333220a, null);
            z16 = true;
        }
        q52.i.f333220a = jCurrentTimeMillis;
        MMActivity mMActivity = u1Var.f15634a;
        if (z16 || mMActivity.isPaused()) {
            m2.j("NearbyLiveViewCallback", "onItemClick pos:" + i16 + " feed:" + feed + " return for fastClick isPause: " + mMActivity.isPaused(), null);
            return;
        }
        m2.j("NearbyLiveViewCallback", "onItemClick pos:" + i16 + " feed:" + feed, null);
        boolean z17 = feed instanceof BaseFinderFeed;
        c cVar = u1Var.f15637d;
        if (z17) {
            BaseFinderFeed baseFinderFeed = (BaseFinderFeed) feed;
            if (j4.f304079a.C(baseFinderFeed)) {
                yc2.h0 h0Var = (yc2.h0) bv4.n0.c(yc2.h0.class);
                long j17 = i16;
                yc2.u1 u1Var2 = yc2.u1.f434591n;
                String strC = u1Var.c();
                String string = u1Var.b().getString(2);
                String str = string == null ? "" : string;
                AbsNearByFragment absNearByFragment = u1Var.f15635b;
                h0Var.ob(baseFinderFeed, j17, u1Var2, strC, str, (absNearByFragment == null || (strX = absNearByFragment.X()) == null) ? "" : strX, u1Var.a(i17, view, "onItemClick"));
                xf2.e.f422991a.a(new t1(baseFinderFeed.getFeedObject(), u1Var));
                int i19 = ta.f217403a;
                boolean zQ9 = ((f82.j0) bv4.n0.c(f82.j0.class)).q9();
                m2.j("ILiveEnterAnimStrategy", "createLiveEnterAnimImpl isSupport=" + zQ9, null);
                (zQ9 ? new l7() : i7.f217222b).b(view, u1Var.f15634a, baseFinderFeed, up2.a.f374657h, new r1(u1Var, i17, feed, data, view, contextId, clickTabContextId, jElapsedRealtime));
                if ((cVar == null || (i0Var = ((v0) cVar).f15655u) == null || !i0Var.x(i17)) ? false : true) {
                    qh2.p.f337070a.a((sf2.f1) feed, i17, 2L);
                }
                m2.j("FinderLiveSquareTabLifeCycleReport", "enterLiveRoom", null);
                hg2.a.f261458d = "page_live_flow";
                if (b.f15488w) {
                    return;
                }
                fk2.i0.f230361a.b(u1Var.b(), feed, 18);
                return;
            }
        }
        if (feed instanceof kr) {
            kr krVar = (kr) feed;
            u1Var.f15638e = krVar.f101356h;
            if (cVar != null) {
                v0 v0Var = (v0) cVar;
                m2.j("Finder.NearbyLivePresenter", "onLoadMoreFollowFeed.", null);
                NearbyLiveFeedLoader nearbyLiveFeedLoader = v0Var.f15657w;
                if (nearbyLiveFeedLoader != null) {
                    i52 i52Var = v0Var.f15648n;
                    if (nearbyLiveFeedLoader.f114564v) {
                        m2.j(nearbyLiveFeedLoader.getF116508d(), "requestMoreFollowFeed return for isFetchingLoadMore", null);
                        nearbyLiveFeedLoader.f114566x.b("requestMoreFollowFeed");
                    }
                    m2.j(nearbyLiveFeedLoader.getF116508d(), "requestMoreFollowFeed pos:" + krVar.f101356h + " continueAtTheEnd:" + krVar.f101352d.getBoolean(10) + " rvFeedList:" + krVar.f101354f.size(), null);
                    nearbyLiveFeedLoader.f114567y = krVar;
                    m mVar = new m(0, 0, "LOCAL_OK", null, null, 0, 56, null);
                    mVar.setIncrementList(new LinkedList(krVar.f101354f));
                    mVar.setPullType(2);
                    mVar.setLastBuffer(nearbyLiveFeedLoader.f114559q);
                    mVar.setHasMore(krVar.f101352d.getBoolean(10));
                    mVar.setRequest(new l(2, i52Var, nearbyLiveFeedLoader.f114559q, nearbyLiveFeedLoader.f114557o, nearbyLiveFeedLoader.f114550e, nearbyLiveFeedLoader.f114549d, nearbyLiveFeedLoader.f114551f, 1, 0L, nearbyLiveFeedLoader.f114552g, 0, 1280, null));
                    nearbyLiveFeedLoader.f114564v = true;
                    nearbyLiveFeedLoader.onFetchDone(mVar);
                }
            }
            FinderBroadcastEidClickStruct finderBroadcastEidClickStruct = new FinderBroadcastEidClickStruct();
            boolean z18 = x8.f182599a;
            finderBroadcastEidClickStruct.f53678d = System.currentTimeMillis();
            finderBroadcastEidClickStruct.u("");
            finderBroadcastEidClickStruct.p(u1Var.a(i17, view, "onItemClick"));
            finderBroadcastEidClickStruct.B("");
            finderBroadcastEidClickStruct.y("");
            String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
            if (strYa == null) {
                strYa = "";
            }
            finderBroadcastEidClickStruct.w(strYa);
            finderBroadcastEidClickStruct.r(u1Var.b().getString(1));
            finderBroadcastEidClickStruct.q(String.valueOf(u1Var.b().getInteger(5)));
            finderBroadcastEidClickStruct.A(clickTabContextId);
            finderBroadcastEidClickStruct.x("");
            finderBroadcastEidClickStruct.v("");
            finderBroadcastEidClickStruct.s("all_my_follow");
            finderBroadcastEidClickStruct.t("");
            finderBroadcastEidClickStruct.z(((v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Md());
            finderBroadcastEidClickStruct.k();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:191:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x01c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String a(int r17, android.view.View r18, java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 608
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: bg2.u1.a(int, android.view.View, java.lang.String):java.lang.String");
    }

    public final al2 b() {
        AbsNearByFragment absNearByFragment = this.f15635b;
        if (absNearByFragment != null) {
            return ((jz) d05.z.f207384a.b(absNearByFragment).a(jz.class)).J3();
        }
        MMActivity activity = this.f15634a;
        kotlin.jvm.internal.o.g(activity, "activity");
        return ((jz) d05.z.f207384a.a(activity).a(jz.class)).J3();
    }

    public final String c() {
        if (this.f15636c != 15) {
            return String.valueOf(b().getInteger(5));
        }
        yc2.m1 m1Var = yc2.m1.f434097d;
        return "temp_32";
    }
}
