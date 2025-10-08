package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes8.dex */
public final class aa {

    /* renamed from: d, reason: collision with root package name */
    public static final Map f79621d = new ConcurrentHashMap();

    /* renamed from: a, reason: collision with root package name */
    public final String f79622a;

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentLinkedQueue f79623b;

    /* renamed from: c, reason: collision with root package name */
    public AppBrandRuntime f79624c;

    public aa(String transactionKey) {
        kotlin.jvm.internal.o.g(transactionKey, "transactionKey");
        this.f79622a = transactionKey;
        this.f79623b = new ConcurrentLinkedQueue();
    }
}
