package com.tencent.mm.plugin.appbrand;

import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes8.dex */
public final class i6 {

    /* renamed from: t, reason: collision with root package name */
    public static final Map f73903t = new t0.b();

    /* renamed from: u, reason: collision with root package name */
    public static final i6 f73904u = new i6();

    /* renamed from: a, reason: collision with root package name */
    public volatile String f73905a;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicInteger f73906b = new AtomicInteger();

    /* renamed from: c, reason: collision with root package name */
    public cb1.w0 f73907c;

    /* renamed from: d, reason: collision with root package name */
    public volatile String f73908d;

    /* renamed from: e, reason: collision with root package name */
    public volatile String f73909e;

    /* renamed from: f, reason: collision with root package name */
    public volatile boolean f73910f;

    /* renamed from: g, reason: collision with root package name */
    public volatile boolean f73911g;

    /* renamed from: h, reason: collision with root package name */
    public volatile boolean f73912h;

    /* renamed from: i, reason: collision with root package name */
    public volatile String f73913i;

    /* renamed from: j, reason: collision with root package name */
    public volatile int f73914j;

    /* renamed from: k, reason: collision with root package name */
    public volatile boolean f73915k;

    /* renamed from: l, reason: collision with root package name */
    public volatile boolean f73916l;

    /* renamed from: m, reason: collision with root package name */
    public volatile boolean f73917m;

    /* renamed from: n, reason: collision with root package name */
    public volatile long f73918n;

    /* renamed from: o, reason: collision with root package name */
    public volatile boolean f73919o;

    /* renamed from: p, reason: collision with root package name */
    public volatile int f73920p;

    /* renamed from: q, reason: collision with root package name */
    public volatile int f73921q;

    /* renamed from: r, reason: collision with root package name */
    public volatile boolean f73922r;

    /* renamed from: s, reason: collision with root package name */
    public volatile boolean f73923s;

    public i6() {
        new AtomicBoolean(false);
        this.f73907c = null;
        this.f73915k = false;
        this.f73916l = false;
        this.f73917m = false;
        this.f73919o = false;
        this.f73920p = -1;
        this.f73921q = 0;
        this.f73922r = false;
        this.f73923s = false;
    }

    public static i6 a(String str) {
        i6 i6Var;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return null;
        }
        Object obj = f73903t;
        synchronized (obj) {
            i6Var = (i6) ((t0.n) obj).getOrDefault(str, null);
            if (i6Var == null) {
                i6Var = new i6();
                ((t0.n) obj).put(str, i6Var);
            }
        }
        return i6Var;
    }

    public static i6 b(String str) {
        i6 i6Var;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            i6Var = null;
        } else {
            Object obj = f73903t;
            synchronized (obj) {
                i6Var = (i6) ((t0.n) obj).get(str);
            }
        }
        return i6Var == null ? f73904u : i6Var;
    }

    public static void c(String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return;
        }
        Object obj = f73903t;
        synchronized (obj) {
            ((t0.n) obj).remove(str);
        }
    }
}
