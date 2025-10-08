package com.tencent.mm.plugin.finder.profile.uic;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FeedPostProgressEvent;
import com.tencent.mm.plugin.finder.feed.model.FinderProfileFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.profile.FinderProfileLayoutConfig$getItemConvertFactory$1;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.ad0;
import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import com.tencent.mm.plugin.finder.view.refresh.FinderProfileLoaderMoreFooter;
import com.tencent.mm.plugin.finder.view.refresh.FinderProfileLoaderMoreHeader;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderProfileDrawerUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.gu;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.vas.VASActivity;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import com.tencent.mm.view.refreshLayout.WxRefreshLayout;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.a04;
import wq4.al2;
import wq4.bj1;
import wq4.jp1;
import wq4.mx3;
import wq4.n00;
import wq4.o15;
import wq4.ws3;
import wq4.xz3;
import wq4.zg0;

@Metadata(d1 = {"\u0000\u00d2\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001aB\u000f\u0012\u0006\u0010p\u001a\u00020o\u00a2\u0006\u0004\bq\u0010rJ\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0004\u001a\u00020\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\u0012\u0010\t\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016JP\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00122\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017J\b\u0010\u001a\u001a\u00020\u0002H\u0016J\b\u0010\u001b\u001a\u00020\u0002H\u0016J\b\u0010\u001c\u001a\u00020\u0002H\u0016J\b\u0010\u001e\u001a\u00020\u001dH\u0002J\u0016\u0010!\u001a\u00020\u00022\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\f0\u001fH\u0002J \u0010&\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020%H\u0002JJ\u0010*\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020'2\u0006\u0010)\u001a\u00020(2\u0006\u0010\u0013\u001a\u00020\u00122\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002J*\u0010-\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020'2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010)\u001a\u00020(2\b\b\u0002\u0010,\u001a\u00020+H\u0002JB\u00105\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020'2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010/\u001a\u00020.2\u0006\u0010,\u001a\u00020+2\b\b\u0002\u00101\u001a\u0002002\u0006\u00102\u001a\u00020(2\u0006\u00104\u001a\u000203H\u0002J\b\u00106\u001a\u00020.H\u0002J\b\u00107\u001a\u00020\u0002H\u0002J\u0012\u00109\u001a\u00020\u00022\b\b\u0002\u00108\u001a\u00020.H\u0002J\b\u0010:\u001a\u00020\"H\u0002R\u001b\u0010?\u001a\u00020.8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u001b\u0010C\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b@\u0010<\u001a\u0004\bA\u0010BR\u001b\u0010G\u001a\u00020+8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bD\u0010<\u001a\u0004\bE\u0010FR\u001b\u0010J\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bH\u0010<\u001a\u0004\bI\u0010BR\u001b\u0010\u000b\u001a\u00020\n8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bK\u0010<\u001a\u0004\bL\u0010MR\u001b\u0010R\u001a\u00020N8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bO\u0010<\u001a\u0004\bP\u0010QR\u001b\u0010W\u001a\u00020S8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bT\u0010<\u001a\u0004\bU\u0010VR\u001b\u0010\u0013\u001a\u00020X8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bY\u0010<\u001a\u0004\bZ\u0010[R\u001b\u0010`\u001a\u00020\\8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b]\u0010<\u001a\u0004\b^\u0010_R\u001f\u0010e\u001a\u00060aR\u00020\u00008BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bb\u0010<\u001a\u0004\bc\u0010dR\u001b\u0010j\u001a\u00020f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bg\u0010<\u001a\u0004\bh\u0010iR\u0011\u0010n\u001a\u00020k8F\u00a2\u0006\u0006\u001a\u0004\bl\u0010m\u00a8\u0006s"}, d2 = {"Lcom/tencent/mm/plugin/finder/profile/uic/FinderProfileFeedUIC;", "Lcom/tencent/mm/plugin/finder/profile/uic/d6;", "Loh5/f0;", "setCoveredStyle", "setNormalStyle", "", "getLayoutId", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Lcom/tencent/mm/plugin/finder/feed/model/FinderProfileFeedLoader;", "feedLoader", "Lsf2/j5;", "feed", "pos", "Lc75/s0;", "holder", "fixCount", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "Lc75/c;", "dataList", "Lorg/json/JSONObject;", "udfKv", "onClickFeed", "onDestroy", "onResume", "onPause", "", "tabLayoutHeight", "Lcom/tencent/mm/view/recyclerview/WxRecyclerAdapter;", "adapter", "initFilterView", "", "invokeSource", "commentScene", "Lcom/tencent/mm/protocal/protobuf/FinderObject;", "startPreloadVideo", "Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;", "Landroid/view/View;", "view", "jumpProfileTimeline", "", "clickTime", "jumpToLive", "", "launchWithAnim", "Landroid/content/Intent;", "intent", "thumbView", "Landroid/graphics/Rect;", "thumbRect", "enterFinderLiveVisitorUI", "enableDragToClose", "jumpToSnsAlbumPicker", "hasFeed", "handleClickPostFromSns", "get21053ChnlExtra", "i", "Loh5/g;", "getDrawerMode", "()Z", "drawerMode", "m", "getFromFeedType", "()I", "fromFeedType", "n", "getFromFeedId", "()J", "fromFeedId", "o", "getFromCommentScene", "fromCommentScene", "p", "getFeedLoader", "()Lcom/tencent/mm/plugin/finder/feed/model/FinderProfileFeedLoader;", "Lcom/tencent/mm/plugin/finder/profile/h;", "q", "getLayoutConfig", "()Lcom/tencent/mm/plugin/finder/profile/h;", "layoutConfig", "Lcom/tencent/mm/plugin/finder/view/FinderRefreshLayout;", "r", "getRlLayout", "()Lcom/tencent/mm/plugin/finder/view/FinderRefreshLayout;", "rlLayout", "Lcom/tencent/mm/view/recyclerview/WxRecyclerView;", "s", "getRecyclerView", "()Lcom/tencent/mm/view/recyclerview/WxRecyclerView;", "Ly32/d0;", "t", "getUiBinding", "()Ly32/d0;", "uiBinding", "Lcom/tencent/mm/plugin/finder/profile/uic/l4;", "w", "getActionCallback", "()Lcom/tencent/mm/plugin/finder/profile/uic/l4;", "actionCallback", "Lcom/tencent/mm/plugin/finder/profile/uic/n2;", "B", "getDataUic", "()Lcom/tencent/mm/plugin/finder/profile/uic/n2;", "dataUic", "Lcom/tencent/mm/plugin/finder/feed/model/FinderProfileFeedLoader$State;", "getState", "()Lcom/tencent/mm/plugin/finder/feed/model/FinderProfileFeedLoader$State;", "state", "Landroidx/fragment/app/Fragment;", "fragment", "<init>", "(Landroidx/fragment/app/Fragment;)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderProfileFeedUIC extends d6 {
    public FinderProfileLoaderMoreFooter A;

    /* renamed from: B, reason: from kotlin metadata */
    public final oh5.g dataUic;
    public final FinderProfileFeedUIC$feedProgressListener$1 C;
    public final dj2.f D;
    public c75.w E;
    public final x4 F;

    /* renamed from: i, reason: from kotlin metadata */
    public final oh5.g drawerMode;

    /* renamed from: m, reason: from kotlin metadata */
    public final oh5.g fromFeedType;

    /* renamed from: n, reason: from kotlin metadata */
    public final oh5.g fromFeedId;

    /* renamed from: o, reason: from kotlin metadata */
    public final oh5.g fromCommentScene;

    /* renamed from: p, reason: from kotlin metadata */
    public final oh5.g feedLoader;

    /* renamed from: q, reason: from kotlin metadata */
    public final oh5.g layoutConfig;

    /* renamed from: r, reason: from kotlin metadata */
    public final oh5.g rlLayout;

    /* renamed from: s, reason: from kotlin metadata */
    public final oh5.g recyclerView;

    /* renamed from: t, reason: from kotlin metadata */
    public final oh5.g uiBinding;

    /* renamed from: u */
    public View f116521u;

    /* renamed from: v */
    public FrameLayout f116522v;

    /* renamed from: w, reason: from kotlin metadata */
    public final oh5.g actionCallback;

    /* renamed from: x */
    public com.tencent.mm.plugin.finder.profile.filter.q f116524x;

    /* renamed from: y */
    public boolean f116525y;

    /* renamed from: z */
    public final pp2.r8 f116526z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.tencent.mm.plugin.finder.profile.uic.FinderProfileFeedUIC$feedProgressListener$1] */
    public FinderProfileFeedUIC(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.drawerMode = oh5.h.a(new o4(this));
        this.fromFeedType = oh5.h.a(new t4(this));
        this.fromFeedId = oh5.h.a(new s4(this));
        this.fromCommentScene = oh5.h.a(new r4(this));
        this.feedLoader = oh5.h.a(new q4(this));
        this.layoutConfig = oh5.h.a(new w4(this));
        this.rlLayout = oh5.h.a(new w5(this));
        this.recyclerView = oh5.h.a(new v5(this));
        this.uiBinding = oh5.h.a(new x5(this));
        this.actionCallback = oh5.h.a(new m4(this));
        ((com.tencent.mm.plugin.finder.service.m2) ((pp2.d6) bv4.n0.c(pp2.d6.class))).getClass();
        this.f116526z = new com.tencent.mm.plugin.finder.service.c2();
        this.dataUic = oh5.h.a(new n4(this));
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.C = new IListener<FeedPostProgressEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.profile.uic.FinderProfileFeedUIC$feedProgressListener$1
            {
                this.__eventId = 1870727551;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FeedPostProgressEvent event = (FeedPostProgressEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                StringBuilder sb6 = new StringBuilder("feedProgressListener localId:");
                dl.ha haVar = event.f51597g;
                sb6.append(haVar.f213014a);
                sb6.append(", progress:");
                sb6.append(haVar.f213015b);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.ProfileFeedUIC", sb6.toString(), null);
                this.f116527d.getFeedLoader().updateProgressByLocalId(haVar.f213014a);
                return true;
            }
        };
        this.D = new dj2.f(getContext(), getContextObj().getInteger(5));
        this.F = new x4(fragment, this);
    }

    public static final /* synthetic */ int access$getFILTER_VIEW_TYPE$cp() {
        return 10000001;
    }

    private final boolean enableDragToClose() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.ProfileFeedUIC", "enableDragToClose=true", null);
        return ((dz0.m7) ((pp2.d7) bv4.n0.c(pp2.d7.class))).ga();
    }

    public final void enterFinderLiveVisitorUI(BaseFinderFeed baseFinderFeed, int i16, boolean z16, long j16, Intent intent, View view, Rect rect) throws JSONException {
        bj1 bj1Var;
        String str = get21053ChnlExtra();
        bv4.m mVarC = bv4.n0.c(pp2.qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.u1 u1Var = yc2.u1.f434591n;
        yc2.m1 m1Var = yc2.m1.f434097d;
        pp2.qa.E1((pp2.qa) mVarC, baseFinderFeed, i16, u1Var, "temp_5", str, null, 32, null);
        long longExtra = getContext().getIntent().getLongExtra("finder_from_feed_id", 0L);
        if (longExtra != 0) {
            intent.putExtra("KEY_ENTER_LIVE_PARAM_FROM_OBJECT_ID", longExtra);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.ProfileFeedUIC", "jumpToLive refObjectId/fromObjectId:".concat(ah0.v.t(longExtra)), null);
        }
        if (enableDragToClose()) {
            ((z22.u) ((a32.e) bv4.n0.c(a32.e.class))).Ma(intent, view, 280L);
            intent.putExtra("key_intent_source_rect", rect);
        }
        intent.putExtra("KEY_FINDER_FROM_FEED_TYPE", getFromFeedType());
        intent.putExtra("CURRENT_FEED_ID", baseFinderFeed.getFeedObject().getFeedObject().getId());
        intent.putExtra("LAUNCH_WITH_ANIM", z16);
        jp1 liveInfo = baseFinderFeed.getFeedObject().getFeedObject().getLiveInfo();
        intent.putExtra("KEY_ENTER_LIVE_PARAM_VR_LIVE_TYPE", liveInfo != null ? liveInfo.getInteger(42) : 0);
        int i17 = xb5.z.f422320a;
        intent.putExtra("KEY_ENTER_LIVE_PARAM_LIVE_EVENT_SOURCE", 2);
        intent.putExtra("key_chnl_extra", str);
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        String str2 = ((com.tencent.mm.plugin.finder.live.viewmodel.q9) ((pp2.s8) zVar.a((AppCompatActivity) context).c(pp2.s8.class))).f110897d;
        o15 o15Var = new o15();
        jp1 liveInfo2 = baseFinderFeed.getFeedObject().getFeedObject().getLiveInfo();
        o15Var.set(1, Long.valueOf(liveInfo2 != null ? liveInfo2.getLong(0) : 0L));
        com.tencent.mm.plugin.finder.live.viewmodel.q9.f110896h.a(intent, str2, o15Var);
        jp1 liveInfo3 = baseFinderFeed.getFeedObject().getFeedObject().getLiveInfo();
        if (liveInfo3 != null && (bj1Var = (bj1) liveInfo3.getCustom(45)) != null) {
            intent.putExtra("KEY_ENTER_LIVE_PARAM_LIVE_EVENT_INFO", bj1Var.toByteArray());
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(baseFinderFeed.getFeedObject().getFeedObject());
        zg0 zg0Var = new zg0();
        zg0Var.set(0, "");
        zg0Var.set(1, "");
        zg0Var.set(2, Boolean.FALSE);
        zg0Var.set(3, -1);
        zg0Var.set(4, -1);
        zg0Var.set(5, 1);
        mx3 mx3Var = new mx3();
        Activity context2 = getContext();
        kotlin.jvm.internal.o.g(context2, "context");
        d05.z zVar2 = d05.z.f207384a;
        if (!(context2 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        mx3Var.set(1, Integer.valueOf(((jz) zVar2.a((AppCompatActivity) context2).a(jz.class)).f126830m));
        mx3Var.set(5, baseFinderFeed.getFeedObject().getFeedObject());
        zg0Var.set(6, mx3Var);
        if (longExtra != 0) {
            a04 a04Var = new a04();
            a04Var.set(13, new n00());
            n00 n00Var = (n00) a04Var.getCustom(13);
            if (n00Var != null) {
                n00Var.set(0, Long.valueOf(longExtra));
            }
            Integer numValueOf = Integer.valueOf(getContext().getIntent().getIntExtra("key_from_comment_scene", 0));
            if (!(numValueOf.intValue() != 0)) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                int iIntValue = numValueOf.intValue();
                n00 n00Var2 = (n00) a04Var.getCustom(13);
                if (n00Var2 != null) {
                    n00Var2.set(2, String.valueOf(iIntValue));
                }
            }
            n00 n00Var3 = (n00) a04Var.getCustom(13);
            if (n00Var3 != null) {
                n00Var3.set(1, Integer.valueOf(getFromFeedType() == 1 ? 1 : 2));
            }
            LinkedList list = a04Var.getList(20);
            xz3 xz3Var = new xz3();
            xz3Var.set(0, "UserClick");
            xz3Var.set(1, Long.valueOf(j16));
            list.add(xz3Var);
            zg0Var.set(7, a04Var);
        } else {
            a04 a04Var2 = new a04();
            a04Var2.set(13, new n00());
            Integer numValueOf2 = Integer.valueOf(getContext().getIntent().getIntExtra("key_from_comment_scene", 0));
            if (!(numValueOf2.intValue() != 0)) {
                numValueOf2 = null;
            }
            if (numValueOf2 != null) {
                int iIntValue2 = numValueOf2.intValue();
                n00 n00Var4 = (n00) a04Var2.getCustom(13);
                if (n00Var4 != null) {
                    n00Var4.set(2, String.valueOf(iIntValue2));
                }
            }
            zg0Var.set(7, a04Var2);
        }
        ((v52.f1) ((zb5.e0) bv4.n0.c(zb5.e0.class))).ma(getActivity(), intent, arrayList, 0, zg0Var, null);
    }

    private final String get21053ChnlExtra() throws JSONException {
        String stringExtra = getIntent().getStringExtra("key_extra_info");
        String string = "";
        if (stringExtra != null) {
            try {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.ProfileFeedUIC", "get21053ChnlExtra origin chnl_extra:".concat(stringExtra), null);
                String string2 = new JSONObject(wk5.i0.r(stringExtra, ";", ",", false)).toString();
                kotlin.jvm.internal.o.f(string2, "toString(...)");
                string = string2;
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.n("Finder.ProfileFeedUIC", th6, "", new Object[0]);
            }
        }
        long longExtra = getContext().getIntent().getLongExtra("finder_from_feed_id", 0L);
        Long lValueOf = Long.valueOf(longExtra);
        if (!(lValueOf.longValue() != 0)) {
            lValueOf = null;
        }
        if (lValueOf != null) {
            long jLongValue = lValueOf.longValue();
            if (!(string.length() > 0)) {
                string = null;
            }
            JSONObject jSONObject = string != null ? new JSONObject(string) : new JSONObject("{}");
            jSONObject.put("from_feed_id", ah0.v.t(jLongValue));
            string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
        }
        Integer numValueOf = Integer.valueOf(getContext().getIntent().getIntExtra("finder_from_feed_type", 0));
        if (!(numValueOf.intValue() != 0)) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            if (!(string.length() > 0)) {
                string = null;
            }
            JSONObject jSONObject2 = string != null ? new JSONObject(string) : new JSONObject("{}");
            jSONObject2.put("head_enter_type", String.valueOf(iIntValue));
            string = jSONObject2.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
        }
        Integer numValueOf2 = Integer.valueOf(getContext().getIntent().getIntExtra("key_from_comment_scene", 0));
        if (!(numValueOf2.intValue() != 0)) {
            numValueOf2 = null;
        }
        if (numValueOf2 != null) {
            int iIntValue2 = numValueOf2.intValue();
            if (!(string.length() > 0)) {
                string = null;
            }
            JSONObject jSONObject3 = string != null ? new JSONObject(string) : new JSONObject("{}");
            jSONObject3.put("from_comment_scene", String.valueOf(iIntValue2));
            jSONObject3.put("ref_commentscene", String.valueOf(iIntValue2));
            string = jSONObject3.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
        }
        String strA = sf2.m2.f355463f.a().a(longExtra);
        if (!(strA.length() > 0)) {
            strA = null;
        }
        if (strA == null) {
            return string;
        }
        String str = string.length() > 0 ? string : null;
        JSONObject jSONObject4 = str != null ? new JSONObject(str) : new JSONObject("{}");
        jSONObject4.put("feed_ad_report_info", strA);
        String string3 = jSONObject4.toString();
        kotlin.jvm.internal.o.f(string3, "toString(...)");
        return string3;
    }

    public final l4 getActionCallback() {
        return (l4) ((oh5.n) this.actionCallback).getValue();
    }

    private final n2 getDataUic() {
        return (n2) ((oh5.n) this.dataUic).getValue();
    }

    public final boolean getDrawerMode() {
        return ((Boolean) ((oh5.n) this.drawerMode).getValue()).booleanValue();
    }

    public final FinderProfileFeedLoader getFeedLoader() {
        return (FinderProfileFeedLoader) ((oh5.n) this.feedLoader).getValue();
    }

    public final int getFromCommentScene() {
        return ((Number) ((oh5.n) this.fromCommentScene).getValue()).intValue();
    }

    public final long getFromFeedId() {
        return ((Number) ((oh5.n) this.fromFeedId).getValue()).longValue();
    }

    public final int getFromFeedType() {
        return ((Number) ((oh5.n) this.fromFeedType).getValue()).intValue();
    }

    private final com.tencent.mm.plugin.finder.profile.h getLayoutConfig() {
        return (com.tencent.mm.plugin.finder.profile.h) ((oh5.n) this.layoutConfig).getValue();
    }

    public final WxRecyclerView getRecyclerView() {
        return (WxRecyclerView) ((oh5.n) this.recyclerView).getValue();
    }

    public final FinderRefreshLayout getRlLayout() {
        return (FinderRefreshLayout) ((oh5.n) this.rlLayout).getValue();
    }

    public final y32.d0 getUiBinding() {
        return (y32.d0) ((oh5.n) this.uiBinding).getValue();
    }

    public final void handleClickPostFromSns(boolean z16) {
        ((fk2.f3) bv4.n0.c(fk2.f3.class)).Af(getContext(), true, z16);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(rg0.j1.b().j());
        sb6.append('_');
        boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        sb6.append(System.currentTimeMillis());
        String string = sb6.toString();
        fk2.k2 k2Var = fk2.k2.f230402a;
        k2Var.V(k2Var.i(getContext(), 13, false));
        k2Var.A(4);
        k2Var.Q(string);
        jumpToSnsAlbumPicker();
    }

    public static /* synthetic */ void handleClickPostFromSns$default(FinderProfileFeedUIC finderProfileFeedUIC, boolean z16, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            z16 = false;
        }
        finderProfileFeedUIC.handleClickPostFromSns(z16);
    }

    public final void initFilterView(WxRecyclerAdapter<sf2.j5> wxRecyclerAdapter) {
        com.tencent.mm.plugin.finder.profile.filter.q qVar;
        View viewJ;
        if (((ad0) ((pp2.ia) bv4.n0.c(pp2.ia.class))).isTeenMode() || (qVar = this.f116524x) == null || (viewJ = com.tencent.mm.plugin.finder.profile.filter.q.j(qVar, 0, 1, null)) == null) {
            return;
        }
        this.E = c75.n0.Q(wxRecyclerAdapter, viewJ, 10000001, false, 4, null);
    }

    public final void jumpProfileTimeline(FinderProfileFeedLoader finderProfileFeedLoader, int i16, BaseFinderFeed baseFinderFeed, View view, RecyclerView recyclerView, List<? extends c75.c> list, JSONObject jSONObject) throws JSONException {
        i2 i2Var;
        String string;
        FragmentActivity activity;
        FinderItem feedObject;
        FinderObject feedObject2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z16 = false;
        String str = null;
        if (jCurrentTimeMillis - q52.i.f333220a < 500) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderFastClickHandler", "[isFastClick] true, currentClickTime:" + jCurrentTimeMillis + ", lastClickTime:" + q52.i.f333220a, null);
            z16 = true;
        }
        q52.i.f333220a = jCurrentTimeMillis;
        if (z16) {
            return;
        }
        if (i16 >= 0 && i16 < finderProfileFeedLoader.getDataList().size()) {
            Object obj = finderProfileFeedLoader.getDataList().get(i16);
            BaseFinderFeed baseFinderFeed2 = obj instanceof BaseFinderFeed ? (BaseFinderFeed) obj : null;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.ProfileFeedUIC", "jumpProfileTimeline pos:" + i16 + " feed:" + ah0.v.t((baseFinderFeed2 == null || (feedObject = baseFinderFeed2.getFeedObject()) == null || (feedObject2 = feedObject.getFeedObject()) == null) ? 0L : feedObject2.getId()), null);
            int i17 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).Qd().I;
            if (i17 == 0 || i17 == 1 || i17 != 2) {
            }
        }
        Intent intent = new Intent();
        d05.u uVar = d05.u.f207372a;
        n2 n2Var = (n2) uVar.b(getContext()).a(n2.class);
        String username = getUsername();
        n2Var.getClass();
        if (TextUtils.isEmpty(username) || (i2Var = (i2) n2Var.f117157q.get(username)) == null) {
            i2Var = null;
        }
        finderProfileFeedLoader.saveCache(intent, i16, i2Var);
        intent.putExtra("KEY_FROM_TOPIC_ID", finderProfileFeedLoader.getCurTopicId());
        intent.putExtra("finder_username", getUsername());
        intent.putExtra("KEY_FINDER_SELF_FLAG", isSelfFlag());
        Fragment fragment = getFragment();
        if (fragment != null && (activity = fragment.getActivity()) != null) {
            str = ((jz) uVar.b(activity).a(jz.class)).f126836q;
        }
        if (TextUtils.isEmpty(str)) {
            ((vf2.k) ((dc5.g) bv4.n0.c(dc5.g.class))).getClass();
            qh2.x xVar = qh2.x.f337126a;
            intent.putExtra("key_click_tab_context_id", qh2.x.f337131f);
        }
        fz fzVar = jz.f126821y1;
        fz.e(fzVar, getActivity(), intent, 0L, null, 0, 0, false, 0, 252, null);
        intent.putExtra("KEY_FINDER_FEEDID", baseFinderFeed.getFeedObject().getId());
        intent.putExtra("KEY_SEARCH_WRORD", getActivity().getIntent().getStringExtra("KEY_SEARCH_WRORD"));
        intent.putExtra("KEY_REQUEST_BACK_DATA", z22.x.e(intent, view, 0L, false, false, z22.u.f441242d.sa(recyclerView, baseFinderFeed.getFeedObject().getId(), list, new u4(recyclerView, finderProfileFeedLoader)), 14, null));
        ((com.tencent.mm.plugin.finder.live.viewmodel.q9) ((pp2.s8) uVar.b(getContext()).c(pp2.s8.class))).E3(intent);
        np2.c.c(getActivity(), intent);
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).le(getActivity(), intent);
        ((fk2.f3) bv4.n0.c(fk2.f3.class)).Ia(baseFinderFeed.getItemId(), 1);
        jz jzVarF = fzVar.f(getContext());
        if (jzVarF != null) {
            al2 al2VarJ3 = jzVarF.J3();
            bv4.m mVarC = bv4.n0.c(fk2.f3.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            fk2.f3 f3Var = (fk2.f3) mVarC;
            long itemId = baseFinderFeed.getItemId();
            if (jSONObject == null || (string = jSONObject.toString()) == null) {
                string = "";
            }
            fk2.f3.vb(f3Var, al2VarJ3, itemId, recyclerView, 0, string, i16 + 1, null, 72, null);
        }
    }

    private final void jumpToLive(BaseFinderFeed baseFinderFeed, int i16, View view, long j16) {
        ImageView imageView = (ImageView) view.findViewById(R.id.fz0);
        kotlin.jvm.internal.o.d(imageView);
        Rect rectD = z22.x.d(imageView);
        pp2.d7 d7Var = (pp2.d7) bv4.n0.c(pp2.d7.class);
        ((dz0.m7) d7Var).da(new pp2.eb(baseFinderFeed.getFeedObject().getUserName(), baseFinderFeed.getFeedObject().getId(), baseFinderFeed.getFeedObject().getObjectNonceId(), baseFinderFeed.getFeedObject().getLiveInfo(), baseFinderFeed.c0(), baseFinderFeed.getFeedObject().getNickName(), imageView, null, 128, null), baseFinderFeed.getItemId(), view, up2.a.f374654e, new v4(this, baseFinderFeed, i16, j16, imageView, rectD));
    }

    public static /* synthetic */ void jumpToLive$default(FinderProfileFeedUIC finderProfileFeedUIC, BaseFinderFeed baseFinderFeed, int i16, View view, long j16, int i17, Object obj) {
        if ((i17 & 8) != 0) {
            j16 = SystemClock.elapsedRealtime();
        }
        finderProfileFeedUIC.jumpToLive(baseFinderFeed, i16, view, j16);
    }

    private final void jumpToSnsAlbumPicker() {
        String string;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(rg0.j1.b().j());
        sb6.append('_');
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        sb6.append(System.currentTimeMillis());
        String string2 = sb6.toString();
        fk2.k2.f230402a.S(string2, null);
        Intent intent = new Intent();
        intent.putExtra("key_finder_post_id", string2);
        AppCompatActivity context = getActivity();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
        if (jzVar == null || (string = jzVar.J3().getString(1)) == null) {
            string = "";
        }
        intent.putExtra("key_finder_context_id", string);
        np2.c.c(getActivity(), intent);
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).Xg(getContext(), intent);
    }

    private final void startPreloadVideo(String str, int i16, FinderObject finderObject) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.ProfileFeedUIC", "startPreloadVideo " + str + " feedId:" + ah0.v.t(finderObject.getId()), null);
        ArrayList arrayList = new ArrayList();
        arrayList.add(finderObject);
        pp2.r8 r8Var = this.f116526z;
        int i17 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).Qd().I;
        ((com.tencent.mm.plugin.finder.service.c2) r8Var).a(i16, arrayList, (i17 != 0 ? i17 != 1 ? i17 != 2 ? i17 != 3 ? i17 != 4 ? new dj2.a(false, false, 1) : new dj2.a(true, true, 0) : new dj2.a(true, true, 1) : new dj2.a(false, true, 0) : new dj2.a(false, true, 1) : new dj2.a(true, true, 1)).f211911c);
    }

    public final float tabLayoutHeight() {
        View viewFindViewById = getActivity().findViewById(R.id.nuq);
        boolean z16 = false;
        if (viewFindViewById != null && viewFindViewById.getVisibility() == 0) {
            z16 = true;
        }
        return z16 ? 40.0f : 0.0f;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.b6m;
    }

    public final FinderProfileFeedLoader.State getState() {
        return getFeedLoader().getState();
    }

    /* JADX WARN: Removed duplicated region for block: B:143:0x0159  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onClickFeed(com.tencent.mm.plugin.finder.feed.model.FinderProfileFeedLoader r26, sf2.j5 r27, int r28, c75.s0 r29, int r30, androidx.recyclerview.widget.RecyclerView r31, java.util.List<? extends c75.c> r32, org.json.JSONObject r33) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 555
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.profile.uic.FinderProfileFeedUIC.onClickFeed(com.tencent.mm.plugin.finder.feed.model.FinderProfileFeedLoader, sf2.j5, int, c75.s0, int, androidx.recyclerview.widget.RecyclerView, java.util.List, org.json.JSONObject):void");
    }

    @Override // com.tencent.mm.plugin.finder.profile.uic.d6, com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        Activity parentActivity;
        FinderProfileDrawerUIC finderProfileDrawerUIC;
        g32.r6 r6Var;
        super.onCreate(bundle);
        d05.u uVar = d05.u.f207372a;
        ((gu) uVar.b(getContext()).a(gu.class)).B3("if_watching", 0);
        alive();
        FinderProfileFeedLoader feedLoader = getFeedLoader();
        Fragment fragment = getFragment();
        kotlin.jvm.internal.o.d(fragment);
        androidx.lifecycle.c1 c1VarA = uVar.d(fragment).a(g4.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        g4 g4Var = (g4) c1VarA;
        String stringExtra = getIntent().getStringExtra("KEY_FINDER_PROFILE_UI_REQUEST_LIST_POSITION");
        if (stringExtra == null) {
            stringExtra = "";
        }
        feedLoader.setLiveNoticeId(stringExtra);
        feedLoader.setJustWathcedCallback(new y4(feedLoader, this));
        feedLoader.setScrollCallback(new a5(this));
        feedLoader.setReadFeedId(Long.valueOf(getIntent().getLongExtra("finder_read_feed_id", -1L)));
        feedLoader.setPoiInteractionInfo(g4Var.M3());
        feedLoader.setCollectionId(Long.valueOf(getIntent().getLongExtra("key_finder_collection_id", 0L)));
        Dispatcher.register$default(feedLoader, getActionCallback(), false, 2, null);
        cl2.f0 f0VarA = cl2.g0.f24678a.a(feedLoader.getUsername());
        if (f0VarA != null && (r6Var = f0VarA.f24674b) != null) {
            feedLoader.getTopicFilterList().addAll(r6Var.T());
        }
        ws3 ws3Var = new ws3();
        ws3Var.set(0, Integer.valueOf(getIntent().getIntExtra("KEY_JSAPI_SOURCE_TYPE", 0)));
        String stringExtra2 = getIntent().getStringExtra("KEY_JSAPI_SOURCE_BUFFER");
        if (stringExtra2 != null) {
            ws3Var.set(1, stringExtra2);
        }
        feedLoader.setSourceInfo(ws3Var);
        this.f116521u = getUiBinding().f429121e;
        this.f116522v = getUiBinding().f429120d;
        getRlLayout().setOnSimpleAction(new n5(this));
        if (isSelfFlag()) {
            FinderProfileLoaderMoreFooter finderProfileLoaderMoreFooter = new FinderProfileLoaderMoreFooter(getActivity(), null);
            finderProfileLoaderMoreFooter.j(R.layout.bmp);
            finderProfileLoaderMoreFooter.setFooterLoadingState(8);
            getRlLayout().D(finderProfileLoaderMoreFooter);
            this.A = finderProfileLoaderMoreFooter;
        } else {
            FinderProfileLoaderMoreFooter finderProfileLoaderMoreFooter2 = new FinderProfileLoaderMoreFooter(getActivity(), null);
            finderProfileLoaderMoreFooter2.j(R.layout.bsd);
            finderProfileLoaderMoreFooter2.setFooterLoadingState(8);
            getRlLayout().D(finderProfileLoaderMoreFooter2);
            this.A = finderProfileLoaderMoreFooter2;
            FinderProfileLoaderMoreHeader finderProfileLoaderMoreHeader = new FinderProfileLoaderMoreHeader(getActivity(), null);
            finderProfileLoaderMoreHeader.removeAllViews();
            View.inflate(finderProfileLoaderMoreHeader.getContext(), R.layout.dv4, finderProfileLoaderMoreHeader);
            getRlLayout().F(finderProfileLoaderMoreHeader);
        }
        getRecyclerView().setLayoutManager(getLayoutConfig().d(getActivity()));
        RecyclerView.LayoutManager layoutManager = getRecyclerView().getLayoutManager();
        GridLayoutManager gridLayoutManager = layoutManager instanceof GridLayoutManager ? (GridLayoutManager) layoutManager : null;
        if (gridLayoutManager != null) {
            gridLayoutManager.B = new o5(this);
        }
        getRecyclerView().N(getLayoutConfig().c());
        WxRecyclerView recyclerView = getRecyclerView();
        com.tencent.mm.plugin.finder.profile.h layoutConfig = getLayoutConfig();
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        recyclerView.setRecycledViewPool(layoutConfig.e((MMActivity) activity));
        WxRecyclerView recyclerView2 = getRecyclerView();
        com.tencent.mm.plugin.finder.profile.h layoutConfig2 = getLayoutConfig();
        layoutConfig2.getClass();
        q5 q5Var = new q5(this, new FinderProfileLayoutConfig$getItemConvertFactory$1(layoutConfig2, null), getFeedLoader().getDataList());
        q5Var.f20416o = new r5(this, q5Var);
        recyclerView2.setAdapter(q5Var);
        getFeedLoader().setOnFilterDataChanged(new t5(this));
        getFeedLoader().setInitDone(new u5(this));
        getFeedLoader().setCantShowBtn(new b5(this));
        getFeedLoader().setRefreshPullTopStatusCallback(new c5(this));
        getRlLayout().getCommonConfig().f236601c = false;
        getFeedLoader().setOnFetchCallback(new d5(this));
        getFeedLoader().setFetchEndCallback(new f5(this));
        getFeedLoader().setHandleStickyEvent(new g5(this));
        getFeedLoader().setClickToLoadJustWatch(new h5(this));
        getFeedLoader().setJustWatchingCallback(new i5(this));
        getFeedLoader().setRefreshEndCallback(new j5(this));
        BaseFeedLoader.requestInit$default(getFeedLoader(), false, 1, null);
        getFeedLoader().requestRefresh();
        n2 n2Var = (n2) uVar.b(getContext()).e(n2.class);
        if (n2Var != null) {
            n2Var.B3(3736, 1, 2);
        }
        FinderRefreshLayout rlLayout = getRlLayout();
        kotlin.jvm.internal.o.f(rlLayout, "<get-rlLayout>(...)");
        WxRefreshLayout.y(rlLayout, false, 1, null);
        getRecyclerView().f(this.F);
        a20 a20Var = a20.f118939a;
        if (((Number) a20Var.x0().p()).intValue() == 1) {
            getRecyclerView().f(new t42.m7("Finder.ProfileFeedUIC", new k5(this)));
        }
        if (((Number) a20Var.d0().p()).intValue() == 1) {
            WxRecyclerView recyclerView3 = getRecyclerView();
            kotlin.jvm.internal.o.f(recyclerView3, "<get-recyclerView>(...)");
            this.D.b(recyclerView3, getContextObj());
        } else {
            wi2.k kVar = (wi2.k) bv4.n0.c(wi2.k.class);
            WxRecyclerView recyclerView4 = getRecyclerView();
            kotlin.jvm.internal.o.f(recyclerView4, "<get-recyclerView>(...)");
            kVar.aa(recyclerView4, getContextObj());
        }
        if (Build.VERSION.SDK_INT >= 26) {
            ri2.j jVar = ri2.j.f346352a;
            WxRecyclerView recyclerView5 = getRecyclerView();
            kotlin.jvm.internal.o.f(recyclerView5, "<get-recyclerView>(...)");
            jVar.a(recyclerView5, "FinderProfileFeedUIC");
        }
        androidx.lifecycle.c1 c1VarA2 = uVar.b(getContext()).a(jz.class);
        kotlin.jvm.internal.o.f(c1VarA2, "get(...)");
        h42.n nVarM3 = ((jz) c1VarA2).M3(-1);
        if (nVarM3 != null) {
            WxRecyclerView recyclerView6 = getRecyclerView();
            kotlin.jvm.internal.o.f(recyclerView6, "<get-recyclerView>(...)");
            nVarM3.d(recyclerView6);
        }
        Fragment fragment2 = getFragment();
        kotlin.jvm.internal.o.d(fragment2);
        androidx.lifecycle.c1 c1VarA3 = uVar.d(fragment2).a(g4.class);
        kotlin.jvm.internal.o.f(c1VarA3, "get(...)");
        AppBarLayout appBarLayoutK3 = ((i0) uVar.c(getActivity()).a(i0.class)).K3();
        kotlin.jvm.internal.o.f(appBarLayoutK3, "<get-appBarLayout>(...)");
        appBarLayoutK3.a(new l5((g4) c1VarA3, this));
        Activity context = getContext();
        VASActivity vASActivity = context instanceof VASActivity ? (VASActivity) context : null;
        if (vASActivity == null || (parentActivity = vASActivity.getParentActivity()) == null || (finderProfileDrawerUIC = (FinderProfileDrawerUIC) uVar.b(parentActivity).e(FinderProfileDrawerUIC.class)) == null) {
            return;
        }
        finderProfileDrawerUIC.f125618q.add(new m5(this, parentActivity));
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        getFeedLoader().unregister(getActionCallback());
        dead();
        this.D.f();
        getRecyclerView().U0(this.F);
        ((fk2.f3) bv4.n0.c(fk2.f3.class)).f230322p = false;
        ((fk2.f3) bv4.n0.c(fk2.f3.class)).f230321o = false;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        pp2.qa qaVar = (pp2.qa) bv4.n0.c(pp2.qa.class);
        WxRecyclerView recyclerView = getRecyclerView();
        yc2.u1 u1Var = yc2.u1.f434586f;
        yc2.m1 m1Var = yc2.m1.f434097d;
        ((yc2.h0) qaVar).Ta(recyclerView, u1Var, "temp_5", yc2.w.f434644f, getFromFeedType(), getFromFeedId(), getFromCommentScene());
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        View view;
        View viewFindViewById;
        View view2;
        FinderProfileFeedLoader.State state = getFeedLoader().getState();
        FinderProfileFeedLoader.State state2 = FinderProfileFeedLoader.State.LOADED;
        if (state == state2) {
            pp2.qa qaVar = (pp2.qa) bv4.n0.c(pp2.qa.class);
            WxRecyclerView recyclerView = getRecyclerView();
            yc2.u1 u1Var = yc2.u1.f434586f;
            yc2.m1 m1Var = yc2.m1.f434097d;
            ((yc2.h0) qaVar).Ta(recyclerView, u1Var, "temp_5", yc2.w.f434643e, getFromFeedType(), getFromFeedId(), getFromCommentScene());
        }
        if (getFeedLoader().getSize() > 0) {
            i75.c loadMoreFooter = getRlLayout().getLoadMoreFooter();
            if ((loadMoreFooter == null || (view2 = loadMoreFooter.getView()) == null || view2.getVisibility() != 0) ? false : true) {
                i75.c loadMoreFooter2 = getRlLayout().getLoadMoreFooter();
                if ((loadMoreFooter2 == null || (view = loadMoreFooter2.getView()) == null || (viewFindViewById = view.findViewById(R.id.hpy)) == null || viewFindViewById.getVisibility() != 0) ? false : true) {
                    ((fk2.f3) bv4.n0.c(fk2.f3.class)).f230321o = true;
                    ((fk2.f3) bv4.n0.c(fk2.f3.class)).f230322p = true;
                    ((fk2.f3) bv4.n0.c(fk2.f3.class)).Af(getContext(), false, true);
                }
            }
        }
        if (getFeedLoader().getSize() == 0 && getFeedLoader().getState() == state2 && getUiBinding().f429126j.getVisibility() == 0) {
            ((fk2.f3) bv4.n0.c(fk2.f3.class)).f230322p = false;
            ((fk2.f3) bv4.n0.c(fk2.f3.class)).f230321o = true;
            ((fk2.f3) bv4.n0.c(fk2.f3.class)).Af(getContext(), false, false);
        }
    }

    public final void setCoveredStyle() {
        com.tencent.mm.plugin.finder.profile.filter.q qVar = this.f116524x;
        if (qVar != null) {
            qVar.h(true);
        }
        FrameLayout frameLayout = this.f116522v;
        if (frameLayout != null) {
            frameLayout.setBackgroundResource(R.color.a9e);
        }
    }

    public final void setNormalStyle() {
        com.tencent.mm.plugin.finder.profile.filter.q qVar = this.f116524x;
        if (qVar != null) {
            qVar.h(false);
        }
        FrameLayout frameLayout = this.f116522v;
        if (frameLayout != null) {
            frameLayout.setBackgroundResource(R.color.f);
        }
    }
}
