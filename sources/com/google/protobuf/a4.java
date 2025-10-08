package com.google.protobuf;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF3' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes14.dex */
public final class a4 {

    /* renamed from: e, reason: collision with root package name */
    public static final a4 f26469e;

    /* renamed from: f, reason: collision with root package name */
    public static final a4 f26470f;

    /* renamed from: g, reason: collision with root package name */
    public static final a4 f26471g;

    /* renamed from: h, reason: collision with root package name */
    public static final a4 f26472h;

    /* renamed from: i, reason: collision with root package name */
    public static final a4 f26473i;

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ a4[] f26474m;

    /* renamed from: d, reason: collision with root package name */
    public final z3 f26475d;

    /* JADX INFO: Fake field, exist only in values array */
    a4 EF1;

    /* JADX INFO: Fake field, exist only in values array */
    a4 EF2;

    /* JADX INFO: Fake field, exist only in values array */
    a4 EF3;

    static {
        a4 a4Var = new a4("DOUBLE", 0, z3.DOUBLE);
        a4 a4Var2 = new a4("FLOAT", 1, z3.FLOAT);
        z3 z3Var = z3.LONG;
        a4 a4Var3 = new a4("INT64", 2, z3Var);
        a4 a4Var4 = new a4("UINT64", 3, z3Var);
        z3 z3Var2 = z3.INT;
        a4 a4Var5 = new a4("INT32", 4, z3Var2);
        a4 a4Var6 = new a4("FIXED64", 5, z3Var);
        a4 a4Var7 = new a4("FIXED32", 6, z3Var2);
        a4 a4Var8 = new a4("BOOL", 7, z3.BOOLEAN);
        a4 a4Var9 = new a4("STRING", 8, z3.STRING);
        f26469e = a4Var9;
        z3 z3Var3 = z3.MESSAGE;
        a4 a4Var10 = new a4("GROUP", 9, z3Var3);
        f26470f = a4Var10;
        a4 a4Var11 = new a4("MESSAGE", 10, z3Var3);
        f26471g = a4Var11;
        a4 a4Var12 = new a4("BYTES", 11, z3.BYTE_STRING);
        f26472h = a4Var12;
        a4 a4Var13 = new a4("UINT32", 12, z3Var2);
        a4 a4Var14 = new a4("ENUM", 13, z3.ENUM);
        f26473i = a4Var14;
        f26474m = new a4[]{a4Var, a4Var2, a4Var3, a4Var4, a4Var5, a4Var6, a4Var7, a4Var8, a4Var9, a4Var10, a4Var11, a4Var12, a4Var13, a4Var14, new a4("SFIXED32", 14, z3Var2), new a4("SFIXED64", 15, z3Var), new a4("SINT32", 16, z3Var2), new a4("SINT64", 17, z3Var)};
    }

    public a4(String str, int i16, z3 z3Var) {
        this.f26475d = z3Var;
    }

    public static a4 valueOf(String str) {
        return (a4) Enum.valueOf(a4.class, str);
    }

    public static a4[] values() {
        return (a4[]) f26474m.clone();
    }
}
