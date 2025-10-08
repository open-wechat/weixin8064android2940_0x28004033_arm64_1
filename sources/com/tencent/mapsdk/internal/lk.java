package com.tencent.mapsdk.internal;

import android.graphics.Bitmap;
import com.tencent.mapsdk.core.utils.log.LogUtil;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public final class lk {

    /* renamed from: a, reason: collision with root package name */
    private static final String f31749a = "PoolUtil";

    /* renamed from: b, reason: collision with root package name */
    private static final int f31750b = 20;

    /* renamed from: c, reason: collision with root package name */
    private static final k<Object> f31751c = new k<Object>() { // from class: com.tencent.mapsdk.internal.lk.1
        @Override // com.tencent.mapsdk.internal.lk.k
        public final void a(Object obj) {
        }
    };

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* renamed from: com.tencent.mapsdk.internal.lk$3, reason: invalid class name */
    public static class AnonymousClass3<T> implements e<List<T>> {
        private static List<T> b() {
            return new ArrayList();
        }

        @Override // com.tencent.mapsdk.internal.lk.e
        public final /* synthetic */ Object a() {
            return new ArrayList();
        }
    }

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public int f31752a = 256;

        /* renamed from: b, reason: collision with root package name */
        public int f31753b = 256;

        /* renamed from: c, reason: collision with root package name */
        public Bitmap.Config f31754c;

        public a(Bitmap.Config config) {
            this.f31754c = config;
        }

        private void a(a aVar) {
            if (aVar != null) {
                this.f31752a = aVar.f31752a;
                this.f31753b = aVar.f31753b;
                this.f31754c = aVar.f31754c;
            }
        }
    }

    public static abstract class b<T> implements e<T> {

        /* renamed from: a, reason: collision with root package name */
        a f31755a;

        public b(a aVar) {
            this.f31755a = aVar;
        }
    }

    public interface e<T> {
        T a();
    }

    public interface g<T> {
        T a();

        boolean a(T t16);
    }

    public interface h {
        l a();
    }

    public static final class i<T> implements h {

        /* renamed from: a, reason: collision with root package name */
        public final T f31761a;

        /* renamed from: b, reason: collision with root package name */
        private l f31762b = new d();

        public i(T t16) {
            this.f31761a = t16;
        }

        private T b() {
            return this.f31761a;
        }

        @Override // com.tencent.mapsdk.internal.lk.h
        public final l a() {
            return this.f31762b;
        }
    }

    public interface k<T> {
        void a(T t16);
    }

    public static abstract class l {

        /* renamed from: a, reason: collision with root package name */
        private static final boolean f31766a = false;

        private static l b() {
            return new d();
        }

        public abstract void a();

        public abstract void a(boolean z16);
    }

    private lk() {
    }

    public static g<i<Bitmap>> a(a aVar) {
        return a(10, new b<i<Bitmap>>(aVar) { // from class: com.tencent.mapsdk.internal.lk.2
            private i<Bitmap> b() {
                a aVar2 = this.f31755a;
                return new i<>(Bitmap.createBitmap(aVar2.f31752a, aVar2.f31753b, aVar2.f31754c));
            }

            @Override // com.tencent.mapsdk.internal.lk.e
            public final /* synthetic */ Object a() {
                a aVar2 = this.f31755a;
                return new i(Bitmap.createBitmap(aVar2.f31752a, aVar2.f31753b, aVar2.f31754c));
            }
        });
    }

    private static <T extends h> g<T> b(int i16, e<T> eVar) {
        return a(new j.a(i16), eVar);
    }

    private static <T> k<T> c() {
        return (k<T>) f31751c;
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* renamed from: com.tencent.mapsdk.internal.lk$4, reason: invalid class name */
    public static class AnonymousClass4<T> implements k<List<T>> {
        @Override // com.tencent.mapsdk.internal.lk.k
        public final /* synthetic */ void a(Object obj) {
            ((List) obj).clear();
        }

        private static void a(List<T> list) {
            list.clear();
        }
    }

    public static class c extends l {

        /* renamed from: a, reason: collision with root package name */
        private volatile RuntimeException f31756a;

        @Override // com.tencent.mapsdk.internal.lk.l
        public final void a() {
            if (this.f31756a != null) {
                throw new IllegalStateException("Already released", this.f31756a);
            }
        }

        @Override // com.tencent.mapsdk.internal.lk.l
        public final void a(boolean z16) {
            if (z16) {
                this.f31756a = new RuntimeException("Released");
            } else {
                this.f31756a = null;
            }
        }
    }

    public static class d extends l {

        /* renamed from: a, reason: collision with root package name */
        private volatile boolean f31757a;

        @Override // com.tencent.mapsdk.internal.lk.l
        public final void a() {
            if (this.f31757a) {
                throw new IllegalStateException("Already released");
            }
        }

        @Override // com.tencent.mapsdk.internal.lk.l
        public final void a(boolean z16) {
            this.f31757a = z16;
        }
    }

    public static final class j {
        private j() {
        }

        public static class b<T> extends a<T> {

            /* renamed from: a, reason: collision with root package name */
            private final Object f31765a;

            public b(int i16) {
                super(i16);
                this.f31765a = new Object();
            }

            @Override // com.tencent.mapsdk.internal.lk.j.a, com.tencent.mapsdk.internal.lk.g
            public final T a() {
                T t16;
                synchronized (this.f31765a) {
                    t16 = (T) super.a();
                }
                return t16;
            }

            @Override // com.tencent.mapsdk.internal.lk.j.a, com.tencent.mapsdk.internal.lk.g
            public final boolean a(T t16) {
                boolean zA;
                synchronized (this.f31765a) {
                    zA = super.a(t16);
                }
                return zA;
            }
        }

        public static class a<T> implements g<T> {

            /* renamed from: a, reason: collision with root package name */
            private final Object[] f31763a;

            /* renamed from: b, reason: collision with root package name */
            private int f31764b;

            public a(int i16) {
                if (i16 <= 0) {
                    throw new IllegalArgumentException("The max pool size must be > 0");
                }
                this.f31763a = new Object[i16];
            }

            private boolean b(T t16) {
                for (int i16 = 0; i16 < this.f31764b; i16++) {
                    if (this.f31763a[i16] == t16) {
                        return true;
                    }
                }
                return false;
            }

            @Override // com.tencent.mapsdk.internal.lk.g
            public T a() {
                int i16 = this.f31764b;
                if (i16 <= 0) {
                    return null;
                }
                int i17 = i16 - 1;
                Object[] objArr = this.f31763a;
                T t16 = (T) objArr[i17];
                objArr[i17] = null;
                this.f31764b = i16 - 1;
                return t16;
            }

            @Override // com.tencent.mapsdk.internal.lk.g
            public boolean a(T t16) {
                int i16;
                boolean z16;
                int i17 = 0;
                while (true) {
                    i16 = this.f31764b;
                    if (i17 >= i16) {
                        z16 = false;
                        break;
                    }
                    if (this.f31763a[i17] == t16) {
                        z16 = true;
                        break;
                    }
                    i17++;
                }
                if (!z16) {
                    Object[] objArr = this.f31763a;
                    if (i16 >= objArr.length) {
                        return false;
                    }
                    objArr[i16] = t16;
                    this.f31764b = i16 + 1;
                    return true;
                }
                throw new IllegalStateException("Already in the pool!");
            }
        }
    }

    private static <T> g<List<T>> b() {
        return a(new j.b(20), new AnonymousClass3(), new AnonymousClass4());
    }

    public static <T extends h> g<T> a(int i16, e<T> eVar) {
        return a(new j.b(i16), eVar);
    }

    private static <T extends h> g<T> a(int i16, e<T> eVar, k<T> kVar) {
        return a(new j.b(i16), eVar, kVar);
    }

    public static final class f<T> implements g<T> {

        /* renamed from: a, reason: collision with root package name */
        private final e<T> f31758a;

        /* renamed from: b, reason: collision with root package name */
        private final k<T> f31759b;

        /* renamed from: c, reason: collision with root package name */
        private final g<T> f31760c;

        public f(g<T> gVar, e<T> eVar, k<T> kVar) {
            this.f31760c = gVar;
            this.f31758a = eVar;
            this.f31759b = kVar;
        }

        @Override // com.tencent.mapsdk.internal.lk.g
        public final T a() {
            T tA = this.f31760c.a();
            if (tA == null) {
                tA = this.f31758a.a();
                LogUtil.a(lk.f31749a, "Created new ".concat(String.valueOf(tA)));
            }
            if (tA instanceof h) {
                tA.a().a(false);
            }
            return (T) tA;
        }

        @Override // com.tencent.mapsdk.internal.lk.g
        public final boolean a(T t16) {
            if (t16 instanceof h) {
                ((h) t16).a().a(true);
            }
            this.f31759b.a(t16);
            return this.f31760c.a(t16);
        }
    }

    private static <T> g<T> a(g<T> gVar, e<T> eVar, k<T> kVar) {
        return new f(gVar, eVar, kVar);
    }

    private static <T> g<List<T>> a() {
        return a(new j.b(20), new AnonymousClass3(), new AnonymousClass4());
    }

    private static <T extends h> g<T> a(g<T> gVar, e<T> eVar) {
        return a(gVar, eVar, f31751c);
    }
}
