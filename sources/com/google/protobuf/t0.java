package com.google.protobuf;

/* loaded from: classes14.dex */
public final class t0 extends l6 implements r8 {

    /* renamed from: i, reason: collision with root package name */
    public static final t0 f27123i = new t0();

    /* renamed from: m, reason: collision with root package name */
    public static final e9 f27124m = new r0();

    /* renamed from: d, reason: collision with root package name */
    public int f27125d;

    /* renamed from: e, reason: collision with root package name */
    public int f27126e;

    /* renamed from: f, reason: collision with root package name */
    public int f27127f;

    /* renamed from: g, reason: collision with root package name */
    public p1 f27128g;

    /* renamed from: h, reason: collision with root package name */
    public byte f27129h;

    public t0(q5 q5Var, o0 o0Var) {
        super(q5Var);
        this.f27129h = (byte) -1;
    }

    @Override // com.google.protobuf.c
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof t0)) {
            return super.equals(obj);
        }
        t0 t0Var = (t0) obj;
        int i16 = this.f27125d;
        boolean z16 = (i16 & 1) != 0;
        int i17 = t0Var.f27125d;
        if (z16 != ((i17 & 1) != 0)) {
            return false;
        }
        if (((i16 & 1) != 0) && this.f27126e != t0Var.f27126e) {
            return false;
        }
        if (((i16 & 2) != 0) != ((i17 & 2) != 0)) {
            return false;
        }
        if ((!((i16 & 2) != 0) || this.f27127f == t0Var.f27127f) && g() == t0Var.g()) {
            return (!g() || f().equals(t0Var.f())) && this.unknownFields.equals(t0Var.unknownFields);
        }
        return false;
    }

    public p1 f() {
        p1 p1Var = this.f27128g;
        return p1Var == null ? p1.f26988g : p1Var;
    }

    public boolean g() {
        return (this.f27125d & 4) != 0;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return f27123i;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public int getSerializedSize() {
        int i16 = this.memoizedSize;
        if (i16 != -1) {
            return i16;
        }
        int iK = (this.f27125d & 1) != 0 ? 0 + k0.k(1, this.f27126e) : 0;
        if ((this.f27125d & 2) != 0) {
            iK += k0.k(2, this.f27127f);
        }
        if ((this.f27125d & 4) != 0) {
            iK += k0.n(3, f());
        }
        int serializedSize = iK + this.unknownFields.getSerializedSize();
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.r8
    public final wa getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public s0 toBuilder() {
        if (this == f27123i) {
            return new s0(null);
        }
        s0 s0Var = new s0(null);
        s0Var.e(this);
        return s0Var;
    }

    @Override // com.google.protobuf.c
    public int hashCode() {
        int i16 = this.memoizedHashCode;
        if (i16 != 0) {
            return i16;
        }
        int iHashCode = p3.f27002e.hashCode() + com.tencent.mm.plugin.appbrand.jsapi.share.i1.CTRL_INDEX;
        int i17 = this.f27125d;
        if ((i17 & 1) != 0) {
            iHashCode = (((iHashCode * 37) + 1) * 53) + this.f27126e;
        }
        if ((i17 & 2) != 0) {
            iHashCode = (((iHashCode * 37) + 2) * 53) + this.f27127f;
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
        j6 j6Var = p3.f27003f;
        j6Var.c(t0.class, s0.class);
        return j6Var;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.p8
    public final boolean isInitialized() {
        byte b16 = this.f27129h;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        if (!g() || f().isInitialized()) {
            this.f27129h = (byte) 1;
            return true;
        }
        this.f27129h = (byte) 0;
        return false;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public j8 newBuilderForType() {
        return f27123i.toBuilder();
    }

    @Override // com.google.protobuf.l6
    public Object newInstance(k6 k6Var) {
        return new t0();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(k0 k0Var) {
        if ((this.f27125d & 1) != 0) {
            k0Var.H(1, this.f27126e);
        }
        if ((this.f27125d & 2) != 0) {
            k0Var.H(2, this.f27127f);
        }
        if ((this.f27125d & 4) != 0) {
            k0Var.J(3, f());
        }
        this.unknownFields.writeTo(k0Var);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        return f27123i;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public n8 newBuilderForType() {
        return f27123i.toBuilder();
    }

    public t0() {
        this.f27129h = (byte) -1;
    }

    @Override // com.google.protobuf.l6
    public j8 newBuilderForType(r5 r5Var) {
        return new s0(r5Var, null);
    }
}
