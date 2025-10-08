package com.tencent.mapsdk.internal;

import com.tencent.mapsdk.internal.jw;
import com.tencent.mapsdk.internal.jz;
import com.tencent.mapsdk.internal.ko;

/* loaded from: classes11.dex */
public abstract class jx<D extends jz> extends kg<D> implements jw<D> {

    /* renamed from: com.tencent.mapsdk.internal.jx$1 */
    public class AnonymousClass1 extends ko.g<Boolean> {

        /* renamed from: a */
        final /* synthetic */ String f31481a;

        /* renamed from: b */
        final /* synthetic */ jz f31482b;

        public AnonymousClass1(String str, jz jzVar) {
            str = str;
            jzVar = jzVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public Boolean call() {
            jx.this.b(str, (String) jzVar);
            return Boolean.TRUE;
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.jx$2 */
    public class AnonymousClass2 extends ko.g<D> {

        /* renamed from: a */
        final /* synthetic */ String f31484a;

        /* renamed from: b */
        final /* synthetic */ Class f31485b;

        public AnonymousClass2(String str, Class cls) {
            str = str;
            cls = cls;
        }

        private D a() {
            return (D) jx.this.b(str, cls);
        }

        @Override // java.util.concurrent.Callable
        public final /* synthetic */ Object call() {
            return jx.this.b(str, cls);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.jx$3 */
    public class AnonymousClass3 extends ko.g<Boolean> {

        /* renamed from: a */
        final /* synthetic */ String f31487a;

        public AnonymousClass3(String str) {
            str = str;
        }

        private Boolean a() {
            return Boolean.valueOf(jx.this.b(str));
        }

        @Override // java.util.concurrent.Callable
        public final /* synthetic */ Object call() {
            return Boolean.valueOf(jx.this.b(str));
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.jx$4 */
    public class AnonymousClass4 extends ko.g<Boolean> {
        public AnonymousClass4() {
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public Boolean call() {
            jx.this.j();
            return Boolean.TRUE;
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.jx$5 */
    public class AnonymousClass5 extends ko.g<Long> {
        public AnonymousClass5() {
        }

        private Long a() {
            return Long.valueOf(jx.this.k());
        }

        @Override // java.util.concurrent.Callable
        public final /* synthetic */ Object call() {
            return Long.valueOf(jx.this.k());
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.jx$6 */
    public class AnonymousClass6 extends ko.g<Long> {
        public AnonymousClass6() {
        }

        private Long a() {
            return Long.valueOf(jx.this.l());
        }

        @Override // java.util.concurrent.Callable
        public final /* synthetic */ Object call() {
            return Long.valueOf(jx.this.l());
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.jx$7 */
    public class AnonymousClass7 extends ko.g<Long> {
        public AnonymousClass7() {
        }

        private Long a() {
            return Long.valueOf(jx.this.e());
        }

        @Override // java.util.concurrent.Callable
        public final /* synthetic */ Object call() {
            return Long.valueOf(jx.this.e());
        }
    }

    @Override // com.tencent.mapsdk.internal.jw
    public final jw<D> a() {
        return this;
    }

    @Override // com.tencent.mapsdk.internal.jw
    public final void b(jw.a<Long> aVar) {
        ko.a((ko.g) new ko.g<Long>() { // from class: com.tencent.mapsdk.internal.jx.5
            public AnonymousClass5() {
            }

            private Long a() {
                return Long.valueOf(jx.this.k());
            }

            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return Long.valueOf(jx.this.k());
            }
        }).a((ko.d) new ko.e(0L)).b(aVar);
    }

    @Override // com.tencent.mapsdk.internal.jw
    public final void c(jw.a<Long> aVar) {
        ko.a((ko.g) new ko.g<Long>() { // from class: com.tencent.mapsdk.internal.jx.6
            public AnonymousClass6() {
            }

            private Long a() {
                return Long.valueOf(jx.this.l());
            }

            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return Long.valueOf(jx.this.l());
            }
        }).a((ko.d) new ko.e(0L)).b(aVar);
    }

    @Override // com.tencent.mapsdk.internal.jw
    public final void d(jw.a<Long> aVar) {
        ko.a((ko.g) new ko.g<Long>() { // from class: com.tencent.mapsdk.internal.jx.7
            public AnonymousClass7() {
            }

            private Long a() {
                return Long.valueOf(jx.this.e());
            }

            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return Long.valueOf(jx.this.e());
            }
        }).a((ko.d) new ko.e(0L)).b(aVar);
    }

    @Override // com.tencent.mapsdk.internal.jw
    public final void a(String str, D d16, jw.a<Boolean> aVar) {
        ko.a((ko.g) new ko.g<Boolean>() { // from class: com.tencent.mapsdk.internal.jx.1

            /* renamed from: a */
            final /* synthetic */ String f31481a;

            /* renamed from: b */
            final /* synthetic */ jz f31482b;

            public AnonymousClass1(String str2, jz d162) {
                str = str2;
                jzVar = d162;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.concurrent.Callable
            /* renamed from: a */
            public Boolean call() {
                jx.this.b(str, (String) jzVar);
                return Boolean.TRUE;
            }
        }).a((ko.d) new ko.e(Boolean.FALSE)).b(aVar);
    }

    @Override // com.tencent.mapsdk.internal.jw
    public final void a(String str, Class<D> cls, jw.a<D> aVar) throws IllegalAccessException, InstantiationException {
        try {
            ko.a((ko.g) new ko.g<D>() { // from class: com.tencent.mapsdk.internal.jx.2

                /* renamed from: a */
                final /* synthetic */ String f31484a;

                /* renamed from: b */
                final /* synthetic */ Class f31485b;

                public AnonymousClass2(String str2, Class cls2) {
                    str = str2;
                    cls = cls2;
                }

                private D a() {
                    return (D) jx.this.b(str, cls);
                }

                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    return jx.this.b(str, cls);
                }
            }).a((ko.d) new ko.e(cls2.newInstance())).b(aVar);
        } catch (IllegalAccessException e16) {
            throw new Error("The " + cls2.getSimpleName() + " must have a empty construct. #" + e16.getMessage(), e16);
        } catch (InstantiationException e17) {
            throw new Error("The " + cls2.getSimpleName() + " must have a empty construct. #" + e17.getMessage(), e17);
        }
    }

    @Override // com.tencent.mapsdk.internal.jw
    public final void a(String str, jw.a<Boolean> aVar) {
        ko.a((ko.g) new ko.g<Boolean>() { // from class: com.tencent.mapsdk.internal.jx.3

            /* renamed from: a */
            final /* synthetic */ String f31487a;

            public AnonymousClass3(String str2) {
                str = str2;
            }

            private Boolean a() {
                return Boolean.valueOf(jx.this.b(str));
            }

            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return Boolean.valueOf(jx.this.b(str));
            }
        }).a((ko.d) new ko.e(Boolean.FALSE)).b(aVar);
    }

    @Override // com.tencent.mapsdk.internal.jw
    public final void a(jw.a<Boolean> aVar) {
        ko.a((ko.g) new ko.g<Boolean>() { // from class: com.tencent.mapsdk.internal.jx.4
            public AnonymousClass4() {
            }

            @Override // java.util.concurrent.Callable
            /* renamed from: a */
            public Boolean call() {
                jx.this.j();
                return Boolean.TRUE;
            }
        }).a((ko.d) new ko.e(Boolean.FALSE)).b(aVar);
    }
}
