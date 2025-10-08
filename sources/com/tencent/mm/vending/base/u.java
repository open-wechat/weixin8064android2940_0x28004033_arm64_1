package com.tencent.mm.vending.base;

import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes15.dex */
public final class u {

    /* renamed from: b */
    public final s f199349b;

    /* renamed from: e */
    public final Handler f199352e;

    /* renamed from: a */
    public final HashMap f199348a = new HashMap();

    /* renamed from: c */
    public final AtomicBoolean f199350c = new AtomicBoolean(false);

    /* renamed from: d */
    public final byte[] f199351d = new byte[0];

    public u(Looper looper, s sVar) {
        this.f199349b = null;
        this.f199349b = sVar;
        this.f199352e = new r(this, looper);
    }

    public final void a() {
        this.f199352e.removeCallbacksAndMessages(null);
        d65.b.b("Vending.Loader", "clear()", new Object[0]);
        synchronized (this.f199351d) {
            this.f199348a.clear();
        }
        Vending vending = ((k) this.f199349b).f199339a;
        vending.loaderClear();
        vending.deadlock();
    }
}
