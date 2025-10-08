package com.tencent.mapsdk.internal;

import com.tencent.mapsdk.internal.jy;
import com.tencent.mapsdk.internal.jz;

/* loaded from: classes11.dex */
public abstract class ke<D extends jz> extends jx<D> {

    /* renamed from: a, reason: collision with root package name */
    private static b f31506a = new b() { // from class: com.tencent.mapsdk.internal.ke.1
        @Override // com.tencent.mapsdk.internal.ke.b
        public final String a(String str) {
            return kc.a(str);
        }
    };

    /* renamed from: b, reason: collision with root package name */
    private c f31507b;

    public enum a {
        DISK,
        DB
    }

    public interface b {
        String a(String str);
    }

    public static abstract class c implements jy.a {

        /* renamed from: j, reason: collision with root package name */
        a f31511j;

        /* renamed from: k, reason: collision with root package name */
        public int f31512k = 104857600;

        /* renamed from: l, reason: collision with root package name */
        public b f31513l = ke.f31506a;

        public c(a aVar) {
            this.f31511j = aVar;
        }

        private c a(b bVar) {
            this.f31513l = bVar;
            return this;
        }

        private c c() {
            this.f31512k = -1;
            return this;
        }

        private a d() {
            return this.f31511j;
        }

        private b e() {
            return this.f31513l;
        }

        @Override // com.tencent.mapsdk.internal.jy.a
        public final boolean b() {
            return false;
        }

        public String toString() {
            return "Options{mType=" + this.f31511j + ", mCacheSize=" + this.f31512k + ", keyGenerator=" + this.f31513l + '}';
        }

        @Override // com.tencent.mapsdk.internal.jy.a
        public final int a() {
            return this.f31512k;
        }
    }

    public ke(c cVar) {
        this.f31507b = cVar;
    }

    public c g() {
        return this.f31507b;
    }
}
