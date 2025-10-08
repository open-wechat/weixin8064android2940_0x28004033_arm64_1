package com.google.protobuf;

/* loaded from: classes14.dex */
public final class n3 extends l6 implements r8 {

    /* renamed from: h, reason: collision with root package name */
    public static final n3 f26948h = new n3();

    /* renamed from: i, reason: collision with root package name */
    public static final e9 f26949i = new l3();

    /* renamed from: d, reason: collision with root package name */
    public int f26950d;

    /* renamed from: e, reason: collision with root package name */
    public volatile Object f26951e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f26952f;

    /* renamed from: g, reason: collision with root package name */
    public byte f26953g;

    public n3(q5 q5Var, o0 o0Var) {
        super(q5Var);
        this.f26953g = (byte) -1;
    }

    @Override // com.google.protobuf.c
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof n3)) {
            return super.equals(obj);
        }
        n3 n3Var = (n3) obj;
        if (h() != n3Var.h()) {
            return false;
        }
        if ((!h() || f().equals(n3Var.f())) && g() == n3Var.g()) {
            return (!g() || this.f26952f == n3Var.f26952f) && this.unknownFields.equals(n3Var.unknownFields);
        }
        return false;
    }

    public String f() {
        Object obj = this.f26951e;
        if (obj instanceof String) {
            return (String) obj;
        }
        y yVar = (y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.f26951e = strS;
        }
        return strS;
    }

    public boolean g() {
        return (this.f26950d & 2) != 0;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return f26948h;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public int getSerializedSize() {
        int i16 = this.memoizedSize;
        if (i16 != -1) {
            return i16;
        }
        int iComputeStringSize = (this.f26950d & 1) != 0 ? 0 + l6.computeStringSize(1, this.f26951e) : 0;
        if ((this.f26950d & 2) != 0) {
            iComputeStringSize += k0.b(2, this.f26952f);
        }
        int serializedSize = iComputeStringSize + this.unknownFields.getSerializedSize();
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.r8
    public final wa getUnknownFields() {
        return this.unknownFields;
    }

    public boolean h() {
        return (this.f26950d & 1) != 0;
    }

    @Override // com.google.protobuf.c
    public int hashCode() {
        int i16 = this.memoizedHashCode;
        if (i16 != 0) {
            return i16;
        }
        int iHashCode = com.tencent.mm.plugin.appbrand.jsapi.share.i1.CTRL_INDEX + p3.Q.hashCode();
        if (h()) {
            iHashCode = (((iHashCode * 37) + 1) * 53) + f().hashCode();
        }
        if (g()) {
            iHashCode = (((iHashCode * 37) + 2) * 53) + w6.a(this.f26952f);
        }
        int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public m3 toBuilder() {
        if (this == f26948h) {
            return new m3(null);
        }
        m3 m3Var = new m3(null);
        m3Var.e(this);
        return m3Var;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = p3.R;
        j6Var.c(n3.class, m3.class);
        return j6Var;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.p8
    public final boolean isInitialized() {
        byte b16 = this.f26953g;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        if (!h()) {
            this.f26953g = (byte) 0;
            return false;
        }
        if (g()) {
            this.f26953g = (byte) 1;
            return true;
        }
        this.f26953g = (byte) 0;
        return false;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public j8 newBuilderForType() {
        return f26948h.toBuilder();
    }

    @Override // com.google.protobuf.l6
    public Object newInstance(k6 k6Var) {
        return new n3();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(k0 k0Var) {
        if ((this.f26950d & 1) != 0) {
            l6.writeString(k0Var, 1, this.f26951e);
        }
        if ((this.f26950d & 2) != 0) {
            k0Var.x(2, this.f26952f);
        }
        this.unknownFields.writeTo(k0Var);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        return f26948h;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public n8 newBuilderForType() {
        return f26948h.toBuilder();
    }

    public n3() {
        this.f26953g = (byte) -1;
        this.f26951e = "";
    }

    @Override // com.google.protobuf.l6
    public j8 newBuilderForType(r5 r5Var) {
        return new m3(r5Var, null);
    }
}
