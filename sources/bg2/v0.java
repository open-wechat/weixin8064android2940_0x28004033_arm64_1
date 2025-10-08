package bg2;

import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.k2;
import bg2.b;
import bg2.d;
import bg2.i0;
import bg2.l;
import bg2.m;
import bg2.q1;
import bg2.v0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FinderFluentSwitchInterceptEvent;
import com.tencent.mm.autogen.events.FinderLiveUninterestedEvent;
import com.tencent.mm.autogen.events.FinderNearbyDataUpdateEvent;
import com.tencent.mm.autogen.events.FinderNearbyRefreshEvent;
import com.tencent.mm.plugin.finder.feed.kr;
import com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.feed.model.internal.a0;
import com.tencent.mm.plugin.finder.feed.model.internal.w0;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.nearby.live.NearbyLiveFeedLoader;
import com.tencent.mm.plugin.finder.nearby.live.NearbyLiveItemConvertFactory;
import com.tencent.mm.plugin.finder.nearby.live.NearbyLivePresenter$finderNearbyDataUpdateEventListener$1;
import com.tencent.mm.plugin.finder.nearby.live.NearbyLivePresenter$finderNearbyRefreshEventListener$1;
import com.tencent.mm.plugin.finder.nearby.live.NearbyLivePresenter$uninterestEventListener$1;
import com.tencent.mm.plugin.finder.nearby.live.square.NearbyLiveSquareUIC;
import com.tencent.mm.plugin.finder.nearby.live.square.page.NearbyLiveSquareTabFragment;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.view.manager.FinderStaggeredGridLayoutManager;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import com.tencent.mm.view.refreshLayout.WxRefreshLayout;
import dl.oc;
import dl.pc;
import dz0.w6;
import fc5.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;
import md2.k4;
import nt0.kc;
import org.json.JSONException;
import ph5.n0;
import pp2.f5;
import rg2.t2;
import rh2.g;
import s65.q3;
import sf2.e4;
import sf2.j5;
import to2.l2;
import to2.n2;
import to2.q2;
import wq4.al2;
import wq4.d22;
import wq4.i52;
import wq4.r22;
import wq4.t71;
import x52.nl;

/* loaded from: classes9.dex */
public abstract class v0 implements c {
    public final boolean A;
    public final NearbyLivePresenter$finderNearbyDataUpdateEventListener$1 B;
    public final NearbyLivePresenter$finderNearbyRefreshEventListener$1 C;
    public final sf2.q D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;

    /* renamed from: d, reason: collision with root package name */
    public final MMActivity f15641d;

    /* renamed from: e, reason: collision with root package name */
    public final al2 f15642e;

    /* renamed from: f, reason: collision with root package name */
    public final String f15643f;

    /* renamed from: g, reason: collision with root package name */
    public final String f15644g;

    /* renamed from: h, reason: collision with root package name */
    public int f15645h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f15646i;

    /* renamed from: m, reason: collision with root package name */
    public Fragment f15647m;

    /* renamed from: n, reason: collision with root package name */
    public i52 f15648n;

    /* renamed from: o, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f15649o;

    /* renamed from: p, reason: collision with root package name */
    public d f15650p;

    /* renamed from: q, reason: collision with root package name */
    public final q2 f15651q;

    /* renamed from: r, reason: collision with root package name */
    public ph2.b f15652r;

    /* renamed from: s, reason: collision with root package name */
    public yf2.e f15653s;

    /* renamed from: t, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f15654t;

    /* renamed from: u, reason: collision with root package name */
    public fg2.i0 f15655u;

    /* renamed from: v, reason: collision with root package name */
    public r22 f15656v;

    /* renamed from: w, reason: collision with root package name */
    public NearbyLiveFeedLoader f15657w;

    /* renamed from: x, reason: collision with root package name */
    public final s65.q1 f15658x;

    /* renamed from: y, reason: collision with root package name */
    public final NearbyLivePresenter$uninterestEventListener$1 f15659y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f15660z;

