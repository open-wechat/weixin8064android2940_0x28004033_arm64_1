package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderDescPanelUIC;
import java.util.List;

/* loaded from: classes2.dex */
public final class ta implements CommentDrawerContract.CloseDrawerCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ od f98891a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98892b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f98893c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f98894d;

    public ta(od odVar, c75.s0 s0Var, BaseFinderFeed baseFinderFeed, kotlin.jvm.internal.f0 f0Var) {
        this.f98891a = odVar;
        this.f98892b = s0Var;
        this.f98893c = baseFinderFeed;
        this.f98894d = f0Var;
    }

    @Override // com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract.CloseDrawerCallback
    public void a(int i16, List data, boolean z16) {
        int commentCount;
        kotlin.jvm.internal.o.g(data, "data");
        od odVar = this.f98891a;
        ym2.b0 b0Var = odVar.f98484f.getP().f424997n;
        if (b0Var != null) {
            ym2.b0.M(b0Var, "openCommentDrawer", false, false, 4, null);
        }
        c75.s0 s0Var = this.f98892b;
        BaseFinderFeed baseFinderFeed = (BaseFinderFeed) s0Var.f20435i;
        FinderItem feedObject = baseFinderFeed != null ? baseFinderFeed.getFeedObject() : null;
        BaseFinderFeed baseFinderFeed2 = this.f98893c;
        if (!(feedObject != null && feedObject.getId() == baseFinderFeed2.getItemId())) {
            Object[] objArr = new Object[2];
            objArr[0] = Long.valueOf(feedObject != null ? feedObject.getId() : 0L);
            objArr[1] = Long.valueOf(baseFinderFeed2.getItemId());
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullConvert", "close comment feed not match %d %d", objArr);
            return;
        }
        odVar.E0(baseFinderFeed2, s0Var, "commentClose");
        if (odVar.f98484f.b0()) {
            if (((Number) a20.f118939a.K().p()).intValue() == 1) {
                FinderItem finderItemH = cl2.k.f24702a.h(baseFinderFeed2.getItemId());
                if (finderItemH == null) {
                    finderItemH = baseFinderFeed2.getFeedObject();
                }
                commentCount = finderItemH.getCommentCount();
            } else {
                commentCount = baseFinderFeed2.getFeedObject().getCommentCount();
            }
            ((TextView) s0Var.n(R.id.c6s)).setText(com.tencent.mm.plugin.finder.assist.w2.g(1, commentCount));
        }
        a20 a20Var = a20.f118939a;
        if (((Number) ((o32.g) ((oh5.n) a20.f118941a1).getValue()).p()).intValue() == 1) {
            s0Var.l().smoothScrollBy(0, -this.f98894d.f292775d);
        }
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        FinderDescPanelUIC finderDescPanelUIC = (FinderDescPanelUIC) zVar.a((AppCompatActivity) context).e(FinderDescPanelUIC.class);
        if (finderDescPanelUIC != null) {
            finderDescPanelUIC.M3(s0Var);
        }
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        com.tencent.mm.plugin.finder.viewmodel.component.hd hdVar = (com.tencent.mm.plugin.finder.viewmodel.component.hd) zVar.a((AppCompatActivity) context).e(com.tencent.mm.plugin.finder.viewmodel.component.hd.class);
        if (hdVar != null && hdVar.f126550m) {
            hdVar.R3();
            hdVar.f126550m = false;
        }
        if (z16) {
            odVar.D(s0Var, true);
        }
    }
}
