package com.tencent.mm.minigame;

import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public final class x {

    /* renamed from: d */
    public static final oh5.g f65089d;

    /* renamed from: e */
    public static final Map f65090e;

    /* renamed from: a */
    public final String f65091a;

    /* renamed from: b */
    public final long f65092b;

    /* renamed from: c */
    public final boolean f65093c;

    static {
        new w(null);
        f65089d = oh5.h.a(v.f65088d);
        f65090e = new LinkedHashMap();
    }

    public x(String appIdPattern, long j16, boolean z16) {
        kotlin.jvm.internal.o.g(appIdPattern, "appIdPattern");
        this.f65091a = appIdPattern;
        this.f65092b = j16;
        this.f65093c = z16;
    }
}
