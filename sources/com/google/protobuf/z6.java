package com.google.protobuf;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'f' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes14.dex */
public final class z6 {

    /* renamed from: e, reason: collision with root package name */
    public static final z6 f27407e;

    /* renamed from: f, reason: collision with root package name */
    public static final z6 f27408f;

    /* renamed from: g, reason: collision with root package name */
    public static final z6 f27409g;

    /* renamed from: h, reason: collision with root package name */
    public static final z6 f27410h;

    /* renamed from: i, reason: collision with root package name */
    public static final z6 f27411i;

    /* renamed from: m, reason: collision with root package name */
    public static final z6 f27412m;

    /* renamed from: n, reason: collision with root package name */
    public static final z6 f27413n;

    /* renamed from: o, reason: collision with root package name */
    public static final z6 f27414o;

    /* renamed from: p, reason: collision with root package name */
    public static final z6 f27415p;

    /* renamed from: q, reason: collision with root package name */
    public static final z6 f27416q;

    /* renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ z6[] f27417r;

    /* renamed from: d, reason: collision with root package name */
    public final Object f27418d;

    static {
        z6 z6Var = new z6("VOID", 0, Void.class, Void.class, null);
        f27407e = z6Var;
        Class cls = Integer.TYPE;
        z6 z6Var2 = new z6("INT", 1, cls, Integer.class, 0);
        f27408f = z6Var2;
        z6 z6Var3 = new z6("LONG", 2, Long.TYPE, Long.class, 0L);
        f27409g = z6Var3;
        z6 z6Var4 = new z6("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        f27410h = z6Var4;
        z6 z6Var5 = new z6("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        f27411i = z6Var5;
        z6 z6Var6 = new z6("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        f27412m = z6Var6;
        z6 z6Var7 = new z6("STRING", 6, String.class, String.class, "");
        f27413n = z6Var7;
        z6 z6Var8 = new z6("BYTE_STRING", 7, y.class, y.class, y.f27328e);
        f27414o = z6Var8;
        z6 z6Var9 = new z6("ENUM", 8, cls, Integer.class, null);
        f27415p = z6Var9;
        z6 z6Var10 = new z6("MESSAGE", 9, Object.class, Object.class, null);
        f27416q = z6Var10;
        f27417r = new z6[]{z6Var, z6Var2, z6Var3, z6Var4, z6Var5, z6Var6, z6Var7, z6Var8, z6Var9, z6Var10};
    }

    public z6(String str, int i16, Class cls, Class cls2, Object obj) {
        this.f27418d = obj;
    }

    public static z6 valueOf(String str) {
        return (z6) Enum.valueOf(z6.class, str);
    }

    public static z6[] values() {
        return (z6[]) f27417r.clone();
    }
}
