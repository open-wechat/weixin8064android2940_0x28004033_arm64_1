package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;

/* loaded from: classes.dex */
public final class c3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l3 f106183d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c3(l3 l3Var) {
        super(0);
        this.f106183d = l3Var;
    }

    @Override // di5.a
    public Object invoke() {
        l3 l3Var = this.f106183d;
        if (l3Var.X == null) {
            Context context = l3Var.f3734d.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            l3Var.X = new com.tencent.mm.plugin.finder.live.widget.st(context, new e3(l3Var));
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveAnchorAfterPlugin", "showReplayCancelWidget", null);
        com.tencent.mm.plugin.finder.live.widget.st stVar = l3Var.X;
        if (stVar != null) {
            stVar.u();
        }
        return oh5.f0.f319900a;
    }
}
