package com.tencent.mm.plugin.appbrand.launching;

import java.util.function.Function;

/* loaded from: classes8.dex */
public final class q9 implements Function {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f80211a;

    public q9(String str) {
        this.f80211a = str;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        String it = (String) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return new aa(this.f80211a);
    }
}
