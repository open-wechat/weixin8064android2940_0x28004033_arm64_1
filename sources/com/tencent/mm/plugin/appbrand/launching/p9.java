package com.tencent.mm.plugin.appbrand.launching;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.concurrent.ConcurrentHashMap;
import wq4.u20;

/* loaded from: classes8.dex */
public final class p9 implements y6 {

    /* renamed from: a, reason: collision with root package name */
    public final u20 f80010a;

    /* renamed from: b, reason: collision with root package name */
    public final String f80011b;

    /* renamed from: c, reason: collision with root package name */
    public final ConcurrentHashMap f80012c;

    public p9(u20 cgiCommRequestSource, String str) {
        kotlin.jvm.internal.o.g(cgiCommRequestSource, "cgiCommRequestSource");
        this.f80010a = cgiCommRequestSource;
        this.f80011b = str;
        this.f80012c = new ConcurrentHashMap();
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.y6
    public void a(x6 request, di5.l onSuccess, di5.q onError, int i16, u20 cgiCommRequestSource, String str) {
        kotlin.jvm.internal.o.g(request, "request");
        kotlin.jvm.internal.o.g(onSuccess, "onSuccess");
        kotlin.jvm.internal.o.g(onError, "onError");
        kotlin.jvm.internal.o.g(cgiCommRequestSource, "cgiCommRequestSource");
        String str2 = this.f80011b;
        if (!(str2 == null || str2.length() == 0)) {
            if (!(str == null || str.length() == 0)) {
                in5.a.a(str2, str);
            }
        }
        this.f80012c.put(request, new oh5.l(onSuccess, onError));
    }

    public final void b() {
        v5 v5Var = v5.f80390a;
        Enumeration enumerationKeys = this.f80012c.keys();
        kotlin.jvm.internal.o.f(enumerationKeys, "keys(...)");
        ArrayList list = Collections.list(enumerationKeys);
        kotlin.jvm.internal.o.f(list, "list(...)");
        v5Var.e(list, new n9(this), new o9(this), 0, this.f80010a, this.f80011b);
    }
}
