package com.google.protobuf;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF0' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes14.dex */
public final class d5 {

    /* renamed from: f, reason: collision with root package name */
    public static final d5 f26627f;

    /* renamed from: g, reason: collision with root package name */
    public static final d5 f26628g;

    /* renamed from: h, reason: collision with root package name */
    public static final d5 f26629h;

    /* renamed from: i, reason: collision with root package name */
    public static final d5[] f26630i;

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ d5[] f26631m;

    /* renamed from: d, reason: collision with root package name */
    public final int f26632d;

    /* renamed from: e, reason: collision with root package name */
    public final c5 f26633e;

    /* JADX INFO: Fake field, exist only in values array */
    d5 EF0;

    static {
        c5 c5Var = c5.SCALAR;
        z6 z6Var = z6.f27411i;
        d5 d5Var = new d5("DOUBLE", 0, 0, c5Var, z6Var);
        z6 z6Var2 = z6.f27410h;
        d5 d5Var2 = new d5("FLOAT", 1, 1, c5Var, z6Var2);
        z6 z6Var3 = z6.f27409g;
        d5 d5Var3 = new d5("INT64", 2, 2, c5Var, z6Var3);
        d5 d5Var4 = new d5("UINT64", 3, 3, c5Var, z6Var3);
        z6 z6Var4 = z6.f27408f;
        d5 d5Var5 = new d5("INT32", 4, 4, c5Var, z6Var4);
        d5 d5Var6 = new d5("FIXED64", 5, 5, c5Var, z6Var3);
        d5 d5Var7 = new d5("FIXED32", 6, 6, c5Var, z6Var4);
        z6 z6Var5 = z6.f27412m;
        d5 d5Var8 = new d5("BOOL", 7, 7, c5Var, z6Var5);
        z6 z6Var6 = z6.f27413n;
        d5 d5Var9 = new d5("STRING", 8, 8, c5Var, z6Var6);
        z6 z6Var7 = z6.f27416q;
        d5 d5Var10 = new d5("MESSAGE", 9, 9, c5Var, z6Var7);
        z6 z6Var8 = z6.f27414o;
        d5 d5Var11 = new d5("BYTES", 10, 10, c5Var, z6Var8);
        d5 d5Var12 = new d5("UINT32", 11, 11, c5Var, z6Var4);
        z6 z6Var9 = z6.f27415p;
        d5 d5Var13 = new d5("ENUM", 12, 12, c5Var, z6Var9);
        d5 d5Var14 = new d5("SFIXED32", 13, 13, c5Var, z6Var4);
        d5 d5Var15 = new d5("SFIXED64", 14, 14, c5Var, z6Var3);
        d5 d5Var16 = new d5("SINT32", 15, 15, c5Var, z6Var4);
        d5 d5Var17 = new d5("SINT64", 16, 16, c5Var, z6Var3);
        d5 d5Var18 = new d5("GROUP", 17, 17, c5Var, z6Var7);
        c5 c5Var2 = c5.VECTOR;
        d5 d5Var19 = new d5("DOUBLE_LIST", 18, 18, c5Var2, z6Var);
        d5 d5Var20 = new d5("FLOAT_LIST", 19, 19, c5Var2, z6Var2);
        d5 d5Var21 = new d5("INT64_LIST", 20, 20, c5Var2, z6Var3);
        d5 d5Var22 = new d5("UINT64_LIST", 21, 21, c5Var2, z6Var3);
        d5 d5Var23 = new d5("INT32_LIST", 22, 22, c5Var2, z6Var4);
        d5 d5Var24 = new d5("FIXED64_LIST", 23, 23, c5Var2, z6Var3);
        d5 d5Var25 = new d5("FIXED32_LIST", 24, 24, c5Var2, z6Var4);
        d5 d5Var26 = new d5("BOOL_LIST", 25, 25, c5Var2, z6Var5);
        d5 d5Var27 = new d5("STRING_LIST", 26, 26, c5Var2, z6Var6);
        d5 d5Var28 = new d5("MESSAGE_LIST", 27, 27, c5Var2, z6Var7);
        d5 d5Var29 = new d5("BYTES_LIST", 28, 28, c5Var2, z6Var8);
        d5 d5Var30 = new d5("UINT32_LIST", 29, 29, c5Var2, z6Var4);
        d5 d5Var31 = new d5("ENUM_LIST", 30, 30, c5Var2, z6Var9);
        d5 d5Var32 = new d5("SFIXED32_LIST", 31, 31, c5Var2, z6Var4);
        d5 d5Var33 = new d5("SFIXED64_LIST", 32, 32, c5Var2, z6Var3);
        d5 d5Var34 = new d5("SINT32_LIST", 33, 33, c5Var2, z6Var4);
        d5 d5Var35 = new d5("SINT64_LIST", 34, 34, c5Var2, z6Var3);
        c5 c5Var3 = c5.PACKED_VECTOR;
        d5 d5Var36 = new d5("DOUBLE_LIST_PACKED", 35, 35, c5Var3, z6Var);
        f26627f = d5Var36;
        d5 d5Var37 = new d5("FLOAT_LIST_PACKED", 36, 36, c5Var3, z6Var2);
        d5 d5Var38 = new d5("INT64_LIST_PACKED", 37, 37, c5Var3, z6Var3);
        d5 d5Var39 = new d5("UINT64_LIST_PACKED", 38, 38, c5Var3, z6Var3);
        d5 d5Var40 = new d5("INT32_LIST_PACKED", 39, 39, c5Var3, z6Var4);
        d5 d5Var41 = new d5("FIXED64_LIST_PACKED", 40, 40, c5Var3, z6Var3);
        d5 d5Var42 = new d5("FIXED32_LIST_PACKED", 41, 41, c5Var3, z6Var4);
        d5 d5Var43 = new d5("BOOL_LIST_PACKED", 42, 42, c5Var3, z6Var5);
        d5 d5Var44 = new d5("UINT32_LIST_PACKED", 43, 43, c5Var3, z6Var4);
        d5 d5Var45 = new d5("ENUM_LIST_PACKED", 44, 44, c5Var3, z6Var9);
        d5 d5Var46 = new d5("SFIXED32_LIST_PACKED", 45, 45, c5Var3, z6Var4);
        d5 d5Var47 = new d5("SFIXED64_LIST_PACKED", 46, 46, c5Var3, z6Var3);
        d5 d5Var48 = new d5("SINT32_LIST_PACKED", 47, 47, c5Var3, z6Var4);
        d5 d5Var49 = new d5("SINT64_LIST_PACKED", 48, 48, c5Var3, z6Var3);
        f26628g = d5Var49;
        d5 d5Var50 = new d5("GROUP_LIST", 49, 49, c5Var2, z6Var7);
        d5 d5Var51 = new d5("MAP", 50, 50, c5.MAP, z6.f27407e);
        f26629h = d5Var51;
        f26631m = new d5[]{d5Var, d5Var2, d5Var3, d5Var4, d5Var5, d5Var6, d5Var7, d5Var8, d5Var9, d5Var10, d5Var11, d5Var12, d5Var13, d5Var14, d5Var15, d5Var16, d5Var17, d5Var18, d5Var19, d5Var20, d5Var21, d5Var22, d5Var23, d5Var24, d5Var25, d5Var26, d5Var27, d5Var28, d5Var29, d5Var30, d5Var31, d5Var32, d5Var33, d5Var34, d5Var35, d5Var36, d5Var37, d5Var38, d5Var39, d5Var40, d5Var41, d5Var42, d5Var43, d5Var44, d5Var45, d5Var46, d5Var47, d5Var48, d5Var49, d5Var50, d5Var51};
        d5[] d5VarArrValues = values();
        f26630i = new d5[d5VarArrValues.length];
        for (d5 d5Var52 : d5VarArrValues) {
            f26630i[d5Var52.f26632d] = d5Var52;
        }
    }

    public d5(String str, int i16, int i17, c5 c5Var, z6 z6Var) {
        this.f26632d = i17;
        this.f26633e = c5Var;
        int iOrdinal = c5Var.ordinal();
        if (iOrdinal == 1 || iOrdinal == 3) {
            z6Var.getClass();
        }
        if (c5Var == c5.SCALAR) {
            z6Var.ordinal();
        }
    }

    public static d5 valueOf(String str) {
        return (d5) Enum.valueOf(d5.class, str);
    }

    public static d5[] values() {
        return (d5[]) f26631m.clone();
    }
}
