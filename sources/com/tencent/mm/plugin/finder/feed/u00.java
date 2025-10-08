package com.tencent.mm.plugin.finder.feed;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.view.MenuItem;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ActivityFeedRemoveEvent;
import com.tencent.mm.autogen.events.MemberStatusEvent;
import com.tencent.mm.plugin.finder.event.recyclerview.FinderRecyclerView;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMActivity;
import com.tencent.thumbplayer.api.TPPlayerMsg;
import com.tencent.thumbplayer.tplayer.plugins.ITPEventID;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.ListIterator;
import org.json.JSONException;
import wq4.td2;

/* loaded from: classes2.dex */
public final class u00 extends ji {
    public IListener A;
    public String B;
    public boolean C;
    public final t00 D;
    public boolean E;
    public float F;
    public final di5.l G;

    /* renamed from: t, reason: collision with root package name */
    public final int f103272t;

    /* renamed from: u, reason: collision with root package name */
    public final int f103273u;

    /* renamed from: v, reason: collision with root package name */
    public final boolean f103274v;

    /* renamed from: w, reason: collision with root package name */
    public final t42.h f103275w;

    /* renamed from: x, reason: collision with root package name */
    public final com.tencent.mm.plugin.finder.feed.model.m0 f103276x;

    /* renamed from: y, reason: collision with root package name */
    public final pp2.i7 f103277y;

