package com.google.protobuf;

/* loaded from: classes14.dex */
public final class u1 extends l6 implements r8 {

    /* renamed from: t */
    public static final u1 f27175t = new u1();

    /* renamed from: u */
    public static final e9 f27176u = new q1();

    /* renamed from: d */
    public int f27177d;

    /* renamed from: e */
    public volatile Object f27178e;

    /* renamed from: f */
    public int f27179f;

    /* renamed from: g */
    public int f27180g;

    /* renamed from: h */
    public int f27181h;

    /* renamed from: i */
    public volatile Object f27182i;

    /* renamed from: m */
    public volatile Object f27183m;

    /* renamed from: n */
    public volatile Object f27184n;

    /* renamed from: o */
    public int f27185o;

    /* renamed from: p */
    public volatile Object f27186p;

    /* renamed from: q */
    public z1 f27187q;

    /* renamed from: r */
    public boolean f27188r;

    /* renamed from: s */
    public byte f27189s;

    public u1(q5 q5Var, o0 o0Var) {
        super(q5Var);
        this.f27189s = (byte) -1;
    }

    @Override // com.google.protobuf.c
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof u1)) {
            return super.equals(obj);
        }
        u1 u1Var = (u1) obj;
        int i16 = this.f27177d;
        if (((i16 & 1) != 0) != ((u1Var.f27177d & 1) != 0)) {
            return false;
        }
        if (((i16 & 1) != 0) && !getName().equals(u1Var.getName())) {
            return false;
        }
        int i17 = this.f27177d;
        boolean z16 = (i17 & 2) != 0;
        int i18 = u1Var.f27177d;
        if (z16 != ((i18 & 2) != 0)) {
            return false;
        }
        if (((i17 & 2) != 0) && this.f27179f != u1Var.f27179f) {
            return false;
        }
        if (((i17 & 4) != 0) != ((i18 & 4) != 0)) {
            return false;
        }
        if ((((i17 & 4) != 0) && this.f27180g != u1Var.f27180g) || p() != u1Var.p()) {
            return false;
        }
        if ((p() && this.f27181h != u1Var.f27181h) || q() != u1Var.q()) {
            return false;
        }
        if ((q() && !j().equals(u1Var.j())) || l() != u1Var.l()) {
            return false;
        }
        if ((l() && !g().equals(u1Var.g())) || k() != u1Var.k()) {
            return false;
        }
        if ((k() && !f().equals(u1Var.f())) || n() != u1Var.n()) {
            return false;
        }
        if ((n() && this.f27185o != u1Var.f27185o) || m() != u1Var.m()) {
            return false;
        }
        if ((m() && !h().equals(u1Var.h())) || o() != u1Var.o()) {
            return false;
        }
        if (o() && !i().equals(u1Var.i())) {
            return false;
        }
        int i19 = this.f27177d;
        if (((i19 & 1024) != 0) != ((u1Var.f27177d & 1024) != 0)) {
            return false;
        }
        return (!((i19 & 1024) != 0) || this.f27188r == u1Var.f27188r) && this.unknownFields.equals(u1Var.unknownFields);
    }

    public String f() {
        Object obj = this.f27184n;
        if (obj instanceof String) {
            return (String) obj;
        }
        y yVar = (y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.f27184n = strS;
        }
        return strS;
    }

    public String g() {
        Object obj = this.f27183m;
        if (obj instanceof String) {
            return (String) obj;
        }
        y yVar = (y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.f27183m = strS;
        }
        return strS;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return f27175t;
    }

    public String getName() {
        Object obj = this.f27178e;
        if (obj instanceof String) {
            return (String) obj;
        }
        y yVar = (y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.f27178e = strS;
        }
        return strS;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public int getSerializedSize() {
        int i16 = this.memoizedSize;
        if (i16 != -1) {
            return i16;
        }
        int iComputeStringSize = (this.f27177d & 1) != 0 ? 0 + l6.computeStringSize(1, this.f27178e) : 0;
        if ((this.f27177d & 32) != 0) {
            iComputeStringSize += l6.computeStringSize(2, this.f27183m);
        }
        if ((this.f27177d & 2) != 0) {
            iComputeStringSize += k0.k(3, this.f27179f);
        }
        if ((this.f27177d & 4) != 0) {
            iComputeStringSize += k0.f(4, this.f27180g);
        }
        if ((this.f27177d & 8) != 0) {
            iComputeStringSize += k0.f(5, this.f27181h);
        }
        if ((this.f27177d & 16) != 0) {
            iComputeStringSize += l6.computeStringSize(6, this.f27182i);
        }
        if ((this.f27177d & 64) != 0) {
            iComputeStringSize += l6.computeStringSize(7, this.f27184n);
        }
        if ((this.f27177d & 512) != 0) {
            iComputeStringSize += k0.n(8, i());
        }
        if ((this.f27177d & 128) != 0) {
            iComputeStringSize += k0.k(9, this.f27185o);
        }
        if ((this.f27177d & 256) != 0) {
            iComputeStringSize += l6.computeStringSize(10, this.f27186p);
        }
        if ((this.f27177d & 1024) != 0) {
            iComputeStringSize += k0.b(17, this.f27188r);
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
        Object obj = this.f27186p;
        if (obj instanceof String) {
            return (String) obj;
        }
        y yVar = (y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.f27186p = strS;
        }
        return strS;
    }

    @Override // com.google.protobuf.c
    public int hashCode() {
        int i16 = this.memoizedHashCode;
        if (i16 != 0) {
            return i16;
        }
        int iHashCode = p3.f27008k.hashCode() + com.tencent.mm.plugin.appbrand.jsapi.share.i1.CTRL_INDEX;
        if ((this.f27177d & 1) != 0) {
            iHashCode = (((iHashCode * 37) + 1) * 53) + getName().hashCode();
        }
        int i17 = this.f27177d;
        if ((i17 & 2) != 0) {
            iHashCode = (((iHashCode * 37) + 3) * 53) + this.f27179f;
        }
        if ((i17 & 4) != 0) {
            iHashCode = (((iHashCode * 37) + 4) * 53) + this.f27180g;
        }
        if (p()) {
            iHashCode = (((iHashCode * 37) + 5) * 53) + this.f27181h;
        }
        if (q()) {
            iHashCode = (((iHashCode * 37) + 6) * 53) + j().hashCode();
        }
        if (l()) {
            iHashCode = (((iHashCode * 37) + 2) * 53) + g().hashCode();
        }
        if (k()) {
            iHashCode = (((iHashCode * 37) + 7) * 53) + f().hashCode();
        }
        if (n()) {
            iHashCode = (((iHashCode * 37) + 9) * 53) + this.f27185o;
        }
        if (m()) {
            iHashCode = (((iHashCode * 37) + 10) * 53) + h().hashCode();
        }
        if (o()) {
            iHashCode = (((iHashCode * 37) + 8) * 53) + i().hashCode();
        }
        if ((this.f27177d & 1024) != 0) {
            iHashCode = (((iHashCode * 37) + 17) * 53) + w6.a(this.f27188r);
        }
        int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    public z1 i() {
        z1 z1Var = this.f27187q;
        return z1Var == null ? z1.f27374q : z1Var;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = p3.f27009l;
        j6Var.c(u1.class, r1.class);
        return j6Var;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.p8
    public final boolean isInitialized() {
        byte b16 = this.f27189s;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        if (!o() || i().isInitialized()) {
            this.f27189s = (byte) 1;
            return true;
        }
        this.f27189s = (byte) 0;
        return false;
    }

    public String j() {
        Object obj = this.f27182i;
        if (obj instanceof String) {
            return (String) obj;
        }
        y yVar = (y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.f27182i = strS;
        }
        return strS;
    }

    public boolean k() {
        return (this.f27177d & 64) != 0;
    }

    public boolean l() {
        return (this.f27177d & 32) != 0;
    }

    public boolean m() {
        return (this.f27177d & 256) != 0;
    }

    public boolean n() {
        return (this.f27177d & 128) != 0;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public j8 newBuilderForType() {
        return f27175t.toBuilder();
    }

    @Override // com.google.protobuf.l6
    public Object newInstance(k6 k6Var) {
        return new u1();
    }

    public boolean o() {
        return (this.f27177d & 512) != 0;
    }

    public boolean p() {
        return (this.f27177d & 8) != 0;
    }

    public boolean q() {
        return (this.f27177d & 16) != 0;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    /* renamed from: r */
    public r1 toBuilder() {
        if (this == f27175t) {
            return new r1(null);
        }
        r1 r1Var = new r1(null);
        r1Var.e(this);
        return r1Var;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(k0 k0Var) {
        if ((this.f27177d & 1) != 0) {
            l6.writeString(k0Var, 1, this.f27178e);
        }
        if ((this.f27177d & 32) != 0) {
            l6.writeString(k0Var, 2, this.f27183m);
        }
        if ((this.f27177d & 2) != 0) {
            k0Var.H(3, this.f27179f);
        }
        if ((this.f27177d & 4) != 0) {
            k0Var.H(4, this.f27180g);
        }
        if ((this.f27177d & 8) != 0) {
            k0Var.H(5, this.f27181h);
        }
        if ((this.f27177d & 16) != 0) {
            l6.writeString(k0Var, 6, this.f27182i);
        }
        if ((this.f27177d & 64) != 0) {
            l6.writeString(k0Var, 7, this.f27184n);
        }
        if ((this.f27177d & 512) != 0) {
            k0Var.J(8, i());
        }
        if ((this.f27177d & 128) != 0) {
            k0Var.H(9, this.f27185o);
        }
        if ((this.f27177d & 256) != 0) {
            l6.writeString(k0Var, 10, this.f27186p);
        }
        if ((this.f27177d & 1024) != 0) {
            k0Var.x(17, this.f27188r);
        }
        this.unknownFields.writeTo(k0Var);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        return f27175t;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public n8 newBuilderForType() {
        return f27175t.toBuilder();
    }

    public u1() {
        this.f27189s = (byte) -1;
        this.f27178e = "";
        this.f27180g = 1;
        this.f27181h = 1;
        this.f27182i = "";
        this.f27183m = "";
        this.f27184n = "";
        this.f27186p = "";
    }

    @Override // com.google.protobuf.l6
    public j8 newBuilderForType(r5 r5Var) {
        return new r1(r5Var, null);
    }
}
