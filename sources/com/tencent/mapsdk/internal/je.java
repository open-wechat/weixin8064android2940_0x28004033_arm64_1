package com.tencent.mapsdk.internal;

import android.view.animation.Interpolator;

/* loaded from: classes15.dex */
public abstract class je implements Cloneable {

    /* renamed from: a, reason: collision with root package name */
    float f31407a;

    /* renamed from: b, reason: collision with root package name */
    Class<?> f31408b;

    /* renamed from: c, reason: collision with root package name */
    Interpolator f31409c = null;

    /* renamed from: d, reason: collision with root package name */
    boolean f31410d = false;

    public static class c extends je {

        /* renamed from: e, reason: collision with root package name */
        Object f31413e;

        public c(float f16, Object obj) {
            this.f31407a = f16;
            this.f31413e = obj;
            boolean z16 = obj != null;
            this.f31410d = z16;
            this.f31408b = z16 ? obj.getClass() : Object.class;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @Override // com.tencent.mapsdk.internal.je
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public c e() {
            c cVar = new c(this.f31407a, this.f31413e);
            cVar.f31409c = this.f31409c;
            return cVar;
        }

        @Override // com.tencent.mapsdk.internal.je
        public final void a(Object obj) {
            this.f31413e = obj;
            this.f31410d = obj != null;
        }

        @Override // com.tencent.mapsdk.internal.je
        public final Object d() {
            return this.f31413e;
        }
    }

    public static je a(float f16, int i16) {
        return new b(f16, i16);
    }

    public static je b() {
        return new a();
    }

    public static je c() {
        return new c(0.0f, null);
    }

    private boolean f() {
        return this.f31410d;
    }

    private float g() {
        return this.f31407a;
    }

    private Interpolator h() {
        return this.f31409c;
    }

    private Class i() {
        return this.f31408b;
    }

    public abstract void a(Object obj);

    public abstract Object d();

    @Override // 
    public abstract je e();

    public static je a() {
        return new b();
    }

    public static je a(float f16, double d16) {
        return new a(f16, d16);
    }

    public static je a(float f16, Object obj) {
        return new c(f16, obj);
    }

    public static class a extends je {

        /* renamed from: e, reason: collision with root package name */
        double f31411e;

        public a(float f16, double d16) {
            this.f31407a = f16;
            this.f31411e = d16;
            this.f31408b = Double.TYPE;
            this.f31410d = true;
        }

        private double f() {
            return this.f31411e;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @Override // com.tencent.mapsdk.internal.je
        /* renamed from: g, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public a e() {
            a aVar = new a(this.f31407a, this.f31411e);
            aVar.f31409c = this.f31409c;
            return aVar;
        }

        @Override // com.tencent.mapsdk.internal.je
        public final void a(Object obj) {
            if (obj == null || obj.getClass() != Double.class) {
                return;
            }
            this.f31411e = ((Double) obj).doubleValue();
            this.f31410d = true;
        }

        @Override // com.tencent.mapsdk.internal.je
        public final Object d() {
            return Double.valueOf(this.f31411e);
        }

        public a() {
            this.f31407a = 0.0f;
            this.f31408b = Double.TYPE;
        }
    }

    public static class b extends je {

        /* renamed from: e, reason: collision with root package name */
        int f31412e;

        public b(float f16, int i16) {
            this.f31407a = f16;
            this.f31412e = i16;
            this.f31408b = Integer.TYPE;
            this.f31410d = true;
        }

        private int f() {
            return this.f31412e;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @Override // com.tencent.mapsdk.internal.je
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public b e() {
            b bVar = new b(this.f31407a, this.f31412e);
            bVar.f31409c = this.f31409c;
            return bVar;
        }

        @Override // com.tencent.mapsdk.internal.je
        public final void a(Object obj) {
            if (obj == null || obj.getClass() != Integer.class) {
                return;
            }
            this.f31412e = ((Integer) obj).intValue();
            this.f31410d = true;
        }

        @Override // com.tencent.mapsdk.internal.je
        public final Object d() {
            return Integer.valueOf(this.f31412e);
        }

        public b() {
            this.f31407a = 0.0f;
            this.f31408b = Integer.TYPE;
        }
    }

    private void a(float f16) {
        this.f31407a = f16;
    }

    private void a(Interpolator interpolator) {
        this.f31409c = interpolator;
    }
}
