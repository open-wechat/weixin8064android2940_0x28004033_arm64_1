package com.tencent.mm.plugin.finder.profile.uic;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.feed.model.FinderProfileFeedLoader;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderProfileDrawerUIC;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes2.dex */
public final class m5 implements w65.d {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileFeedUIC f117117d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f117118e;

    public m5(FinderProfileFeedUIC finderProfileFeedUIC, Activity activity) {
        this.f117117d = finderProfileFeedUIC;
        this.f117118e = activity;
    }

    @Override // w65.d
    public void a(float f16) {
    }

    @Override // w65.d
    public void b() {
    }

    @Override // w65.d
    public void c(boolean z16, boolean z17, int i16) {
        FinderProfileFeedUIC finderProfileFeedUIC = this.f117117d;
        if (z16) {
            if (finderProfileFeedUIC.getFeedLoader().getState() == FinderProfileFeedLoader.State.LOADED) {
                pp2.qa qaVar = (pp2.qa) bv4.n0.c(pp2.qa.class);
                WxRecyclerView recyclerView = finderProfileFeedUIC.getRecyclerView();
                yc2.u1 u1Var = yc2.u1.f434586f;
                yc2.m1 m1Var = yc2.m1.f434097d;
                ((yc2.h0) qaVar).Ta(recyclerView, u1Var, "temp_5", yc2.w.f434643e, finderProfileFeedUIC.getFromFeedType(), finderProfileFeedUIC.getFromFeedId(), finderProfileFeedUIC.getFromCommentScene());
                return;
            }
            return;
        }
        pp2.qa qaVar2 = (pp2.qa) bv4.n0.c(pp2.qa.class);
        WxRecyclerView recyclerView2 = finderProfileFeedUIC.getRecyclerView();
        yc2.u1 u1Var2 = yc2.u1.f434586f;
        yc2.m1 m1Var2 = yc2.m1.f434097d;
        ((yc2.h0) qaVar2).Ta(recyclerView2, u1Var2, "temp_5", yc2.w.f434644f, finderProfileFeedUIC.getFromFeedType(), finderProfileFeedUIC.getFromFeedId(), finderProfileFeedUIC.getFromCommentScene());
        Activity context = this.f117118e;
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        FinderProfileDrawerUIC finderProfileDrawerUIC = (FinderProfileDrawerUIC) zVar.a((AppCompatActivity) context).e(FinderProfileDrawerUIC.class);
        if (finderProfileDrawerUIC != null) {
            finderProfileDrawerUIC.f125618q.remove(this);
        }
    }
}
