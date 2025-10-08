package com.google.protobuf;

/* loaded from: classes14.dex */
public final class j1 extends l6 implements r8 {

    /* renamed from: i */
    public static final j1 f26832i = new j1();

    /* renamed from: m */
    public static final e9 f26833m = new h1();

    /* renamed from: d */
    public int f26834d;

    /* renamed from: e */
    public volatile Object f26835e;

    /* renamed from: f */
    public int f26836f;

    /* renamed from: g */
    public m1 f26837g;

    /* renamed from: h */
    public byte f26838h;

    public j1(q5 q5Var, o0 o0Var) {
        super(q5Var);
        this.f26838h = (byte) -1;
    }

    @Override // com.google.protobuf.c
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof j1)) {
            return super.equals(obj);
        }
        j1 j1Var = (j1) obj;
        int i16 = this.f26834d;
        if (((i16 & 1) != 0) != ((j1Var.f26834d & 1) != 0)) {
            return false;
        }
        if (((i16 & 1) != 0) && !getName().equals(j1Var.getName())) {
            return false;
        }
        int i17 = this.f26834d;
        if (((i17 & 2) != 0) != ((j1Var.f26834d & 2) != 0)) {
            return false;
        }
        if ((!((i17 & 2) != 0) || this.f26836f == j1Var.f26836f) && g() == j1Var.g()) {
            return (!g() || f().equals(j1Var.f())) && this.unknownFields.equals(j1Var.unknownFields);
        }
        return false;
    }

    public m1 f() {
        m1 m1Var = this.f26837g;
        return m1Var == null ? m1.f26924i : m1Var;
    }

    public boolean g() {
        return (this.f26834d & 4) != 0;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return f26832i;
    }

    public String getName() {
        Object obj = this.f26835e;
        if (obj instanceof String) {
            return (String) obj;
        }
        y yVar = (y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.f26835e = strS;
        }
        return strS;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public int getSerializedSize() {
        int i16 = this.memoizedSize;
        if (i16 != -1) {
            return i16;
        }
        int iComputeStringSize = (this.f26834d & 1) != 0 ? 0 + l6.computeStringSize(1, this.f26835e) : 0;
        if ((this.f26834d & 2) != 0) {
            iComputeStringSize += k0.k(2, this.f26836f);
        }
        if ((this.f26834d & 4) != 0) {
            iComputeStringSize += k0.n(3, f());
        }
        int serializedSize = iComputeStringSize + this.unknownFields.getSerializedSize();
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.r8
    public final wa getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    /* renamed from: h */
    public i1 toBuilder() {
        if (this == f26832i) {
            return new i1(null);
        }
        i1 i1Var = new i1(null);
        i1Var.e(this);
        return i1Var;
    }

    @Override // com.google.protobuf.c
    public int hashCode() {
        int i16 = this.memoizedHashCode;
        if (i16 != 0) {
            return i16;
        }
        int iHashCode = p3.f27016s.hashCode() + com.tencent.mm.plugin.appbrand.jsapi.share.i1.CTRL_INDEX;
        if ((this.f26834d & 1) != 0) {
            iHashCode = (((iHashCode * 37) + 1) * 53) + getName().hashCode();
        }
        if ((this.f26834d & 2) != 0) {
            iHashCode = (((iHashCode * 37) + 2) * 53) + this.f26836f;
        }
        if (g()) {
            iHashCode = (((iHashCode * 37) + 3) * 53) + f().hashCode();
        }
        int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = p3.f27017t;
        j6Var.c(j1.class, i1.class);
        return j6Var;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.p8
    public final boolean isInitialized() {
        byte b16 = this.f26838h;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        if (!g() || f().isInitialized()) {
            this.f26838h = (byte) 1;
            return true;
        }
        this.f26838h = (byte) 0;
        return false;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public j8 newBuilderForType() {
        return f26832i.toBuilder();
    }

    @Override // com.google.protobuf.l6
    public Object newInstance(k6 k6Var) {
        return new j1();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(k0 k0Var) {
        if ((this.f26834d & 1) != 0) {
            l6.writeString(k0Var, 1, this.f26835e);
        }
        if ((this.f26834d & 2) != 0) {
            k0Var.H(2, this.f26836f);
        }
        if ((this.f26834d & 4) != 0) {
            k0Var.J(3, f());
        }
        this.unknownFields.writeTo(k0Var);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        return f26832i;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public n8 newBuilderForType() {
        return f26832i.toBuilder();
    }

    public j1() {
        this.f26838h = (byte) -1;
        this.f26835e = "";
    }

    @Override // com.google.protobuf.l6
    public j8 newBuilderForType(r5 r5Var) {
        return new i1(r5Var, null);
    }
}
