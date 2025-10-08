package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.view.FinderCountDownTextView;
import wq4.xe2;

/* loaded from: classes2.dex */
public final class rb extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f98739d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98740e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ od f98741f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ xe2 f98742g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ FinderCountDownTextView f98743h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rb(BaseFinderFeed baseFinderFeed, c75.s0 s0Var, od odVar, xe2 xe2Var, FinderCountDownTextView finderCountDownTextView) {
        super(0);
        this.f98739d = baseFinderFeed;
        this.f98740e = s0Var;
        this.f98741f = odVar;
        this.f98742g = xe2Var;
        this.f98743h = finderCountDownTextView;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("enterPromote CountDownFinish ");
        BaseFinderFeed baseFinderFeed = this.f98739d;
        sb6.append(baseFinderFeed.getItemId());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullConvert", sb6.toString(), null);
        c75.s0 s0Var = this.f98740e;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        com.tencent.mm.plugin.finder.drama.detail.s sVar = (com.tencent.mm.plugin.finder.drama.detail.s) zVar.a((AppCompatActivity) context).e(com.tencent.mm.plugin.finder.drama.detail.s.class);
        boolean z16 = false;
        if (sVar != null) {
            bo2.q qVar = sVar.f99497g;
            if (!(qVar != null ? qVar.isDrawerOpen : false)) {
                z16 = true;
            }
        }
        if (z16) {
            Object obj = s0Var.f20435i;
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.model.BaseFinderFeed");
            ((BaseFinderFeed) obj).k1(true);
            Context context2 = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            od.q(this.f98741f, context2, this.f98742g, baseFinderFeed);
            FinderCountDownTextView finderCountDownTextView = this.f98743h;
            if (finderCountDownTextView != null) {
                finderCountDownTextView.setCountDownFinishCallback(null);
            }
            if (finderCountDownTextView != null) {
                finderCountDownTextView.setTotalCountDownMs(0L);
            }
        }
        return oh5.f0.f319900a;
    }
}
