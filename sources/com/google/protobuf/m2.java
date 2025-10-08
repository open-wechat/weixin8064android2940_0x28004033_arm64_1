package com.google.protobuf;

/* loaded from: classes14.dex */
public final class m2 extends l6 implements r8 {

    /* renamed from: o */
    public static final m2 f26930o = new m2();

    /* renamed from: p */
    public static final e9 f26931p = new k2();

    /* renamed from: d */
    public int f26932d;

    /* renamed from: e */
    public volatile Object f26933e;

    /* renamed from: f */
    public volatile Object f26934f;

    /* renamed from: g */
    public volatile Object f26935g;

    /* renamed from: h */
    public q2 f26936h;

    /* renamed from: i */
    public boolean f26937i;

    /* renamed from: m */
    public boolean f26938m;

    /* renamed from: n */
    public byte f26939n;

    public m2(q5 q5Var, o0 o0Var) {
        super(q5Var);
        this.f26939n = (byte) -1;
    }

    @Override // com.google.protobuf.c
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof m2)) {
            return super.equals(obj);
        }
        m2 m2Var = (m2) obj;
        int i16 = this.f26932d;
        if (((i16 & 1) != 0) != ((m2Var.f26932d & 1) != 0)) {
            return false;
        }
        if (((i16 & 1) != 0) && !getName().equals(m2Var.getName())) {
            return false;
        }
        int i17 = this.f26932d;
        if (((i17 & 2) != 0) != ((m2Var.f26932d & 2) != 0)) {
            return false;
        }
        if (((i17 & 2) != 0) && !f().equals(m2Var.f())) {
            return false;
        }
        int i18 = this.f26932d;
        if (((i18 & 4) != 0) != ((m2Var.f26932d & 4) != 0)) {
            return false;
        }
        if ((((i18 & 4) != 0) && !h().equals(m2Var.h())) || i() != m2Var.i()) {
            return false;
        }
        if (i() && !g().equals(m2Var.g())) {
            return false;
        }
        int i19 = this.f26932d;
        boolean z16 = (i19 & 16) != 0;
        int i26 = m2Var.f26932d;
        if (z16 != ((i26 & 16) != 0)) {
            return false;
        }
        if (((i19 & 16) != 0) && this.f26937i != m2Var.f26937i) {
            return false;
        }
        if (((i19 & 32) != 0) != ((i26 & 32) != 0)) {
            return false;
        }
        return (!((i19 & 32) != 0) || this.f26938m == m2Var.f26938m) && this.unknownFields.equals(m2Var.unknownFields);
    }

    public String f() {
        Object obj = this.f26934f;
        if (obj instanceof String) {
            return (String) obj;
        }
        y yVar = (y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.f26934f = strS;
        }
        return strS;
    }

    public q2 g() {
        q2 q2Var = this.f26936h;
        return q2Var == null ? q2.f27055m : q2Var;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return f26930o;
    }

    public String getName() {
        Object obj = this.f26933e;
        if (obj instanceof String) {
            return (String) obj;
        }
        y yVar = (y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.f26933e = strS;
        }
        return strS;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public int getSerializedSize() {
        int i16 = this.memoizedSize;
        if (i16 != -1) {
            return i16;
        }
        int iComputeStringSize = (this.f26932d & 1) != 0 ? 0 + l6.computeStringSize(1, this.f26933e) : 0;
        if ((this.f26932d & 2) != 0) {
            iComputeStringSize += l6.computeStringSize(2, this.f26934f);
        }
        if ((this.f26932d & 4) != 0) {
            iComputeStringSize += l6.computeStringSize(3, this.f26935g);
        }
        if ((this.f26932d & 8) != 0) {
            iComputeStringSize += k0.n(4, g());
        }
        if ((this.f26932d & 16) != 0) {
            iComputeStringSize += k0.b(5, this.f26937i);
        }
        if ((this.f26932d & 32) != 0) {
            iComputeStringSize += k0.b(6, this.f26938m);
        }
        int serializedSize = iComputeStringSize + this.unknownFields.getSerializedSize();
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.r8
    public final wa getUnknownFields() {
        return this.unknownFields;
    }

    public String h() {
        Object obj = this.f26935g;
        if (obj instanceof String) {
            return (String) obj;
        }
        y yVar = (y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.f26935g = strS;
        }
        return strS;
    }

    @Override // com.google.protobuf.c
    public int hashCode() {
        int i16 = this.memoizedHashCode;
        if (i16 != 0) {
            return i16;
        }
        int iHashCode = p3.f27020w.hashCode() + com.tencent.mm.plugin.appbrand.jsapi.share.i1.CTRL_INDEX;
        if ((this.f26932d & 1) != 0) {
            iHashCode = (((iHashCode * 37) + 1) * 53) + getName().hashCode();
        }
        if ((this.f26932d & 2) != 0) {
            iHashCode = (((iHashCode * 37) + 2) * 53) + f().hashCode();
        }
        if ((this.f26932d & 4) != 0) {
            iHashCode = (((iHashCode * 37) + 3) * 53) + h().hashCode();
        }
        if (i()) {
            iHashCode = (((iHashCode * 37) + 4) * 53) + g().hashCode();
        }
        if ((this.f26932d & 16) != 0) {
            iHashCode = (((iHashCode * 37) + 5) * 53) + w6.a(this.f26937i);
        }
        if ((this.f26932d & 32) != 0) {
            iHashCode = (((iHashCode * 37) + 6) * 53) + w6.a(this.f26938m);
        }
        int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    public boolean i() {
        return (this.f26932d & 8) != 0;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = p3.f27021x;
        j6Var.c(m2.class, l2.class);
        return j6Var;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.p8
    public final boolean isInitialized() {
        byte b16 = this.f26939n;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        if (!i() || g().isInitialized()) {
            this.f26939n = (byte) 1;
            return true;
        }
        this.f26939n = (byte) 0;
        return false;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    /* renamed from: j */
    public l2 toBuilder() {
        if (this == f26930o) {
            return new l2(null);
        }
        l2 l2Var = new l2(null);
        l2Var.e(this);
        return l2Var;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public j8 newBuilderForType() {
        return f26930o.toBuilder();
    }

    @Override // com.google.protobuf.l6
    public Object newInstance(k6 k6Var) {
        return new m2();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(k0 k0Var) {
        if ((this.f26932d & 1) != 0) {
            l6.writeString(k0Var, 1, this.f26933e);
        }
        if ((this.f26932d & 2) != 0) {
            l6.writeString(k0Var, 2, this.f26934f);
        }
        if ((this.f26932d & 4) != 0) {
            l6.writeString(k0Var, 3, this.f26935g);
        }
        if ((this.f26932d & 8) != 0) {
            k0Var.J(4, g());
        }
        if ((this.f26932d & 16) != 0) {
            k0Var.x(5, this.f26937i);
        }
        if ((this.f26932d & 32) != 0) {
            k0Var.x(6, this.f26938m);
        }
        this.unknownFields.writeTo(k0Var);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        return f26930o;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public n8 newBuilderForType() {
        return f26930o.toBuilder();
    }

    public m2() {
        this.f26939n = (byte) -1;
        this.f26933e = "";
        this.f26934f = "";
        this.f26935g = "";
    }

    @Override // com.google.protobuf.l6
    public j8 newBuilderForType(r5 r5Var) {
        return new l2(r5Var, null);
    }
}
