package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes2.dex */
public final class q9 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98628d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q9(c75.s0 s0Var) {
        super(0);
        this.f98628d = s0Var;
    }

    @Override // di5.a
    public Object invoke() {
        c75.s0 s0Var = this.f98628d;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (((g52.b) zVar.a((AppCompatActivity) context).e(g52.b.class)) != null) {
            ((BaseFinderFeed) s0Var.f20435i).getFeedTipsStatus().f329533a.f329519c = true;
            com.tencent.mm.sdk.platformtools.m2.j("FinderShareTipsBubbleUIC", "onFeedTouchEvent happen", null);
        }
        return oh5.f0.f319900a;
    }
}
