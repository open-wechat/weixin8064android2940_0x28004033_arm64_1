package com.google.protobuf;

import java.util.Collections;
import java.util.Map;

/* loaded from: classes14.dex */
public class t4 {

    /* renamed from: b, reason: collision with root package name */
    public static volatile t4 f27159b;

    /* renamed from: c, reason: collision with root package name */
    public static final t4 f27160c = new t4(true);

    /* renamed from: a, reason: collision with root package name */
    public final Map f27161a;

    public t4(t4 t4Var) {
        if (t4Var == f27160c) {
            this.f27161a = Collections.emptyMap();
        } else {
            this.f27161a = Collections.unmodifiableMap(t4Var.f27161a);
        }
    }

    public static t4 a() {
        t4 t4Var = f27159b;
        if (t4Var == null) {
            synchronized (t4.class) {
                t4Var = f27159b;
                if (t4Var == null) {
                    Class cls = r4.f27090a;
                    t4 t4Var2 = null;
                    if (cls != null) {
                        try {
                            t4Var2 = (t4) cls.getDeclaredMethod("getEmptyRegistry", new Class[0]).invoke(null, new Object[0]);
                        } catch (Exception unused) {
                        }
                    }
                    if (t4Var2 == null) {
                        t4Var2 = f27160c;
                    }
                    f27159b = t4Var2;
                    t4Var = t4Var2;
                }
            }
        }
        return t4Var;
    }

    public t4(boolean z16) {
        this.f27161a = Collections.emptyMap();
    }
}
