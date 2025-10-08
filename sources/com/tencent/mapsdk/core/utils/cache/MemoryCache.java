package com.tencent.mapsdk.core.utils.cache;

import com.tencent.mapsdk.core.utils.log.LogUtil;
import com.tencent.mapsdk.internal.jy;
import com.tencent.mapsdk.internal.jz;
import com.tencent.mapsdk.internal.ka;
import com.tencent.mapsdk.internal.kg;
import com.tencent.mapsdk.internal.kx;
import com.tencent.mapsdk.internal.lb;

/* loaded from: classes11.dex */
public final class MemoryCache<D extends jz> extends kg<D> {

    /* renamed from: a, reason: collision with root package name */
    private static final float f30173a = 0.9f;

    /* renamed from: b, reason: collision with root package name */
    private static final float f30174b = 0.15f;

    /* renamed from: e, reason: collision with root package name */
    private static int f30175e = 104857600;

    /* renamed from: f, reason: collision with root package name */
    private static final float f30176f = 0.8f;

    /* renamed from: c, reason: collision with root package name */
    private final a f30177c;

    /* renamed from: d, reason: collision with root package name */
    private final ka.a<D> f30178d;

    public static class a implements jy.a {

        /* renamed from: b, reason: collision with root package name */
        public int f30179b;

        /* renamed from: c, reason: collision with root package name */
        public jy.b f30180c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f30181d;

        /* renamed from: e, reason: collision with root package name */
        int f30182e;

        public a(int i16) {
            this.f30182e = i16;
        }

        private <D> jy.b<D> c() {
            return this.f30180c;
        }

        @Override // com.tencent.mapsdk.internal.jy.a
        public final boolean b() {
            return this.f30181d;
        }

        public final String toString() {
            return "Options{mMaxCacheSize=" + this.f30179b + '}';
        }

        private a a(boolean z16) {
            this.f30181d = z16;
            return this;
        }

        private a a(int i16) {
            this.f30179b = i16;
            return this;
        }

        private <D> a a(jy.b<D> bVar) {
            this.f30180c = bVar;
            return this;
        }

        @Override // com.tencent.mapsdk.internal.jy.a
        public final int a() {
            return this.f30179b;
        }
    }

    public MemoryCache(a aVar) {
        this.f30177c = aVar;
        this.f30178d = new ka.a<>(a(), aVar.f30180c);
        if (aVar.f30181d) {
            return;
        }
        f30175e = Math.min(f30175e, a());
    }

    private int a() {
        int i16 = (int) (Runtime.getRuntime().totalMemory() * f30173a);
        int iFreeMemory = (int) (Runtime.getRuntime().freeMemory() * f30174b);
        a aVar = this.f30177c;
        return aVar != null ? Math.min(Math.max(aVar.f30179b, iFreeMemory), i16) : i16;
    }

    @Override // com.tencent.mapsdk.internal.jy
    public final void b() {
        this.f30178d.a();
    }

    @Override // com.tencent.mapsdk.internal.jy
    public final long c() {
        return this.f30178d.d().size();
    }

    @Override // com.tencent.mapsdk.internal.jy
    public final long d() {
        return this.f30178d.b();
    }

    @Override // com.tencent.mapsdk.internal.jy, com.tencent.mapsdk.internal.kf
    public final long e() {
        return this.f30178d.c();
    }

    @Override // com.tencent.mapsdk.internal.jy
    public final void a(String str, D d16) {
        lb.b(kx.f31655r, str, this.f30177c.f30182e);
        if (this.f30177c.f30181d && this.f30178d.b() >= this.f30178d.c() * f30176f && this.f30178d.b() < f30175e) {
            this.f30178d.a((int) Math.min(r0.c() * 1.8f, f30175e));
            LogUtil.b(kx.f31655r, "MemoryCache expanding mDataSize:[" + this.f30178d.b() + "] maxDataSize:[" + this.f30178d.c() + "]");
        }
        this.f30178d.a((ka.a<D>) str, (String) d16);
        lb.a(kx.f31655r, str, (Object) "put data length", d16.a());
    }

    @Override // com.tencent.mapsdk.internal.jy
    public final D a(String str, Class<D> cls) {
        D dB = this.f30178d.b((ka.a<D>) str);
        if (this.f30177c.f30181d && this.f30178d.b() <= this.f30178d.c() / 1.8f && this.f30178d.b() > a()) {
            this.f30178d.a((int) (r0.c() / 1.8f));
            LogUtil.b(kx.f31655r, "MemoryCache shrinking mDataSize:[" + this.f30178d.b() + "] maxDataSize:[" + this.f30178d.c() + "]");
        }
        lb.a(kx.f31655r, str, (Object) "get data length", dB == null ? 0 : dB.a());
        lb.f(kx.f31655r, str, this.f30177c.f30182e);
        return dB;
    }

    @Override // com.tencent.mapsdk.internal.jy
    public final boolean a(String str) {
        return this.f30178d.c(str) != null;
    }
}
