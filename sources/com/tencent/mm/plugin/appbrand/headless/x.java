package com.tencent.mm.plugin.appbrand.headless;

import kotlin.jvm.internal.c0;
import oh5.f0;

/* loaded from: classes8.dex */
public final class x extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ c0 f73886d;

    /* renamed from: e */
    public final /* synthetic */ y f73887e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(c0 c0Var, y yVar) {
        super(1);
        this.f73886d = c0Var;
        this.f73887e = yVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        je.k lifecycle = (je.k) obj;
        kotlin.jvm.internal.o.g(lifecycle, "$this$lifecycle");
        lifecycle.c(new w(this.f73886d, this.f73887e));
        return f0.f319900a;
    }
}
