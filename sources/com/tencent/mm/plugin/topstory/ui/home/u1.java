package com.tencent.mm.plugin.topstory.ui.home;

import android.app.Activity;

/* loaded from: classes9.dex */
public final class u1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y1 f165105d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f165106e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o94.y f165107f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(y1 y1Var, int i16, o94.y yVar) {
        super(0);
        this.f165105d = y1Var;
        this.f165106e = i16;
        this.f165107f = yVar;
    }

    @Override // di5.a
    public Object invoke() {
        v94.p pVar = v94.p.f380460a;
        Activity context = this.f165105d.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        pVar.b(context, "view_clk", this.f165106e);
        this.f165107f.f317472m.b();
        return oh5.f0.f319900a;
    }
}
