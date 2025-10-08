package com.tencent.mm.plugin.finder.ui;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.thanksbutton.FinderThanksButton;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import java.util.Map;

/* loaded from: classes2.dex */
public final class qk implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f122027a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FinderThanksButton f122028b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f122029c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f122030d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f122031e;

    public qk(c75.s0 s0Var, FinderThanksButton finderThanksButton, BaseFinderFeed baseFinderFeed, String str, String str2) {
        this.f122027a = s0Var;
        this.f122028b = finderThanksButton;
        this.f122029c = baseFinderFeed;
        this.f122030d = str;
        this.f122031e = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v6 */
    @Override // tq1.a
    public Map b(String str) {
        xm2.o9 videoView;
        c75.s0 s0Var = this.f122027a;
        FinderVideoLayout finderVideoLayout = (FinderVideoLayout) s0Var.n(R.id.e_k);
        int currentPlayMs = (finderVideoLayout == null || (videoView = finderVideoLayout.getVideoView()) == null) ? 0 : (int) ((videoView.getCurrentPlayMs() / videoView.getVideoDurationMs()) * 100);
        int i16 = this.f122028b.viewModel.f263196f;
        if ((str != null && str.equals("view_clk")) != false) {
            i16 = ~i16;
        }
        fk2.x1 x1Var = fk2.x1.f230685a;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        Map mapC = x1Var.c(context);
        mapC.putAll(ph5.c1.j(new oh5.l("feed_id", ah0.v.t(this.f122029c.getItemId())), new oh5.l("session_buffer", this.f122030d), new oh5.l("playpercent", Integer.valueOf(currentPlayMs)), new oh5.l("thank_status", Integer.valueOf(i16)), new oh5.l("share_username", this.f122031e)));
        return mapC;
    }
}
