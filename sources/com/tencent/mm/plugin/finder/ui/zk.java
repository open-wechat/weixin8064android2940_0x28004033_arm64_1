package com.tencent.mm.plugin.finder.ui;

import android.content.res.Resources;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FeedPostProgressEvent;
import com.tencent.mm.autogen.events.FinderPersonalizedUpdateEvent;
import com.tencent.mm.autogen.events.FinderShareBackupListReadyEvent;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.view.ContactUninterestEventListener;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.thumbplayer.tplayer.plugins.ITPEventID;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import org.json.JSONException;
import wq4.al2;
import wq4.zd2;

/* loaded from: classes2.dex */
public final class zk extends com.tencent.mm.plugin.finder.feed.s8 {
    public boolean U;
    public final String V;
    public ContactUninterestEventListener W;
    public final LinkedList X;
    public Long Y;
    public int Z;

    /* renamed from: l1 */
    public boolean f122327l1;

    /* renamed from: p0 */
    public BaseFinderFeed f122328p0;

    /* renamed from: p1 */
    public boolean f122329p1;

    /* renamed from: q1 */
    public final ShareRelPresenter$feedProgressListener$1 f122330q1;

    /* renamed from: r1 */
    public final ShareRelPresenter$shareBackupListReadyListener$1 f122331r1;

    /* renamed from: s1 */
    public final nk f122332s1;

    /* renamed from: t1 */
    public final ShareRelPresenter$finderPersonalizedUpdateEventListener$1 f122333t1;

    /* renamed from: u1 */
    public boolean f122334u1;

    /* renamed from: x0 */
    public boolean f122335x0;

