package eo;

import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes6.dex */
public abstract class b0 {

    /* renamed from: a, reason: collision with root package name */
    public static final b0 f222274a = new a0(null);

    /* renamed from: b, reason: collision with root package name */
    public static final Object f222275b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public static volatile b0 f222276c;

    public b0(x xVar) {
    }

    public static b0 a() {
        if (f222276c == null) {
            synchronized (f222275b) {
                if (f222276c == null) {
                    if (a3.u() || !com.tencent.mm.sdk.platformtools.z.f182635t) {
                        f222276c = f222274a;
                    } else {
                        f222276c = new z(null);
                    }
                }
            }
        }
        return f222276c;
    }

    public abstract void b(String str);

    public abstract String c(String str);

    public abstract String d(String str);
}
