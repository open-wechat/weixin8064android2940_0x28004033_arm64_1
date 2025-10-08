package com.tencent.mm.memory;

import android.graphics.Bitmap;
import android.os.Looper;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes4.dex */
public class r implements l {

    /* renamed from: d */
    public final Bitmap f64962d;

    /* renamed from: e */
    public final q3 f64963e = new q3(Looper.getMainLooper());

    /* renamed from: f */
    public boolean f64964f;

    /* renamed from: g */
    public final AtomicInteger f64965g;

    /* renamed from: h */
    public boolean f64966h;

    /* renamed from: i */
    public final Runnable f64967i;

    /* renamed from: m */
    public int f64968m;

    /* renamed from: n */
    public int f64969n;

    static {
        new ConcurrentHashMap();
    }

    public r(Bitmap bitmap) {
        this.f64962d = null;
        this.f64964f = false;
        AtomicInteger atomicInteger = new AtomicInteger();
        this.f64965g = atomicInteger;
        this.f64966h = true;
        this.f64967i = new q(this);
        this.f64968m = 0;
        this.f64969n = 0;
        this.f64962d = bitmap;
        atomicInteger.set(1);
        this.f64964f = false;
        d();
    }

    public static r c(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return new r(bitmap);
    }

    @Override // com.tencent.mm.memory.l
    public void a() {
        this.f64965g.incrementAndGet();
    }

    @Override // com.tencent.mm.memory.l
    public void b() {
        AtomicInteger atomicInteger = this.f64965g;
        if (atomicInteger.get() > 0) {
            atomicInteger.decrementAndGet();
            if (atomicInteger.get() < 0) {
                return;
            }
            q3 q3Var = this.f64963e;
            Runnable runnable = this.f64967i;
            q3Var.removeCallbacks(runnable);
            q3Var.postDelayed(runnable, 500L);
        }
    }

    public final int d() {
        boolean zA = eo.h.a(19);
        Bitmap bitmap = this.f64962d;
        if (zA) {
            if (bitmap != null && !bitmap.isRecycled()) {
                int byteCount = bitmap.getByteCount();
                this.f64968m = byteCount;
                return byteCount;
            }
            m2.j("MicroMsg.ReleasableBitmap", "getByteCount recycle " + this.f64968m + " " + toString(), null);
            return this.f64968m;
        }
        if (bitmap != null && !bitmap.isRecycled()) {
            int allocationByteCount = bitmap.getAllocationByteCount();
            this.f64969n = allocationByteCount;
            return allocationByteCount;
        }
        m2.j("MicroMsg.ReleasableBitmap", "getAllocationByteCount recycle " + this.f64969n + " " + toString(), null);
        return this.f64969n;
    }

    public boolean e() {
        Bitmap bitmap;
        return this.f64964f || (bitmap = this.f64962d) == null || bitmap.isRecycled();
    }

    public final boolean f() {
        if (this.f64964f || this.f64965g.get() > 0) {
            return false;
        }
        this.f64964f = true;
        if (this.f64966h) {
            o.c().d(this.f64962d);
        }
        return true;
    }

    public void finalize() {
    }

    public String toString() {
        return super.toString();
    }
}
