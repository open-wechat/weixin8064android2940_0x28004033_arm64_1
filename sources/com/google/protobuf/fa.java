package com.google.protobuf;

/* loaded from: classes14.dex */
public class fa implements Comparable {

    /* renamed from: d, reason: collision with root package name */
    public final Object f26704d;

    /* renamed from: e, reason: collision with root package name */
    public final t7 f26705e;

    /* renamed from: f, reason: collision with root package name */
    public final z3 f26706f;

    public fa(Object obj, b4 b4Var) {
        if (obj instanceof t7) {
            this.f26705e = (t7) obj;
        } else {
            this.f26704d = obj;
        }
        this.f26706f = ((b4) b4Var.n().n().get(0)).f26530m.f26475d;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        fa faVar = (fa) obj;
        if (h() == null || faVar.h() == null) {
            ia.f26817a.info("Invalid key for map field.");
            return -1;
        }
        int iOrdinal = this.f26706f.ordinal();
        if (iOrdinal == 0) {
            return Integer.compare(((Integer) h()).intValue(), ((Integer) faVar.h()).intValue());
        }
        if (iOrdinal == 1) {
            return Long.compare(((Long) h()).longValue(), ((Long) faVar.h()).longValue());
        }
        if (iOrdinal == 4) {
            return Boolean.compare(((Boolean) h()).booleanValue(), ((Boolean) faVar.h()).booleanValue());
        }
        if (iOrdinal == 5) {
            String str = (String) h();
            String str2 = (String) faVar.h();
            if (str != null || str2 != null) {
                if (str == null && str2 != null) {
                    return -1;
                }
                if (str == null || str2 != null) {
                    return str.compareTo(str2);
                }
                return 1;
            }
        }
        return 0;
    }

    public Object h() {
        t7 t7Var = this.f26705e;
        if (t7Var != null) {
            return t7Var.f27165d;
        }
        return null;
    }
}
