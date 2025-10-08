package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;

/* loaded from: classes3.dex */
public final class c40 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g40 f111398d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c40(g40 g40Var) {
        super(0);
        this.f111398d = g40Var;
    }

    @Override // di5.a
    public Object invoke() {
        g40 g40Var = this.f111398d;
        Context context = g40Var.f111863d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return new y92.l1(context, g40Var.f111864e, g40Var.f111865f);
    }
}