    /* renamed from: z, reason: collision with root package name */
    public IListener f103278z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u00(MMActivity context, int i16, int i17, boolean z16, boolean z17) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f103272t = i16;
        this.f103273u = i17;
        this.f103274v = z16;
        this.f103275w = new t42.h();
        this.f103276x = ((com.tencent.mm.plugin.finder.viewmodel.component.a8) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.a8.class)).f125721d;
        this.f103277y = ((p62.b4) ((pp2.h7) d05.z.f207384a.a(context).c(pp2.h7.class))).f324651d;
        this.D = new t00(this, context);
        this.G = new o00(context, this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.l0
    public void L() {
        BaseFeedLoader baseFeedLoader = this.f101244s;
        if (baseFeedLoader != null) {
            BaseFeedLoader.requestLoadMore$default(baseFeedLoader, false, 1, null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.l0
    public void V(s65.q3 reason) {
        ArrayList arrayListE;
        int iNextIndex;
        kotlin.jvm.internal.o.g(reason, "reason");
        r0 r0Var = this.f101373g;
        if (r0Var instanceof g10) {
            kotlin.jvm.internal.o.e(r0Var, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.FinderTopicTimelineUIContract.ViewCallback");
            g10 g10Var = (g10) r0Var;
            l0 l0Var = g10Var.f103031e;
            boolean z16 = l0Var instanceof u00;
            u00 u00Var = z16 ? (u00) l0Var : null;
            boolean z17 = u00Var != null ? u00Var.C : false;
            if (!z17 && reason.f352593f) {
                RecyclerView recyclerView = g10Var.l().getRecyclerView();
                RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager");
                int iW = ((FinderLinearLayoutManager) layoutManager).w() + 1;
                if (iW < g10Var.e().getData().size()) {
                    recyclerView.post(new f10(recyclerView, iW));
                }
            }
            int i16 = g10Var.f100920s;
            if ((i16 == 16 || i16 == 23 || i16 == 24) && !reason.f352593f && (arrayListE = l0Var.e()) != null) {
                ListIterator listIterator = arrayListE.listIterator(arrayListE.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        iNextIndex = -1;
                        break;
                    } else if (((sf2.j5) listIterator.previous()) instanceof BaseFinderFeed) {
                        iNextIndex = listIterator.nextIndex();
                        break;
                    }
                }
                if (iNextIndex != -1) {
                    Object obj = arrayListE.get(iNextIndex);
                    kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.model.BaseFinderFeed");
                    BaseFinderFeed baseFinderFeed = (BaseFinderFeed) obj;
                    if (baseFinderFeed.getFeedObject().isMemberFeed() && baseFinderFeed.getShowMemberScroll()) {
                        baseFinderFeed.E1(false);
                        r0 r0Var2 = l0Var.f101373g;
                        if (r0Var2 != null) {
                            r0Var2.e().notifyItemRangeChanged(iNextIndex, 1, new oh5.l(39, 1));
                        }
                    }
                }
            }
            if (z17) {
                u00 u00Var2 = z16 ? (u00) l0Var : null;
                if (u00Var2 == null) {
                    return;
                }
                u00Var2.C = false;
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public String W1(BaseFinderFeed baseFinderFeed) {
        b32.s1 contact;
        if (this.f103274v) {
            boolean z16 = false;
            if (baseFinderFeed != null && (contact = baseFinderFeed.getContact()) != null && b32.d.f(contact)) {
                z16 = true;
            }
            if (z16) {
                String string = this.f101370d.getString(R.string.mhe);
                kotlin.jvm.internal.o.f(string, "getString(...)");
                return string;
            }
        }
        return "";
    }

    @Override // com.tencent.mm.plugin.finder.feed.l0, com.tencent.mm.plugin.finder.feed.j8
    public boolean b0() {
        return false;
    }

    @Override // com.tencent.mm.plugin.finder.feed.l0
    public void k(BaseFinderFeed feed, tw4.g4 menu, com.tencent.mm.ui.widget.dialog.i1 sheet, c75.s0 holder) throws JSONException, Resources.NotFoundException {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(menu, "menu");
        kotlin.jvm.internal.o.g(sheet, "sheet");
        kotlin.jvm.internal.o.g(holder, "holder");
        int i16 = this.f103273u;
        if (i16 == 7) {
            boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(this.B);
            MMActivity context = this.f101370d;
            if (!zK0 && kotlin.jvm.internal.o.b(this.B, np2.c.e(context))) {
                if (feed.getFeedObject().isPostFinish()) {
                    menu.g(TPPlayerMsg.TP_PLAYER_INFO_LONG0_PREPARE_TIMEOUT, context.getString(R.string.cjf), R.raw.icons_outlined_remove_from_list);
                }
                BaseFeedLoader baseFeedLoader = this.f101244s;
                kotlin.jvm.internal.o.e(baseFeedLoader, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.FinderTopicTimelineUIContract.Loader");
                if (((FinderTopicTimelineUIContract$Loader) baseFeedLoader).f100339z == 1) {
                    this.f103275w.getClass();
                    kotlin.jvm.internal.o.g(context, "context");
                    if (feed.getFeedObject().getStickyTime() > 0) {
                        menu.g(5003, context.getString(R.string.cn6), R.raw.icons_outlined_top_off);
                    } else {
                        menu.g(5002, context.getString(R.string.f49), R.raw.icons_outlined_top);
                    }
                }
            }
        }
        super.k(feed, menu, sheet, holder);
        if (i16 == 16 || i16 == 23 || i16 == 24) {
            menu.removeItem(305);
            menu.removeItem(ITPEventID.RICH_MEDIA_SYNCHRONIZER_RESET);
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.l0
    public void k0() {
        BaseFeedLoader baseFeedLoader = this.f101244s;
        if (baseFeedLoader != null) {
            baseFeedLoader.requestRefresh();
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.l0
    public void n(BaseFinderFeed feed, MenuItem menuItem, int i16, int i17, c75.s0 holder) throws JSONException, Resources.NotFoundException {
        td2 event;
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(menuItem, "menuItem");
        kotlin.jvm.internal.o.g(holder, "holder");
        int itemId = menuItem.getItemId();
        MMActivity context = this.f101370d;
        if (itemId == 101) {
            if (this.f103273u != 7) {
                super.n(feed, menuItem, i16, i17, holder);
            }
            FinderObjectDesc objectDesc = feed.getFeedObject().getFeedObject().getObjectDesc();
            long j16 = (objectDesc == null || (event = objectDesc.getEvent()) == null) ? 0L : event.getLong(0);
            kotlin.jvm.internal.o.g(context, "context");
            String str = String.format("https://weixin110.qq.com/security/readtemplate?t=weixin_report/w_type&scene=%d&topic_id=%s", Arrays.copyOf(new Object[]{68, ah0.v.t(j16)}, 2));
            kotlin.jvm.internal.o.f(str, "format(...)");
            Intent intent = new Intent();
            intent.putExtra("rawUrl", str);
            oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
            fk2.n3.f230498a.c(this.f101370d, "button_complaint", feed.getItemId(), i17);
            return;
        }
        t42.h hVar = this.f103275w;
        switch (itemId) {
            case TPPlayerMsg.TP_PLAYER_INFO_LONG0_PREPARE_TIMEOUT /* 5001 */:
                hVar.getClass();
                kotlin.jvm.internal.o.g(context, "context");
                hVar.f360949h = feed;
                if (hVar.f360948g == null) {
                    com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) context, 1, true);
                    i1Var.q(context.getResources().getString(R.string.cjh), 17, context.getResources().getDimensionPixelSize(R.dimen.f36742ja));
                    i1Var.f198461i = new t42.e(context);
                    i1Var.f198469q = new t42.f(hVar, context);
                    i1Var.f198453d = new t42.g(hVar);
                    hVar.f360948g = i1Var;
                }
                com.tencent.mm.ui.widget.dialog.i1 i1Var2 = hVar.f360948g;
                if (i1Var2 != null && !i1Var2.i()) {
                    i1Var2.u();
                    break;
                }
                break;
            case 5002:
                hVar.a(context, true, feed);
                break;
            case 5003:
                hVar.a(context, false, feed);
                break;
            default:
                super.n(feed, menuItem, i16, i17, holder);
                break;
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.ji
    public void n0(BaseFinderFeedLoader model, mi callback) {
        h42.c cVarO0;
        RecyclerView recyclerView;
        h42.c cVarO02;
        kotlin.jvm.internal.o.g(model, "model");
        kotlin.jvm.internal.o.g(callback, "callback");
        super.n0(model, callback);
        p00 p00Var = new p00(this);
        com.tencent.mm.plugin.finder.feed.model.m0 m0Var = this.f103276x;
        m0Var.v0(this.f103272t, this.f101371e, p00Var);
        MMActivity context = this.f101370d;
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
        if (jzVar != null && (cVarO02 = pp2.k9.O0(jzVar, 0, 1, null)) != null) {
            cVarO02.a(m0Var);
        }
        t42.h hVar = this.f103275w;
        hVar.getClass();
        rg0.j1.d().a(5909, hVar);
        BaseFeedLoader baseFeedLoader = this.f101244s;
        hVar.f360945d = baseFeedLoader instanceof BaseFinderFeedLoader ? (BaseFinderFeedLoader) baseFeedLoader : null;
        pp2.i7 i7Var = this.f103277y;
        q00 q00Var = new q00(this);
        r0 r0Var = this.f101373g;
        ((com.tencent.mm.plugin.finder.feed.model.e4) i7Var).x0(q00Var, r0Var != null ? r0Var.getRecyclerView() : null);
        if (this.f103274v) {
            r0 r0Var2 = this.f101373g;
            if (r0Var2 != null && (recyclerView = r0Var2.getRecyclerView()) != null) {
                recyclerView.f(this.D);
            }
            r0 r0Var3 = this.f101373g;
            RecyclerView recyclerView2 = r0Var3 != null ? r0Var3.getRecyclerView() : null;
            FinderRecyclerView finderRecyclerView = recyclerView2 instanceof FinderRecyclerView ? (FinderRecyclerView) recyclerView2 : null;
            if (finderRecyclerView != null) {
                finderRecyclerView.setInterceptTouchEventListener(this.G);
            }
        }
        if (this.f103273u == 7) {
            hVar.f360946e = context.getIntent().getIntExtra("key_activity_max_top_count", 3);
            this.B = context.getIntent().getStringExtra("key_creator_finder_name");
            final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
            IListener<ActivityFeedRemoveEvent> iListener = new IListener<ActivityFeedRemoveEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.feed.FinderTopicTimelineUIContract$Presenter$onAttach$3
                {
                    this.__eventId = -478908231;
                }

                @Override // com.tencent.mm.sdk.event.IListener
                public boolean callback(IEvent iEvent) {
                    ActivityFeedRemoveEvent event = (ActivityFeedRemoveEvent) iEvent;
                    kotlin.jvm.internal.o.g(event, "event");
                    ah0.v.V(new r00(event, this.f100340d));
                    return false;
                }
            };
            this.f103278z = iListener;
            iListener.alive();
        }
        final com.tencent.mm.app.b0 b0Var2 = com.tencent.mm.app.b0.f50648d;
        IListener<MemberStatusEvent> iListener2 = new IListener<MemberStatusEvent>(b0Var2) { // from class: com.tencent.mm.plugin.finder.feed.FinderTopicTimelineUIContract$Presenter$onAttach$4
            {
                this.__eventId = -616994146;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                MemberStatusEvent event = (MemberStatusEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                dl.sj sjVar = event.f51841g;
                if (!sjVar.f214100a || !ff2.f.f228669a.d(Integer.valueOf(sjVar.f214102c))) {
                    return false;
                }
                ah0.v.V(new s00(this.f100341d, event));
                return false;
            }
        };
        this.A = iListener2;
        iListener2.alive();
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar2 = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
        if (jzVar2 == null || (cVarO0 = pp2.k9.O0(jzVar2, 0, 1, null)) == null) {
            return;
        }
        com.tencent.mm.plugin.finder.feed.model.e4 e4Var = (com.tencent.mm.plugin.finder.feed.model.e4) i7Var;
        e4Var.getClass();
        cVarO0.a(e4Var);
    }

    @Override // com.tencent.mm.plugin.finder.feed.l0
    public boolean o() {
        return false;
    }

    public final void o0() {
        BaseFeedLoader baseFeedLoader = this.f101244s;
        FinderTopicTimelineUIContract$RelativeLoader finderTopicTimelineUIContract$RelativeLoader = baseFeedLoader instanceof FinderTopicTimelineUIContract$RelativeLoader ? (FinderTopicTimelineUIContract$RelativeLoader) baseFeedLoader : null;
        if (finderTopicTimelineUIContract$RelativeLoader == null || !finderTopicTimelineUIContract$RelativeLoader.f100351x) {
            return;
        }
        finderTopicTimelineUIContract$RelativeLoader.f100351x = false;
        BaseFeedLoader.request$default(finderTopicTimelineUIContract$RelativeLoader, new g32.n0(finderTopicTimelineUIContract$RelativeLoader.f100342o, finderTopicTimelineUIContract$RelativeLoader.f100343p, finderTopicTimelineUIContract$RelativeLoader.f100346s, finderTopicTimelineUIContract$RelativeLoader.getLastBuffer(), null, finderTopicTimelineUIContract$RelativeLoader.f100345r, finderTopicTimelineUIContract$RelativeLoader.f100347t, finderTopicTimelineUIContract$RelativeLoader.f100348u, finderTopicTimelineUIContract$RelativeLoader.f100349v, null, finderTopicTimelineUIContract$RelativeLoader.getContextObj(), 0.0f, 0.0f, 0, 0, 19, null, null, finderTopicTimelineUIContract$RelativeLoader.f100344q, 0, null, null, null, null, null, null, null, 133921280, null), null, 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01ca  */
    @Override // com.tencent.mm.plugin.finder.feed.ji, com.tencent.mm.plugin.finder.feed.l0, gj2.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onDetach() {
        /*
            Method dump skipped, instructions count: 536
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.u00.onDetach():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0174  */
    @Override // com.tencent.mm.plugin.finder.feed.l0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onRefreshEnd(s65.q3 r24) {
        /*
            Method dump skipped, instructions count: 590
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.u00.onRefreshEnd(s65.q3):void");
    }
}
