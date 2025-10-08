package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes2.dex */
public final class na extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ od f98398d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public na(od odVar) {
        super(0);
        this.f98398d = odVar;
    }

    @Override // di5.a
    public Object invoke() {
        od odVar = this.f98398d;
        c75.s0 s0Var = odVar.f98501z;
        if (s0Var != null) {
            BaseFinderFeed baseFinderFeed = (BaseFinderFeed) s0Var.f20435i;
            pp2.o6 feedTipsStatus = baseFinderFeed.getFeedTipsStatus();
            pp2.n6 n6Var = feedTipsStatus != null ? feedTipsStatus.f329533a : null;
            if (n6Var != null) {
                n6Var.f329518b = true;
            }
            View viewN = s0Var.n(R.id.msw);
            kotlin.jvm.internal.o.f(viewN, "getView(...)");
            odVar.h0(s0Var, baseFinderFeed, viewN, 3);
        }
        return oh5.f0.f319900a;
    }
}
