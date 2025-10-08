package com.tencent.mm.plugin.finder.feed;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FeedDeleteEvent;
import com.tencent.mm.autogen.events.FinderFeedDislikeEvent;
import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.plugin.finder.view.FinderExposeChangedEventListener;
import com.tencent.mm.plugin.finder.view.FinderLikeDrawer;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderBulletUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderSpeedControlUIC;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMActivity;
import com.tencent.thumbplayer.tplayer.plugins.ITPEventID;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;
import wq4.jp1;
import wq4.jt1;
import wq4.mu0;
import wq4.ud2;
import wq4.vt2;
import wq4.zd2;

/* loaded from: classes2.dex */
public abstract class l0 implements gj2.a, j8, c65.b, nn {

    /* renamed from: d */
    public final MMActivity f101370d;

    /* renamed from: e */
    public final int f101371e;

    /* renamed from: f */
    public final String f101372f;

    /* renamed from: g */
    public r0 f101373g;

    /* renamed from: h */
    public final androidx.recyclerview.widget.v2 f101374h;

    /* renamed from: i */
    public final CopyOnWriteArraySet f101375i;

    /* renamed from: m */
    public int f101376m;

    /* renamed from: n */
    public final qo4.w1 f101377n;

    /* renamed from: o */
    public final xm2.j7 f101378o;

    /* renamed from: p */
    public final FinderBaseFeedUIContract$Presenter$feedExposeInfoChangeListener$1 f101379p;

    /* renamed from: q */
    public final FinderBaseFeedUIContract$Presenter$feedDislikeListener$1 f101380q;

