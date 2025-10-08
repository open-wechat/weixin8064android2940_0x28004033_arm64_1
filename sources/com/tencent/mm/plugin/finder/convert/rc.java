package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import java.util.Map;
import wq4.aj2;
import wq4.al2;

/* loaded from: classes2.dex */
public final class rc implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98744a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f98745b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ aj2 f98746c;

    public rc(c75.s0 s0Var, BaseFinderFeed baseFinderFeed, aj2 aj2Var) {
        this.f98744a = s0Var;
        this.f98745b = baseFinderFeed;
        this.f98746c = aj2Var;
    }

    @Override // tq1.a
    public final Map b(String str) {
        c75.s0 s0Var = this.f98744a;
        FinderVideoLayout finderVideoLayout = (FinderVideoLayout) s0Var.n(R.id.e_k);
        xm2.o9 videoView = finderVideoLayout != null ? finderVideoLayout.getVideoView() : null;
        FinderThumbPlayerProxy finderThumbPlayerProxy = videoView instanceof FinderThumbPlayerProxy ? (FinderThumbPlayerProxy) videoView : null;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        al2 al2VarD = np2.c.d(context);
        oh5.l[] lVarArr = new oh5.l[8];
        lVarArr[0] = new oh5.l("video_progress", Long.valueOf(finderThumbPlayerProxy != null ? finderThumbPlayerProxy.getCurrentPlayMs() : 0L));
        BaseFinderFeed baseFinderFeed = this.f98745b;
        lVarArr[1] = new oh5.l("videodurations", finderThumbPlayerProxy != null ? Long.valueOf(finderThumbPlayerProxy.getVideoDurationMs()) : Integer.valueOf(baseFinderFeed.getFeedObject().getVideoDuration() * 1000));
        aj2 aj2Var = this.f98746c;
        lVarArr[2] = new oh5.l("keyword", aj2Var != null ? aj2Var.getString(0) : null);
        lVarArr[3] = new oh5.l("finder_tab_context_id", al2VarD != null ? al2VarD.getString(2) : null);
        lVarArr[4] = new oh5.l("finder_context_id", al2VarD != null ? al2VarD.getString(1) : null);
        lVarArr[5] = new oh5.l("comment_scene", al2VarD != null ? Integer.valueOf(al2VarD.getInteger(5)) : null);
        lVarArr[6] = new oh5.l("feed_id", ah0.v.t(baseFinderFeed.getItemId()));
        lVarArr[7] = new oh5.l("jump_progress", Integer.valueOf((aj2Var != null ? aj2Var.getInteger(1) : 0) * 1000));
        return ph5.c1.j(lVarArr);
    }
}
