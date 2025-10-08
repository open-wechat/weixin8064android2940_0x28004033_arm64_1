package com.google.protobuf;

/* loaded from: classes14.dex */
public final class t2 extends l6 implements r8 {

    /* renamed from: h, reason: collision with root package name */
    public static final t2 f27150h = new t2();

    /* renamed from: i, reason: collision with root package name */
    public static final e9 f27151i = new r2();

    /* renamed from: d, reason: collision with root package name */
    public int f27152d;

    /* renamed from: e, reason: collision with root package name */
    public volatile Object f27153e;

    /* renamed from: f, reason: collision with root package name */
    public w2 f27154f;

    /* renamed from: g, reason: collision with root package name */
    public byte f27155g;

    public t2(q5 q5Var, o0 o0Var) {
        super(q5Var);
        this.f27155g = (byte) -1;
    }

    @Override // com.google.protobuf.c
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof t2)) {
            return super.equals(obj);
        }
        t2 t2Var = (t2) obj;
        int i16 = this.f27152d;
        if (((i16 & 1) != 0) != ((t2Var.f27152d & 1) != 0)) {
            return false;
        }
        if ((!((i16 & 1) != 0) || getName().equals(t2Var.getName())) && g() == t2Var.g()) {
            return (!g() || f().equals(t2Var.f())) && this.unknownFields.equals(t2Var.unknownFields);
        }
        return false;
    }

    public w2 f() {
        w2 w2Var = this.f27154f;
        return w2Var == null ? w2.f27258g : w2Var;
    }

    public boolean g() {
        return (this.f27152d & 2) != 0;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return f27150h;
    }

    public String getName() {
        Object obj = this.f27153e;
        if (obj instanceof String) {
            return (String) obj;
        }
        y yVar = (y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.f27153e = strS;
        }
        return strS;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public int getSerializedSize() {
        int i16 = this.memoizedSize;
        if (i16 != -1) {
            return i16;
        }
        int iComputeStringSize = (this.f27152d & 1) != 0 ? 0 + l6.computeStringSize(1, this.f27153e) : 0;
        if ((this.f27152d & 2) != 0) {
            iComputeStringSize += k0.n(2, f());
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
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public s2 toBuilder() {
        if (this == f27150h) {
            return new s2(null);
        }
        s2 s2Var = new s2(null);
        s2Var.e(this);
        return s2Var;
    }

    @Override // com.google.protobuf.c
    public int hashCode() {
        int i16 = this.memoizedHashCode;
        if (i16 != 0) {
            return i16;
        }
        int iHashCode = p3.f27010m.hashCode() + com.tencent.mm.plugin.appbrand.jsapi.share.i1.CTRL_INDEX;
        if ((this.f27152d & 1) != 0) {
            iHashCode = (((iHashCode * 37) + 1) * 53) + getName().hashCode();
        }
        if (g()) {
            iHashCode = (((iHashCode * 37) + 2) * 53) + f().hashCode();
        }
        int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = p3.f27011n;
        j6Var.c(t2.class, s2.class);
        return j6Var;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.p8
    public final boolean isInitialized() {
        byte b16 = this.f27155g;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        if (!g() || f().isInitialized()) {
            this.f27155g = (byte) 1;
            return true;
        }
        this.f27155g = (byte) 0;
        return false;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public j8 newBuilderForType() {
        return f27150h.toBuilder();
    }

    @Override // com.google.protobuf.l6
    public Object newInstance(k6 k6Var) {
        return new t2();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(k0 k0Var) {
        if ((this.f27152d & 1) != 0) {
            l6.writeString(k0Var, 1, this.f27153e);
        }
        if ((this.f27152d & 2) != 0) {
            k0Var.J(2, f());
        }
        this.unknownFields.writeTo(k0Var);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        return f27150h;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public n8 newBuilderForType() {
        return f27150h.toBuilder();
    }

    public t2() {
        this.f27155g = (byte) -1;
        this.f27153e = "";
    }

    @Override // com.google.protobuf.l6
    public j8 newBuilderForType(r5 r5Var) {
        return new s2(r5Var, null);
    }
}
