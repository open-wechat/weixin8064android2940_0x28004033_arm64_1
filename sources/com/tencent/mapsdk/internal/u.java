package com.tencent.mapsdk.internal;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.tencent.map.tools.Callback;
import com.tencent.map.tools.Util;
import com.tencent.mapsdk.internal.tf;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;

/* loaded from: classes11.dex */
public final class u implements tc, td, te {

    /* renamed from: c, reason: collision with root package name */
    private static final u f33711c = new u();

    /* renamed from: b, reason: collision with root package name */
    s f33713b;

    /* renamed from: a, reason: collision with root package name */
    public td f33712a = new td() { // from class: com.tencent.mapsdk.internal.u.1
        @Override // com.tencent.mapsdk.internal.tf.a
        public final void a(Context context, String str) {
        }

        @Override // com.tencent.mapsdk.internal.td
        public final Object b(String str) {
            return Util.newInstance(a(str), new Object[0]);
        }

        @Override // com.tencent.mapsdk.internal.td
        public final int c() {
            return 0;
        }

        @Override // com.tencent.mapsdk.internal.td
        public final File d() {
            return null;
        }

        @Override // com.tencent.mapsdk.internal.tf.a
        public final void i() {
        }

        @Override // com.tencent.mapsdk.internal.td
        public final <T> T a(Class<T> cls, Object... objArr) {
            return (T) Util.newInstance(cls, objArr);
        }

        @Override // com.tencent.mapsdk.internal.td
        public final ClassLoader b() {
            return AnonymousClass1.class.getClassLoader();
        }

        @Override // com.tencent.mapsdk.internal.td
        public final Object a(Object obj, String str, Object... objArr) {
            return Util.invokeMethod(obj, str, objArr);
        }

        @Override // com.tencent.mapsdk.internal.td
        public final Object a(Object obj, String str, Class[] clsArr, Object[] objArr) {
            return Util.invokeMethod(obj, str, clsArr, objArr);
        }

        @Override // com.tencent.mapsdk.internal.td
        public final Object a(Class cls, String str, Class[] clsArr, Object[] objArr) {
            return Util.invokeStaticMethod(cls, str, clsArr, objArr);
        }

        @Override // com.tencent.mapsdk.internal.td
        public final Class a(String str) {
            return Util.findClass(str, AnonymousClass1.class.getClassLoader());
        }

        @Override // com.tencent.mapsdk.internal.td
        public final <T> Class<? extends T> a(String str, Class<T> cls) {
            return Util.findClass(str, cls, AnonymousClass1.class.getClassLoader());
        }
    };

    /* renamed from: d, reason: collision with root package name */
    private tc f33714d = new tc() { // from class: com.tencent.mapsdk.internal.u.2
        @Override // com.tencent.mapsdk.internal.tf.a
        public final void a(Context context, String str) {
        }

        @Override // com.tencent.mapsdk.internal.tc
        public final void h() {
        }

        @Override // com.tencent.mapsdk.internal.tf.a
        public final void i() {
        }
    };

    /* renamed from: e, reason: collision with root package name */
    private te f33715e = new te() { // from class: com.tencent.mapsdk.internal.u.3
        @Override // com.tencent.mapsdk.internal.tf.a
        public final void a(Context context, String str) {
        }

        @Override // com.tencent.mapsdk.internal.te
        public final void e() {
        }

        @Override // com.tencent.mapsdk.internal.te
        public final void f() {
        }

        @Override // com.tencent.mapsdk.internal.te
        public final void g() {
        }

        @Override // com.tencent.mapsdk.internal.tf.a
        public final void i() {
        }
    };

    /* renamed from: com.tencent.mapsdk.internal.u$4, reason: invalid class name */
    public class AnonymousClass4 implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f33719a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f33720b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Handler f33721c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ Callback f33722d;

        public AnonymousClass4(Context context, String str, Handler handler, Callback callback) {
            this.f33719a = context;
            this.f33720b = str;
            this.f33721c = handler;
            this.f33722d = callback;
        }

