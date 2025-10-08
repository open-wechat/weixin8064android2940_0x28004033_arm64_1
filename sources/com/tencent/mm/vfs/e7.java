package com.tencent.mm.vfs;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes10.dex */
public final class e7 implements e0 {

    /* renamed from: a, reason: collision with root package name */
    public static final e7 f199597a = new e7();

    /* renamed from: b, reason: collision with root package name */
    public static final boolean f199598b = com.tencent.mm.sdk.platformtools.a3.q();

    /* renamed from: c, reason: collision with root package name */
    public static final HashMap f199599c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public static final HashMap f199600d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public static String[] f199601e = new String[0];

    /* renamed from: f, reason: collision with root package name */
    public static final ConcurrentHashMap f199602f = new ConcurrentHashMap();

    public final void b(String fsName, n1 callback) {
        kotlin.jvm.internal.o.g(fsName, "fsName");
        kotlin.jvm.internal.o.g(callback, "callback");
        ConcurrentHashMap concurrentHashMap = f199602f;
        if (!concurrentHashMap.containsKey(fsName)) {
            concurrentHashMap.put(fsName, new ArrayList());
        }
        ArrayList arrayList = (ArrayList) concurrentHashMap.get(fsName);
        if (arrayList != null) {
            arrayList.add(callback);
        }
    }

    public final String c(String fsName) {
        kotlin.jvm.internal.o.g(fsName, "fsName");
        k1 k1Var = (k1) f199599c.get(fsName);
        if (k1Var == null) {
            return null;
        }
        if (k1Var.f199711b == null) {
            k1Var.f199711b = k1Var.f199710a.a(a3.f199467a.c());
        }
        return k1Var.f199711b;
    }
}
