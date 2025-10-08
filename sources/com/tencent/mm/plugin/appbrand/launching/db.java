package com.tencent.mm.plugin.appbrand.launching;

import java.util.concurrent.Callable;
import java.util.concurrent.Future;

/* loaded from: classes8.dex */
public abstract class db implements Callable, de5.g, z6 {

    /* renamed from: d, reason: collision with root package name */
    public volatile long f79681d = 0;

    /* renamed from: e, reason: collision with root package name */
    public volatile long f79682e = 0;

    /* renamed from: f, reason: collision with root package name */
    public volatile long f79683f = 0;

    /* renamed from: g, reason: collision with root package name */
    public boolean f79684g = true;

    @Override // com.tencent.mm.plugin.appbrand.launching.z6
    public boolean d() {
        return this.f79684g;
    }

    public final Object e() {
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        this.f79681d = System.currentTimeMillis();
        try {
            return call();
        } finally {
            this.f79682e = System.currentTimeMillis();
            this.f79683f = this.f79682e - this.f79681d;
        }
    }

    public abstract String f();

    public void g(boolean z16) {
        this.f79684g = z16;
    }

    @Override // de5.g
    public final String getKey() {
        return f();
    }

    public final Future h() {
        return ((rd5.t0) rd5.t0.f344539d).c(new cb(this));
    }
}
