package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;

/* loaded from: classes3.dex */
public final class j40 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ k40 f112158d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j40(k40 k40Var) {
        super(0);
        this.f112158d = k40Var;
    }

    @Override // di5.a
    public Object invoke() {
        k40 k40Var = this.f112158d;
        Context context = k40Var.f112295d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return new y92.p2(context, k40Var.f112296e);
    }
}
