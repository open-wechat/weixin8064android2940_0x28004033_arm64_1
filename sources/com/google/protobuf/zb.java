package com.google.protobuf;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'd' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes14.dex */
public abstract class zb {

    /* renamed from: d, reason: collision with root package name */
    public static final zb f27425d;

    /* renamed from: e, reason: collision with root package name */
    public static final zb f27426e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ zb[] f27427f;

    static {
        final String str = "LOOSE";
        final int i16 = 0;
        zb zbVar = new zb(str, i16) { // from class: com.google.protobuf.wb
            @Override // com.google.protobuf.zb
            public Object a(d0 d0Var) {
                return d0Var.D();
            }
        };
        f27425d = zbVar;
        final String str2 = "STRICT";
        final int i17 = 1;
        zb zbVar2 = new zb(str2, i17) { // from class: com.google.protobuf.xb
            @Override // com.google.protobuf.zb
            public Object a(d0 d0Var) {
                return d0Var.E();
            }
        };
        f27426e = zbVar2;
        final String str3 = "LAZY";
        final int i18 = 2;
        f27427f = new zb[]{zbVar, zbVar2, new zb(str3, i18) { // from class: com.google.protobuf.yb
            @Override // com.google.protobuf.zb
            public Object a(d0 d0Var) {
                return d0Var.m();
            }
        }};
    }

    public zb(String str, int i16, pb pbVar) {
    }

    public static zb valueOf(String str) {
        return (zb) Enum.valueOf(zb.class, str);
    }

    public static zb[] values() {
        return (zb[]) f27427f.clone();
    }

    public abstract Object a(d0 d0Var);
}
