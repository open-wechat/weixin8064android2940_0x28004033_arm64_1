package com.tencent.mm.plugin.appbrand.launching;

import java.util.function.Function;

/* loaded from: classes8.dex */
public final class x1 implements Function {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.a f80442a;

    public x1(di5.a aVar) {
        this.f80442a = aVar;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        com.tencent.mm.plugin.appbrand.k6 it = (com.tencent.mm.plugin.appbrand.k6) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return (w1) this.f80442a.invoke();
    }
}