        @Override // java.lang.Runnable
        public final void run() throws IOException, ClassNotFoundException, SecurityException {
            u.this.a(this.f33719a, this.f33720b);
            this.f33721c.post(new Runnable() { // from class: com.tencent.mapsdk.internal.u.4.1
                @Override // java.lang.Runnable
                public final void run() {
                    Callback callback = AnonymousClass4.this.f33722d;
                    if (callback != null) {
                        callback.callback(null);
                    }
                }
            });
        }
    }

    private u() {
    }

    public static u a() {
        return f33711c;
    }

    private s j() {
        return this.f33713b;
    }

    private File k() {
        return this.f33712a.d();
    }

    @Override // com.tencent.mapsdk.internal.td
    public final Object b(String str) {
        return this.f33712a.b(str);
    }

    @Override // com.tencent.mapsdk.internal.td
    public final int c() {
        return this.f33712a.c();
    }

    @Override // com.tencent.mapsdk.internal.td
    public final File d() {
        return this.f33712a.d();
    }

    @Override // com.tencent.mapsdk.internal.te
    public final void e() {
    }

    @Override // com.tencent.mapsdk.internal.te
    public final void f() {
    }

    @Override // com.tencent.mapsdk.internal.te
    public final void g() {
    }

    @Override // com.tencent.mapsdk.internal.tc
    public final void h() {
    }

    @Override // com.tencent.mapsdk.internal.tf.a
    public final void i() {
    }

    private void a(Context context, String str, Callback<Void> callback) {
        new Thread(new AnonymousClass4(context, str, new Handler(Looper.getMainLooper()), callback), "tms-plugin").start();
    }

    @Override // com.tencent.mapsdk.internal.td
    public final ClassLoader b() {
        return this.f33712a.b();
    }

    @Override // com.tencent.mapsdk.internal.tf.a
    public final void a(Context context, String str) throws IOException, ClassNotFoundException, SecurityException {
        tf.a(context);
        if (!tf.f33015p.isEmpty()) {
            Iterator<tf.b> it = tf.f33015p.iterator();
            while (it.hasNext()) {
                String str2 = "com.tencent.mapsdk." + it.next().f33020d;
                Object objB = Util.findClass(str2, u.class.getClassLoader()) != null ? this.f33712a.b(str2) : null;
                if (objB instanceof tf.a) {
                    ((tf.a) objB).a(context, str);
                }
                if (objB instanceof td) {
                    this.f33712a = (td) objB;
                } else if (objB instanceof te) {
                    this.f33715e = (te) objB;
                } else if (objB instanceof tc) {
                    this.f33714d = (tc) objB;
                }
            }
        }
        this.f33713b = (s) this.f33712a.b("com.tencent.mapsdk.core.MapDelegateFactoryImpl");
    }

    @Override // com.tencent.mapsdk.internal.td
    public final Class a(String str) {
        return this.f33712a.a(str);
    }

    @Override // com.tencent.mapsdk.internal.td
    public final <T> Class<? extends T> a(String str, Class<T> cls) {
        return this.f33712a.a(str, cls);
    }

    @Override // com.tencent.mapsdk.internal.td
    public final <T> T a(Class<T> cls, Object... objArr) {
        return (T) this.f33712a.a(cls, objArr);
    }

    @Override // com.tencent.mapsdk.internal.td
    public final Object a(Object obj, String str, Object... objArr) {
        return this.f33712a.a(obj, str, objArr);
    }

    @Override // com.tencent.mapsdk.internal.td
    public final Object a(Object obj, String str, Class[] clsArr, Object[] objArr) {
        return this.f33712a.a(obj, str, clsArr, objArr);
    }

    @Override // com.tencent.mapsdk.internal.td
    public final Object a(Class cls, String str, Class[] clsArr, Object[] objArr) {
        return this.f33712a.a(cls, str, clsArr, objArr);
    }
}