    /* JADX WARN: Type inference failed for: r3v10, types: [com.tencent.mm.plugin.finder.feed.FinderBaseFeedUIContract$Presenter$feedExposeInfoChangeListener$1] */
    /* JADX WARN: Type inference failed for: r4v3, types: [com.tencent.mm.plugin.finder.feed.FinderBaseFeedUIContract$Presenter$feedDislikeListener$1] */
    public l0(MMActivity context, int i16, int i17, kotlin.jvm.internal.i iVar) {
        if ((i17 & 2) != 0) {
            kotlin.jvm.internal.o.g(context, "context");
            com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
            i16 = jzVar != null ? jzVar.f126830m : 0;
        }
        kotlin.jvm.internal.o.g(context, "context");
        this.f101370d = context;
        this.f101371e = i16;
        this.f101372f = "Finder.FinderLoaderFeedUIContract.Presenter";
        this.f101375i = new CopyOnWriteArraySet();
        ((com.tencent.mm.pluginsdk.forward.m) ((qo4.w1) bv4.n0.c(qo4.w1.class))).getClass();
        this.f101377n = new com.tencent.mm.pluginsdk.forward.m();
        androidx.recyclerview.widget.v2 v2Var = new androidx.recyclerview.widget.v2();
        this.f101374h = v2Var;
        v2Var.e(1, 10);
        v2Var.e(2, 10);
        this.f101378o = new xm2.j7(0, 1, null);
        this.f101379p = new FinderExposeChangedEventListener() { // from class: com.tencent.mm.plugin.finder.feed.FinderBaseFeedUIContract$Presenter$feedExposeInfoChangeListener$1

            /* renamed from: d, reason: collision with root package name */
            public final String f100273d;

            {
                this.f100273d = this.f100274e.s();
            }

            @Override // com.tencent.mm.plugin.finder.view.FinderExposeChangedEventListener
            public FinderItem d(long j16) {
                RecyclerView recyclerView;
                l0 l0Var = this.f100274e;
                r0 r0Var = l0Var.f101373g;
                if (r0Var == null || (recyclerView = r0Var.getRecyclerView()) == null) {
                    return null;
                }
                androidx.recyclerview.widget.c2 adapter = recyclerView.getAdapter();
                kotlin.jvm.internal.o.e(adapter, "null cannot be cast to non-null type com.tencent.mm.view.recyclerview.RecyclerViewAdapterEx<@[FlexibleNullability] androidx.recyclerview.widget.RecyclerView.ViewHolder?>");
                androidx.recyclerview.widget.h3 h3VarV = c75.n0.V((c75.n0) adapter, j16, false, 2, null);
                if (h3VarV == null) {
                    return null;
                }
                int adapterPosition = h3VarV.getAdapterPosition();
                kotlin.jvm.internal.o.d(l0Var.f101373g);
                sf2.j5 j5VarR = l0Var.r(adapterPosition + 0);
                if (j5VarR instanceof BaseFinderFeed) {
                    return ((BaseFinderFeed) j5VarR).getFeedObject();
                }
                return null;
            }

            @Override // com.tencent.mm.plugin.finder.view.FinderExposeChangedEventListener
            /* renamed from: e, reason: from getter */
            public String getF100273d() {
                return this.f100273d;
            }

            @Override // com.tencent.mm.plugin.finder.view.FinderExposeChangedEventListener
            public void f(long j16, ud2 ud2Var) {
                RecyclerView recyclerView;
                r0 r0Var = this.f100274e.f101373g;
                if (r0Var == null || (recyclerView = r0Var.getRecyclerView()) == null) {
                    return;
                }
                androidx.recyclerview.widget.c2 adapter = recyclerView.getAdapter();
                kotlin.jvm.internal.o.e(adapter, "null cannot be cast to non-null type com.tencent.mm.view.recyclerview.RecyclerViewAdapterEx<@[FlexibleNullability] androidx.recyclerview.widget.RecyclerView.ViewHolder?>");
                androidx.recyclerview.widget.h3 h3VarV = c75.n0.V((c75.n0) adapter, j16, false, 2, null);
                if (h3VarV != null) {
                    int adapterPosition = h3VarV.getAdapterPosition();
                    androidx.recyclerview.widget.c2 adapter2 = recyclerView.getAdapter();
                    if (adapter2 != null) {
                        adapter2.notifyItemChanged(adapterPosition, new oh5.l(1, ud2Var));
                    }
                }
            }
        };
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f101380q = new IListener<FinderFeedDislikeEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.feed.FinderBaseFeedUIContract$Presenter$feedDislikeListener$1
            {
                this.__eventId = -633386071;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FinderFeedDislikeEvent event = (FinderFeedDislikeEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                dl.gb gbVar = event.f51622g;
                if (gbVar == null) {
                    return false;
                }
                return this.f100272d.v(gbVar.f212922a);
            }
        };
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    /* renamed from: F1 */
    public xm2.j7 getP() {
        return this.f101378o;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public tw4.s4 F2(com.tencent.mm.ui.widget.dialog.i1 bottomSheet, BaseFinderFeed feed, int i16, c75.s0 holder) {
        kotlin.jvm.internal.o.g(bottomSheet, "bottomSheet");
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(holder, "holder");
        return new f0(this, feed, bottomSheet, holder);
    }

    public abstract void J();

    public abstract void L();

    public void M(r0 callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f101373g = callback;
        J();
        alive();
        alive();
        xm2.j7 j7Var = this.f101378o;
        r0 r0Var = this.f101373g;
        kotlin.jvm.internal.o.d(r0Var);
        xm2.j7.t0(j7Var, r0Var.f103030d, null, new j0(this), false, 8, null);
    }

    public tw4.o4 N3(BaseFinderFeed feed, com.tencent.mm.ui.widget.dialog.i1 sheet, c75.s0 holder) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(sheet, "sheet");
        kotlin.jvm.internal.o.g(holder, "holder");
        return new d0(this, feed, sheet, holder);
    }

    public boolean R() {
        com.tencent.mm.plugin.finder.view.s4 s4VarF;
        MMActivity activity = this.f101370d;
        kotlin.jvm.internal.o.g(activity, "activity");
        com.tencent.mm.plugin.finder.viewmodel.component.z7 z7Var = (com.tencent.mm.plugin.finder.viewmodel.component.z7) d05.z.f207384a.a(activity).e(com.tencent.mm.plugin.finder.viewmodel.component.z7.class);
        if (z7Var != null && z7Var.B3()) {
            return true;
        }
        r0 r0Var = this.f101373g;
        if (r0Var != null && (s4VarF = r0Var.f()) != null && s4VarF.b()) {
            s4VarF.a();
            return true;
        }
        r0 r0Var2 = this.f101373g;
        if (r0Var2 != null) {
            FinderLikeDrawer finderLikeDrawerJ = r0Var2.j();
            if (finderLikeDrawerJ.q()) {
                finderLikeDrawerJ.u();
                return true;
            }
        }
        r0 r0Var3 = this.f101373g;
        if (r0Var3 != null) {
            FinderLikeDrawer finderLikeDrawer = r0Var3.f103034h;
            if (finderLikeDrawer == null) {
                kotlin.jvm.internal.o.o("friendLikeDrawer");
                throw null;
            }
            if (finderLikeDrawer.q()) {
                finderLikeDrawer.u();
                return true;
            }
        }
        return false;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public void S0(BaseFinderFeed feed, boolean z16, int i16, al2 al2Var) throws JSONException {
        int i17;
        kotlin.jvm.internal.o.g(feed, "feed");
        if (al2Var == null) {
            MMActivity activity = this.f101370d;
            kotlin.jvm.internal.o.g(activity, "activity");
            al2Var = ((com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).J3();
        }
        al2 al2Var2 = al2Var;
        sf2.x1 x1Var = sf2.x1.f355650a;
        MMActivity mMActivity = this.f101370d;
        int i18 = g32.g0.f235462v;
        x1Var.a(mMActivity, al2Var2, feed, z16 ? 1 : 2, (16 & 16) != 0 ? false : false, (16 & 32) != 0 ? 0 : i16);
        b32.g gVar = b32.h.f11556a;
        b32.s1 contact = feed.getContact();
        String strO0 = contact != null ? contact.O0() : "";
        if (z16) {
            ht4.e0 e0Var = b32.s1.E2;
            i17 = b32.s1.G2;
        } else {
            ht4.e0 e0Var2 = b32.s1.E2;
            i17 = 0;
        }
        gVar.i(strO0, i17);
    }

    public void V(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public tw4.o4 Y(BaseFinderFeed feed, com.tencent.mm.ui.widget.dialog.i1 sheet) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(sheet, "sheet");
        return new e0(this, feed);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    /* renamed from: Z1 */
    public androidx.recyclerview.widget.v2 getD() {
        return this.f101374h;
    }

    public boolean b0() {
        return false;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public com.tencent.mm.plugin.finder.view.s4 c2() {
        com.tencent.mm.plugin.finder.view.s4 s4VarF;
        r0 r0Var = this.f101373g;
        return (r0Var == null || (s4VarF = r0Var.f()) == null) ? new com.tencent.mm.plugin.finder.view.s4() : s4VarF;
    }

    public void d0() {
        MMActivity activity = this.f101370d;
        kotlin.jvm.internal.o.g(activity, "activity");
        ((com.tencent.mm.plugin.finder.viewmodel.component.dr) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.dr.class)).C3();
        this.f101377n.getClass();
    }

    public abstract c75.s f();

    /* JADX WARN: Removed duplicated region for block: B:48:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void f0() {
        /*
            r4 = this;
            com.tencent.mm.plugin.finder.feed.r0 r0 = r4.f101373g
            if (r0 == 0) goto L12
            androidx.recyclerview.widget.RecyclerView r0 = r0.getRecyclerView()
            if (r0 == 0) goto L12
            com.tencent.mm.plugin.finder.feed.k0 r1 = new com.tencent.mm.plugin.finder.feed.k0
            r1.<init>(r4)
            r0.post(r1)
        L12:
            com.tencent.mm.plugin.finder.feed.r0 r0 = r4.f101373g
            r1 = 0
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L2b
            com.tencent.mm.plugin.finder.view.FinderLikeDrawer r0 = r0.f103034h
            if (r0 == 0) goto L25
            boolean r0 = r0.isShown()
            if (r0 != r2) goto L2b
            r0 = r2
            goto L2c
        L25:
            java.lang.String r0 = "friendLikeDrawer"
            kotlin.jvm.internal.o.o(r0)
            throw r1
        L2b:
            r0 = r3
        L2c:
            if (r0 != 0) goto L46
            com.tencent.mm.plugin.finder.feed.r0 r0 = r4.f101373g
            if (r0 == 0) goto L43
            com.tencent.mm.plugin.finder.view.FinderFavDrawer r0 = r0.f103035i
            if (r0 == 0) goto L3d
            boolean r0 = r0.isShown()
            if (r0 != r2) goto L43
            goto L44
        L3d:
            java.lang.String r0 = "favDrawer"
            kotlin.jvm.internal.o.o(r0)
            throw r1
        L43:
            r2 = r3
        L44:
            if (r2 == 0) goto L5e
        L46:
            com.tencent.mm.ui.MMActivity r0 = r4.f101370d
            java.lang.String r1 = "activity"
            kotlin.jvm.internal.o.g(r0, r1)
            d05.z r1 = d05.z.f207384a
            d05.v r0 = r1.a(r0)
            java.lang.Class<com.tencent.mm.plugin.finder.viewmodel.component.dr> r1 = com.tencent.mm.plugin.finder.viewmodel.component.dr.class
            androidx.lifecycle.c1 r0 = r0.a(r1)
            com.tencent.mm.plugin.finder.viewmodel.component.dr r0 = (com.tencent.mm.plugin.finder.viewmodel.component.dr) r0
            r0.B3()
        L5e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.l0.f0():void");
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public void f5(BaseFinderFeed feed, boolean z16, boolean z17, int i16, boolean z18) {
        kotlin.jvm.internal.o.g(feed, "feed");
        MMActivity activity = this.f101370d;
        kotlin.jvm.internal.o.g(activity, "activity");
        sf2.c2.f355287a.b(((com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).J3(), i16, feed.getFeedObject(), z16, z17, 2, feed.getShowLikeTips(), z18, j42.r.f(feed.getContact()));
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public void g3(FinderItem feed, boolean z16, c75.s0 s0Var, int i16) {
        kotlin.jvm.internal.o.g(feed, "feed");
        sf2.v0.d(sf2.v0.f355628a, this.f101370d, feed, z16, 2, i16, null, 32, null);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    /* renamed from: getActivity */
    public MMActivity getF115726d() {
        return this.f101370d;
    }

    public void i(BaseFinderFeed feed, tw4.g4 menu, com.tencent.mm.ui.widget.dialog.i1 sheet, int i16) throws JSONException, Resources.NotFoundException {
        g42.d dVarR;
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(menu, "menu");
        kotlin.jvm.internal.o.g(sheet, "sheet");
        com.tencent.mm.plugin.finder.assist.v4 v4Var = com.tencent.mm.plugin.finder.assist.v4.f97129a;
        com.tencent.mm.plugin.finder.assist.h4 h4VarM = com.tencent.mm.plugin.finder.assist.v4.M(v4Var, this.f101370d, feed, 0, r.f103029d, new s(menu, sheet, this), 4, null);
        if (feed.getFeedObject().isNativeDramaFeedNotFree()) {
            v4Var.p(this.f101370d, h4VarM, menu, feed, this.f101371e);
            return;
        }
        if (feed instanceof sf2.f1) {
            if (i16 == 1) {
                feed.getFeedObject().setShareScene(7);
            } else if (i16 == 3) {
                feed.getFeedObject().setShareScene(1);
            }
        }
        MMActivity context = this.f101370d;
        v4Var.B(context, menu, feed, h4VarM);
        v4Var.C(context, menu, feed, h4VarM);
        v4Var.k(context, menu, feed);
        v4Var.E(menu, h4VarM);
        v4Var.h(context, menu, feed, h4VarM);
        v4Var.m(context, menu, feed);
        v4Var.A(context, menu, feed);
        v4Var.D(context, menu, feed);
        v4Var.v(context, menu, feed);
        v4Var.u(context, feed, menu);
        v4Var.F(context, feed, menu);
        ((fk2.f3) bv4.n0.c(fk2.f3.class)).Ca(feed.getItemId(), this.f101371e);
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
        if (jzVar != null && (dVarR = pp2.k9.R(jzVar, 0, 1, null)) != null) {
            dVarR.a(new g42.a(16, feed.getItemId()));
        }
        fk2.n3.f230498a.a(menu);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public tw4.t4 j4(BaseFinderFeed feed, int i16, c75.s0 holder, di5.a aVar) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(holder, "holder");
        return new g0(aVar, this, feed, i16, holder);
    }

    public void k(BaseFinderFeed feed, tw4.g4 menu, com.tencent.mm.ui.widget.dialog.i1 sheet, c75.s0 holder) throws JSONException, Resources.NotFoundException {
        Intent intent;
        String string;
        RecyclerView recyclerView;
        FinderObject feedObject;
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(menu, "menu");
        kotlin.jvm.internal.o.g(sheet, "sheet");
        kotlin.jvm.internal.o.g(holder, "holder");
        boolean zIsNativeDramaFeedLock = feed.getFeedObject().isNativeDramaFeedLock();
        com.tencent.mm.plugin.finder.assist.v4 v4Var = com.tencent.mm.plugin.finder.assist.v4.f97129a;
        MMActivity activity = this.f101370d;
        if (zIsNativeDramaFeedLock) {
            v4Var.y(activity, menu, feed);
            return;
        }
        v4Var.j(activity, menu, feed);
        v4Var.r(activity, menu, feed);
        v4Var.o(activity, menu, feed);
        FinderItem feedObject2 = feed.getFeedObject();
        boolean z16 = false;
        if (!((feedObject2 == null || (feedObject = feedObject2.getFeedObject()) == null) ? false : j42.i0.q(feedObject)) && feed.h() == 4) {
            r0 r0Var = this.f101373g;
            if (r0Var == null || (recyclerView = r0Var.getRecyclerView()) == null) {
                string = activity.getString(R.string.gue);
                kotlin.jvm.internal.o.f(string, "getString(...)");
            } else {
                string = FinderSpeedControlUIC.B.b(recyclerView);
            }
            menu.g(116, string, R.raw.icons_outlined_play_control_2);
        }
        v4Var.x(this.f101370d, feed, menu, sheet, 200);
        v4Var.w(activity, feed, menu);
        if (feed.C0()) {
            v4Var.s(activity, menu, feed);
            v4Var.g(activity, menu, feed);
            Intent intent2 = activity.getIntent();
            if (intent2 != null && intent2.getBooleanExtra("KEY_FINDER_SELF_FLAG", false)) {
                v4Var.a(activity, menu, feed);
            }
        }
        kotlin.jvm.internal.o.g(activity, "context");
        if (!feed.C0() && ((intent = activity.getIntent()) == null || intent.getIntExtra("key_topic_type", 0) != 16)) {
            menu.g(99, activity.getString(R.string.gyz), md2.j4.f304079a.C(feed) ? R.raw.finder_live_dislike : R.raw.finder_feed_dislike_new);
        }
        if (!j42.w.i(feed)) {
            md2.j4 j4Var = md2.j4.f304079a;
            if (j4Var.C(feed)) {
                j4Var.a(menu);
                kotlin.jvm.internal.o.g(activity, "activity");
                al2 al2VarJ3 = ((com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).J3();
                bv4.m mVarC = bv4.n0.c(pp2.qa.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                pp2.qa.w4((pp2.qa) mVarC, yc2.r1.L2, ph5.c1.h(new oh5.l(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "1")), al2VarJ3.getString(1), Integer.valueOf(al2VarJ3.getInteger(5)).toString(), null, null, false, 112, null);
            }
            menu.g(101, activity.getString(R.string.gys), R.raw.icons_outlined_report_problem);
        }
        v4Var.l(activity, menu, feed);
        r0 r0Var2 = this.f101373g;
        if (r0Var2 != null && r0Var2.f103039p) {
            z16 = true;
        }
        if (z16) {
            v4Var.c(activity, menu, feed);
        }
        v4Var.z(activity, feed, menu);
        v4Var.G(activity, feed, menu);
        v4Var.b(activity, feed, menu);
        v4Var.q(activity, feed, menu);
        v4Var.n(activity, feed, menu);
        v4Var.e(activity, feed, menu);
        v4Var.i(activity, feed, menu);
        v4Var.f(activity, feed, menu);
    }

    public abstract void k0();

    @Override // c65.b
    public void keep(c65.a aVar) {
        this.f101375i.add(aVar);
    }

    public void n(BaseFinderFeed feed, MenuItem menuItem, int i16, int i17, c75.s0 holder) throws JSONException, Resources.NotFoundException {
        String string;
        vt2 video_tmpl_info;
        String stringExtra;
        mu0 mu0Var;
        FinderJumpInfo finderJumpInfo;
        xm2.o9 videoView;
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(menuItem, "menuItem");
        kotlin.jvm.internal.o.g(holder, "holder");
        com.tencent.mm.sdk.platformtools.m2.j(s(), "getMoreMenuItemSelectedListener feed " + feed + ' ' + i16 + " menuItem:" + menuItem.getItemId(), null);
        int itemId = menuItem.getItemId();
        com.tencent.mm.plugin.finder.assist.v4 v4Var = com.tencent.mm.plugin.finder.assist.v4.f97129a;
        MMActivity context = this.f101370d;
        if (itemId == 215) {
            v4Var.c0(context, feed);
        }
        if (itemId == 216) {
            kotlin.jvm.internal.o.g(context, "context");
            zd2 object_extend = feed.getFeedObject().getFeedObject().getObject_extend();
            if (object_extend == null || (string = object_extend.getString(46)) == null) {
                return;
            }
            Intent intent = new Intent();
            intent.putExtra("rawUrl", string);
            oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
            return;
        }
        if (itemId == 218) {
            v4Var.e0(context, feed);
            return;
        }
        if (itemId == 219) {
            com.tencent.mm.plugin.finder.assist.v4.b0(v4Var, this.f101370d, feed, null, 4, null);
            return;
        }
        if (itemId == 301 || itemId == 302) {
            kotlin.jvm.internal.o.g(context, "activity");
            androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(context).a(FinderBulletUIC.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            FinderBulletUIC.D3((FinderBulletUIC) c1VarA, holder, false, true, false, 8, null);
            return;
        }
        fk2.n3 n3Var = fk2.n3.f230498a;
        if (itemId == 99) {
            if (c(feed) > 0) {
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).hc("feed_uninterest_clk", holder.itemView, null, 24617);
            }
            x(feed, i16);
            n3Var.c(this.f101370d, "button_uninterested", feed.getItemId(), i17);
            return;
        }
        if (itemId == 116) {
            if (this.f101373g != null) {
                ArrayList arrayList = new ArrayList();
                View viewN = holder.n(R.id.ee3);
                if (viewN != null) {
                    arrayList.add(viewN);
                }
                FinderVideoLayout finderVideoLayout = (FinderVideoLayout) holder.n(R.id.e_k);
                xm2.o9 videoView2 = finderVideoLayout != null ? finderVideoLayout.getVideoView() : null;
                FinderThumbPlayerProxy finderThumbPlayerProxy = videoView2 instanceof FinderThumbPlayerProxy ? (FinderThumbPlayerProxy) videoView2 : null;
                if (finderThumbPlayerProxy != null) {
                    kotlin.jvm.internal.o.g(context, "activity");
                    androidx.lifecycle.c1 c1VarA2 = d05.z.f207384a.a(context).a(FinderSpeedControlUIC.class);
                    kotlin.jvm.internal.o.f(c1VarA2, "get(...)");
                    FinderSpeedControlUIC.P3((FinderSpeedControlUIC) c1VarA2, holder, arrayList, finderThumbPlayerProxy, 0, false, null, 56, null);
                }
            }
            n3Var.c(this.f101370d, "button_speedplay", feed.getItemId(), i17);
            return;
        }
        if (itemId == 213) {
            com.tencent.mm.plugin.finder.assist.k2 k2Var = com.tencent.mm.plugin.finder.assist.k2.f96832a;
            k2Var.a(feed.getFeedObject());
            k2Var.b(context);
            return;
        }
        if (itemId == 403) {
            dz0.qa qaVar = (dz0.qa) bv4.n0.c(dz0.qa.class);
            jt1 jt1Var = new jt1();
            jt1Var.set(4, Long.valueOf(nt0.kc.a()));
            jt1Var.set(3, 1);
            ((f12.a1) qaVar).sb(context, jt1Var);
            kotlin.jvm.internal.o.g(context, "activity");
            al2 al2VarJ3 = ((com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).J3();
            bv4.m mVarC = bv4.n0.c(pp2.qa.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa.j5((pp2.qa) mVarC, yc2.q1.N2, ph5.c1.h(new oh5.l(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "1")), al2VarJ3.getString(1), Integer.valueOf(al2VarJ3.getInteger(5)).toString(), null, null, false, 112, null);
            return;
        }
        if (itemId == 312) {
            v4Var.L(context, holder, feed, this.f101378o);
            return;
        }
        if (itemId == 313) {
            v4Var.J(context, feed, holder, menuItem);
            return;
        }
        boolean z16 = false;
        switch (itemId) {
            case 118:
                FinderObjectDesc objectDesc = feed.getFeedObject().getFeedObject().getObjectDesc();
                vt2 video_tmpl_info2 = objectDesc != null ? objectDesc.getVideo_tmpl_info() : null;
                if (video_tmpl_info2 == null) {
                    tw4.u7.g(context, context.getString(R.string.d0c));
                } else {
                    Intent intent2 = new Intent();
                    int i18 = video_tmpl_info2.f412820e;
                    int i19 = i18 != 1 ? i18 != 3 ? -1 : 16 : 13;
                    fk2.k2 k2Var2 = fk2.k2.f230402a;
                    k2Var2.V(k2Var2.i(context, 53, false));
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("shoot_same_feedid", ((fk2.f3) bv4.n0.c(fk2.f3.class)).sa(feed.getFeedObject().getFeedObject().getId()));
                    String string2 = jSONObject.toString();
                    kotlin.jvm.internal.o.f(string2, "toString(...)");
                    k2Var2.U(wk5.i0.r(string2, ",", ";", false));
                    pp2.f5 f5Var = (pp2.f5) bv4.n0.c(pp2.f5.class);
                    intent2.putExtra("key_maas_entrance", 5);
                    intent2.putExtra("key_ref_feed_id", feed.getFeedObject().getFeedObject().getId());
                    intent2.putExtra("KEY_FINDER_NEED_POST_TO_COMMENT", true);
                    intent2.putExtra("KEY_FINDER_TARGET_TEMPLATE_ID", video_tmpl_info2.f412819d);
                    intent2.putExtra("KEY_FINDER_TARGET_TEMPLATE_TYPE", video_tmpl_info2.f412820e);
                    ((dz0.w6) f5Var).ob(context, video_tmpl_info2, intent2, i19);
                    fk2.k2.K(k2Var2, this.f101370d, 93, video_tmpl_info2, 0L, 0, 24, null);
                }
                kotlin.jvm.internal.o.g(context, "activity");
                al2 al2VarJ32 = ((com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).J3();
                fk2.p5 p5Var = fk2.p5.f230556a;
                JSONObject jSONObject2 = new JSONObject();
                FinderObjectDesc objectDesc2 = feed.getFeedObject().getFeedObject().getObjectDesc();
                Object obj = (objectDesc2 == null || (video_tmpl_info = objectDesc2.getVideo_tmpl_info()) == null) ? null : video_tmpl_info.f412819d;
                if (obj == null) {
                    obj = 0;
                }
                jSONObject2.put("templateId", obj);
                p5Var.d(al2VarJ32, "shoot_same_video", true, jSONObject2);
                break;
            case 119:
                v4Var.V(context, feed);
                break;
            case 120:
                kotlin.jvm.internal.o.g(context, "activity");
                r90.p4 p4Var = (r90.p4) bv4.n0.c(r90.p4.class);
                byte[] byteArray = feed.getFeedObject().getFeedObject().toByteArray();
                ((q90.t4) p4Var).getClass();
                SnsMethodCalculate.markStartTimeMs("enterSnsCoverFinderPreviewUI", "com.tencent.mm.feature.sns.SnsFeatureService");
                if (byteArray != null) {
                    z04.a.f440986a.a(context, 2, byteArray, 0, 9);
                    SnsMethodCalculate.markEndTimeMs("enterSnsCoverFinderPreviewUI", "com.tencent.mm.feature.sns.SnsFeatureService");
                    break;
                } else {
                    SnsMethodCalculate.markEndTimeMs("enterSnsCoverFinderPreviewUI", "com.tencent.mm.feature.sns.SnsFeatureService");
                    break;
                }
            case 121:
                v4Var.P(context, feed);
                break;
            case 122:
                v4Var.O(context, feed);
                break;
            default:
                cc5.a aVar = cc5.a.f22923a;
                com.tencent.mm.plugin.finder.assist.r7 r7Var = com.tencent.mm.plugin.finder.assist.r7.f97042a;
                switch (itemId) {
                    case 101:
                        boolean zC = md2.j4.f304079a.C(feed);
                        c52.b bVar = c52.b.f19625a;
                        if (zC) {
                            jp1 liveInfo = feed.getFeedObject().getLiveInfo();
                            if (liveInfo != null) {
                                long j16 = liveInfo.getLong(0);
                                kotlin.jvm.internal.o.g(context, "activity");
                                bVar.g(context, ((com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).J3(), j16, feed.getFeedObject().getUserName(), (112 & 16) != 0 ? null : null, (112 & 32) != 0 ? 62 : 0, (112 & 64) != 0 ? null : null);
                            }
                        } else {
                            c52.b.c(bVar, this.f101370d, feed, 0L, 0, 12, null);
                        }
                        n3Var.c(this.f101370d, "button_complaint", feed.getItemId(), i17);
                        break;
                    case 102:
                        Bundle bundle = new Bundle();
                        dz0.qa qaVar2 = (dz0.qa) bv4.n0.c(dz0.qa.class);
                        yc2.q1 q1Var = yc2.q1.f434294i;
                        kotlin.jvm.internal.o.g(context, "activity");
                        ((f12.a1) qaVar2).hb(q1Var, feed, ((com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).J3());
                        r7Var.C(this.f101370d, feed.getFeedObject(), bundle, 3, new y(feed));
                        n3Var.c(this.f101370d, "button_forward_friend", feed.getItemId(), i17);
                        dz0.qa qaVar3 = (dz0.qa) bv4.n0.c(dz0.qa.class);
                        kotlin.jvm.internal.o.g(context, "activity");
                        ((f12.a1) qaVar3).hb(q1Var, feed, ((com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).J3());
                        break;
                    case 103:
                        com.tencent.mm.plugin.finder.assist.r7.G(r7Var, this.f101370d, feed, null, 0, 0, 28, null);
                        if (feed.getFeedObject().isLiveFeed()) {
                            jp1 liveInfo2 = feed.getFeedObject().getLiveInfo();
                            String strValueOf = String.valueOf(liveInfo2 != null ? Long.valueOf(liveInfo2.getLong(0)) : null);
                            String strValueOf2 = String.valueOf(feed.getFeedObject().getFeedObject().getId());
                            String username = feed.getFeedObject().getFeedObject().getUsername();
                            String str = com.tencent.mm.plugin.finder.convert.xe.f99248x0;
                            aVar.a(strValueOf, strValueOf2, username, com.tencent.mm.plugin.finder.convert.xe.f99248x0, "2", "0", (128 & 64) != 0 ? null : null, (128 & 128) != 0 ? "" : null);
                        }
                        n3Var.c(this.f101370d, "button_forward_friendcircle", feed.getItemId(), i17);
                        dz0.qa qaVar4 = (dz0.qa) bv4.n0.c(dz0.qa.class);
                        yc2.q1 q1Var2 = yc2.q1.f434300m;
                        kotlin.jvm.internal.o.g(context, "activity");
                        ((f12.a1) qaVar4).hb(q1Var2, feed, ((com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).J3());
                        break;
                    case 104:
                        sf2.v0.b(sf2.v0.f355628a, feed, this.f101370d, null, null, 12, null);
                        bv4.m mVarC2 = bv4.n0.c(fk2.f3.class);
                        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                        fk2.f3.og((fk2.f3) mVarC2, this.f101370d, true, feed.getItemId(), false, 8, null);
                        break;
                    default:
                        dl2.l lVar = dl2.l.f214847a;
                        switch (itemId) {
                            case 106:
                                lVar.b(context, feed, false, new a0(this));
                                break;
                            case 107:
                                lVar.b(context, feed, true, new z(this));
                                break;
                            case 108:
                                com.tencent.mm.plugin.finder.assist.v4.Q(v4Var, this.f101370d, feed, 0, new v(this), 4, null);
                                break;
                            case 109:
                                com.tencent.mm.plugin.finder.assist.v4.S(v4Var, this.f101370d, feed, holder, i17, 0, 16, null);
                                break;
                            default:
                                switch (itemId) {
                                    case 112:
                                        Intent intent3 = new Intent();
                                        intent3.putExtra("KEY_FROM_SCENE", 1);
                                        intent3.putExtra("KEY_USERNAME", np2.c.e(context));
                                        intent3.putExtra("KEY_FINDER_SELF_FLAG", true);
                                        intent3.putExtra("KEY_IS_FULLSCREEN", true);
                                        intent3.putExtra("KEY_ENABLE_SWITCH_PREVIEW_MODE", false);
                                        j42.z.b(intent3, 0, ph5.b0.c(feed), null, null);
                                        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).Hg(context, intent3);
                                        break;
                                    case 113:
                                        com.tencent.mm.plugin.finder.assist.r7.I(r7Var, this.f101370d, feed, null, 0, 12, null);
                                        n3Var.c(this.f101370d, "textstatus_in_menu", feed.getItemId(), i17);
                                        if (feed.getFeedObject().isLiveFeed()) {
                                            jp1 liveInfo3 = feed.getFeedObject().getLiveInfo();
                                            String strValueOf3 = String.valueOf(liveInfo3 != null ? Long.valueOf(liveInfo3.getLong(0)) : null);
                                            String strValueOf4 = String.valueOf(feed.getFeedObject().getFeedObject().getId());
                                            String username2 = feed.getFeedObject().getFeedObject().getUsername();
                                            String str2 = com.tencent.mm.plugin.finder.convert.xe.f99248x0;
                                            aVar.a(strValueOf3, strValueOf4, username2, com.tencent.mm.plugin.finder.convert.xe.f99248x0, "3", "0", (128 & 64) != 0 ? null : null, (128 & 128) != 0 ? "" : null);
                                        }
                                        dz0.qa qaVar5 = (dz0.qa) bv4.n0.c(dz0.qa.class);
                                        yc2.q1 q1Var3 = yc2.q1.f434302n;
                                        kotlin.jvm.internal.o.g(context, "activity");
                                        ((f12.a1) qaVar5).hb(q1Var3, feed, ((com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).J3());
                                        break;
                                    case 114:
                                        View viewN2 = (FinderFullSeekBarLayout) holder.n(R.id.ghd);
                                        if (viewN2 == null) {
                                            viewN2 = holder.n(R.id.frt);
                                        }
                                        if (viewN2 != null) {
                                            xm2.n9.j((xm2.n9) viewN2, null, false, 3, null);
                                        }
                                        Intent intent4 = context.getIntent();
                                        if (intent4 == null || (stringExtra = intent4.getStringExtra("KEY_RINGTONE_REPORT_JSON")) == null) {
                                            stringExtra = "";
                                        }
                                        kotlin.jvm.internal.o.g(context, "activity");
                                        com.tencent.mm.plugin.finder.assist.a6.f96519a.d(this.f101370d, feed, 2L, (24 & 8) != 0, (24 & 16) != 0 ? "" : null, (24 & 32) != 0 ? "" : stringExtra, (24 & 64) != 0 ? 0 : ((com.tencent.mm.plugin.finder.viewmodel.component.ue) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.ue.class)).f127387g, (24 & 128) != 0 ? null : holder, new t(viewN2, this));
                                        n3Var.c(this.f101370d, "button_set_bell", feed.getItemId(), i17);
                                        break;
                                    default:
                                        switch (itemId) {
                                            case 200:
                                                v4Var.W(feed, context, dl2.c0.f214813a.f(feed.getFeedObject().getFromAppId()));
                                                break;
                                            case 201:
                                                v4Var.f0(context, feed);
                                                break;
                                            case 202:
                                                y42.t2.f429717a.Q(context, feed, i17, b0());
                                                break;
                                            default:
                                                switch (itemId) {
                                                    case 207:
                                                        v4Var.d0(context, feed, i17);
                                                        break;
                                                    case 208:
                                                        r7Var.J(context, feed.getFeedObject());
                                                        break;
                                                    case 209:
                                                        kotlin.jvm.internal.o.g(context, "context");
                                                        zd2 object_extend2 = feed.getFeedObject().getFeedObject().getObject_extend();
                                                        if (object_extend2 != null && (mu0Var = (mu0) object_extend2.getCustom(11)) != null && (finderJumpInfo = (FinderJumpInfo) mu0Var.getCustom(0)) != null) {
                                                            y42.t2.g(y42.t2.f429717a, context, new y42.l0(finderJumpInfo), 0, null, 12, null);
                                                            break;
                                                        }
                                                        break;
                                                    case 210:
                                                        v4Var.h0(context, feed, holder);
                                                        break;
                                                    default:
                                                        switch (itemId) {
                                                            case 305:
                                                                v4Var.K(holder, true, feed, i17, t());
                                                                break;
                                                            case ITPEventID.RICH_MEDIA_SYNCHRONIZER_RESET /* 306 */:
                                                                v4Var.K(holder, false, feed, i17, t());
                                                                break;
                                                            case ITPEventID.RICH_MEDIA_SYNCHRONIZER_RELEASE /* 307 */:
                                                                kotlin.jvm.internal.o.g(context, "activity");
                                                                androidx.lifecycle.c1 c1VarA3 = d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.n2.class);
                                                                kotlin.jvm.internal.o.f(c1VarA3, "get(...)");
                                                                ((com.tencent.mm.plugin.finder.viewmodel.component.n2) c1VarA3).D3(holder, false);
                                                                n3Var.c(this.f101370d, "button_minimize", feed.getItemId(), i17);
                                                                break;
                                                            case ITPEventID.RICH_MEDIA_SYNCHRONIZER_ON_ERROR /* 308 */:
                                                                v4Var.H(context, feed);
                                                                break;
                                                            case ITPEventID.RICH_MEDIA_SYNCHRONIZER_SET_URL /* 309 */:
                                                                FinderVideoLayout finderVideoLayout2 = (FinderVideoLayout) holder.n(R.id.e_k);
                                                                float currentPlayMs = (finderVideoLayout2 == null || (videoView = finderVideoLayout2.getVideoView()) == null) ? 0.0f : videoView.getCurrentPlayMs() / videoView.getVideoDurationMs();
                                                                we2.u0 u0Var = we2.u0.f391426a;
                                                                String strS = s();
                                                                MMActivity mMActivity = this.f101370d;
                                                                Intent intent5 = mMActivity.getIntent();
                                                                if (intent5 != null && intent5.getIntExtra("key_comment_scene", 0) == 285) {
                                                                    z16 = true;
                                                                }
                                                                u0Var.a(strS, "FeedUIPresenter", mMActivity, feed, true, true ^ z16, currentPlayMs);
                                                                break;
                                                            default:
                                                                ((com.tencent.mm.pluginsdk.forward.m) this.f101377n).Fa((tw4.h4) menuItem, new x(feed, this, menuItem, i17));
                                                                break;
                                                        }
                                                }
                                        }
                                }
                        }
                }
        }
    }

    public boolean o() {
        return !(this instanceof l);
    }

    @Override // gj2.a
    public void onDetach() {
        cl2.o.f24718a.c();
        CopyOnWriteArraySet copyOnWriteArraySet = this.f101375i;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ((c65.a) it.next()).dead();
        }
        copyOnWriteArraySet.clear();
        dead();
        dead();
        this.f101373g = null;
    }

    public void onRefreshEnd(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public tw4.t4 q0(BaseFinderFeed feed, c75.s0 holder) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(holder, "holder");
        return new i0(this, feed, holder);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public tw4.r4 q6(BaseFinderFeed feed, com.tencent.mm.ui.widget.dialog.i1 sheet) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(sheet, "sheet");
        return new h0(this, feed);
    }

    public abstract sf2.j5 r(int i16);

    public String s() {
        return this.f101372f;
    }

    public abstract DataBuffer t();

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public tw4.o4 t1(BaseFinderFeed feed, com.tencent.mm.ui.widget.dialog.i1 sheet) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(sheet, "sheet");
        return new c0(this, feed, sheet);
    }

    public boolean v(long j16) {
        r0 r0Var;
        ArrayList arrayListE = e();
        boolean z16 = false;
        if (arrayListE == null) {
            return false;
        }
        Iterator it = arrayListE.iterator();
        int i16 = 0;
        while (true) {
            if (!it.hasNext()) {
                i16 = -1;
                break;
            }
            sf2.j5 j5Var = (sf2.j5) it.next();
            if ((j5Var instanceof BaseFinderFeed) && ((BaseFinderFeed) j5Var).getFeedObject().getId() == j16) {
                break;
            }
            i16++;
        }
        if (i16 < 0) {
            return false;
        }
        Object obj = arrayListE.get(i16);
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.model.BaseFinderFeed");
        BaseFinderFeed baseFinderFeed = (BaseFinderFeed) obj;
        boolean zO = o();
        boolean z17 = i16 < arrayListE.size() - 1;
        if (zO && z17) {
            z16 = true;
        }
        com.tencent.mm.sdk.platformtools.m2.j(s(), "[handleNoInterest] feedId=" + ((Object) oh5.x.a(j16)) + " isNeedDeleteFeed=" + z16, null);
        if (z16) {
            FeedDeleteEvent feedDeleteEvent = new FeedDeleteEvent();
            feedDeleteEvent.f51594g.f212690a = baseFinderFeed.getFeedObject().getId();
            feedDeleteEvent.e();
        } else if (z17 && (r0Var = this.f101373g) != null) {
            RecyclerView recyclerView = r0Var.getRecyclerView();
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            FinderLinearLayoutManager finderLinearLayoutManager = layoutManager instanceof FinderLinearLayoutManager ? (FinderLinearLayoutManager) layoutManager : null;
            if (finderLinearLayoutManager == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FinderBaseFeedUIContract", "can not cast layoutManager to FinderLinearLayoutManager: " + recyclerView.getLayoutManager(), null);
            } else {
                int iW = finderLinearLayoutManager.w() + 1;
                if (iW < r0Var.e().getData().size()) {
                    recyclerView.post(new q0(recyclerView, iW));
                }
            }
        }
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public void w0(BaseFinderFeed feed) {
        ArrayList arrayList;
        kotlin.jvm.internal.o.g(feed, "feed");
        ArrayList arrayListE = e();
        if (arrayListE != null) {
            arrayList = new ArrayList();
            for (Object obj : arrayListE) {
                if (obj instanceof BaseFinderFeed) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = new ArrayList();
        }
        LinkedList<oh5.l> linkedList = new LinkedList();
        synchronized (arrayList) {
            int i16 = 0;
            for (Object obj2 : arrayList) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                BaseFinderFeed baseFinderFeed = (BaseFinderFeed) obj2;
                if ((baseFinderFeed instanceof BaseFinderFeed) && baseFinderFeed.getFeedObject().getId() == feed.getFeedObject().getId()) {
                    linkedList.add(0, new oh5.l(Integer.valueOf(i16), baseFinderFeed));
                }
                i16 = i17;
            }
        }
        for (oh5.l lVar : linkedList) {
            ArrayList arrayListE2 = e();
            if (arrayListE2 != null) {
                arrayListE2.remove(lVar.f319908e);
            }
            r0 r0Var = this.f101373g;
            if (r0Var != null) {
                r0Var.e().notifyItemRangeRemoved(((Number) lVar.f319907d).intValue(), 1);
            }
        }
    }

    public void x(BaseFinderFeed feed, int i16) {
        kotlin.jvm.internal.o.g(feed, "feed");
        int iC = c(feed);
        if (iC >= 0) {
            c52.q.f19659a.d(this.f101370d, feed.getFeedObject().getId(), feed.getFeedObject().getObjectNonceId(), feed.getFeedObject().isLiveFeed());
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(s(), "[handleNoInterest] pos error " + iC, null);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public tw4.o4 y4(BaseFinderFeed feed, com.tencent.mm.ui.widget.dialog.i1 sheet, int i16) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(sheet, "sheet");
        return new b0(this, feed, sheet, i16);
    }
}
