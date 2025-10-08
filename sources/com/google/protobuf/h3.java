package com.google.protobuf;

/* loaded from: classes14.dex */
public final class h3 extends l6 implements r8 {

    /* renamed from: p, reason: collision with root package name */
    public static final h3 f26765p = new h3();

    /* renamed from: q, reason: collision with root package name */
    public static final e9 f26766q = new f3();

    /* renamed from: d, reason: collision with root package name */
    public int f26767d;

    /* renamed from: e, reason: collision with root package name */
    public t6 f26768e;

    /* renamed from: f, reason: collision with root package name */
    public int f26769f;

    /* renamed from: g, reason: collision with root package name */
    public t6 f26770g;

    /* renamed from: h, reason: collision with root package name */
    public int f26771h;

    /* renamed from: i, reason: collision with root package name */
    public volatile Object f26772i;

    /* renamed from: m, reason: collision with root package name */
    public volatile Object f26773m;

    /* renamed from: n, reason: collision with root package name */
    public g7 f26774n;

    /* renamed from: o, reason: collision with root package name */
    public byte f26775o;

    public h3(q5 q5Var, o0 o0Var) {
        super(q5Var);
        this.f26769f = -1;
        this.f26771h = -1;
        this.f26775o = (byte) -1;
    }

    @Override // com.google.protobuf.c
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h3)) {
            return super.equals(obj);
        }
        h3 h3Var = (h3) obj;
        if (!((m6) this.f26768e).equals(h3Var.f26768e)) {
            return false;
        }
        if (!((m6) this.f26770g).equals(h3Var.f26770g)) {
            return false;
        }
        int i16 = this.f26767d;
        if (((i16 & 1) != 0) != ((h3Var.f26767d & 1) != 0)) {
            return false;
        }
        if (((i16 & 1) != 0) && !f().equals(h3Var.f())) {
            return false;
        }
        int i17 = this.f26767d;
        if (((i17 & 2) != 0) != ((h3Var.f26767d & 2) != 0)) {
            return false;
        }
        return (!((i17 & 2) != 0) || g().equals(h3Var.g())) && this.f26774n.equals(h3Var.f26774n) && this.unknownFields.equals(h3Var.unknownFields);
    }

    public String f() {
        Object obj = this.f26772i;
        if (obj instanceof String) {
            return (String) obj;
        }
        y yVar = (y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.f26772i = strS;
        }
        return strS;
    }

    public String g() {
        Object obj = this.f26773m;
        if (obj instanceof String) {
            return (String) obj;
        }
        y yVar = (y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.f26773m = strS;
        }
        return strS;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return f26765p;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public int getSerializedSize() {
        t6 t6Var;
        t6 t6Var2;
        int i16 = this.memoizedSize;
        if (i16 != -1) {
            return i16;
        }
        int i17 = 0;
        int iL = 0;
        while (true) {
            t6Var = this.f26768e;
            if (i17 >= ((m6) t6Var).f26945f) {
                break;
            }
            iL += k0.l(((m6) t6Var).h(i17));
            i17++;
        }
        int iL2 = 0 + iL;
        if (!t6Var.isEmpty()) {
            iL2 = iL2 + 1 + k0.l(iL);
        }
        this.f26769f = iL;
        int i18 = 0;
        int iL3 = 0;
        while (true) {
            t6Var2 = this.f26770g;
            if (i18 >= ((m6) t6Var2).f26945f) {
                break;
            }
            iL3 += k0.l(((m6) t6Var2).h(i18));
            i18++;
        }
        int iComputeStringSize = iL2 + iL3;
        if (!t6Var2.isEmpty()) {
            iComputeStringSize = iComputeStringSize + 1 + k0.l(iL3);
        }
        this.f26771h = iL3;
        if ((this.f26767d & 1) != 0) {
            iComputeStringSize += l6.computeStringSize(3, this.f26772i);
        }
        if ((this.f26767d & 2) != 0) {
            iComputeStringSize += l6.computeStringSize(4, this.f26773m);
        }
        int iComputeStringSizeNoTag = 0;
        for (int i19 = 0; i19 < this.f26774n.size(); i19++) {
            iComputeStringSizeNoTag += l6.computeStringSizeNoTag(this.f26774n.getRaw(i19));
        }
        int size = iComputeStringSize + iComputeStringSizeNoTag + (this.f26774n.size() * 1) + this.unknownFields.getSerializedSize();
        this.memoizedSize = size;
        return size;
    }

    @Override // com.google.protobuf.r8
    public final wa getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public g3 toBuilder() {
        if (this == f26765p) {
            return new g3(null);
        }
        g3 g3Var = new g3(null);
        g3Var.e(this);
        return g3Var;
    }

    @Override // com.google.protobuf.c
    public int hashCode() {
        int i16 = this.memoizedHashCode;
        if (i16 != 0) {
            return i16;
        }
        int iHashCode = p3.U.hashCode() + com.tencent.mm.plugin.appbrand.jsapi.share.i1.CTRL_INDEX;
        t6 t6Var = this.f26768e;
        if (((m6) t6Var).f26945f > 0) {
            iHashCode = (((iHashCode * 37) + 1) * 53) + ((m6) t6Var).hashCode();
        }
        t6 t6Var2 = this.f26770g;
        if (((m6) t6Var2).f26945f > 0) {
            iHashCode = (((iHashCode * 37) + 2) * 53) + ((m6) t6Var2).hashCode();
        }
        if ((this.f26767d & 1) != 0) {
            iHashCode = (((iHashCode * 37) + 3) * 53) + f().hashCode();
        }
        if ((this.f26767d & 2) != 0) {
            iHashCode = (((iHashCode * 37) + 4) * 53) + g().hashCode();
        }
        if (this.f26774n.size() > 0) {
            iHashCode = (((iHashCode * 37) + 6) * 53) + this.f26774n.hashCode();
        }
        int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = p3.V;
        j6Var.c(h3.class, g3.class);
        return j6Var;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.p8
    public final boolean isInitialized() {
        byte b16 = this.f26775o;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        this.f26775o = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public j8 newBuilderForType() {
        return f26765p.toBuilder();
    }

    @Override // com.google.protobuf.l6
    public Object newInstance(k6 k6Var) {
        return new h3();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(k0 k0Var) {
        getSerializedSize();
        if (((m6) this.f26768e).f26945f > 0) {
            k0Var.S(10);
            k0Var.S(this.f26769f);
        }
        int i16 = 0;
        while (true) {
            t6 t6Var = this.f26768e;
            if (i16 >= ((m6) t6Var).f26945f) {
                break;
            }
            k0Var.I(((m6) t6Var).h(i16));
            i16++;
        }
        if (((m6) this.f26770g).f26945f > 0) {
            k0Var.S(18);
            k0Var.S(this.f26771h);
        }
        int i17 = 0;
        while (true) {
            t6 t6Var2 = this.f26770g;
            if (i17 >= ((m6) t6Var2).f26945f) {
                break;
            }
            k0Var.I(((m6) t6Var2).h(i17));
            i17++;
        }
        if ((this.f26767d & 1) != 0) {
            l6.writeString(k0Var, 3, this.f26772i);
        }
        if ((this.f26767d & 2) != 0) {
            l6.writeString(k0Var, 4, this.f26773m);
        }
        for (int i18 = 0; i18 < this.f26774n.size(); i18++) {
            l6.writeString(k0Var, 6, this.f26774n.getRaw(i18));
        }
        this.unknownFields.writeTo(k0Var);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        return f26765p;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public n8 newBuilderForType() {
        return f26765p.toBuilder();
    }

    @Override // com.google.protobuf.l6
    public j8 newBuilderForType(r5 r5Var) {
        return new g3(r5Var, null);
    }

    public h3() {
        this.f26769f = -1;
        this.f26771h = -1;
        this.f26775o = (byte) -1;
        this.f26768e = l6.emptyIntList();
        this.f26770g = l6.emptyIntList();
        this.f26772i = "";
        this.f26773m = "";
        this.f26774n = f7.f26702f;
    }
}
