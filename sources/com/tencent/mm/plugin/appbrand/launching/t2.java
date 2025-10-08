package com.tencent.mm.plugin.appbrand.launching;

import java.util.concurrent.Future;
import java.util.function.Function;

/* loaded from: classes6.dex */
public final class t2 implements Function {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.a f80311a;

    public t2(di5.a aVar) {
        this.f80311a = aVar;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        String it = (String) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return (Future) this.f80311a.invoke();
    }
}
