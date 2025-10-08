package com.tencent.mm.plugin.finder.ui;

import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes2.dex */
public final class y extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ FinderActivityDescUI f122259d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(FinderActivityDescUI finderActivityDescUI) {
        super(1);
        this.f122259d = finderActivityDescUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String it = (String) obj;
        kotlin.jvm.internal.o.g(it, "it");
        f fVar = FinderActivityDescUI.f120786y0;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderActivityDescUI", "setAnnounceView", null);
        AppCompatActivity context = this.f122259d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        j42.h.g(context);
        return oh5.f0.f319900a;
    }
}
