package com.tencent.mm.plugin.appbrand.jsapi;

import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public final class ef {

    /* renamed from: a, reason: collision with root package name */
    public static final ef f76078a = new ef();

    /* renamed from: b, reason: collision with root package name */
    public static final Map f76079b = new LinkedHashMap();

    public final void a(c1 type, String url) {
        HashSet hashSet;
        kotlin.jvm.internal.o.g(type, "type");
        kotlin.jvm.internal.o.g(url, "url");
        Map map = f76079b;
        synchronized (map) {
            hashSet = new HashSet();
            LinkedHashMap linkedHashMap = (LinkedHashMap) map;
            Object hashSet2 = linkedHashMap.get(type);
            if (hashSet2 == null) {
                hashSet2 = new HashSet();
                linkedHashMap.put(type, hashSet2);
            }
            hashSet.addAll((Collection) hashSet2);
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((r1) it.next()).a(url);
        }
    }

    public final void b(c1 type, long j16, r1 watcher) {
        kotlin.jvm.internal.o.g(type, "type");
        kotlin.jvm.internal.o.g(watcher, "watcher");
        Map map = f76079b;
        synchronized (map) {
            LinkedHashMap linkedHashMap = (LinkedHashMap) map;
            Object hashSet = linkedHashMap.get(type);
            if (hashSet == null) {
                hashSet = new HashSet();
                linkedHashMap.put(type, hashSet);
            }
            ((HashSet) hashSet).add(watcher);
        }
        com.tencent.mm.sdk.platformtools.x3.i(new ue.d(new df(type, watcher)), j16);
    }

    public final void c(c1 type, r1 watcher) {
        kotlin.jvm.internal.o.g(type, "type");
        kotlin.jvm.internal.o.g(watcher, "watcher");
        Map map = f76079b;
        synchronized (map) {
            HashSet hashSet = (HashSet) ((LinkedHashMap) map).get(type);
            if (hashSet != null) {
                hashSet.remove(watcher);
            }
        }
    }
}
