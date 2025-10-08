package uj5;

/* loaded from: classes14.dex */
public class g1 extends Enum {

    /* renamed from: f */
    public static final g1 f373454f;

    /* renamed from: g */
    public static final g1 f373455g;

    /* renamed from: h */
    public static final g1 f373456h;

    /* renamed from: i */
    public static final g1 f373457i;

    /* renamed from: m */
    public static final g1 f373458m;

    /* renamed from: n */
    public static final /* synthetic */ g1[] f373459n;

    /* renamed from: d */
    public final h1 f373460d;

    /* renamed from: e */
    public final int f373461e;
    g1 EF0;
    g1 EF1;
    g1 EF2;

    static {
        g1 g1Var = new g1("DOUBLE", 0, h1.DOUBLE, 1);
        g1 g1Var2 = new g1("FLOAT", 1, h1.FLOAT, 5);
        h1 h1Var = h1.LONG;
        g1 g1Var3 = new g1("INT64", 2, h1Var, 0);
        final int i16 = 3;
        g1 g1Var4 = new g1("UINT64", 3, h1Var, 0);
        h1 h1Var2 = h1.INT;
        g1 g1Var5 = new g1("INT32", 4, h1Var2, 0);
        f373454f = g1Var5;
        g1 g1Var6 = new g1("FIXED64", 5, h1Var, 1);
        g1 g1Var7 = new g1("FIXED32", 6, h1Var2, 5);
        g1 g1Var8 = new g1("BOOL", 7, h1.BOOLEAN, 0);
        f373455g = g1Var8;
        c1 c1Var = new c1("STRING", 8, h1.STRING, 2);
        final h1 h1Var3 = h1.MESSAGE;
        final String str = "GROUP";
        final int i17 = 9;
        g1 g1Var9 = new g1(str, i17, h1Var3, i16) { // from class: uj5.d1
            @Override // uj5.g1
            public boolean h() {
                return false;
            }
        };
        f373456h = g1Var9;
        final String str2 = "MESSAGE";
        final int i18 = 10;
        final int i19 = 2;
        g1 g1Var10 = new g1(str2, i18, h1Var3, i19) { // from class: uj5.e1
            @Override // uj5.g1
            public boolean h() {
                return false;
            }
        };
        f373457i = g1Var10;
        final h1 h1Var4 = h1.BYTE_STRING;
        final String str3 = "BYTES";
        final int i26 = 11;
        g1 g1Var11 = new g1(str3, i26, h1Var4, i19) { // from class: uj5.f1
            @Override // uj5.g1
            public boolean h() {
                return false;
            }
        };
        g1 g1Var12 = new g1("UINT32", 12, h1Var2, 0);
        g1 g1Var13 = new g1("ENUM", 13, h1.ENUM, 0);
        f373458m = g1Var13;
        f373459n = new g1[]{g1Var, g1Var2, g1Var3, g1Var4, g1Var5, g1Var6, g1Var7, g1Var8, c1Var, g1Var9, g1Var10, g1Var11, g1Var12, g1Var13, new g1("SFIXED32", 14, h1Var2, 5), new g1("SFIXED64", 15, h1Var, 1), new g1("SINT32", 16, h1Var2, 0), new g1("SINT64", 17, h1Var, 0)};
    }

    public g1(String str, int i16, h1 h1Var, int i17) {
        super(str, i16);
        this.f373460d = h1Var;
        this.f373461e = i17;
    }

    public static g1 valueOf(String str) {
        return (g1) Enum.valueOf(g1.class, str);
    }

    public static g1[] values() {
        return (g1[]) f373459n.clone();
    }

    public boolean h() {
        return !(this instanceof c1);
    }
}