    /* renamed from: y0 */
    public boolean f122336y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v8, types: [com.tencent.mm.plugin.finder.ui.ShareRelPresenter$feedProgressListener$1] */
    /* JADX WARN: Type inference failed for: r0v9, types: [com.tencent.mm.plugin.finder.ui.ShareRelPresenter$shareBackupListReadyListener$1] */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.tencent.mm.plugin.finder.ui.ShareRelPresenter$finderPersonalizedUpdateEventListener$1] */
    public zk(int i16, final MMActivity context, boolean z16, int i17, boolean z17, com.tencent.mm.protobuf.g gVar) {
        super(i16, context, z16, false, i17, gVar, 8, null);
        kotlin.jvm.internal.o.g(context, "context");
        this.U = z17;
        this.V = "Finder.FinderShareFeedDetailUI";
        this.X = new LinkedList();
        this.Y = 0L;
        this.Z = -1;
        this.f122330q1 = new IListener<FeedPostProgressEvent>(context) { // from class: com.tencent.mm.plugin.finder.ui.ShareRelPresenter$feedProgressListener$1
            {
                this.__eventId = 1870727551;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FeedPostProgressEvent event = (FeedPostProgressEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                zk zkVar = this;
                String str = zkVar.V;
                StringBuilder sb6 = new StringBuilder("feedProgressListener localId:");
                dl.ha haVar = event.f51597g;
                sb6.append(haVar.f213014a);
                sb6.append(", progress:");
                sb6.append(haVar.f213015b);
                com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
                BaseFeedLoader baseFeedLoader = zkVar.f101244s;
                BaseFinderFeedLoader baseFinderFeedLoader = baseFeedLoader instanceof BaseFinderFeedLoader ? (BaseFinderFeedLoader) baseFeedLoader : null;
                if (baseFinderFeedLoader == null) {
                    return true;
                }
                baseFinderFeedLoader.updateProgressByLocalId(haVar.f213014a);
                return true;
            }
        };
        this.f122331r1 = new IListener<FinderShareBackupListReadyEvent>(context) { // from class: com.tencent.mm.plugin.finder.ui.ShareRelPresenter$shareBackupListReadyListener$1
            {
                this.__eventId = 103122208;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FinderShareBackupListReadyEvent event = (FinderShareBackupListReadyEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                ah0.v.V(new xk(this));
                return true;
            }
        };
        this.f122332s1 = new nk(this);
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f122333t1 = new IListener<FinderPersonalizedUpdateEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.ui.ShareRelPresenter$finderPersonalizedUpdateEventListener$1
            {
                this.__eventId = -270597589;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FinderPersonalizedUpdateEvent event = (FinderPersonalizedUpdateEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                ah0.v.V(new rk(this.f121171d));
                return false;
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:253:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0146 A[EDGE_INSN: B:305:0x0146->B:257:0x0146 BREAK  A[LOOP:1: B:232:0x00ed->B:308:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:308:? A[LOOP:1: B:232:0x00ed->B:308:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r16v8, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void v0(com.tencent.mm.plugin.finder.ui.zk r24, java.lang.String r25) {
        /*
            Method dump skipped, instructions count: 590
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.ui.zk.v0(com.tencent.mm.plugin.finder.ui.zk, java.lang.String):void");
    }

    @Override // com.tencent.mm.plugin.finder.feed.l0, com.tencent.mm.plugin.finder.feed.j8
    public void S0(BaseFinderFeed feed, boolean z16, int i16, al2 al2Var) throws JSONException {
        kotlin.jvm.internal.o.g(feed, "feed");
        MMActivity activity = this.f101370d;
        int i17 = 0;
        boolean booleanExtra = activity.getIntent().getBooleanExtra("is_from_ad", false);
        if (al2Var == null) {
            kotlin.jvm.internal.o.g(activity, "activity");
            al2Var = ((jz) d05.z.f207384a.a(activity).a(jz.class)).J3();
        }
        al2 al2Var2 = al2Var;
        sf2.x1 x1Var = sf2.x1.f355650a;
        MMActivity mMActivity = this.f101370d;
        int i18 = z16 ? 1 : 2;
        if (booleanExtra) {
            i16 = 22;
        }
        x1Var.a(mMActivity, al2Var2, feed, i18, true, i16);
        b32.g gVar = b32.h.f11556a;
        b32.s1 contact = feed.getContact();
        String strO0 = contact != null ? contact.O0() : "";
        if (z16) {
            ht4.e0 e0Var = b32.s1.E2;
            i17 = b32.s1.G2;
        } else {
            ht4.e0 e0Var2 = b32.s1.E2;
        }
        gVar.i(strO0, i17);
    }

    @Override // com.tencent.mm.plugin.finder.feed.l0
    public void V(s65.q3 reason) {
        com.tencent.mm.plugin.finder.feed.r0 r0Var;
        RefreshLoadMoreLayout refreshLoadMoreLayoutL;
        int iNextIndex;
        RefreshLoadMoreLayout refreshLoadMoreLayoutL2;
        DataBuffer<T> dataListJustForAdapter;
        ArrayList dataListJustForAdapter2;
        List dataListJustForAdapter3;
        com.tencent.mm.plugin.finder.feed.r0 r0Var2;
        RecyclerView recyclerView;
        kotlin.jvm.internal.o.g(reason, "reason");
        String str = this.V;
        com.tencent.mm.sdk.platformtools.m2.j(str, "onLoadMoreEnd:", null);
        this.T = true;
        fk2.p1.o(fk2.p1.f230543a, this.f101376m, false, null, false, 0L, false, 60, null);
        if (reason.f352596i && reason.f352593f && (r0Var2 = this.f101373g) != null && (recyclerView = r0Var2.getRecyclerView()) != null) {
            y0(recyclerView);
        }
        boolean z16 = reason.f352593f;
        MMActivity activity = this.f101370d;
        if (z16) {
            kotlin.jvm.internal.o.g(activity, "activity");
            com.tencent.mm.plugin.finder.viewmodel.component.hh hhVar = (com.tencent.mm.plugin.finder.viewmodel.component.hh) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.hh.class);
            com.tencent.mm.plugin.finder.feed.r0 r0Var3 = this.f101373g;
            RecyclerView recyclerView2 = r0Var3 != null ? r0Var3.getRecyclerView() : null;
            hhVar.f126561d = recyclerView2;
            if (recyclerView2 != null) {
                recyclerView2.f(new com.tencent.mm.plugin.finder.viewmodel.component.gh(hhVar));
            }
            BaseFeedLoader baseFeedLoader = this.f101244s;
            hhVar.C3((baseFeedLoader == null || (dataListJustForAdapter3 = baseFeedLoader.getDataListJustForAdapter()) == null) ? null : (sf2.j5) ph5.n0.Y(dataListJustForAdapter3, 1));
            hhVar.B3(false);
        } else if (reason.f352588a == 1 && (r0Var = this.f101373g) != null && (refreshLoadMoreLayoutL = r0Var.l()) != null) {
            refreshLoadMoreLayoutL.post(new vk(this));
        }
        x0();
        if (this.f122334u1) {
            this.f122334u1 = false;
            BaseFeedLoader baseFeedLoader2 = this.f101244s;
            if (baseFeedLoader2 == null || (dataListJustForAdapter2 = baseFeedLoader2.getDataListJustForAdapter()) == null) {
                iNextIndex = -1;
            } else {
                ListIterator listIterator = dataListJustForAdapter2.listIterator(dataListJustForAdapter2.size());
                while (listIterator.hasPrevious()) {
                    sf2.j5 j5Var = (sf2.j5) listIterator.previous();
                    if (j5Var.h() == 15 && (j5Var instanceof sf2.l1) && sf2.l1.L1((sf2.l1) j5Var, null, 1, null)) {
                        iNextIndex = listIterator.nextIndex();
                        break;
                    }
                }
                iNextIndex = -1;
            }
            if (iNextIndex >= 0) {
                BaseFeedLoader baseFeedLoader3 = this.f101244s;
                if (baseFeedLoader3 != null && (dataListJustForAdapter = baseFeedLoader3.getDataListJustForAdapter()) != 0) {
                }
                com.tencent.mm.plugin.finder.feed.r0 r0Var4 = this.f101373g;
                if (r0Var4 != null && (refreshLoadMoreLayoutL2 = r0Var4.l()) != null) {
                    refreshLoadMoreLayoutL2.onItemRangeRemoved(iNextIndex, 1);
                }
                if (activity.getLifecycle().b().a(androidx.lifecycle.n.RESUMED) && j42.e.a()) {
                    int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
                    com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(activity);
                    b4Var.f198353c = activity.getString(R.string.ikb);
                    b4Var.b(R.raw.toast_ok);
                    b4Var.c();
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j(str, "delete placeholder item index=" + iNextIndex, null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.ji, com.tencent.mm.plugin.finder.feed.l0
    public c75.s f() {
        return new ShareRelPresenter$buildItemCoverts$1(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.l0
    public void i(BaseFinderFeed feed, tw4.g4 menu, com.tencent.mm.ui.widget.dialog.i1 sheet, int i16) throws JSONException, Resources.NotFoundException {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(menu, "menu");
        kotlin.jvm.internal.o.g(sheet, "sheet");
        super.i(feed, menu, sheet, i16);
        if (this.U) {
            menu.removeItem(103);
            menu.removeItem(114);
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.l0
    public void k(BaseFinderFeed feed, tw4.g4 menu, com.tencent.mm.ui.widget.dialog.i1 sheet, c75.s0 holder) throws JSONException, Resources.NotFoundException {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(menu, "menu");
        kotlin.jvm.internal.o.g(sheet, "sheet");
        kotlin.jvm.internal.o.g(holder, "holder");
        if (this.f101376m == 1001 && feed.C0() && !md2.j4.f304079a.C(feed)) {
            menu.b(108, R.string.t0, R.raw.icons_outlined_delete);
            MMActivity context = this.f101370d;
            kotlin.jvm.internal.o.g(context, "context");
            if (feed.getFeedObject().isCommentClose() || !com.tencent.mm.plugin.finder.assist.v4.f97129a.a0(context)) {
                menu.g(107, context.getString(R.string.cwf), R.raw.icons_outlined_comment);
            } else {
                menu.g(106, context.getString(R.string.cv4), R.raw.icons_outlined_comment_close);
            }
        }
        super.k(feed, menu, sheet, holder);
        if (this.U) {
            menu.removeItem(305);
            menu.removeItem(ITPEventID.RICH_MEDIA_SYNCHRONIZER_RESET);
            if (feed.C0()) {
                return;
            }
            menu.removeItem(101);
            menu.removeItem(99);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x003e  */
    @Override // com.tencent.mm.plugin.finder.feed.ji
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void n0(com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader r18, com.tencent.mm.plugin.finder.feed.mi r19) throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 350
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.ui.zk.n0(com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.mi):void");
    }

    @Override // com.tencent.mm.plugin.finder.feed.s8, com.tencent.mm.plugin.finder.feed.ji, com.tencent.mm.plugin.finder.feed.l0, gj2.a
    public void onDetach() {
        RefreshLoadMoreLayout refreshLoadMoreLayoutL;
        RecyclerView recyclerView;
        sf2.j5 j5Var;
        FinderObject feedObject;
        zd2 object_extend;
        super.onDetach();
        BaseFeedLoader baseFeedLoader = this.f101244s;
        List dataListJustForAdapter = baseFeedLoader != null ? baseFeedLoader.getDataListJustForAdapter() : null;
        if (dataListJustForAdapter != null && (j5Var = (sf2.j5) ph5.n0.X(dataListJustForAdapter)) != null) {
            BaseFinderFeed baseFinderFeed = j5Var instanceof BaseFinderFeed ? (BaseFinderFeed) j5Var : null;
            if (baseFinderFeed != null) {
                ap.i iVar = (ap.i) bv4.n0.c(ap.i.class);
                long itemId = baseFinderFeed.getItemId();
                iVar.getClass();
                FinderItem finderItemH = cl2.k.f24702a.h(itemId);
                if (finderItemH != null && (feedObject = finderItemH.getFeedObject()) != null && (object_extend = feedObject.getObject_extend()) != null) {
                    object_extend.set(49, null);
                }
            }
        }
        ContactUninterestEventListener contactUninterestEventListener = this.W;
        if (contactUninterestEventListener != null) {
            contactUninterestEventListener.dead();
        }
        dead();
        Iterator it = this.X.iterator();
        while (it.hasNext()) {
            ((IListener) it.next()).dead();
        }
        com.tencent.mm.plugin.finder.feed.r0 r0Var = this.f101373g;
        if (r0Var != null && (refreshLoadMoreLayoutL = r0Var.l()) != null && (recyclerView = refreshLoadMoreLayoutL.getRecyclerView()) != null) {
            recyclerView.U0(this.f122332s1);
        }
        dead();
        dead();
    }

    @Override // com.tencent.mm.plugin.finder.feed.l0
    public void onRefreshEnd(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        com.tencent.mm.sdk.platformtools.m2.j(this.V, "onRefreshEnd:", null);
        this.T = true;
        fk2.p1 p1Var = fk2.p1.f230543a;
        int i16 = this.f101376m;
        MMActivity activity = this.f101370d;
        kotlin.jvm.internal.o.g(activity, "activity");
        fk2.p1.o(p1Var, i16, false, ((jz) d05.z.f207384a.a(activity).a(jz.class)).J3(), false, 0L, false, 56, null);
    }

    @Override // com.tencent.mm.plugin.finder.feed.ji, com.tencent.mm.plugin.finder.feed.l0
    public String s() {
        return this.V;
    }

    /* JADX WARN: Removed duplicated region for block: B:159:0x00a0  */
    @Override // com.tencent.mm.plugin.finder.feed.l0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean v(long r12) {
        /*
            Method dump skipped, instructions count: 424
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.ui.zk.v(long):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x0034  */
    @Override // com.tencent.mm.plugin.finder.feed.l0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void x(com.tencent.mm.plugin.finder.model.BaseFinderFeed r13, int r14) {
        /*
            Method dump skipped, instructions count: 299
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.ui.zk.x(com.tencent.mm.plugin.finder.model.BaseFinderFeed, int):void");
    }

    public final void x0() {
        com.tencent.mm.plugin.finder.feed.r0 r0Var;
        RefreshLoadMoreLayout refreshLoadMoreLayoutL;
        RefreshLoadMoreLayout refreshLoadMoreLayoutL2;
        if (this.f122327l1) {
            return;
        }
        com.tencent.mm.plugin.finder.feed.r0 r0Var2 = this.f101373g;
        boolean z16 = false;
        if (r0Var2 != null && (refreshLoadMoreLayoutL2 = r0Var2.l()) != null && refreshLoadMoreLayoutL2.getEnableLoadMore()) {
            z16 = true;
        }
        if (z16) {
            this.f122327l1 = true;
            int iR = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_SHARE_PREFETCH_LAST_FEED_OUNT_INT_SYNC, 3);
            String str = this.V;
            com.tencent.mm.sdk.platformtools.m2.j(str, "addLoadMorePreload: add load more preload, loadMoreThreshold=" + iR, null);
            if (iR <= 0 || (r0Var = this.f101373g) == null || (refreshLoadMoreLayoutL = r0Var.l()) == null) {
                return;
            }
            refreshLoadMoreLayoutL.getRecyclerView().f(new t42.a8(str, refreshLoadMoreLayoutL, iR));
        }
    }

    public final void y0(RecyclerView recyclerView) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager");
        int iW = ((FinderLinearLayoutManager) layoutManager).w() + 1;
        com.tencent.mm.sdk.platformtools.m2.j(this.V, "[smoothScrollToNextPosition] nextPosition=" + iW, null);
        recyclerView.post(new yk(recyclerView, iW));
    }
}
