package lk5;

import kk5.c3;
import kk5.x1;

/* loaded from: classes14.dex */
public abstract class d0 extends Enum {

    /* renamed from: d */
    public static final d0 f298611d;

    /* renamed from: e */
    public static final d0 f298612e;

    /* renamed from: f */
    public static final d0 f298613f;

    /* renamed from: g */
    public static final d0 f298614g;

    /* renamed from: h */
    public static final /* synthetic */ d0[] f298615h;

    static {
        final String str = "START";
        final int i16 = 0;
        d0 d0Var = new d0(str, i16) { // from class: lk5.b0
            @Override // lk5.d0
            public d0 a(c3 nextType) {
                kotlin.jvm.internal.o.g(nextType, "nextType");
                return b(nextType);
            }
        };
        f298611d = d0Var;
        final String str2 = "ACCEPT_NULL";
        final int i17 = 1;
        d0 d0Var2 = new d0(str2, i17) { // from class: lk5.z
            @Override // lk5.d0
            public d0 a(c3 nextType) {
                kotlin.jvm.internal.o.g(nextType, "nextType");
                return b(nextType);
            }
        };
        f298612e = d0Var2;
        final String str3 = "UNKNOWN";
        final int i18 = 2;
        d0 d0Var3 = new d0(str3, i18) { // from class: lk5.c0
            @Override // lk5.d0
            public d0 a(c3 nextType) {
                kotlin.jvm.internal.o.g(nextType, "nextType");
                d0 d0VarB = b(nextType);
                return d0VarB == d0.f298612e ? this : d0VarB;
            }
        };
        f298613f = d0Var3;
        final String str4 = "NOT_NULL";
        final int i19 = 3;
        d0 d0Var4 = new d0(str4, i19) { // from class: lk5.a0
            @Override // lk5.d0
            public d0 a(c3 nextType) {
                kotlin.jvm.internal.o.g(nextType, "nextType");
                return this;
            }
        };
        f298614g = d0Var4;
        d0[] d0VarArr = {d0Var, d0Var2, d0Var3, d0Var4};
        f298615h = d0VarArr;
        wh5.b.a(d0VarArr);
    }

    public d0(String str, int i16, kotlin.jvm.internal.i iVar) {
        super(str, i16);
    }

    public static d0 valueOf(String str) {
        return (d0) Enum.valueOf(d0.class, str);
    }

    public static d0[] values() {
        return (d0[]) f298615h.clone();
    }

    public abstract d0 a(c3 c3Var);

    public final d0 b(c3 c3Var) {
        kotlin.jvm.internal.o.g(c3Var, "<this>");
        if (c3Var.x0()) {
            return f298612e;
        }
        if (c3Var instanceof kk5.v) {
        }
        return kk5.c.f291128a.a(a.a(false, true, w.f298643a, null, null, 24, null), kk5.h0.c(c3Var), x1.f291225a) ? f298614g : f298613f;
    }
}
