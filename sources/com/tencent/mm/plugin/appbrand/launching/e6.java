package com.tencent.mm.plugin.appbrand.launching;

import java.util.function.Function;

/* loaded from: classes8.dex */
public final class e6 implements Function {

    /* renamed from: a */
    public final /* synthetic */ di5.a f79704a;

    public e6(di5.a aVar) {
        this.f79704a = aVar;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        m6 it = (m6) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return (q4) this.f79704a.invoke();
    }
}
