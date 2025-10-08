package com.tencent.mm.plugin.appbrand.launching;

import java.util.concurrent.Callable;

/* loaded from: classes8.dex */
public final class cb implements Callable, de5.g {

    /* renamed from: d */
    public final /* synthetic */ db f79665d;

    public cb(db dbVar) {
        this.f79665d = dbVar;
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        db dbVar = this.f79665d;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        dbVar.f79681d = System.currentTimeMillis();
        try {
            return this.f79665d.call();
        } finally {
            this.f79665d.f79682e = System.currentTimeMillis();
            db dbVar2 = this.f79665d;
            dbVar2.f79683f = dbVar2.f79682e - this.f79665d.f79681d;
        }
    }

    @Override // de5.g
    public String getKey() {
        return this.f79665d.f();
    }
}
