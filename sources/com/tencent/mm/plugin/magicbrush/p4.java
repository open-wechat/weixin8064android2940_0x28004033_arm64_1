package com.tencent.mm.plugin.magicbrush;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Set;

/* loaded from: classes8.dex */
public final class p4 {

    /* renamed from: b, reason: collision with root package name */
    public static boolean f139358b = false;

    /* renamed from: c, reason: collision with root package name */
    public static boolean f139359c = false;

    /* renamed from: d, reason: collision with root package name */
    public static String f139360d = "";

    /* renamed from: h, reason: collision with root package name */
    public static String f139364h;

    /* renamed from: a, reason: collision with root package name */
    public static final p4 f139357a = new p4();

    /* renamed from: e, reason: collision with root package name */
    public static final Set f139361e = new LinkedHashSet();

    /* renamed from: f, reason: collision with root package name */
    public static String f139362f = "";

    /* renamed from: g, reason: collision with root package name */
    public static final Set f139363g = new LinkedHashSet();

    /* renamed from: i, reason: collision with root package name */
    public static String f139365i = "";

    public final String a(Set set) {
        ArrayList arrayList = new ArrayList(ph5.d0.q(set, 10));
        Iterator it = set.iterator();
        while (it.hasNext()) {
            String instanceName = (String) it.next();
            kotlin.jvm.internal.o.g(instanceName, "instanceName");
            String lowerCase = wk5.n0.o0(instanceName, "-", instanceName).toLowerCase(Locale.ROOT);
            kotlin.jvm.internal.o.f(lowerCase, "toLowerCase(...)");
            arrayList.add(lowerCase);
        }
        return ph5.n0.O(arrayList).toString();
    }

    public final String b() {
        String str = f139360d;
        return str.length() == 0 ? f139362f : str;
    }
}
