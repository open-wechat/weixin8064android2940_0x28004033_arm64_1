package com.tencent.mm.plugin.finder.feed.model;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderHomeUIC;

/* loaded from: classes2.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f101876d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(m0 m0Var) {
        super(0);
        this.f101876d = m0Var;
    }

    @Override // di5.a
    public Object invoke() {
        AppCompatActivity activity = this.f101876d.f102289g;
        kotlin.jvm.internal.o.g(activity, "activity");
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(activity).a(FinderHomeUIC.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        ah0.v.T(500L, new b0(((FinderHomeUIC) c1VarA).getActiveFragment()));
        return oh5.f0.f319900a;
    }
}
