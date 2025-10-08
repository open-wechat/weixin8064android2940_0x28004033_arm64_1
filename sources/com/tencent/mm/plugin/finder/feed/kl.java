package com.tencent.mm.plugin.finder.feed;

import android.content.Context;
import android.content.res.Resources;
import android.view.MenuItem;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FeedPostProgressEvent;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderSpeedControlUIC;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMActivity;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;

/* loaded from: classes2.dex */
public final class kl extends ji {

    /* renamed from: t */
    public final int f101341t;

    /* renamed from: u */
    public final String f101342u;

    /* renamed from: v */
    public final int f101343v;

    /* renamed from: w */
    public final int f101344w;

    /* renamed from: x */
    public final com.tencent.mm.plugin.finder.feed.model.m0 f101345x;

    /* renamed from: y */
    public final pp2.i7 f101346y;

    /* renamed from: z */
    public final FinderMemberTimelineUIContract$Presenter$feedProgressListener$1 f101347z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r3v12, types: [com.tencent.mm.plugin.finder.feed.FinderMemberTimelineUIContract$Presenter$feedProgressListener$1] */
    public kl(final MMActivity context, int i16, String authorFinderUsername, int i17, int i18) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(authorFinderUsername, "authorFinderUsername");
        this.f101341t = i16;
        this.f101342u = authorFinderUsername;
        this.f101343v = i17;
        this.f101344w = i18;
        this.f101345x = ((com.tencent.mm.plugin.finder.viewmodel.component.a8) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.a8.class)).f125721d;
        this.f101346y = ((p62.b4) ((pp2.h7) d05.z.f207384a.a(context).c(pp2.h7.class))).f324651d;
        this.f101347z = new IListener<FeedPostProgressEvent>(context, this) { // from class: com.tencent.mm.plugin.finder.feed.FinderMemberTimelineUIContract$Presenter$feedProgressListener$1

            /* renamed from: d, reason: collision with root package name */
            public final /* synthetic */ kl f100296d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super((MMFinderUI) context);
                this.f100296d = this;
                kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.ui.MMFinderUI");
                this.__eventId = 1870727551;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FeedPostProgressEvent event = (FeedPostProgressEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                kl klVar = this.f100296d;
                String str = klVar.f101243r;
                StringBuilder sb6 = new StringBuilder("feedProgressListener localId:");
                dl.ha haVar = event.f51597g;
                sb6.append(haVar.f213014a);
                sb6.append(", progress:");
                sb6.append(haVar.f213015b);
                com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
                BaseFeedLoader baseFeedLoader = klVar.f101244s;
                BaseFinderFeedLoader baseFinderFeedLoader = baseFeedLoader instanceof BaseFinderFeedLoader ? (BaseFinderFeedLoader) baseFeedLoader : null;
                if (baseFinderFeedLoader == null) {
                    return true;
                }
                baseFinderFeedLoader.updateProgressByLocalId(haVar.f213014a);
                return true;
            }
        };
    }

    public static final void o0(kl klVar, BaseFinderFeed baseFinderFeed, tw4.g4 g4Var, com.tencent.mm.ui.widget.dialog.i1 i1Var) {
        String string;
        RecyclerView recyclerView;
        com.tencent.mm.plugin.finder.assist.v4 v4Var = com.tencent.mm.plugin.finder.assist.v4.f97129a;
        MMActivity mMActivity = klVar.f101370d;
        v4Var.j(mMActivity, g4Var, baseFinderFeed);
        v4Var.r(mMActivity, g4Var, baseFinderFeed);
        v4Var.o(mMActivity, g4Var, baseFinderFeed);
        FinderObject feedObject = baseFinderFeed.getFeedObject().getFeedObject();
        if ((feedObject != null ? j42.i0.q(feedObject) : false) || baseFinderFeed.h() != 4) {
            return;
        }
        r0 r0Var = klVar.f101373g;
        if (r0Var == null || (recyclerView = r0Var.getRecyclerView()) == null) {
            string = mMActivity.getString(R.string.gue);
            kotlin.jvm.internal.o.f(string, "getString(...)");
        } else {
            string = FinderSpeedControlUIC.B.b(recyclerView);
        }
        g4Var.g(116, string, R.raw.icons_outlined_play_control_2);
    }

    @Override // com.tencent.mm.plugin.finder.feed.l0
    public void L() {
        BaseFeedLoader baseFeedLoader;
        int i16 = this.f101344w;
        if (!((i16 == 9 || i16 == 10 || !ff2.f.f228669a.d(Integer.valueOf(this.f101343v))) ? false : true) || (baseFeedLoader = this.f101244s) == null) {
            return;
        }
        BaseFeedLoader.requestLoadMore$default(baseFeedLoader, false, 1, null);
    }

    @Override // com.tencent.mm.plugin.finder.feed.l0, com.tencent.mm.plugin.finder.feed.j8
    public tw4.o4 N3(BaseFinderFeed feed, com.tencent.mm.ui.widget.dialog.i1 sheet, c75.s0 holder) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(sheet, "sheet");
        kotlin.jvm.internal.o.g(holder, "holder");
        return new hl(feed, this, sheet);
    }

    @Override // com.tencent.mm.plugin.finder.feed.l0
    public boolean R() {
        DataBuffer<T> dataList;
        boolean zR = super.R();
        if (!zR) {
            r0 r0Var = this.f101373g;
            nl nlVar = r0Var instanceof nl ? (nl) r0Var : null;
            if (nlVar != null) {
                int i16 = nlVar.f102712r;
                BaseFeedLoader baseFeedLoader = this.f101244s;
                if (i16 == ((baseFeedLoader == null || (dataList = baseFeedLoader.getDataList()) == 0) ? 0 : dataList.size()) - 1 && nlVar.f102713s) {
                    MMActivity activity = this.f101370d;
                    kotlin.jvm.internal.o.g(activity, "activity");
                    ((com.tencent.mm.plugin.finder.viewmodel.component.pg) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.pg.class)).f127392d = false;
                    activity.finish();
                    return true;
                }
            }
        }
        return zR;
    }

    @Override // com.tencent.mm.plugin.finder.feed.l0, com.tencent.mm.plugin.finder.feed.j8
    public boolean b0() {
        return kotlin.jvm.internal.o.b(this.f101342u, np2.c.e(this.f101370d)) && this.f101343v == 2;
    }

    @Override // com.tencent.mm.plugin.finder.feed.l0
    public void k0() {
    }

    @Override // com.tencent.mm.plugin.finder.feed.l0
    public void n(BaseFinderFeed feed, MenuItem menuItem, int i16, int i17, c75.s0 holder) throws JSONException, Resources.NotFoundException {
        q12.b bVarT;
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(menuItem, "menuItem");
        kotlin.jvm.internal.o.g(holder, "holder");
        super.n(feed, menuItem, i16, i17, holder);
        int itemId = menuItem.getItemId();
        com.tencent.mm.plugin.finder.assist.v4 v4Var = com.tencent.mm.plugin.finder.assist.v4.f97129a;
        MMActivity activity = this.f101370d;
        if (itemId == 205) {
            if (feed.getFeedObject().getStickyTime() != 0) {
                tw4.u7.f(activity, activity.getString(R.string.exx), dl.f100721a);
                return;
            } else if ((feed.getFeedObject().getFeedObject().getAdFlag() & 1) == 1) {
                tw4.e1.n(activity, R.string.cq7, 0, new el(this, feed), null);
                return;
            } else {
                v4Var.I(activity, feed.getFeedObject(), true);
                return;
            }
        }
        if (itemId == 206) {
            v4Var.I(activity, feed.getFeedObject(), false);
            return;
        }
        if (itemId == 303 || itemId == 304) {
            Context context = holder.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            int integer = (!j42.s.e(context) || (bVarT = k12.a.T(k12.b.f285577e, np2.c.e(context), false, 2, null)) == null) ? 0 : bVarT.D0().getInteger(48);
            if (!(integer == 2 || integer == 3)) {
                tw4.u7.g(activity, activity.getResources().getString(R.string.cw8));
                return;
            }
            boolean z16 = menuItem.getItemId() == 304;
            e32.b0.f218143a.b(activity, feed, z16, new gl(this, z16, feed, holder));
            e32.y yVar = e32.y.f218296a;
            kotlin.jvm.internal.o.g(activity, "activity");
            al2 al2VarJ3 = ((com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).J3();
            String str = z16 ? "close_bullet_screen" : "open_bullet_screen";
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("feedid", ah0.v.t(feed.getItemId()));
            yVar.a(activity, al2VarJ3, str, true, jSONObject, (64 & 32) != 0 ? false : true, (64 & 64) != 0 ? -1 : 0);
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.ji
    public void n0(BaseFinderFeedLoader model, mi callback) {
        h42.c cVarO0;
        h42.c cVarO02;
        kotlin.jvm.internal.o.g(model, "model");
        kotlin.jvm.internal.o.g(callback, "callback");
        super.n0(model, callback);
        il ilVar = new il(this);
        com.tencent.mm.plugin.finder.feed.model.m0 m0Var = this.f101345x;
        m0Var.v0(this.f101341t, this.f101371e, ilVar);
        MMActivity context = this.f101370d;
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
        if (jzVar != null && (cVarO02 = pp2.k9.O0(jzVar, 0, 1, null)) != null) {
            cVarO02.a(m0Var);
        }
        pp2.i7 i7Var = this.f101346y;
        jl jlVar = new jl(this);
        r0 r0Var = this.f101373g;
        ((com.tencent.mm.plugin.finder.feed.model.e4) i7Var).x0(jlVar, r0Var != null ? r0Var.getRecyclerView() : null);
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar2 = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
        if (jzVar2 != null && (cVarO0 = pp2.k9.O0(jzVar2, 0, 1, null)) != null) {
            com.tencent.mm.plugin.finder.feed.model.e4 e4Var = (com.tencent.mm.plugin.finder.feed.model.e4) i7Var;
            e4Var.getClass();
            cVarO0.a(e4Var);
        }
        alive();
    }

    @Override // com.tencent.mm.plugin.finder.feed.ji, com.tencent.mm.plugin.finder.feed.l0, gj2.a
    public void onDetach() {
        h42.c cVarO0;
        h42.c cVarO02;
        com.tencent.mm.plugin.finder.feed.model.m0 m0Var = this.f101345x;
        m0Var.onDetach();
        MMActivity context = this.f101370d;
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
        if (jzVar != null && (cVarO02 = pp2.k9.O0(jzVar, 0, 1, null)) != null) {
            cVarO02.d(m0Var);
        }
        pp2.i7 i7Var = this.f101346y;
        ((com.tencent.mm.plugin.finder.feed.model.e4) i7Var).onDetach();
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar2 = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
        if (jzVar2 != null && (cVarO0 = pp2.k9.O0(jzVar2, 0, 1, null)) != null) {
            com.tencent.mm.plugin.finder.feed.model.e4 e4Var = (com.tencent.mm.plugin.finder.feed.model.e4) i7Var;
            e4Var.getClass();
            cVarO0.d(e4Var);
        }
        dead();
        super.onDetach();
    }
}
