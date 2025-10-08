package com.tencent.mm.app;

/* loaded from: classes11.dex */
public abstract class n5 extends Enum {

    /* renamed from: d */
    public static final n5 f50958d;

    /* renamed from: e */
    public static final n5 f50959e;

    /* renamed from: f */
    public static final n5 f50960f;

    /* renamed from: g */
    public static final n5 f50961g;

    /* renamed from: h */
    public static final /* synthetic */ n5[] f50962h;

    static {
        final String str = "EXACT";
        final int i16 = 0;
        n5 n5Var = new n5(str, i16) { // from class: com.tencent.mm.app.j5
            @Override // com.tencent.mm.app.n5
            public boolean a(h5 h5Var, Object obj) {
                return h5Var == obj;
            }
        };
        f50958d = n5Var;
        final String str2 = "PREFIX_STARTS_WITH";
        final int i17 = 1;
        n5 n5Var2 = new n5(str2, i17) { // from class: com.tencent.mm.app.k5
            @Override // com.tencent.mm.app.n5
            public boolean a(h5 h5Var, Object obj) {
                return h5Var.f50852d.startsWith((String) obj);
            }
        };
        f50959e = n5Var2;
        final String str3 = "NOT_PLAIN";
        final int i18 = 2;
        n5 n5Var3 = new n5(str3, i18) { // from class: com.tencent.mm.app.l5
            @Override // com.tencent.mm.app.n5
            public boolean a(h5 h5Var, Object obj) {
                return h5Var.f50855g == g5.DEFAULT;
            }
        };
        f50960f = n5Var3;
        final String str4 = "NOT_PLAIN_NOT_ISOLATED";
        final int i19 = 3;
        n5 n5Var4 = new n5(str4, i19) { // from class: com.tencent.mm.app.m5
            @Override // com.tencent.mm.app.n5
            public boolean a(h5 h5Var, Object obj) {
                g5 g5Var = h5Var.f50855g;
                return (g5Var == g5.DEFAULT) && g5Var != g5.ISOLATED;
            }
        };
        f50961g = n5Var4;
        f50962h = new n5[]{n5Var, n5Var2, n5Var3, n5Var4};
    }

    public n5(String str, int i16, i5 i5Var) {
        super(str, i16);
    }

    public static n5 valueOf(String str) {
        return (n5) Enum.valueOf(n5.class, str);
    }

    public static n5[] values() {
        return (n5[]) f50962h.clone();
    }

    public abstract boolean a(h5 h5Var, Object obj);
}