    /* JADX WARN: Type inference failed for: r10v5, types: [com.tencent.mm.plugin.finder.nearby.live.NearbyLivePresenter$finderNearbyDataUpdateEventListener$1] */
    /* JADX WARN: Type inference failed for: r10v6, types: [com.tencent.mm.plugin.finder.nearby.live.NearbyLivePresenter$finderNearbyRefreshEventListener$1] */
    /* JADX WARN: Type inference failed for: r9v6, types: [com.tencent.mm.plugin.finder.nearby.live.NearbyLivePresenter$uninterestEventListener$1] */
    public v0(final MMActivity activity, al2 contextObj, String by_pass, String str) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        kotlin.jvm.internal.o.g(by_pass, "by_pass");
        this.f15641d = activity;
        this.f15642e = contextObj;
        this.f15643f = by_pass;
        this.f15644g = str;
        androidx.lifecycle.c1 c1VarA = d05.u.f207372a.e(w6.class).a(q2.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        this.f15651q = (q2) c1VarA;
        this.f15658x = new u0(this);
        this.f15659y = new IListener<FinderLiveUninterestedEvent>(activity) { // from class: com.tencent.mm.plugin.finder.nearby.live.NearbyLivePresenter$uninterestEventListener$1
            {
                this.__eventId = -1131845930;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FinderLiveUninterestedEvent event = (FinderLiveUninterestedEvent) iEvent;
                o.g(event, "event");
                long j16 = event.f51646g.f212696a;
                NearbyLiveFeedLoader nearbyLiveFeedLoader = this.f114571d.f15657w;
                if (nearbyLiveFeedLoader != null) {
                    nearbyLiveFeedLoader.remove(j16, true);
                }
                return true;
            }
        };
        m2.j("Finder.NearbyLivePresenter", "#init", null);
        this.A = true;
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.B = new IListener<FinderNearbyDataUpdateEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.nearby.live.NearbyLivePresenter$finderNearbyDataUpdateEventListener$1
            {
                this.__eventId = -528472046;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                a0 merger;
                FinderNearbyDataUpdateEvent event = (FinderNearbyDataUpdateEvent) iEvent;
                o.g(event, "event");
                v0 v0Var = this.f114569d;
                if (!v0Var.E) {
                    return true;
                }
                oc ocVar = event.f51655g;
                if (ocVar.f213760c == null) {
                    return true;
                }
                m2.j("Finder.NearbyLivePresenter", " receive FinderNearbyDataUpdateEvent", null);
                NearbyLiveFeedLoader nearbyLiveFeedLoader = v0Var.f15657w;
                if (nearbyLiveFeedLoader == null || (merger = nearbyLiveFeedLoader.getMerger()) == null) {
                    return true;
                }
                Object obj = ocVar.f213760c;
                o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.model.internal.IResponse<com.tencent.mm.plugin.finder.model.RVFeed>");
                merger.mergeInsertSpecifiedLocation((IResponse) obj, new w0(ocVar.f213758a, ocVar.f213759b), new i0(v0Var));
                return true;
            }
        };
        this.C = new IListener<FinderNearbyRefreshEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.nearby.live.NearbyLivePresenter$finderNearbyRefreshEventListener$1
            {
                this.__eventId = -1196995180;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FinderNearbyRefreshEvent event = (FinderNearbyRefreshEvent) iEvent;
                o.g(event, "event");
                StringBuilder sb6 = new StringBuilder(" receive FinderNearbyRefreshEvent objectId = ");
                pc pcVar = event.f51656g;
                sb6.append(pcVar.f213828a);
                sb6.append(" , ");
                v0 v0Var = this.f114570d;
                sb6.append(v0Var.E);
                m2.j("Finder.NearbyLivePresenter", sb6.toString(), null);
                if (!v0Var.E) {
                    return true;
                }
                v0Var.f0(16, pcVar.f213828a, v0Var.f15654t);
                return true;
            }
        };
        this.D = new sf2.q(null, 0, 0, null, 15, null);
        this.F = true;
        this.H = true;
    }

    public final void J() {
        ((q1) x()).f().postDelayed(new j0(this), 200L);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void L(boolean r13) {
        /*
            r12 = this;
            bg2.d r0 = r12.x()
            bg2.q1 r0 = (bg2.q1) r0
            com.tencent.mm.view.recyclerview.WxRecyclerView r0 = r0.e()
            if (r0 != 0) goto Ld
            return
        Ld:
            androidx.recyclerview.widget.RecyclerView$LayoutManager r1 = r0.getLayoutManager()
            boolean r2 = r1 instanceof androidx.recyclerview.widget.StaggeredGridLayoutManager
            r9 = 0
            if (r2 == 0) goto L22
            r2 = 2
            int[] r2 = new int[r2]
            androidx.recyclerview.widget.StaggeredGridLayoutManager r1 = (androidx.recyclerview.widget.StaggeredGridLayoutManager) r1
            r1.u(r2)
            r1 = r2[r9]
        L20:
            r10 = r1
            goto L2e
        L22:
            boolean r2 = r1 instanceof androidx.recyclerview.widget.LinearLayoutManager
            if (r2 == 0) goto L2d
            androidx.recyclerview.widget.LinearLayoutManager r1 = (androidx.recyclerview.widget.LinearLayoutManager) r1
            int r1 = r1.w()
            goto L20
        L2d:
            r10 = r9
        L2e:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "[onActionbarClick] position="
            r1.<init>(r2)
            r1.append(r10)
            java.lang.String r2 = " isDouble="
            r1.append(r2)
            r1.append(r13)
            java.lang.String r1 = r1.toString()
            r2 = 0
            java.lang.String r3 = "Finder.TimelineLbsPresenter"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r1, r2)
            if (r13 == 0) goto Lea
            r13 = 12
            if (r10 > r13) goto L97
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            java.lang.ThreadLocal r1 = je0.c.f279565a
            java.lang.Integer r1 = java.lang.Integer.valueOf(r9)
            r11.add(r1)
            java.util.Collections.reverse(r11)
            java.lang.Object[] r2 = r11.toArray()
            java.lang.String r3 = "com/tencent/mm/plugin/finder/nearby/live/NearbyLivePresenter"
            java.lang.String r4 = "onActionbarClick"
            java.lang.String r5 = "(Z)V"
            java.lang.String r6 = "Undefined"
            java.lang.String r7 = "smoothScrollToPosition"
            java.lang.String r8 = "(I)V"
            r1 = r0
            ie0.a.d(r1, r2, r3, r4, r5, r6, r7, r8)
            java.lang.Object r1 = r11.get(r9)
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            r0.b1(r1)
            java.lang.String r2 = "com/tencent/mm/plugin/finder/nearby/live/NearbyLivePresenter"
            java.lang.String r3 = "onActionbarClick"
            java.lang.String r4 = "(Z)V"
            java.lang.String r5 = "Undefined"
            java.lang.String r6 = "smoothScrollToPosition"
            java.lang.String r7 = "(I)V"
            r1 = r0
            ie0.a.f(r1, r2, r3, r4, r5, r6, r7)
            goto Ldd
        L97:
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            java.lang.ThreadLocal r1 = je0.c.f279565a
            java.lang.Integer r1 = java.lang.Integer.valueOf(r9)
            r11.add(r1)
            java.util.Collections.reverse(r11)
            java.lang.Object[] r2 = r11.toArray()
            java.lang.String r3 = "com/tencent/mm/plugin/finder/nearby/live/NearbyLivePresenter"
            java.lang.String r4 = "onActionbarClick"
            java.lang.String r5 = "(Z)V"
            java.lang.String r6 = "Undefined"
            java.lang.String r7 = "scrollToPosition"
            java.lang.String r8 = "(I)V"
            r1 = r0
            ie0.a.d(r1, r2, r3, r4, r5, r6, r7, r8)
            java.lang.Object r1 = r11.get(r9)
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            r0.Z0(r1)
            java.lang.String r2 = "com/tencent/mm/plugin/finder/nearby/live/NearbyLivePresenter"
            java.lang.String r3 = "onActionbarClick"
            java.lang.String r4 = "(Z)V"
            java.lang.String r5 = "Undefined"
            java.lang.String r6 = "scrollToPosition"
            java.lang.String r7 = "(I)V"
            r1 = r0
            ie0.a.f(r1, r2, r3, r4, r5, r6, r7)
        Ldd:
            if (r10 > r13) goto Le5
            r0 = 20
            r12.c(r0, r9)
            goto Lea
        Le5:
            r0 = 100
            r12.c(r0, r9)
        Lea:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: bg2.v0.L(boolean):void");
    }

    /* JADX WARN: Type inference failed for: r13v1, types: [com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.nearby.live.NearbyLiveFeedLoader, com.tencent.mm.plugin.finder.nearby.live.NearbyLivePresenter$createFeedLoader$1] */
    public void M(d callback, boolean z16, com.tencent.mm.protobuf.g gVar) {
        int i16;
        LinkedList list;
        View view;
        TextView textView;
        kotlin.jvm.internal.o.g(callback, "callback");
        m2.j("Finder.NearbyLivePresenter", "onAttach targetPageForceRefreshFlag:" + z16 + " targetTabPageLastBuffer:" + gVar, null);
        kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
        c0Var.f292771d = this.f15651q.D3(t());
        StringBuilder sb6 = new StringBuilder("createFeedLoader canTimelineRefresh=");
        sb6.append(c0Var.f292771d);
        sb6.append(" memoryCacheFlag:");
        sb6.append(t());
        sb6.append(" tabId: ");
        i52 i52Var = this.f15648n;
        sb6.append(i52Var != null ? Integer.valueOf(i52Var.getInteger(0)) : null);
        sb6.append(" tabName: ");
        i52 i52Var2 = this.f15648n;
        sb6.append(i52Var2 != null ? i52Var2.getString(1) : null);
        sb6.append("  commentScene: ");
        sb6.append(getCommentScene());
        sb6.append(" contextScene: ");
        al2 al2Var = this.f15642e;
        sb6.append(al2Var.getInteger(5));
        m2.j("Finder.NearbyLivePresenter", sb6.toString(), null);
        final al2 al2Var2 = this.f15642e;
        final int commentScene = getCommentScene();
        final int iV = v();
        final int iS = s();
        final String str = this.f15643f;
        final String str2 = this.f15644g;
        final c0 c0Var2 = new c0(this);
        ?? r132 = new NearbyLiveFeedLoader(al2Var2, commentScene, iV, iS, str, str2, c0Var2) { // from class: com.tencent.mm.plugin.finder.nearby.live.NearbyLivePresenter$createFeedLoader$1
            @Override // com.tencent.mm.plugin.finder.nearby.live.NearbyLiveFeedLoader, com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.n0
            public void onFetchDone(IResponse response) {
                r22 r22Var;
                LinkedList list2;
                i52 i52Var3;
                LinkedList list3;
                i52 i52Var4;
                LinkedList list4;
                i52 i52Var5;
                LinkedList list5;
                i52 i52Var6;
                fg2.i0 i0Var;
                d22 d22Var;
                NearbyLiveItemConvertFactory nearbyLiveItemConvertFactory;
                o.g(response, "response");
                t71 t71Var = b.f15489x;
                v0 v0Var = this.f114568z;
                if (t71Var != null && (d22Var = (d22) t71Var.getCustom(11)) != null) {
                    int integer = d22Var.getInteger(0);
                    v0Var.getClass();
                    m2.j("Finder.NearbyLivePresenter", "adjustSquareStyle styleInfo: " + integer, null);
                    if (integer == 0) {
                        NearbyLiveItemConvertFactory nearbyLiveItemConvertFactory2 = ((q1) v0Var.x()).f15611v;
                        if (nearbyLiveItemConvertFactory2 != null) {
                            nearbyLiveItemConvertFactory2.setAspectRatio(1.7777778f);
                        }
                    } else if (integer == 1 && (nearbyLiveItemConvertFactory = ((q1) v0Var.x()).f15611v) != null) {
                        nearbyLiveItemConvertFactory.setAspectRatio(1.3333334f);
                    }
                    d dVarX = v0Var.x();
                    int integer2 = d22Var.getInteger(1);
                    m2.j("NearbyLiveViewCallback", "setBottomExtraInfo: bottomExtraInfo=" + integer2, null);
                    NearbyLiveItemConvertFactory nearbyLiveItemConvertFactory3 = ((q1) dVarX).f15611v;
                    if (nearbyLiveItemConvertFactory3 != null) {
                        nearbyLiveItemConvertFactory3.setBottomExtraInfo(integer2);
                    }
                }
                t71 t71Var2 = b.f15489x;
                if (t71Var2 != null && (i0Var = v0Var.f15655u) != null) {
                    i0Var.f229091t.a(t71Var2.getInteger(14));
                }
                String b16 = getB();
                StringBuilder sb7 = new StringBuilder("onfetchDone tabInfo: ");
                i52 i52Var7 = v0Var.f15648n;
                sb7.append(i52Var7 != null ? Integer.valueOf(i52Var7.getInteger(0)) : null);
                sb7.append(' ');
                i52 i52Var8 = v0Var.f15648n;
                sb7.append(i52Var8 != null ? i52Var8.getString(1) : null);
                sb7.append(" subTab: ");
                i52 i52Var9 = v0Var.f15648n;
                sb7.append((i52Var9 == null || (list5 = i52Var9.getList(6)) == null || (i52Var6 = (i52) n0.X(list5)) == null) ? null : Integer.valueOf(i52Var6.getInteger(0)));
                sb7.append(" : ");
                i52 i52Var10 = v0Var.f15648n;
                sb7.append((i52Var10 == null || (list4 = i52Var10.getList(6)) == null || (i52Var5 = (i52) n0.X(list4)) == null) ? null : i52Var5.getString(1));
                m2.j(b16, sb7.toString(), null);
                boolean z17 = response instanceof m;
                m mVar = z17 ? (m) response : null;
                Object request = mVar != null ? mVar.getRequest() : null;
                l lVar = request instanceof l ? (l) request : null;
                if (lVar != null) {
                    String b17 = getB();
                    StringBuilder sb8 = new StringBuilder(" response request tabInfo: ");
                    i52 i52Var11 = v0Var.f15648n;
                    sb8.append(i52Var11 != null ? Integer.valueOf(i52Var11.hashCode()) : null);
                    sb8.append(' ');
                    i52 i52Var12 = lVar.f15549b;
                    sb8.append(i52Var12 != null ? Integer.valueOf(i52Var12.hashCode()) : null);
                    sb8.append(" tabInfo: ");
                    sb8.append(i52Var12 != null ? Integer.valueOf(i52Var12.getInteger(0)) : null);
                    sb8.append(' ');
                    sb8.append(i52Var12 != null ? i52Var12.getString(1) : null);
                    sb8.append(" subTab: ");
                    sb8.append((i52Var12 == null || (list3 = i52Var12.getList(6)) == null || (i52Var4 = (i52) n0.X(list3)) == null) ? null : Integer.valueOf(i52Var4.getInteger(0)));
                    sb8.append(' ');
                    sb8.append((i52Var12 == null || (list2 = i52Var12.getList(6)) == null || (i52Var3 = (i52) n0.X(list2)) == null) ? null : i52Var3.getString(1));
                    m2.j(b17, sb8.toString(), null);
                }
                super.onFetchDone(response);
                int refreshInterval = response.getRefreshInterval();
                if (refreshInterval > 0) {
                    k4.f304092a.L0().putInt("finder_live_watch_count_down_refresh_interval", refreshInterval);
                }
                m mVar2 = z17 ? (m) response : null;
                if (mVar2 != null && (r22Var = mVar2.f15562a) != null) {
                    v0Var.f15656v = r22Var;
                    v0Var.n(r22Var);
                }
                v0Var.f15654t = response.getLastBuffer();
                NearbyLiveFeedLoader nearbyLiveFeedLoader = v0Var.f15657w;
                if (nearbyLiveFeedLoader != null && nearbyLiveFeedLoader.isInsertSpecifyOperation(response)) {
                    m2.j("Finder.NearbyLivePresenter", "handleRecomResponse lastResponseBuffer " + v0Var.f15654t, null);
                    g gVar2 = (g) ((f) bv4.n0.c(f.class));
                    if (gVar2.f345970f) {
                        gVar2.f345968d = response;
                        g12.g gVar3 = g12.g.f235098a;
                        boolean z18 = ((Number) n32.b.f308597b.p()).intValue() == 1;
                        m2.j("NearbyRefreshServiceImp", "saveResponse " + gVar2.f345968d + " isEnableAnimReplace: " + z18, null);
                        if (!z18) {
                            gVar2.ga();
                        }
                    }
                }
                if (1 == response.getPullType() || response.getPullType() == 0) {
                    FinderFluentSwitchInterceptEvent finderFluentSwitchInterceptEvent = new FinderFluentSwitchInterceptEvent();
                    finderFluentSwitchInterceptEvent.f51624g.f213139a = true;
                    m2.j("Finder.NearbyLivePresenter", "handleFluentSwitch intercept exit", null);
                    finderFluentSwitchInterceptEvent.e();
                }
            }
        };
        r132.setInitDone(new g0(c0Var, this, r132));
        r132.f114554i = new h0(this, r132);
        this.f15657w = r132;
        this.f15649o = gVar;
        this.f15646i = z16;
        d05.u uVar = d05.u.f207372a;
        if (z16) {
            androidx.lifecycle.c1 c1VarA = uVar.e(w6.class).a(q2.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            int iT = t();
            l2 l2VarB3 = ((q2) uVar.e(w6.class).a(q2.class)).B3(iT);
            l2VarB3.f366291f = n2.f366309e;
            l2VarB3.f366290e = 0L;
            l2VarB3.f366294i = 0;
            m2.j("PreloadCacheManager", "resetFirstPage memoryCacheFlag:" + iT, null);
        }
        this.f15650p = callback;
        d dVarX = x();
        NearbyLiveFeedLoader nearbyLiveFeedLoader = this.f15657w;
        kotlin.jvm.internal.o.d(nearbyLiveFeedLoader);
        ArrayList data = nearbyLiveFeedLoader.getDataListJustForAdapter();
        q1 q1Var = (q1) dVarX;
        kotlin.jvm.internal.o.g(data, "data");
        u1 u1Var = q1Var.f15610u;
        u1Var.getClass();
        u1Var.f15639f = data;
        oh5.g gVar2 = q1Var.f15605p;
        oh5.g gVar3 = q1Var.f15606q;
        oh5.g gVar4 = q1Var.f15604o;
        boolean z17 = q1Var.f15600h;
        View view2 = q1Var.f15599g;
        if (z17) {
            q1Var.g().setBackgroundColor(view2.getResources().getColor(R.color.f35353u));
            ((View) ((oh5.n) gVar4).getValue()).setBackgroundColor(view2.getResources().getColor(R.color.f35353u));
            q1Var.e().setBackgroundDrawable(view2.getResources().getDrawable(R.drawable.a8w));
            ((TextView) ((oh5.n) gVar3).getValue()).setTextColor(view2.getResources().getColor(R.color.BW_0_Alpha_0_5_Night_Mode));
            ((WeImageView) ((oh5.n) gVar2).getValue()).setIconColor(view2.getResources().getColor(R.color.BW_0_Alpha_0_5_Night_Mode));
            i75.c loadMoreFooter = q1Var.g().getLoadMoreFooter();
            if (loadMoreFooter != null && (view = loadMoreFooter.getView()) != null && (textView = (TextView) view.findViewById(R.id.ili)) != null) {
                textView.setTextColor(view2.getResources().getColor(R.color.BW_100_Alpha_0_3));
            }
            i16 = 5;
        } else {
            i16 = 5;
            if (q1Var.a().getInteger(5) == 112) {
                q1Var.g().setBackgroundColor(view2.getResources().getColor(R.color.BW_93));
                ((View) ((oh5.n) gVar4).getValue()).setBackgroundColor(view2.getResources().getColor(R.color.BW_93));
            } else {
                q1Var.g().setBackgroundColor(view2.getResources().getColor(R.color.BW_100));
                ((View) ((oh5.n) gVar4).getValue()).setBackgroundColor(view2.getResources().getColor(R.color.BW_100));
                ((TextView) ((oh5.n) gVar3).getValue()).setTextColor(view2.getResources().getColor(R.color.BW_0_Alpha_0_5));
                ((WeImageView) ((oh5.n) gVar2).getValue()).setIconColor(view2.getResources().getColor(R.color.BW_0_Alpha_0_5));
            }
        }
        q1Var.g().setOnSimpleAction(new i1(q1Var));
        WxRecyclerView wxRecyclerViewE = q1Var.e();
        FinderStaggeredGridLayoutManager finderStaggeredGridLayoutManager = new FinderStaggeredGridLayoutManager() { // from class: com.tencent.mm.plugin.finder.nearby.live.NearbyLiveViewCallback$initRecyclerView$1
            @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean supportsPredictiveItemAnimations() {
                return false;
            }
        };
        boolean z18 = true;
        finderStaggeredGridLayoutManager.setItemPrefetchEnabled(true);
        wxRecyclerViewE.setLayoutManager(finderStaggeredGridLayoutManager);
        q1Var.e().N(new w0(q1Var.a().getInteger(i16)));
        k2 itemAnimator = q1Var.e().getItemAnimator();
        if (itemAnimator != null) {
            itemAnimator.f7812f = 0L;
        }
        NearbyLiveItemConvertFactory nearbyLiveItemConvertFactory = new NearbyLiveItemConvertFactory(q1Var.f15596d, q1Var.f15598f, q1Var.f15600h, q1Var.a().getInteger(i16) == 112, q1Var.a().getInteger(i16));
        q1Var.f15611v = nearbyLiveItemConvertFactory;
        c1 c1Var = new c1(data, nearbyLiveItemConvertFactory);
        q1Var.f15609t = c1Var;
        c1Var.f20416o = new d1(data, q1Var);
        c1Var.f20415n = new f1(data, q1Var);
        q1Var.e().setAdapter(q1Var.f15609t);
        q1Var.e().setHasFixedSize(true);
        q1Var.e().setItemViewCacheSize(8);
        WxRecyclerView wxRecyclerViewE2 = q1Var.e();
        kotlin.jvm.internal.o.e(wxRecyclerViewE2, "null cannot be cast to non-null type com.tencent.mm.view.recyclerview.WxRecyclerView");
        a20 a20Var = a20.f118939a;
        wxRecyclerViewE2.setFlingSpeedFactor(((Number) ((o32.g) ((oh5.n) a20.U0).getValue()).p()).intValue());
        WxRecyclerView wxRecyclerViewE3 = q1Var.e();
        kotlin.jvm.internal.o.f(wxRecyclerViewE3, "<get-recyclerView>(...)");
        c75.o.b(wxRecyclerViewE3, new g1(q1Var), h1.f15530d);
        StringBuilder sb7 = new StringBuilder("initSubTabView tab:");
        i52 i52Var3 = q1Var.f15601i;
        sb7.append(i52Var3 != null ? i52Var3.getString(1) : null);
        sb7.append(" subTabCount:");
        sb7.append((i52Var3 == null || (list = i52Var3.getList(6)) == null) ? null : Integer.valueOf(list.size()));
        m2.j("NearbyLiveViewCallback", sb7.toString(), null);
        if (i52Var3 != null) {
            q1Var.j().setLayoutManager(new LinearLayoutManager(q1Var.j().getContext(), 0, false));
            q1Var.j().setAdapter(new z0(q1Var, i52Var3));
            if (z17) {
                q1Var.j().setBackgroundColor(q1Var.j().getContext().getResources().getColor(R.color.f35353u));
            }
            if (i52Var3.getList(6).isEmpty() || ((Number) nl.f420478j3.p()).intValue() != 1) {
                q1Var.j().setVisibility(8);
            } else {
                q1Var.j().setVisibility(0);
            }
        }
        NearbyLiveFeedLoader nearbyLiveFeedLoader2 = this.f15657w;
        if (nearbyLiveFeedLoader2 != null) {
            Dispatcher.register$default(nearbyLiveFeedLoader2, this.f15658x, false, 2, null);
        }
        rh2.g gVar5 = (rh2.g) ((fc5.f) bv4.n0.c(fc5.f.class));
        gVar5.getClass();
        m2.j("NearbyRefreshServiceImp", "markEventRegister isRegister: true", null);
        gVar5.f345970f = true;
        alive();
        alive();
        alive();
        WxRecyclerView wxRecyclerViewE4 = ((q1) x()).e();
        if (wxRecyclerViewE4 != null) {
            wxRecyclerViewE4.f(new k0(this));
            qh2.p.f337071b = String.valueOf(al2Var.getInteger(i16));
            MMActivity mMActivity = this.f15641d;
            NearbyLiveFeedLoader nearbyLiveFeedLoader3 = this.f15657w;
            kotlin.jvm.internal.o.d(nearbyLiveFeedLoader3);
            List dataListJustForAdapter = nearbyLiveFeedLoader3.getDataListJustForAdapter();
            if (((Number) xf2.e.f422994d.p()).intValue() != 1) {
                i52 i52Var4 = this.f15648n;
                z18 = i52Var4 != null ? i52Var4.getBoolean(i16) : false;
            }
            boolean z19 = z18;
            i52 i52Var5 = this.f15648n;
            fg2.i0 i0Var = new fg2.i0(mMActivity, wxRecyclerViewE4, dataListJustForAdapter, z19, i52Var5 != null ? i52Var5.getInteger(0) : 0, false, false, false, null, xh0.y.f423701n, 7, String.valueOf(getCommentScene()), 0, false, null, 29152, null);
            i0Var.E = new l0(i0Var, this);
            this.f15655u = i0Var;
            i0Var.e(null);
            ((fg2.s0) uVar.e(vf2.k.class).a(fg2.s0.class)).A3(this.f15641d);
        }
        if (((q1) x()).e() != null && this.f15657w != null) {
            WxRecyclerView wxRecyclerViewE5 = ((q1) x()).e();
            kotlin.jvm.internal.o.d(wxRecyclerViewE5);
            NearbyLiveFeedLoader nearbyLiveFeedLoader4 = this.f15657w;
            kotlin.jvm.internal.o.d(nearbyLiveFeedLoader4);
            this.f15652r = new ph2.b(wxRecyclerViewE5, nearbyLiveFeedLoader4, this.f15648n, getCommentScene());
            WxRecyclerView wxRecyclerViewE6 = ((q1) x()).e();
            kotlin.jvm.internal.o.d(wxRecyclerViewE6);
            this.f15653s = new yf2.e(wxRecyclerViewE6, 2);
        }
        i();
    }

    public void R() {
        i52 i52Var;
        if (this.f15657w == null) {
            m2.s("Finder.NearbyLivePresenter", "storeMemoryCache return for feedLoader:" + this.f15657w, null);
            return;
        }
        this.f15651q.f366342h.clear();
        NearbyLiveFeedLoader nearbyLiveFeedLoader = this.f15657w;
        kotlin.jvm.internal.o.d(nearbyLiveFeedLoader);
        kr krVar = nearbyLiveFeedLoader.f114567y;
        yf2.e eVar = this.f15653s;
        int i16 = eVar != null ? eVar.f435360b : 0;
        int i17 = eVar != null ? eVar.f435361c : 0;
        NearbyLiveFeedLoader nearbyLiveFeedLoader2 = this.f15657w;
        kotlin.jvm.internal.o.d(nearbyLiveFeedLoader2);
        int size = nearbyLiveFeedLoader2.getDataListJustForAdapter().size();
        int iT = t();
        Fragment fragment = this.f15647m;
        NearbyLiveSquareTabFragment nearbyLiveSquareTabFragment = fragment instanceof NearbyLiveSquareTabFragment ? (NearbyLiveSquareTabFragment) fragment : null;
        int integer = (nearbyLiveSquareTabFragment == null || (i52Var = nearbyLiveSquareTabFragment.f114606t) == null) ? 0 : i52Var.getInteger(0);
        String str = " lastBuffer:";
        boolean z16 = this.A;
        if (!z16 || krVar == null) {
            if (size > 0) {
                q2 q2Var = this.f15651q;
                NearbyLiveFeedLoader nearbyLiveFeedLoader3 = this.f15657w;
                kotlin.jvm.internal.o.d(nearbyLiveFeedLoader3);
                q2.F3(q2Var, iT, i16, i17, nearbyLiveFeedLoader3.getDataListJustForAdapter(), null, this.f15654t, false, integer, this.f15656v, 80, null);
                m2.j("Finder.NearbyLivePresenter", "[onFinishing] memoryCacheFlag:" + iT + " enableFoldFollowData:" + z16 + " position:" + i16 + " offset:" + i17 + " size:" + size + " lastBuffer:" + this.f15654t, null);
                return;
            }
            return;
        }
        int i18 = krVar.f101356h;
        NearbyLiveFeedLoader nearbyLiveFeedLoader4 = this.f15657w;
        kotlin.jvm.internal.o.d(nearbyLiveFeedLoader4);
        ArrayList arrayList = new ArrayList(nearbyLiveFeedLoader4.getDataListJustForAdapter());
        Iterator it = arrayList.iterator();
        int i19 = 0;
        while (true) {
            if (!it.hasNext()) {
                i19 = -1;
                break;
            }
            j5 j5Var = (j5) it.next();
            if ((j5Var instanceof e4) && ((e4) j5Var).f355332e > i18) {
                break;
            } else {
                i19++;
            }
        }
        LinkedList linkedList = new LinkedList(arrayList.subList(0, i18));
        LinkedList linkedList2 = (i19 == -1 || i19 >= arrayList.size()) ? new LinkedList() : new LinkedList(arrayList.subList(i19, arrayList.size()));
        LinkedList linkedList3 = (i18 == -1 || i19 == -1 || i19 >= arrayList.size() || i19 <= i18) ? (i18 == -1 || i19 != -1 || i18 >= arrayList.size()) ? new LinkedList() : new LinkedList(arrayList.subList(i18, arrayList.size())) : new LinkedList(arrayList.subList(i18, i19));
        krVar.f101354f = new LinkedList();
        Iterator it5 = linkedList3.iterator();
        while (it5.hasNext()) {
            Iterator it6 = it5;
            j5 j5Var2 = (j5) it5.next();
            String str2 = str;
            if (j5Var2 instanceof BaseFinderFeed) {
                krVar.f101354f.add(j5Var2);
            }
            it5 = it6;
            str = str2;
        }
        String str3 = str;
        m2.j("Finder.NearbyLivePresenter", "onFinishing moreFollowCardIndex:" + i18 + " moreRecommendDividerIndex:" + i19 + " beforeFollowDataListStr:" + j42.i0.o(linkedList) + " followDataListStr:" + j42.i0.o(linkedList3) + " recommendDataListStr:" + j42.i0.o(linkedList2) + " dataListStr:" + j42.i0.o(arrayList), null);
        arrayList.clear();
        arrayList.addAll(linkedList);
        arrayList.add(krVar);
        arrayList.addAll(linkedList2);
        q2.F3(this.f15651q, iT, 0, 0, arrayList, null, this.f15654t, false, integer, this.f15656v, 80, null);
        m2.j("Finder.NearbyLivePresenter", "[onFinishing] memoryCacheFlag:" + iT + " enableFoldFollowData:" + z16 + " position:0 offset:0 size:" + size + str3 + this.f15654t, null);
    }

    public void V() throws JSONException {
        this.G = true;
        m2.j("Finder.NearbyLivePresenter", "onStart memoryCacheFlag:" + t(), null);
        if (!this.H) {
            k();
        }
        fg2.i0 i0Var = this.f15655u;
        if (i0Var != null && !i0Var.f229089r) {
            e(this.H, "onStart");
        }
        this.H = false;
    }

    public void Y() {
        this.G = false;
        m2.j("Finder.NearbyLivePresenter", "onStop memoryCacheFlag:" + t(), null);
        fg2.i0 i0Var = this.f15655u;
        if (i0Var != null) {
            i0Var.m();
        }
        fg2.i0 i0Var2 = this.f15655u;
        if (i0Var2 != null) {
            y00.i0.a(i0Var2, null, 1, null);
        }
        i();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b0() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 630
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: bg2.v0.b0():void");
    }

    public void c(long j16, boolean z16) {
        sh2.d.f356473a.c("startFetchLives");
        WxRefreshLayout wxRefreshLayoutF = ((q1) x()).f();
        wxRefreshLayoutF.postDelayed(new y(wxRefreshLayoutF), j16);
        Fragment fragment = this.f15647m;
        if (fragment == null || fragment.getParentFragment() == null) {
            return;
        }
        Fragment fragment2 = this.f15647m;
        kotlin.jvm.internal.o.d(fragment2);
        Fragment parentFragment = fragment2.getParentFragment();
        kotlin.jvm.internal.o.d(parentFragment);
        if (((NearbyLiveSquareUIC) d05.z.f207384a.b(parentFragment).a(NearbyLiveSquareUIC.class)).D3() != 0) {
            qh2.s.f337091a.c(false, false);
        }
    }

    public void d0() {
        m2.j("Finder.NearbyLivePresenter", "onUserVisibleUnFocused memoryCacheFlag:" + t(), null);
        this.E = false;
        fg2.i0 i0Var = this.f15655u;
        if (i0Var != null) {
            i0Var.I(false);
        }
        fg2.i0 i0Var2 = this.f15655u;
        if (i0Var2 != null) {
            i0Var2.m();
        }
        fg2.i0 i0Var3 = this.f15655u;
        if (i0Var3 != null) {
            y00.i0.a(i0Var3, null, 1, null);
        }
    }

    public final void e(boolean z16, String str) throws JSONException {
        if (z16 && this.f15651q.D3(t())) {
            m2.s("Finder.NearbyLivePresenter", "checkAutoPlay " + str + " return for checkCache:" + z16 + " memoryCacheFlag:" + t(), null);
            return;
        }
        if (!this.G) {
            m2.j("Finder.NearbyLivePresenter", "checkAutoPlay " + str + " return for isOnResume:" + this.G + " memoryCacheFlag:" + t(), null);
            return;
        }
        if (!this.E) {
            m2.j("Finder.NearbyLivePresenter", "checkAutoPlay " + str + " return for isOnUserVisibleFocused:" + this.E + " memoryCacheFlag:" + t(), null);
            return;
        }
        m2.j("Finder.NearbyLivePresenter", "checkAutoPlay " + str + " memoryCacheFlag:" + t(), null);
        fg2.i0 i0Var = this.f15655u;
        if (i0Var != null) {
            i0Var.g();
        }
    }

    public final void f(q3 q3Var) {
        ah0.v.V(new a0(q3Var, this));
    }

    public final void f0(int i16, long j16, com.tencent.mm.protobuf.g gVar) {
        String string;
        qh2.s sVar = qh2.s.f337091a;
        int iV = v();
        i52 i52Var = this.f15648n;
        if (i52Var == null || (string = i52Var.getString(1)) == null) {
            string = "";
        }
        sVar.d(i16, iV, string);
        NearbyLiveFeedLoader nearbyLiveFeedLoader = this.f15657w;
        kotlin.jvm.internal.o.d(nearbyLiveFeedLoader);
        nearbyLiveFeedLoader.e(this.f15648n, i16, gVar, this.f15646i, j16);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void i() {
        /*
            r4 = this;
            cg2.a r0 = cg2.a.f23645a
            wq4.i52 r1 = r4.f15648n
            int r2 = r4.getCommentScene()
            java.lang.String r3 = "checkOnPauseDataIsEmpty"
            boolean r0 = r0.a(r3, r1, r2)
            if (r0 == 0) goto L26
            java.lang.Class<yt4.n0> r0 = yt4.n0.class
            bv4.m r0 = bv4.n0.c(r0)
            yt4.n0 r0 = (yt4.n0) r0
            yt4.h0 r1 = yt4.h0.LOCAION
            yt4.g0 r2 = yt4.g0.f439604o
            yt4.e1 r0 = (yt4.e1) r0
            boolean r0 = r0.sa(r1, r2)
            if (r0 == 0) goto L26
            r0 = 1
            goto L27
        L26:
            r0 = 0
        L27:
            r4.I = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: bg2.v0.i():void");
    }

    public final void k() {
        if (!this.G) {
            m2.j("Finder.NearbyLivePresenter", "shouldTryRequestFirstPageAgain return for isOnResume:" + this.G + " memoryCacheFlag:" + t(), null);
            return;
        }
        if (!this.E) {
            m2.j("Finder.NearbyLivePresenter", "shouldTryRequestFirstPageAgain return for isOnUserVisibleFocused:" + this.E + " memoryCacheFlag:" + t(), null);
            return;
        }
        if (this.I) {
            m2.j("Finder.NearbyLivePresenter", "shouldTryRequestFirstPageAgain return for lastOnPauseHasPermission:" + this.I, null);
            return;
        }
        if (!cg2.a.f23645a.a("requestFirstPage", this.f15648n, getCommentScene())) {
            m2.j("Finder.NearbyLivePresenter", "shouldTryRequestFirstPageAgain return for canLoadNearbyCityFeeds.", null);
            return;
        }
        i52 i52Var = this.f15648n;
        if (i52Var != null && i52Var.getInteger(0) == 88889) {
            if (((yt4.e1) ((yt4.n0) bv4.n0.c(yt4.n0.class))).ga(yt4.h0.LOCAION, yt4.g0.f439604o, new b0(this))) {
                m2.j("Finder.NearbyLivePresenter", "checkTryRequestFirstPageAgain return for permission:" + this.I, null);
                return;
            }
        }
        StringBuilder sb6 = new StringBuilder("shouldTryRequestFirstPageAgain requestInit tab:");
        i52 i52Var2 = this.f15648n;
        sb6.append(i52Var2 != null ? Integer.valueOf(i52Var2.getInteger(0)) : null);
        sb6.append('-');
        i52 i52Var3 = this.f15648n;
        sb6.append(i52Var3 != null ? i52Var3.getString(1) : null);
        m2.j("Finder.NearbyLivePresenter", sb6.toString(), null);
        f(null);
        NearbyLiveFeedLoader nearbyLiveFeedLoader = this.f15657w;
        kotlin.jvm.internal.o.d(nearbyLiveFeedLoader);
        nearbyLiveFeedLoader.d(t(), r(), this.f15648n);
    }

    public final void k0() {
        i52 i52Var = this.f15648n;
        if (i52Var != null && i52Var.getInteger(0) == 88889) {
            if (!((yt4.e1) ((yt4.n0) bv4.n0.c(yt4.n0.class))).sa(yt4.h0.LOCAION, yt4.g0.f439604o)) {
                m2.j("Finder.NearbyLivePresenter", "business switch close", null);
                J();
                return;
            }
        }
        m2.j("Finder.NearbyLivePresenter", "requestRefresh", null);
        f0(this.f15645h, 0L, this.f15649o);
        this.f15645h = 1;
        this.f15646i = false;
        this.f15649o = null;
        ph2.b bVar = this.f15652r;
        if (bVar != null) {
            bVar.f327335j = true;
        }
    }

    public final void l0() {
        o0 o0Var = new o0(this);
        s0 s0Var = new s0(this);
        t0 t0Var = new t0(this);
        to2.c0 c0Var = (to2.c0) ((b32.i1) d05.u.f207372a.e(f5.class).c(b32.i1.class));
        if (!c0Var.A3()) {
            o0Var.invoke();
        } else if (kc.a() - c0Var.D3() < 300000) {
            t0Var.invoke();
        } else {
            s0Var.invoke();
        }
    }

    public final void n(r22 r22Var) {
        if (r22Var != null) {
            MMActivity activity = this.f15641d;
            kotlin.jvm.internal.o.g(activity, "activity");
            t2 t2Var = (t2) d05.z.f207384a.a(activity).a(t2.class);
            t2Var.N3(r22Var);
            t2Var.L3();
        }
    }

    public final void o(String str) {
        m2.j("Finder.NearbyLivePresenter", "disposeRedDot from " + str, null);
        boolean z16 = true;
        if (g12.g.f235098a.b()) {
            i52 i52Var = this.f15648n;
            if (i52Var != null && i52Var.getInteger(0) == 88889) {
                m2.j("Finder.NearbyLivePresenter", "disposeRedDot from " + str + " return for \u540c\u57ce\u76f4\u64ad.", null);
                return;
            }
        }
        int commentScene = getCommentScene();
        if (commentScene != 9500001 && commentScene != 9500002 && commentScene != 9500004 && commentScene != 9500003) {
            z16 = false;
        }
        if (!z16) {
            ((w6) bv4.n0.c(w6.class)).ke().Q("NearbyLiveTab");
            ((w6) bv4.n0.c(w6.class)).ke().o0("NearbyLiveTab", str);
        } else {
            m2.j("Finder.NearbyLivePresenter", "disposeRedDot from " + str + " return for in operation game.", null);
        }
    }

    @Override // gj2.a
    public void onDetach() {
        rh2.g gVar = (rh2.g) ((fc5.f) bv4.n0.c(fc5.f.class));
        gVar.getClass();
        m2.j("NearbyRefreshServiceImp", "markEventRegister isRegister: false", null);
        gVar.f345970f = false;
        dead();
        dead();
        dead();
        NearbyLiveFeedLoader nearbyLiveFeedLoader = this.f15657w;
        if (nearbyLiveFeedLoader != null) {
            nearbyLiveFeedLoader.unregister(this.f15658x);
        }
        NearbyLiveFeedLoader nearbyLiveFeedLoader2 = this.f15657w;
        kotlin.jvm.internal.o.d(nearbyLiveFeedLoader2);
        if (nearbyLiveFeedLoader2.getDataListJustForAdapter().size() > 0) {
            ((q2) d05.u.f207372a.e(w6.class).a(q2.class)).E3(t());
        }
        fg2.i0 i0Var = this.f15655u;
        if (i0Var != null) {
            i0Var.o();
        }
    }

    public void onRefresh() {
        i52 i52Var = this.f15648n;
        boolean z16 = false;
        if (i52Var != null && i52Var.getInteger(0) == 88889) {
            z16 = true;
        }
        if (!z16) {
            k0();
            return;
        }
        if (((yt4.e1) ((yt4.n0) bv4.n0.c(yt4.n0.class))).ga(yt4.h0.LOCAION, yt4.g0.f439604o, new m0(this))) {
            return;
        }
        l0();
    }

    @Override // bg2.c
    public void onRefreshEnd(q3 reason) throws JSONException {
        kotlin.jvm.internal.o.g(reason, "reason");
        sh2.d.f356473a.b("onRefreshEnd");
        sh2.c cVarA = sh2.c.f356463i.a(t());
        cVarA.f356472h = System.currentTimeMillis();
        m2.j("NearbyTimeConsumingHelper-" + cVarA.f356465a, "onVisible->onRefreshEnd:" + (cVarA.f356472h - cVarA.f356466b) + " \nonAttach->startFetch:" + (cVarA.f356467c - cVarA.f356466b) + " \nstartFetch->startCgi:" + (cVarA.f356468d - cVarA.f356467c) + " \nstartCgi->onCgiBack:" + (cVarA.f356469e - cVarA.f356468d) + " \nonCgiBack->onFetchDone:" + (cVarA.f356470f - cVarA.f356469e) + " \nonFetchDone->onViewUpdate:" + (cVarA.f356471g - cVarA.f356470f) + " \nonViewUpdate->onRefreshEnd:" + (cVarA.f356472h - cVarA.f356471g), null);
        cVarA.f356466b = 0L;
        cVarA.f356467c = 0L;
        cVarA.f356468d = 0L;
        cVarA.f356469e = 0L;
        cVarA.f356470f = 0L;
        cVarA.f356471g = 0L;
        cVarA.f356472h = 0L;
        if (reason.f352595h <= 0) {
            ((q1) x()).f().l();
        }
        if (reason.f352593f) {
            ((q1) x()).f().E(false);
        }
        f(reason);
        o("onRefreshEnd");
        ph2.b bVar = this.f15652r;
        if (bVar != null) {
            bVar.f327335j = false;
        }
        if (bVar != null) {
            bVar.a(reason.f352593f);
        }
        e(false, "onRefreshEnd");
    }

    public int r() {
        i52 i52Var = this.f15648n;
        if (i52Var == null) {
            return getCommentScene() + s() + 1005000;
        }
        return i52Var.getInteger(0) + 1005000 + getCommentScene();
    }

    public abstract int s();

    public int t() {
        i52 i52Var = this.f15648n;
        if (i52Var == null) {
            return getCommentScene() + s() + 1005000;
        }
        return i52Var.getInteger(0) + 1005000 + getCommentScene();
    }

    public abstract int v();

    public final d x() {
        d dVar = this.f15650p;
        if (dVar != null) {
            return dVar;
        }
        kotlin.jvm.internal.o.o("viewCallback");
        throw null;
    }
}
