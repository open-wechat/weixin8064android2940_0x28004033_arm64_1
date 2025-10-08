package com.tencent.mm.plugin.finder.presenter.contract;

import ah0.v;
import android.content.Intent;
import android.content.res.Resources;
import android.view.MenuItem;
import android.view.View;
import androidx.lifecycle.c1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import androidx.recyclerview.widget.v2;
import ap.i;
import b32.s1;
import bv4.n0;
import c65.b;
import c75.s;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.a6;
import com.tencent.mm.plugin.finder.assist.k2;
import com.tencent.mm.plugin.finder.assist.r7;
import com.tencent.mm.plugin.finder.assist.v4;
import com.tencent.mm.plugin.finder.convert.ag;
import com.tencent.mm.plugin.finder.convert.ee;
import com.tencent.mm.plugin.finder.convert.l2;
import com.tencent.mm.plugin.finder.event.recyclerview.FinderRecyclerView;
import com.tencent.mm.plugin.finder.feed.j8;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.FinderInteractionSearchFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.FinderLikedFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.e4;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.q0;
import com.tencent.mm.plugin.finder.feed.model.m0;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.presenter.contract.FinderLikedFeedContract;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.ui.i6;
import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.plugin.finder.view.FinderExposeChangedEventListener;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderBulletUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderSpeedControlUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.a8;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.finder.viewmodel.component.n2;
import com.tencent.mm.plugin.finder.viewmodel.component.pg;
import com.tencent.mm.plugin.finder.viewmodel.component.y7;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.forward.m;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.widget.dialog.i1;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import d05.z;
import dl2.c0;
import e65.u;
import fk2.f3;
import fk2.n3;
import fk2.p5;
import gj2.a;
import h42.d;
import ht4.e0;
import j42.k;
import j42.r;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.regex.Pattern;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import md2.j4;
import oh5.g;
import oh5.h;
import oh5.l;
import oh5.n;
import org.json.JSONException;
import p62.b4;
import pp2.h7;
import pp2.i7;
import pp2.k4;
import pp2.k9;
import pp2.qa;
import pp2.xa;
import qo4.w1;
import r90.p4;
import rd5.t0;
import s65.o3;
import s65.q3;
import sf2.j5;
import sf2.v0;
import sf2.x1;
import tw4.g4;
import tw4.h4;
import tw4.o4;
import tw4.r4;
import tw4.s4;
import tw4.t4;
import tw4.u7;
import we2.u0;
import wk5.i0;
import wq4.al2;
import wq4.jp1;
import wq4.mu0;
import wq4.ns0;
import wq4.ud2;
import wq4.w92;
import wq4.zd2;
import xm2.j7;
import xm2.n9;
import xm2.o9;
import y42.l0;
import y42.t2;
import yc2.u1;
import yc2.w;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/presenter/contract/FinderLikedFeedContract;", "", "()V", "LikedTimelinePresenter", "LikedTimelineViewCallback", "plugin-finder_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class FinderLikedFeedContract {

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\b\u0012\u0004\u0012\u00020\u00050\u0004\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/finder/presenter/contract/FinderLikedFeedContract$LikedTimelinePresenter;", "Lgj2/a;", "Lcom/tencent/mm/plugin/finder/presenter/contract/FinderLikedFeedContract$LikedTimelineViewCallback;", "Lcom/tencent/mm/plugin/finder/feed/j8;", "Lc65/b;", "Lc65/a;", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
    public static final class LikedTimelinePresenter implements a, j8, b {

        /* renamed from: d */
        public final MMActivity f115726d;

        /* renamed from: e */
        public final CopyOnWriteArraySet f115727e;

        /* renamed from: f */
        public final w1 f115728f;

        /* renamed from: g */
        public final BaseFinderFeedLoader f115729g;

        /* renamed from: h */
        public final g f115730h;

        /* renamed from: i */
        public d f115731i;

        /* renamed from: m */
        public final m0 f115732m;

        /* renamed from: n */
        public final i7 f115733n;

        /* renamed from: o */
        public final String f115734o;

        /* renamed from: p */
        public LikedTimelineViewCallback f115735p;

        /* renamed from: q */
        public final j7 f115736q;

        /* renamed from: r */
        public final FinderLikedFeedContract$LikedTimelinePresenter$feedExposeInfoChangeListener$1 f115737r;

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r12v8, types: [com.tencent.mm.plugin.finder.presenter.contract.FinderLikedFeedContract$LikedTimelinePresenter$feedExposeInfoChangeListener$1] */
        public LikedTimelinePresenter(MMActivity context, String query, String requestId, LinkedList tags) {
            FinderInteractionSearchFeedLoader finderInteractionSearchFeedLoader;
            o.g(context, "context");
            o.g(query, "query");
            o.g(requestId, "requestId");
            o.g(tags, "tags");
            this.f115726d = context;
            this.f115727e = new CopyOnWriteArraySet();
            ((m) ((w1) n0.c(w1.class))).getClass();
            this.f115728f = new m();
            z zVar = z.f207384a;
            al2 al2VarJ3 = ((jz) zVar.a(context).a(jz.class)).J3();
            if (x8.K0(query) && x8.L0(tags)) {
                final FinderLikedFeedLoader finderLikedFeedLoader = new FinderLikedFeedLoader(true, com.tencent.mm.plugin.finder.feed.model.internal.m0.f102165s, al2VarJ3);
                Intent intent = context.getIntent();
                o.f(intent, "getIntent(...)");
                finderLikedFeedLoader.initFromCache(intent);
                finderLikedFeedLoader.setInitDone(new q0() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderLikedFeedContract$LikedTimelinePresenter$createFeedLoader$1$1
                    @Override // com.tencent.mm.plugin.finder.feed.model.internal.q0
                    public void call(int i16) {
                        RecyclerView.LayoutManager layoutManager;
                        FinderLikedFeedContract.LikedTimelineViewCallback likedTimelineViewCallback = this.f115738a.f115735p;
                        if (likedTimelineViewCallback == null || (layoutManager = likedTimelineViewCallback.getRecyclerView().getLayoutManager()) == null) {
                            return;
                        }
                        FinderLinearLayoutManager finderLinearLayoutManager = (FinderLinearLayoutManager) layoutManager;
                        int initPos = finderLikedFeedLoader.getInitPos();
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = c.f279565a;
                        arrayList.add(0);
                        arrayList.add(Integer.valueOf(initPos));
                        Collections.reverse(arrayList);
                        ie0.a.d(finderLinearLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/finder/presenter/contract/FinderLikedFeedContract$LikedTimelinePresenter$createFeedLoader$1$1", "call", "(I)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
                        finderLinearLayoutManager.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
                        ie0.a.f(finderLinearLayoutManager, "com/tencent/mm/plugin/finder/presenter/contract/FinderLikedFeedContract$LikedTimelinePresenter$createFeedLoader$1$1", "call", "(I)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
                    }
                });
                finderLikedFeedLoader.f101617g = new FinderLikedFeedContract$LikedTimelinePresenter$createFeedLoader$1$2(this);
                finderInteractionSearchFeedLoader = finderLikedFeedLoader;
            } else {
                final FinderInteractionSearchFeedLoader finderInteractionSearchFeedLoader2 = new FinderInteractionSearchFeedLoader(al2VarJ3, true, query, requestId, tags, 1);
                Intent intent2 = context.getIntent();
                o.f(intent2, "getIntent(...)");
                finderInteractionSearchFeedLoader2.initFromCache(intent2);
                finderInteractionSearchFeedLoader2.setInitDone(new q0() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderLikedFeedContract$LikedTimelinePresenter$createFeedLoader$2$1
                    @Override // com.tencent.mm.plugin.finder.feed.model.internal.q0
                    public void call(int i16) {
                        RecyclerView.LayoutManager layoutManager;
                        FinderLikedFeedContract.LikedTimelinePresenter likedTimelinePresenter = this.f115741a;
                        FinderLikedFeedContract.LikedTimelineViewCallback likedTimelineViewCallback = likedTimelinePresenter.f115735p;
                        if (likedTimelineViewCallback != null && (layoutManager = likedTimelineViewCallback.getRecyclerView().getLayoutManager()) != null) {
                            FinderLinearLayoutManager finderLinearLayoutManager = (FinderLinearLayoutManager) layoutManager;
                            int initPos = finderInteractionSearchFeedLoader2.getInitPos();
                            ArrayList arrayList = new ArrayList();
                            ThreadLocal threadLocal = c.f279565a;
                            arrayList.add(0);
                            arrayList.add(Integer.valueOf(initPos));
                            Collections.reverse(arrayList);
                            ie0.a.d(finderLinearLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/finder/presenter/contract/FinderLikedFeedContract$LikedTimelinePresenter$createFeedLoader$2$1", "call", "(I)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
                            finderLinearLayoutManager.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
                            ie0.a.f(finderLinearLayoutManager, "com/tencent/mm/plugin/finder/presenter/contract/FinderLikedFeedContract$LikedTimelinePresenter$createFeedLoader$2$1", "call", "(I)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
                        }
                        FinderLikedFeedContract.LikedTimelineViewCallback likedTimelineViewCallback2 = likedTimelinePresenter.f115735p;
                        if (likedTimelineViewCallback2 != null) {
                            RecyclerView recyclerView = likedTimelineViewCallback2.getRecyclerView();
                            MMActivity activity = likedTimelinePresenter.f115726d;
                            o.g(activity, "activity");
                            ((pg) z.f207384a.a(activity).a(pg.class)).D3(recyclerView);
                        }
                    }
                });
                finderInteractionSearchFeedLoader2.f101607i = new FinderLikedFeedContract$LikedTimelinePresenter$createFeedLoader$2$2(this);
                finderInteractionSearchFeedLoader = finderInteractionSearchFeedLoader2;
            }
            this.f115729g = finderInteractionSearchFeedLoader;
            this.f115730h = h.a(FinderLikedFeedContract$LikedTimelinePresenter$mediaBannerViewPool$2.f115780d);
            this.f115732m = ((a8) zVar.a(context).a(a8.class)).f125721d;
            this.f115733n = ((b4) ((h7) zVar.a(context).c(h7.class))).f324651d;
            this.f115734o = "Finder.FinderLikedFeedContract.LikedTimelinePresenter";
            this.f115736q = new j7(0, 1, null);
            this.f115737r = new FinderExposeChangedEventListener() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderLikedFeedContract$LikedTimelinePresenter$feedExposeInfoChangeListener$1

                /* renamed from: d, reason: collision with root package name */
                public final String f115744d;

                {
                    this.f115744d = this.f115745e.f115734o;
                }

                @Override // com.tencent.mm.plugin.finder.view.FinderExposeChangedEventListener
                public FinderItem d(long j16) {
                    FinderLikedFeedContract.LikedTimelinePresenter likedTimelinePresenter = this.f115745e;
                    FinderLikedFeedContract.LikedTimelineViewCallback likedTimelineViewCallback = likedTimelinePresenter.f115735p;
                    if (likedTimelineViewCallback == null) {
                        return null;
                    }
                    c2 adapter = likedTimelineViewCallback.getRecyclerView().getAdapter();
                    o.e(adapter, "null cannot be cast to non-null type com.tencent.mm.view.recyclerview.RecyclerViewAdapterEx<@[FlexibleNullability] androidx.recyclerview.widget.RecyclerView.ViewHolder?>");
                    h3 h3VarV = c75.n0.V((c75.n0) adapter, j16, false, 2, null);
                    if (h3VarV == null) {
                        return null;
                    }
                    j5 j5Var = (j5) likedTimelinePresenter.f115729g.safeGet(h3VarV.getAdapterPosition());
                    if (j5Var instanceof BaseFinderFeed) {
                        return ((BaseFinderFeed) j5Var).getFeedObject();
                    }
                    return null;
                }

                @Override // com.tencent.mm.plugin.finder.view.FinderExposeChangedEventListener
                /* renamed from: e, reason: from getter */
                public String getF115744d() {
                    return this.f115744d;
                }

                @Override // com.tencent.mm.plugin.finder.view.FinderExposeChangedEventListener
                public void f(long j16, ud2 ud2Var) {
                    FinderLikedFeedContract.LikedTimelineViewCallback likedTimelineViewCallback = this.f115745e.f115735p;
                    if (likedTimelineViewCallback != null) {
                        RecyclerView recyclerView = likedTimelineViewCallback.getRecyclerView();
                        c2 adapter = recyclerView.getAdapter();
                        o.e(adapter, "null cannot be cast to non-null type com.tencent.mm.view.recyclerview.RecyclerViewAdapterEx<@[FlexibleNullability] androidx.recyclerview.widget.RecyclerView.ViewHolder?>");
                        h3 h3VarV = c75.n0.V((c75.n0) adapter, j16, false, 2, null);
                        if (h3VarV != null) {
                            int adapterPosition = h3VarV.getAdapterPosition();
                            c2 adapter2 = recyclerView.getAdapter();
                            if (adapter2 != null) {
                                adapter2.notifyItemChanged(adapterPosition, new l(1, ud2Var));
                            }
                        }
                    }
                }
            };
        }

        @Override // com.tencent.mm.plugin.finder.feed.j8
        /* renamed from: F1, reason: from getter */
        public j7 getF115736q() {
            return this.f115736q;
        }

        @Override // com.tencent.mm.plugin.finder.feed.j8
        public s4 F2(final i1 bottomSheet, BaseFinderFeed feed, int i16, s0 holder) {
            o.g(bottomSheet, "bottomSheet");
            o.g(feed, "feed");
            o.g(holder, "holder");
            return new s4() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderLikedFeedContract$LikedTimelinePresenter$getMoreMenuItemLongSelectedListener$1
                @Override // tw4.s4
                public final void a(MenuItem menuItem, int i17) {
                    FinderLikedFeedContract.LikedTimelinePresenter likedTimelinePresenter = this.f115761a;
                    w1 w1Var = likedTimelinePresenter.f115728f;
                    o.e(menuItem, "null cannot be cast to non-null type com.tencent.mm.ui.base.MMMenuItem");
                    boolean zIa = ((m) w1Var).Ia(bottomSheet, (h4) menuItem);
                    m2.j(likedTimelinePresenter.f115734o, "getMoreMenuItemLongSelectedListener :" + zIa, null);
                }
            };
        }

        @Override // com.tencent.mm.plugin.finder.feed.j8
        public o4 N3(final BaseFinderFeed feed, final i1 sheet, s0 holder) {
            o.g(feed, "feed");
            o.g(sheet, "sheet");
            o.g(holder, "holder");
            return new o4() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderLikedFeedContract$LikedTimelinePresenter$getCreateSecondMoreMenuListener$1
                @Override // tw4.o4
                public final void onCreateMMMenu(g4 g4Var) throws JSONException, Resources.NotFoundException {
                    String string;
                    FinderObject feedObject;
                    BaseFinderFeed baseFinderFeed = feed;
                    boolean zIsNativeDramaFeedLock = baseFinderFeed.getFeedObject().isNativeDramaFeedLock();
                    v4 v4Var = v4.f97129a;
                    FinderLikedFeedContract.LikedTimelinePresenter likedTimelinePresenter = this;
                    if (zIsNativeDramaFeedLock) {
                        MMActivity mMActivity = likedTimelinePresenter.f115726d;
                        o.d(g4Var);
                        v4Var.y(mMActivity, g4Var, baseFinderFeed);
                        return;
                    }
                    MMActivity mMActivity2 = likedTimelinePresenter.f115726d;
                    o.d(g4Var);
                    v4Var.j(mMActivity2, g4Var, baseFinderFeed);
                    MMActivity mMActivity3 = likedTimelinePresenter.f115726d;
                    v4Var.r(mMActivity3, g4Var, baseFinderFeed);
                    v4Var.o(mMActivity3, g4Var, baseFinderFeed);
                    s1 contact = baseFinderFeed.getContact();
                    if (i0.o(contact != null ? contact.field_username : null, np2.c.e(mMActivity3), false, 2, null)) {
                        v4Var.s(mMActivity3, g4Var, baseFinderFeed);
                        v4Var.g(mMActivity3, g4Var, baseFinderFeed);
                    }
                    FinderItem feedObject2 = baseFinderFeed.getFeedObject();
                    if (!((feedObject2 == null || (feedObject = feedObject2.getFeedObject()) == null) ? false : j42.i0.q(feedObject))) {
                        FinderLikedFeedContract.LikedTimelineViewCallback likedTimelineViewCallback = likedTimelinePresenter.f115735p;
                        if (likedTimelineViewCallback != null) {
                            string = FinderSpeedControlUIC.B.b(likedTimelineViewCallback.getRecyclerView());
                        } else {
                            string = mMActivity3.getString(R.string.gue);
                            o.f(string, "getString(...)");
                        }
                        g4Var.g(116, string, R.raw.icons_outlined_play_control_2);
                    }
                    s1 contact2 = baseFinderFeed.getContact();
                    if (!i0.o(contact2 != null ? contact2.field_username : null, np2.c.e(mMActivity3), false, 2, null)) {
                        g4Var.g(101, mMActivity3.getString(R.string.gys), R.raw.icons_outlined_report_problem);
                    }
                    v4Var.l(mMActivity3, g4Var, baseFinderFeed);
                    v4Var.x(likedTimelinePresenter.f115726d, feed, g4Var, sheet, 200);
                    v4Var.c(mMActivity3, g4Var, baseFinderFeed);
                    v4Var.z(mMActivity3, baseFinderFeed, g4Var);
                    v4Var.b(mMActivity3, baseFinderFeed, g4Var);
                    v4Var.q(mMActivity3, baseFinderFeed, g4Var);
                    v4Var.n(mMActivity3, baseFinderFeed, g4Var);
                    v4Var.e(mMActivity3, baseFinderFeed, g4Var);
                    v4Var.i(mMActivity3, baseFinderFeed, g4Var);
                    n3.f230498a.b(g4Var);
                }
            };
        }

        @Override // com.tencent.mm.plugin.finder.feed.j8
        public void S0(BaseFinderFeed feed, boolean z16, int i16, al2 al2Var) throws JSONException {
            int i17;
            o.g(feed, "feed");
            if (al2Var == null) {
                MMActivity activity = this.f115726d;
                o.g(activity, "activity");
                al2Var = ((jz) z.f207384a.a(activity).a(jz.class)).J3();
            }
            x1.f355650a.a(this.f115726d, al2Var, feed, z16 ? 1 : 2, (16 & 16) != 0 ? false : false, (16 & 32) != 0 ? 0 : i16);
            b32.g gVar = b32.h.f11556a;
            s1 contact = feed.getContact();
            String strO0 = contact != null ? contact.O0() : "";
            if (z16) {
                e0 e0Var = s1.E2;
                i17 = s1.G2;
            } else {
                e0 e0Var2 = s1.E2;
                i17 = 0;
            }
            gVar.i(strO0, i17);
        }

        @Override // com.tencent.mm.plugin.finder.feed.j8
        public o4 Y(BaseFinderFeed feed, i1 sheet) {
            o.g(feed, "feed");
            o.g(sheet, "sheet");
            return new o4() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderLikedFeedContract$LikedTimelinePresenter$getCreateSimpleMoreMenuListener$1
                @Override // tw4.o4
                public final void onCreateMMMenu(g4 g4Var) {
                }
            };
        }

        @Override // com.tencent.mm.plugin.finder.feed.j8
        /* renamed from: Z1 */
        public v2 getD() {
            return (v2) ((n) this.f115730h).getValue();
        }

        @Override // com.tencent.mm.plugin.finder.feed.j8
        public boolean b0() {
            return false;
        }

        /* JADX WARN: Removed duplicated region for block: B:70:0x00ff  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void c(com.tencent.mm.plugin.finder.presenter.contract.FinderLikedFeedContract.LikedTimelineViewCallback r14) {
            /*
                Method dump skipped, instructions count: 301
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.presenter.contract.FinderLikedFeedContract.LikedTimelinePresenter.c(com.tencent.mm.plugin.finder.presenter.contract.FinderLikedFeedContract$LikedTimelineViewCallback):void");
        }

        @Override // com.tencent.mm.plugin.finder.feed.j8
        public com.tencent.mm.plugin.finder.view.s4 c2() {
            MMActivity activity = this.f115726d;
            o.g(activity, "activity");
            return ((y7) z.f207384a.a(activity).a(y7.class)).C3();
        }

        @Override // com.tencent.mm.plugin.finder.feed.j8
        public void f5(BaseFinderFeed feed, boolean z16, boolean z17, int i16, boolean z18) {
            o.g(feed, "feed");
            MMActivity activity = this.f115726d;
            o.g(activity, "activity");
            sf2.c2.f355287a.b(((jz) z.f207384a.a(activity).a(jz.class)).J3(), i16, feed.getFeedObject(), z16, z17, 2, feed.getShowLikeTips(), z18, r.f(feed.getContact()));
        }

        @Override // com.tencent.mm.plugin.finder.feed.j8
        public void g3(FinderItem feed, boolean z16, s0 s0Var, int i16) {
            o.g(feed, "feed");
            v0.d(v0.f355628a, this.f115726d, feed, z16, 2, i16, null, 32, null);
        }

        @Override // com.tencent.mm.plugin.finder.feed.j8
        /* renamed from: getActivity, reason: from getter */
        public MMActivity getF115726d() {
            return this.f115726d;
        }

        @Override // com.tencent.mm.plugin.finder.feed.j8
        public t4 j4(final BaseFinderFeed feed, final int i16, final s0 holder, final di5.a aVar) {
            o.g(feed, "feed");
            o.g(holder, "holder");
            return new t4() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderLikedFeedContract$LikedTimelinePresenter$getMoreMenuItemSelectedListener$1
                @Override // tw4.t4
                public void onMMMenuItemSelected(MenuItem menuItem, int i17) throws JSONException {
                    o9 videoView;
                    String string;
                    mu0 mu0Var;
                    FinderJumpInfo finderJumpInfo;
                    o.g(menuItem, "menuItem");
                    di5.a aVar2 = aVar;
                    if (aVar2 != null) {
                        aVar2.invoke();
                    }
                    int itemId = menuItem.getItemId();
                    dl2.l lVar = dl2.l.f214847a;
                    BaseFinderFeed feed2 = feed;
                    final FinderLikedFeedContract.LikedTimelinePresenter likedTimelinePresenter = this;
                    if (itemId == 106) {
                        lVar.b(likedTimelinePresenter.f115726d, feed2, false, new xa() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderLikedFeedContract$LikedTimelinePresenter$getMoreMenuItemSelectedListener$1$onMMMenuItemSelected$3
                            @Override // pp2.xa
                            public void i5(Object obj, ns0 ret) {
                                w92 req = (w92) obj;
                                o.g(req, "req");
                                o.g(ret, "ret");
                                if (ret.getInteger(1) == 0) {
                                    u7.makeText(a3.f181960a, R.string.cv6, 0).show();
                                    return;
                                }
                                u7.makeText(a3.f181960a, R.string.cv5, 0).show();
                                m2.j(likedTimelinePresenter.f115734o, "finder_feed_close_comment_ok " + ret.getInteger(1), null);
                            }
                        });
                    }
                    if (itemId == 107) {
                        lVar.b(likedTimelinePresenter.f115726d, feed2, true, new xa() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderLikedFeedContract$LikedTimelinePresenter$getMoreMenuItemSelectedListener$1$onMMMenuItemSelected$2
                            @Override // pp2.xa
                            public void i5(Object obj, ns0 ret) {
                                w92 req = (w92) obj;
                                o.g(req, "req");
                                o.g(ret, "ret");
                                if (ret.getInteger(1) == 0) {
                                    u7.makeText(a3.f181960a, R.string.cwh, 0).show();
                                    return;
                                }
                                u7.makeText(a3.f181960a, R.string.cwg, 0).show();
                                m2.j(likedTimelinePresenter.f115734o, "finder_feed_open_comment_no_ok " + ret.getInteger(1), null);
                            }
                        });
                        return;
                    }
                    v4 v4Var = v4.f97129a;
                    if (itemId == 109) {
                        v4.S(v4Var, likedTimelinePresenter.f115726d, feed, holder, i16, 0, 16, null);
                        return;
                    }
                    n3 n3Var = n3.f230498a;
                    s0 s0Var = holder;
                    if (itemId == 116) {
                        if (likedTimelinePresenter.f115735p != null) {
                            ArrayList arrayList = new ArrayList();
                            View viewN = s0Var.n(R.id.ee3);
                            if (viewN != null) {
                                arrayList.add(viewN);
                            }
                            FinderVideoLayout finderVideoLayout = (FinderVideoLayout) s0Var.n(R.id.e_k);
                            k4 videoView2 = finderVideoLayout != null ? finderVideoLayout.getVideoView() : null;
                            FinderThumbPlayerProxy finderThumbPlayerProxy = videoView2 instanceof FinderThumbPlayerProxy ? (FinderThumbPlayerProxy) videoView2 : null;
                            if (finderThumbPlayerProxy != null) {
                                MMActivity activity = likedTimelinePresenter.f115726d;
                                o.g(activity, "activity");
                                c1 c1VarA = z.f207384a.a(activity).a(FinderSpeedControlUIC.class);
                                o.f(c1VarA, "get(...)");
                                FinderSpeedControlUIC.P3((FinderSpeedControlUIC) c1VarA, s0Var, arrayList, finderThumbPlayerProxy, 0, false, null, 56, null);
                            }
                        }
                        n3Var.c(likedTimelinePresenter.f115726d, "button_speedplay", feed2.getItemId(), i16);
                        return;
                    }
                    if (itemId == 120) {
                        MMActivity activity2 = likedTimelinePresenter.f115726d;
                        o.g(activity2, "activity");
                        o.g(feed2, "feed");
                        p4 p4Var = (p4) n0.c(p4.class);
                        byte[] byteArray = feed2.getFeedObject().getFeedObject().toByteArray();
                        ((q90.t4) p4Var).getClass();
                        SnsMethodCalculate.markStartTimeMs("enterSnsCoverFinderPreviewUI", "com.tencent.mm.feature.sns.SnsFeatureService");
                        if (byteArray == null) {
                            SnsMethodCalculate.markEndTimeMs("enterSnsCoverFinderPreviewUI", "com.tencent.mm.feature.sns.SnsFeatureService");
                            return;
                        } else {
                            z04.a.f440986a.a(activity2, 2, byteArray, 0, 9);
                            SnsMethodCalculate.markEndTimeMs("enterSnsCoverFinderPreviewUI", "com.tencent.mm.feature.sns.SnsFeatureService");
                            return;
                        }
                    }
                    if (itemId == 213) {
                        k2 k2Var = k2.f96832a;
                        k2Var.a(feed2.getFeedObject());
                        k2Var.b(likedTimelinePresenter.f115726d);
                        return;
                    }
                    if (itemId == 305) {
                        v4Var.K(holder, true, feed, i16, likedTimelinePresenter.f115729g.getDataListJustForAdapter());
                        return;
                    }
                    if (itemId == 306) {
                        v4Var.K(holder, false, feed, i16, likedTimelinePresenter.f115729g.getDataListJustForAdapter());
                        return;
                    }
                    if (itemId == 307) {
                        MMActivity activity3 = likedTimelinePresenter.f115726d;
                        o.g(activity3, "activity");
                        c1 c1VarA2 = z.f207384a.a(activity3).a(n2.class);
                        o.f(c1VarA2, "get(...)");
                        ((n2) c1VarA2).D3(s0Var, false);
                        n3Var.c(likedTimelinePresenter.f115726d, "button_minimize", feed2.getItemId(), i16);
                        return;
                    }
                    if (itemId == 308) {
                        v4Var.H(likedTimelinePresenter.f115726d, feed2);
                        return;
                    }
                    if (itemId == 309) {
                        FinderVideoLayout finderVideoLayout2 = (FinderVideoLayout) s0Var.n(R.id.e_k);
                        u0.f391426a.a(likedTimelinePresenter.f115734o, "", likedTimelinePresenter.f115726d, feed, true, true, (finderVideoLayout2 == null || (videoView = finderVideoLayout2.getVideoView()) == null) ? 0.0f : videoView.getCurrentPlayMs() / videoView.getVideoDurationMs());
                        return;
                    }
                    r7 r7Var = r7.f97042a;
                    if (itemId == 113) {
                        r7.I(r7Var, likedTimelinePresenter.f115726d, feed, null, 0, 12, null);
                        n3Var.c(likedTimelinePresenter.f115726d, "textstatus_in_menu", feed2.getItemId(), i16);
                        return;
                    }
                    if (itemId == 114) {
                        FinderFullSeekBarLayout finderFullSeekBarLayout = (FinderFullSeekBarLayout) s0Var.n(R.id.ghd);
                        o.d(finderFullSeekBarLayout);
                        n9.j(finderFullSeekBarLayout, null, false, 3, null);
                        a6.f96519a.d(likedTimelinePresenter.f115726d, feed, 2L, (24 & 8) != 0, (24 & 16) != 0 ? "" : null, (24 & 32) != 0 ? "" : null, (24 & 64) != 0 ? 0 : 0, (24 & 128) != 0 ? null : holder, new FinderLikedFeedContract$LikedTimelinePresenter$getMoreMenuItemSelectedListener$1$onMMMenuItemSelected$5(finderFullSeekBarLayout, likedTimelinePresenter));
                        n3Var.c(likedTimelinePresenter.f115726d, "button_set_bell", feed2.getItemId(), i16);
                        return;
                    }
                    if (itemId == 200) {
                        v4Var.W(feed2, likedTimelinePresenter.f115726d, c0.f214813a.f(feed2.getFeedObject().getFromAppId()));
                        return;
                    }
                    if (itemId == 201) {
                        v4Var.f0(likedTimelinePresenter.f115726d, feed2);
                        return;
                    }
                    if (itemId == 215) {
                        v4Var.c0(likedTimelinePresenter.f115726d, feed2);
                        return;
                    }
                    if (itemId == 216) {
                        MMActivity context = likedTimelinePresenter.f115726d;
                        o.g(context, "context");
                        o.g(feed2, "feed");
                        zd2 object_extend = feed2.getFeedObject().getFeedObject().getObject_extend();
                        if (object_extend == null || (string = object_extend.getString(46)) == null) {
                            return;
                        }
                        Intent intent = new Intent();
                        intent.putExtra("rawUrl", string);
                        oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
                        return;
                    }
                    if (itemId == 218) {
                        v4Var.e0(likedTimelinePresenter.f115726d, feed2);
                        return;
                    }
                    if (itemId == 219) {
                        v4.b0(v4Var, likedTimelinePresenter.f115726d, feed, null, 4, null);
                        return;
                    }
                    if (itemId == 301 || itemId == 302) {
                        MMActivity activity4 = likedTimelinePresenter.f115726d;
                        o.g(activity4, "activity");
                        c1 c1VarA3 = z.f207384a.a(activity4).a(FinderBulletUIC.class);
                        o.f(c1VarA3, "get(...)");
                        FinderBulletUIC.D3((FinderBulletUIC) c1VarA3, holder, false, true, false, 8, null);
                        return;
                    }
                    if (itemId == 312) {
                        v4Var.L(likedTimelinePresenter.f115726d, s0Var, feed2, likedTimelinePresenter.f115736q);
                        return;
                    }
                    if (itemId == 313) {
                        v4Var.J(likedTimelinePresenter.f115726d, feed2, s0Var, menuItem);
                        return;
                    }
                    switch (itemId) {
                        case 101:
                            boolean zC = j4.f304079a.C(feed2);
                            c52.b bVar = c52.b.f19625a;
                            if (zC) {
                                jp1 liveInfo = feed2.getFeedObject().getLiveInfo();
                                if (liveInfo != null) {
                                    long j16 = liveInfo.getLong(0);
                                    MMActivity activity5 = likedTimelinePresenter.f115726d;
                                    o.g(activity5, "activity");
                                    bVar.g(activity5, ((jz) z.f207384a.a(activity5).a(jz.class)).J3(), j16, feed2.getFeedObject().getUserName(), (112 & 16) != 0 ? null : null, (112 & 32) != 0 ? 62 : 0, (112 & 64) != 0 ? null : null);
                                }
                            } else {
                                c52.b.c(bVar, likedTimelinePresenter.f115726d, feed, 0L, 0, 12, null);
                            }
                            n3Var.c(likedTimelinePresenter.f115726d, "button_complaint", feed2.getItemId(), i16);
                            break;
                        case 102:
                            FinderLikedFeedContract.LikedTimelineViewCallback likedTimelineViewCallback = likedTimelinePresenter.f115735p;
                            o.d(likedTimelineViewCallback);
                            r7.D(r7Var, likedTimelineViewCallback.f115786f, feed2.getFeedObject(), null, 3, null, 20, null);
                            break;
                        case 103:
                            FinderLikedFeedContract.LikedTimelineViewCallback likedTimelineViewCallback2 = likedTimelinePresenter.f115735p;
                            o.d(likedTimelineViewCallback2);
                            r7.G(r7Var, likedTimelineViewCallback2.f115786f, feed, null, 0, 0, 28, null);
                            n3Var.c(likedTimelinePresenter.f115726d, "button_forward_friendcircle", feed2.getItemId(), i16);
                            break;
                        case 104:
                            v0 v0Var = v0.f355628a;
                            BaseFinderFeed baseFinderFeed = feed;
                            FinderLikedFeedContract.LikedTimelineViewCallback likedTimelineViewCallback3 = likedTimelinePresenter.f115735p;
                            o.d(likedTimelineViewCallback3);
                            v0.b(v0Var, baseFinderFeed, likedTimelineViewCallback3.f115786f, null, null, 12, null);
                            bv4.m mVarC = n0.c(f3.class);
                            o.f(mVarC, "getService(...)");
                            f3.og((f3) mVarC, likedTimelinePresenter.f115726d, true, feed2.getItemId(), false, 8, null);
                            break;
                        default:
                            int i18 = i16;
                            switch (itemId) {
                                case 207:
                                    v4Var.d0(likedTimelinePresenter.f115726d, feed2, i18);
                                    break;
                                case 208:
                                    FinderLikedFeedContract.LikedTimelineViewCallback likedTimelineViewCallback4 = likedTimelinePresenter.f115735p;
                                    o.d(likedTimelineViewCallback4);
                                    r7Var.J(likedTimelineViewCallback4.f115786f, feed2.getFeedObject());
                                    break;
                                case 209:
                                    MMActivity context2 = likedTimelinePresenter.f115726d;
                                    o.g(context2, "context");
                                    o.g(feed2, "feed");
                                    zd2 object_extend2 = feed2.getFeedObject().getFeedObject().getObject_extend();
                                    if (object_extend2 != null && (mu0Var = (mu0) object_extend2.getCustom(11)) != null && (finderJumpInfo = (FinderJumpInfo) mu0Var.getCustom(0)) != null) {
                                        t2.g(t2.f429717a, context2, new l0(finderJumpInfo), 0, null, 12, null);
                                        break;
                                    }
                                    break;
                                case 210:
                                    v4Var.h0(likedTimelinePresenter.f115726d, feed2, s0Var);
                                    break;
                                default:
                                    ((m) likedTimelinePresenter.f115728f).Fa((h4) menuItem, new FinderLikedFeedContract$LikedTimelinePresenter$getMoreMenuItemSelectedListener$1$onMMMenuItemSelected$6(likedTimelinePresenter, menuItem, feed2, i18));
                                    break;
                            }
                    }
                }
            };
        }

        @Override // c65.b
        public void keep(c65.a p06) {
            o.g(p06, "p0");
            this.f115727e.add(p06);
        }

        @Override // gj2.a
        public void onDetach() {
            h42.c cVarO0;
            h42.c cVarO02;
            h42.c cVarO03;
            m0 m0Var = this.f115732m;
            m0Var.onDetach();
            MMActivity context = this.f115726d;
            o.g(context, "context");
            jz jzVar = (jz) z.f207384a.a(context).a(jz.class);
            if (jzVar != null && (cVarO03 = k9.O0(jzVar, 0, 1, null)) != null) {
                cVarO03.d(m0Var);
            }
            i7 i7Var = this.f115733n;
            ((e4) i7Var).onDetach();
            o.g(context, "context");
            jz jzVar2 = (jz) z.f207384a.a(context).a(jz.class);
            if (jzVar2 != null && (cVarO02 = k9.O0(jzVar2, 0, 1, null)) != null) {
                e4 e4Var = (e4) i7Var;
                e4Var.getClass();
                cVarO02.d(e4Var);
            }
            cl2.o.f24718a.c();
            CopyOnWriteArraySet copyOnWriteArraySet = this.f115727e;
            Iterator it = copyOnWriteArraySet.iterator();
            while (it.hasNext()) {
                ((c65.a) it.next()).dead();
            }
            o.g(context, "context");
            jz jzVar3 = (jz) z.f207384a.a(context).a(jz.class);
            if (jzVar3 != null && (cVarO0 = k9.O0(jzVar3, 0, 1, null)) != null) {
                d dVar = this.f115731i;
                if (dVar == null) {
                    o.o("observerForExposeReport");
                    throw null;
                }
                cVarO0.d(dVar);
            }
            copyOnWriteArraySet.clear();
            this.f115735p = null;
            dead();
            this.f115728f.getClass();
        }

        @Override // com.tencent.mm.plugin.finder.feed.j8
        public t4 q0(BaseFinderFeed feed, s0 holder) {
            o.g(feed, "feed");
            o.g(holder, "holder");
            return new t4() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderLikedFeedContract$LikedTimelinePresenter$getSimpleMoreMenuItemSelectedListener$1
                @Override // tw4.t4
                public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
                }
            };
        }

        @Override // com.tencent.mm.plugin.finder.feed.j8
        public r4 q6(final BaseFinderFeed feed, i1 sheet) {
            o.g(feed, "feed");
            o.g(sheet, "sheet");
            return new r4() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderLikedFeedContract$LikedTimelinePresenter$getOnMenuItemGetViewListener$1
                @Override // tw4.r4
                public final void a(View view, int i16, MenuItem menuItem) {
                    v4 v4Var = v4.f97129a;
                    MMActivity mMActivity = this.f115776a.f115726d;
                    o.d(view);
                    o.d(menuItem);
                    v4Var.U(mMActivity, view, i16, menuItem, feed);
                }
            };
        }

        @Override // com.tencent.mm.plugin.finder.feed.j8
        public o4 t1(final BaseFinderFeed feed, final i1 sheet) {
            o.g(feed, "feed");
            o.g(sheet, "sheet");
            return new o4() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderLikedFeedContract$LikedTimelinePresenter$getCreateQuickMoreMenuListener$1
                @Override // tw4.o4
                public final void onCreateMMMenu(g4 g4Var) {
                    BaseFinderFeed baseFinderFeed = feed;
                    if (!baseFinderFeed.getFeedObject().checkIsEnableShare(102) || j42.i0.v(baseFinderFeed.getFeedObject().getFeedObject())) {
                        return;
                    }
                    FinderLikedFeedContract.LikedTimelinePresenter likedTimelinePresenter = this;
                    w1 w1Var = likedTimelinePresenter.f115728f;
                    MMActivity mMActivity = likedTimelinePresenter.f115726d;
                    o.d(g4Var);
                    ((m) w1Var).aa(mMActivity, g4Var, sheet);
                    r7.f97043b = ((m) likedTimelinePresenter.f115728f).f178507e;
                }
            };
        }

        @Override // com.tencent.mm.plugin.finder.feed.j8
        public void w0(BaseFinderFeed feed) {
            c2 adapter;
            o.g(feed, "feed");
            Collection listOfType = this.f115729g.getListOfType(BaseFinderFeed.class);
            LinkedList<l> linkedList = new LinkedList();
            synchronized (listOfType) {
                int i16 = 0;
                for (Object obj : listOfType) {
                    int i17 = i16 + 1;
                    if (i16 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    BaseFinderFeed baseFinderFeed = (BaseFinderFeed) obj;
                    if ((baseFinderFeed instanceof BaseFinderFeed) && baseFinderFeed.getFeedObject().getId() == feed.getFeedObject().getId()) {
                        linkedList.add(0, new l(Integer.valueOf(i16), baseFinderFeed));
                    }
                    i16 = i17;
                }
            }
            for (l lVar : linkedList) {
                this.f115729g.getDataListJustForAdapter().remove(lVar.f319908e);
                LikedTimelineViewCallback likedTimelineViewCallback = this.f115735p;
                if (likedTimelineViewCallback != null && (adapter = likedTimelineViewCallback.getRecyclerView().getAdapter()) != null) {
                    adapter.notifyItemRangeRemoved(((Number) lVar.f319907d).intValue(), 1);
                }
            }
        }

        @Override // com.tencent.mm.plugin.finder.feed.j8
        public o4 y4(final BaseFinderFeed feed, final i1 sheet, final int i16) {
            o.g(feed, "feed");
            o.g(sheet, "sheet");
            return new o4() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderLikedFeedContract$LikedTimelinePresenter$getCreateMoreMenuListener$1
                @Override // tw4.o4
                public final void onCreateMMMenu(g4 g4Var) throws JSONException, Resources.NotFoundException {
                    g42.d dVarR;
                    if (g4Var.z()) {
                        FinderLikedFeedContract.LikedTimelinePresenter likedTimelinePresenter = this.f115746d;
                        MMActivity mMActivity = likedTimelinePresenter.f115726d;
                        v4 v4Var = v4.f97129a;
                        com.tencent.mm.plugin.finder.assist.h4 h4VarM = v4.M(v4Var, mMActivity, feed, 0, FinderLikedFeedContract$LikedTimelinePresenter$getCreateMoreMenuListener$1$actionMenuInfo$1.f115750d, new FinderLikedFeedContract$LikedTimelinePresenter$getCreateMoreMenuListener$1$actionMenuInfo$2(g4Var, sheet, mMActivity), 4, null);
                        BaseFinderFeed baseFinderFeed = feed;
                        if (baseFinderFeed.getFeedObject().isNativeDramaFeedNotFree()) {
                            v4Var.p(mMActivity, h4VarM, g4Var, feed, 2);
                            return;
                        }
                        v4Var.B(mMActivity, g4Var, baseFinderFeed, h4VarM);
                        v4Var.C(mMActivity, g4Var, baseFinderFeed, h4VarM);
                        v4Var.E(g4Var, h4VarM);
                        v4Var.k(mMActivity, g4Var, baseFinderFeed);
                        v4Var.h(mMActivity, g4Var, baseFinderFeed, h4VarM);
                        v4Var.m(mMActivity, g4Var, baseFinderFeed);
                        v4Var.A(mMActivity, g4Var, baseFinderFeed);
                        v4Var.D(mMActivity, g4Var, baseFinderFeed);
                        v4Var.v(mMActivity, g4Var, baseFinderFeed);
                        v4Var.u(mMActivity, baseFinderFeed, g4Var);
                        v4Var.F(mMActivity, baseFinderFeed, g4Var);
                        ((f3) n0.c(f3.class)).Ca(baseFinderFeed.getItemId(), 2);
                        MMActivity context = likedTimelinePresenter.f115726d;
                        o.g(context, "context");
                        jz jzVar = (jz) z.f207384a.a(context).a(jz.class);
                        if (jzVar != null && (dVarR = k9.R(jzVar, 0, 1, null)) != null) {
                            dVarR.a(new g42.a(16, baseFinderFeed.getItemId()));
                        }
                        MMActivity activity = likedTimelinePresenter.f115726d;
                        o.g(activity, "activity");
                        p5.f230556a.d(((jz) z.f207384a.a(activity).a(jz.class)).J3(), i16 == 1 ? "forward" : "tridot", true, new lf0.g());
                        n3.f230498a.a(g4Var);
                    }
                }
            };
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003"}, d2 = {"Lcom/tencent/mm/plugin/finder/presenter/contract/FinderLikedFeedContract$LikedTimelineViewCallback;", "Lgj2/c;", "Lcom/tencent/mm/plugin/finder/presenter/contract/FinderLikedFeedContract$LikedTimelinePresenter;", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
    public static final class LikedTimelineViewCallback implements gj2.c {

        /* renamed from: d */
        public final String f115784d;

        /* renamed from: e */
        public final LikedTimelinePresenter f115785e;

        /* renamed from: f */
        public final MMActivity f115786f;

        /* renamed from: g */
        public RefreshLoadMoreLayout f115787g;

        /* renamed from: h */
        public RecyclerView f115788h;

        /* renamed from: i */
        public View f115789i;

        public LikedTimelineViewCallback(MMActivity activity, LikedTimelinePresenter presenter) {
            o.g(activity, "activity");
            o.g(presenter, "presenter");
            this.f115784d = "Finder.FinderProfileContract.LikedTimelineViewCallback";
            this.f115785e = presenter;
            this.f115786f = activity;
        }

        public final RefreshLoadMoreLayout a() {
            RefreshLoadMoreLayout refreshLoadMoreLayout = this.f115787g;
            if (refreshLoadMoreLayout != null) {
                return refreshLoadMoreLayout;
            }
            o.o("rlLayout");
            throw null;
        }

        public final void b() {
            MMActivity mMActivity = this.f115786f;
            View viewFindViewById = mMActivity.findViewById(R.id.dg3);
            o.f(viewFindViewById, "findViewById(...)");
            this.f115789i = viewFindViewById;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/presenter/contract/FinderLikedFeedContract$LikedTimelineViewCallback", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/presenter/contract/FinderLikedFeedContract$LikedTimelineViewCallback", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById2 = mMActivity.findViewById(R.id.m6e);
            o.f(viewFindViewById2, "findViewById(...)");
            this.f115787g = (RefreshLoadMoreLayout) viewFindViewById2;
            RecyclerView recyclerView = a().getRecyclerView();
            this.f115788h = recyclerView;
            if (recyclerView == null) {
                o.o("recyclerView");
                throw null;
            }
            FinderLinearLayoutManager finderLinearLayoutManager = new FinderLinearLayoutManager(mMActivity);
            finderLinearLayoutManager.f124614x = 25.0f;
            ((i) n0.c(i.class)).getClass();
            finderLinearLayoutManager.f124615y = ((Number) a20.f118939a.w0().p()).intValue();
            finderLinearLayoutManager.f124616z = 100;
            recyclerView.setLayoutManager(finderLinearLayoutManager);
            RecyclerView recyclerView2 = this.f115788h;
            if (recyclerView2 == null) {
                o.o("recyclerView");
                throw null;
            }
            final LikedTimelinePresenter likedTimelinePresenter = this.f115785e;
            likedTimelinePresenter.getClass();
            recyclerView2.setAdapter(new WxRecyclerAdapter(new s() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderLikedFeedContract$LikedTimelinePresenter$buildItemCoverts$1
                @Override // c75.s
                public c75.r getItemConvert(int type) {
                    if (type != 2) {
                        if (type != 4) {
                            if (type != 3001) {
                                if (type != 3002) {
                                    k.a(likedTimelinePresenter.f115734o, type);
                                    return new l2();
                                }
                            }
                        }
                        FinderLikedFeedContract.LikedTimelinePresenter likedTimelinePresenter2 = likedTimelinePresenter;
                        return new ag(likedTimelinePresenter2.f115736q, likedTimelinePresenter2, false, 0, false, 28, null);
                    }
                    return new ee(likedTimelinePresenter, false, 0, false, 14, null);
                }
            }, likedTimelinePresenter.f115729g.getDataList(), false));
            final View viewFindViewById3 = mMActivity.findViewById(R.id.ci6);
            a().setActionCallback(new o3() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderLikedFeedContract$LikedTimelineViewCallback$initView$2

                /* renamed from: a, reason: collision with root package name */
                public boolean f115790a = true;

                @Override // s65.o3
                public void a(int i16) {
                    if (!this.f115790a || i16 <= 0) {
                        return;
                    }
                    FinderLikedFeedContract.LikedTimelineViewCallback likedTimelineViewCallback = this.f115791b;
                    MMActivity activity = likedTimelineViewCallback.f115786f;
                    o.g(activity, "activity");
                    c1 c1VarA = z.f207384a.a(activity).a(jz.class);
                    o.f(c1VarA, "get(...)");
                    h42.n nVarM3 = ((jz) c1VarA).M3(-1);
                    if (nVarM3 != null) {
                        h42.h hVar = new h42.h(nVarM3);
                        RecyclerView recyclerView3 = likedTimelineViewCallback.f115788h;
                        if (recyclerView3 == null) {
                            o.o("recyclerView");
                            throw null;
                        }
                        hVar.onScrollStateChanged(recyclerView3, 5);
                    }
                    this.f115790a = false;
                }

                @Override // s65.o3
                public void b(int i16) {
                    m2.j(this.f115791b.f115784d, "onRequestLoadMore", null);
                    rd5.u0 u0Var = t0.f344539d;
                    final FinderLikedFeedContract.LikedTimelineViewCallback likedTimelineViewCallback = this.f115791b;
                    ((t0) u0Var).g(new Runnable() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderLikedFeedContract$LikedTimelineViewCallback$initView$2$onLoadMoreBegin$1
                        @Override // java.lang.Runnable
                        public final void run() {
                            FinderLikedFeedContract.LikedTimelineViewCallback likedTimelineViewCallback2 = likedTimelineViewCallback;
                            j5 j5Var = (j5) likedTimelineViewCallback2.f115785e.f115729g.getLast();
                            if (likedTimelineViewCallback2.f115785e.f115729g.getDataList().isEmpty() || j5Var == null) {
                                return;
                            }
                            BaseFeedLoader.requestLoadMore$default(likedTimelineViewCallback2.f115785e.f115729g, false, 1, null);
                        }
                    });
                }

                @Override // s65.o3
                public void d(int i16, l75.a aVar, boolean z16) {
                    m2.j(this.f115791b.f115784d, "onRequestRefresh", null);
                    rd5.u0 u0Var = t0.f344539d;
                    final FinderLikedFeedContract.LikedTimelineViewCallback likedTimelineViewCallback = this.f115791b;
                    ((t0) u0Var).g(new Runnable() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderLikedFeedContract$LikedTimelineViewCallback$initView$2$onRefreshBegin$1
                        @Override // java.lang.Runnable
                        public final void run() {
                            likedTimelineViewCallback.f115785e.f115729g.requestRefresh();
                        }
                    });
                }

                @Override // s65.o3
                public void e(q3 reason) {
                    o.g(reason, "reason");
                    FinderLikedFeedContract.LikedTimelineViewCallback likedTimelineViewCallback = this.f115791b;
                    View view = likedTimelineViewCallback.f115789i;
                    if (view == null) {
                        o.o("mEmptyView");
                        throw null;
                    }
                    c2 adapter = likedTimelineViewCallback.getRecyclerView().getAdapter();
                    WxRecyclerAdapter wxRecyclerAdapter = adapter instanceof WxRecyclerAdapter ? (WxRecyclerAdapter) adapter : null;
                    int iV = wxRecyclerAdapter != null ? wxRecyclerAdapter.v() : 0;
                    View view2 = viewFindViewById3;
                    if (iV <= 0) {
                        ArrayList arrayList2 = new ArrayList();
                        ThreadLocal threadLocal2 = c.f279565a;
                        arrayList2.add(0);
                        Collections.reverse(arrayList2);
                        ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/presenter/contract/FinderLikedFeedContract$LikedTimelineViewCallback$initView$2", "onRefreshEnd", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view.setVisibility(((Integer) arrayList2.get(0)).intValue());
                        ie0.a.f(view, "com/tencent/mm/plugin/finder/presenter/contract/FinderLikedFeedContract$LikedTimelineViewCallback$initView$2", "onRefreshEnd", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        if (view2 != null) {
                            ArrayList arrayList3 = new ArrayList();
                            arrayList3.add(8);
                            Collections.reverse(arrayList3);
                            ie0.a.d(view2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/presenter/contract/FinderLikedFeedContract$LikedTimelineViewCallback$initView$2", "onRefreshEnd", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            view2.setVisibility(((Integer) arrayList3.get(0)).intValue());
                            ie0.a.f(view2, "com/tencent/mm/plugin/finder/presenter/contract/FinderLikedFeedContract$LikedTimelineViewCallback$initView$2", "onRefreshEnd", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        }
                    } else {
                        ArrayList arrayList4 = new ArrayList();
                        ThreadLocal threadLocal3 = c.f279565a;
                        arrayList4.add(8);
                        Collections.reverse(arrayList4);
                        ie0.a.d(view, arrayList4.toArray(), "com/tencent/mm/plugin/finder/presenter/contract/FinderLikedFeedContract$LikedTimelineViewCallback$initView$2", "onRefreshEnd", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view.setVisibility(((Integer) arrayList4.get(0)).intValue());
                        ie0.a.f(view, "com/tencent/mm/plugin/finder/presenter/contract/FinderLikedFeedContract$LikedTimelineViewCallback$initView$2", "onRefreshEnd", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        if (view2 != null) {
                            ArrayList arrayList5 = new ArrayList();
                            arrayList5.add(0);
                            Collections.reverse(arrayList5);
                            ie0.a.d(view2, arrayList5.toArray(), "com/tencent/mm/plugin/finder/presenter/contract/FinderLikedFeedContract$LikedTimelineViewCallback$initView$2", "onRefreshEnd", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            view2.setVisibility(((Integer) arrayList5.get(0)).intValue());
                            ie0.a.f(view2, "com/tencent/mm/plugin/finder/presenter/contract/FinderLikedFeedContract$LikedTimelineViewCallback$initView$2", "onRefreshEnd", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        }
                    }
                    if (reason.f352595h > 0) {
                        final RecyclerView recyclerView3 = likedTimelineViewCallback.f115788h;
                        if (recyclerView3 == null) {
                            o.o("recyclerView");
                            throw null;
                        }
                        RecyclerView.LayoutManager layoutManager = recyclerView3.getLayoutManager();
                        o.e(layoutManager, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager");
                        final int iW = ((FinderLinearLayoutManager) layoutManager).w() + 1;
                        m2.j(likedTimelineViewCallback.f115784d, "[smoothScrollToNextPosition] nextPosition=" + iW, null);
                        recyclerView3.post(new Runnable() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderLikedFeedContract$LikedTimelineViewCallback$smoothScrollToNextPosition$1
                            @Override // java.lang.Runnable
                            public final void run() {
                                RecyclerView recyclerView4 = recyclerView3;
                                ArrayList arrayList6 = new ArrayList();
                                ThreadLocal threadLocal4 = c.f279565a;
                                arrayList6.add(Integer.valueOf(iW));
                                Collections.reverse(arrayList6);
                                ie0.a.d(recyclerView4, arrayList6.toArray(), "com/tencent/mm/plugin/finder/presenter/contract/FinderLikedFeedContract$LikedTimelineViewCallback$smoothScrollToNextPosition$1", "run", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
                                recyclerView4.b1(((Integer) arrayList6.get(0)).intValue());
                                ie0.a.f(recyclerView4, "com/tencent/mm/plugin/finder/presenter/contract/FinderLikedFeedContract$LikedTimelineViewCallback$smoothScrollToNextPosition$1", "run", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
                            }
                        });
                    }
                    bv4.m mVarC = n0.c(qa.class);
                    o.f(mVarC, "getService(...)");
                    qa.K3((qa) mVarC, likedTimelineViewCallback.getRecyclerView(), u1.f434587g, "2", w.f434645g, 0, 0L, 0, 112, null);
                }
            });
            i6 i6Var = new i6();
            RecyclerView recyclerView3 = this.f115788h;
            if (recyclerView3 == null) {
                o.o("recyclerView");
                throw null;
            }
            i6Var.b(recyclerView3);
            Pattern pattern = v.f3296a;
            v.I(u.d(), new FinderLikedFeedContract$LikedTimelineViewCallback$initView$3(this));
            c1 c1VarA = z.f207384a.a(mMActivity).a(jz.class);
            o.f(c1VarA, "get(...)");
            h42.n nVarM3 = ((jz) c1VarA).M3(-1);
            if (nVarM3 != null) {
                RecyclerView recyclerView4 = this.f115788h;
                if (recyclerView4 == null) {
                    o.o("recyclerView");
                    throw null;
                }
                nVarM3.d(recyclerView4);
            }
            RecyclerView recyclerView5 = this.f115788h;
            if (recyclerView5 == null) {
                o.o("recyclerView");
                throw null;
            }
            if ((recyclerView5 instanceof FinderRecyclerView) && (recyclerView5.getLayoutManager() instanceof LinearLayoutManager)) {
                RecyclerView recyclerView6 = this.f115788h;
                if (recyclerView6 == null) {
                    o.o("recyclerView");
                    throw null;
                }
                FinderRecyclerView finderRecyclerView = (FinderRecyclerView) recyclerView6;
                RecyclerView.LayoutManager layoutManager = recyclerView6.getLayoutManager();
                o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                FinderRecyclerView.h1(finderRecyclerView, (LinearLayoutManager) layoutManager, null, 2, null);
            }
        }

        @Override // gj2.c
        public MMFragmentActivity getActivity() {
            return this.f115786f;
        }

        public final RecyclerView getRecyclerView() {
            RecyclerView recyclerView = this.f115788h;
            if (recyclerView != null) {
                return recyclerView;
            }
            o.o("recyclerView");
            throw null;
        }
    }

    static {
        new FinderLikedFeedContract();
    }

    private FinderLikedFeedContract() {
    }
}
