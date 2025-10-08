package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.view.FinderHotCommentLayout;
import com.tencent.mm.protocal.protobuf.FinderCommentInfo;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.q04;

/* loaded from: classes2.dex */
public final class hd extends ha0 implements pp2.e6 {

    /* renamed from: r, reason: collision with root package name */
    public static final ConcurrentHashMap f126544r = new ConcurrentHashMap();

    /* renamed from: e, reason: collision with root package name */
    public final sf2.c f126545e;

    /* renamed from: f, reason: collision with root package name */
    public long f126546f;

    /* renamed from: g, reason: collision with root package name */
    public long f126547g;

    /* renamed from: h, reason: collision with root package name */
    public long f126548h;

    /* renamed from: i, reason: collision with root package name */
    public long f126549i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f126550m;

    /* renamed from: n, reason: collision with root package name */
    public final Map f126551n;

    /* renamed from: o, reason: collision with root package name */
    public FinderCommentInfo f126552o;

    /* renamed from: p, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.feed.model.m0 f126553p;

    /* renamed from: q, reason: collision with root package name */
    public int f126554q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hd(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f126545e = sf2.c.f355277f;
        this.f126551n = new LinkedHashMap();
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.ha0
    public View B3(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        return holder.n(R.id.ehc);
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.ha0
    public sf2.c C3() {
        return this.f126545e;
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.ha0
    public void D3(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        F3(holder);
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.ha0
    public boolean I3(c75.s0 holder, boolean z16) {
        kotlin.jvm.internal.o.g(holder, "holder");
        Object obj = holder.f20435i;
        BaseFinderFeed baseFinderFeed = obj instanceof BaseFinderFeed ? (BaseFinderFeed) obj : null;
        if (baseFinderFeed == null) {
            return false;
        }
        return (B3(holder) == null || com.tencent.mm.sdk.platformtools.x8.L0((LinkedList) P3(baseFinderFeed.getItemId()).getValue())) ? false : true;
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.ha0
    public void J3(c75.s0 holder, boolean z16, long j16, long j17) throws JSONException {
        kotlin.jvm.internal.o.g(holder, "holder");
        if (z16) {
            if (this.f126547g == j16) {
                S3(j16, 1);
            }
            View viewB3 = B3(holder);
            if (viewB3 != null && viewB3.getVisibility() == 0) {
                Q3(holder);
                return;
            }
            this.f126547g = 0L;
            this.f126548h = 0L;
            this.f126549i = 0L;
            this.f126546f = 0L;
            this.f126550m = false;
            this.f126554q = 0;
        }
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.ha0
    public void L3(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        Q3(holder);
        M3(false, holder);
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.ha0
    public void N3(c75.s0 holder) {
        FinderCommentInfo finderCommentInfo;
        kotlin.jvm.internal.o.g(holder, "holder");
        super.N3(holder);
        Object obj = holder.f20435i;
        BaseFinderFeed baseFinderFeed = obj instanceof BaseFinderFeed ? (BaseFinderFeed) obj : null;
        if (baseFinderFeed == null) {
            return;
        }
        FinderHotCommentLayout finderHotCommentLayout = (FinderHotCommentLayout) holder.n(R.id.ehd);
        if (finderHotCommentLayout == null) {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.FeedHotCommentUIC", "Skip updating hot comment since hotCommentContentLayout is empty, feedId:" + baseFinderFeed.getItemId(), null);
            return;
        }
        finderHotCommentLayout.setVisibility(8);
        LinkedList linkedList = (LinkedList) P3(baseFinderFeed.getItemId()).getValue();
        if (linkedList == null || (finderCommentInfo = (FinderCommentInfo) ph5.n0.X(linkedList)) == null) {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.FeedHotCommentUIC", "Skip updating hot comment since commentList is empty, feedId:" + baseFinderFeed.getItemId(), null);
            return;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(finderCommentInfo.getContent())) {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.FeedHotCommentUIC", "Skip updating hot comment since comment content is empty, feedId:" + baseFinderFeed.getItemId(), null);
            return;
        }
        if (this.f126547g == 0) {
            Q3(holder);
        }
        finderHotCommentLayout.setVisibility(0);
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Activity context = getContext();
        String content = finderCommentInfo.getContent();
        ((w90.e) xVar).getClass();
        finderHotCommentLayout.a(com.tencent.mm.pluginsdk.ui.span.a0.i(context, content), finderCommentInfo);
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        yq yqVar = (yq) d05.z.f207384a.a(activity).e(yq.class);
        if (yqVar != null) {
            com.tencent.mm.plugin.finder.feed.dj djVar = yqVar.f128412e;
            if (djVar != null) {
                djVar.a();
            } else {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
        }
    }

    public final void O3(long j16) {
        f126544r.remove(Long.valueOf(j16));
        com.tencent.mm.plugin.finder.feed.model.m0 m0Var = this.f126553p;
        if (m0Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j(m0Var.f102290h, "removeCache feedId=" + j16, null);
            m0Var.f102298s.remove(Long.valueOf(j16));
            cl2.o.f24718a.d(j16);
        }
    }

    public final androidx.lifecycle.j0 P3(long j16) {
        Object objPutIfAbsent;
        ConcurrentHashMap concurrentHashMap = f126544r;
        Long lValueOf = Long.valueOf(j16);
        Object j0Var = concurrentHashMap.get(lValueOf);
        if (j0Var == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(lValueOf, (j0Var = new androidx.lifecycle.j0()))) != null) {
            j0Var = objPutIfAbsent;
        }
        return (androidx.lifecycle.j0) j0Var;
    }

    public final void Q3(c75.s0 s0Var) {
        Object obj = s0Var.f20435i;
        BaseFinderFeed baseFinderFeed = obj instanceof BaseFinderFeed ? (BaseFinderFeed) obj : null;
        if (baseFinderFeed == null) {
            return;
        }
        q04 q04Var = (q04) ph5.n0.X(baseFinderFeed.getFeedObject().getMediaList());
        long j16 = (q04Var != null ? q04Var.getLong(24) : 0L) / 1000;
        this.f126547g = baseFinderFeed.getItemId();
        LinkedList linkedList = (LinkedList) P3(baseFinderFeed.getItemId()).getValue();
        FinderCommentInfo finderCommentInfo = linkedList != null ? (FinderCommentInfo) ph5.n0.X(linkedList) : null;
        this.f126552o = finderCommentInfo;
        this.f126548h = finderCommentInfo != null ? finderCommentInfo.getCommentId() : 0L;
        FinderCommentInfo finderCommentInfo2 = this.f126552o;
        this.f126554q = finderCommentInfo2 != null ? finderCommentInfo2.getContent_type() : 0;
        this.f126549i = j16;
        this.f126546f = System.currentTimeMillis();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedHotCommentUIC", "hotcomment is expose, showingFeedId = " + this.f126547g + " startExposeTime = " + this.f126546f + " showingCommentId = " + this.f126548h + " showingDuration = " + this.f126549i, null);
    }

    public final void R3() {
        this.f126546f = System.currentTimeMillis();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedHotCommentUIC", "hotcomment is expose, showingFeedId = " + this.f126547g + " startExposeTime = " + this.f126546f + " showingCommentId = " + this.f126548h + " showingDuration = " + this.f126549i, null);
    }

    public final void S3(long j16, int i16) throws JSONException {
        if (j16 == 0) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        Object obj = ((LinkedHashMap) this.f126551n).get(Long.valueOf(j16));
        if (obj == null) {
            obj = 0L;
        }
        nz.r rVar = (nz.r) bv4.n0.c(nz.r.class);
        long j17 = this.f126548h;
        ((mz.m) rVar).getClass();
        jSONObject2.put("cid", fx1.b.s(j17));
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        jSONObject2.put("feedid", fx1.b.s(j16));
        jSONObject2.put("current_play_sec", obj);
        jSONObject2.put("video_duration", this.f126549i);
        jSONObject2.put("expose_start_time", this.f126546f);
        jSONObject2.put("expose_end_time", System.currentTimeMillis());
        jSONObject2.put("expose_end_type", i16);
        jSONObject2.put(oa.b.CONTENT_TYPE, this.f126554q);
        jSONObject.put("hot_comment", jSONObject2);
        T3(jSONObject2);
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        fk2.p5.e(fk2.p5.f230556a, jzVar != null ? jzVar.J3() : null, "hot_comment", 0, jSONObject, false, 16, null);
    }

    public final void T3(JSONObject jSONObject) throws JSONException {
        FinderCommentInfo finderCommentInfo = this.f126552o;
        int expandCommentCount = finderCommentInfo != null ? finderCommentInfo.getExpandCommentCount() : 0;
        FinderCommentInfo finderCommentInfo2 = this.f126552o;
        int displayFlag = finderCommentInfo2 != null ? finderCommentInfo2.getDisplayFlag() : 0;
        int i16 = (displayFlag & 512) != 0 ? 1 : 0;
        jSONObject.put("if_finder_reply", i16);
        jSONObject.put("reply_cnt", expandCommentCount);
        FinderCommentInfo finderCommentInfo3 = this.f126552o;
        jSONObject.put("like_cnt", finderCommentInfo3 != null ? finderCommentInfo3.getLikeCount() : 0);
        if (i16 != 0) {
            jSONObject.put("overt_type", 1);
        } else if (expandCommentCount > 0) {
            jSONObject.put("overt_type", 2);
        } else {
            jSONObject.put("overt_type", 3);
        }
        if (j42.x.c(displayFlag)) {
            jSONObject.put("comment_prefix", 3);
            return;
        }
        if ((displayFlag & 1024) != 0) {
            jSONObject.put("comment_prefix", 1);
        } else {
            jSONObject.put("comment_prefix", 2);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        long j16 = this.f126547g;
        if (j16 != 0) {
            O3(j16);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() throws JSONException {
        super.onPause();
        long j16 = this.f126547g;
        if (j16 != 0) {
            S3(j16, 1);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        if (this.f126547g != 0) {
            R3();
        }
    }
}
