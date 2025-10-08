package com.google.protobuf;

import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class g2 extends u5 {
    public static final g2 E = new g2();
    public static final e9 F = new d2();
    public volatile Object A;
    public volatile Object B;
    public List C;
    public byte D;

    /* renamed from: e */
    public int f26718e;

    /* renamed from: f */
    public volatile Object f26719f;

    /* renamed from: g */
    public volatile Object f26720g;

    /* renamed from: h */
    public boolean f26721h;

    /* renamed from: i */
    public boolean f26722i;

    /* renamed from: m */
    public boolean f26723m;

    /* renamed from: n */
    public int f26724n;

    /* renamed from: o */
    public volatile Object f26725o;

    /* renamed from: p */
    public boolean f26726p;

    /* renamed from: q */
    public boolean f26727q;

    /* renamed from: r */
    public boolean f26728r;

    /* renamed from: s */
    public boolean f26729s;

    /* renamed from: t */
    public boolean f26730t;

    /* renamed from: u */
    public boolean f26731u;

    /* renamed from: v */
    public volatile Object f26732v;

    /* renamed from: w */
    public volatile Object f26733w;

    /* renamed from: x */
    public volatile Object f26734x;

    /* renamed from: y */
    public volatile Object f26735y;

    /* renamed from: z */
    public volatile Object f26736z;

    public g2(s5 s5Var, o0 o0Var) {
        super(s5Var);
        this.D = (byte) -1;
    }

    @Override // com.google.protobuf.c
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g2)) {
            return super.equals(obj);
        }
        g2 g2Var = (g2) obj;
        int i16 = this.f26718e;
        if (((i16 & 1) != 0) != ((g2Var.f26718e & 1) != 0)) {
            return false;
        }
        if (((i16 & 1) != 0) && !n().equals(g2Var.n())) {
            return false;
        }
        int i17 = this.f26718e;
        if (((i17 & 2) != 0) != ((g2Var.f26718e & 2) != 0)) {
            return false;
        }
        if (((i17 & 2) != 0) && !m().equals(g2Var.m())) {
            return false;
        }
        int i18 = this.f26718e;
        boolean z16 = (i18 & 4) != 0;
        int i19 = g2Var.f26718e;
        if (z16 != ((i19 & 4) != 0)) {
            return false;
        }
        if (((i18 & 4) != 0) && this.f26721h != g2Var.f26721h) {
            return false;
        }
        if (((i18 & 8) != 0) != ((i19 & 8) != 0)) {
            return false;
        }
        if (((i18 & 8) != 0) && this.f26722i != g2Var.f26722i) {
            return false;
        }
        if (((i18 & 16) != 0) != ((i19 & 16) != 0)) {
            return false;
        }
        if (((i18 & 16) != 0) && this.f26723m != g2Var.f26723m) {
            return false;
        }
        if (((i18 & 32) != 0) != ((i19 & 32) != 0)) {
            return false;
        }
        if (((i18 & 32) != 0) && this.f26724n != g2Var.f26724n) {
            return false;
        }
        if (((i18 & 64) != 0) != ((i19 & 64) != 0)) {
            return false;
        }
        if (((i18 & 64) != 0) && !l().equals(g2Var.l())) {
            return false;
        }
        int i26 = this.f26718e;
        boolean z17 = (i26 & 128) != 0;
        int i27 = g2Var.f26718e;
        if (z17 != ((i27 & 128) != 0)) {
            return false;
        }
        if (((i26 & 128) != 0) && this.f26726p != g2Var.f26726p) {
            return false;
        }
        if (((i26 & 256) != 0) != ((i27 & 256) != 0)) {
            return false;
        }
        if (((i26 & 256) != 0) && this.f26727q != g2Var.f26727q) {
            return false;
        }
        if (((i26 & 512) != 0) != ((i27 & 512) != 0)) {
            return false;
        }
        if (((i26 & 512) != 0) && this.f26728r != g2Var.f26728r) {
            return false;
        }
        if (((i26 & 1024) != 0) != ((i27 & 1024) != 0)) {
            return false;
        }
        if (((i26 & 1024) != 0) && this.f26729s != g2Var.f26729s) {
            return false;
        }
        if (((i26 & 2048) != 0) != ((i27 & 2048) != 0)) {
            return false;
        }
        if (((i26 & 2048) != 0) && this.f26730t != g2Var.f26730t) {
            return false;
        }
        if (((i26 & 4096) != 0) != ((i27 & 4096) != 0)) {
            return false;
        }
        if (((i26 & 4096) != 0) && this.f26731u != g2Var.f26731u) {
            return false;
        }
        if (((i26 & 8192) != 0) != ((i27 & 8192) != 0)) {
            return false;
        }
        if (((i26 & 8192) != 0) && !o().equals(g2Var.o())) {
            return false;
        }
        int i28 = this.f26718e;
        if (((i28 & 16384) != 0) != ((g2Var.f26718e & 16384) != 0)) {
            return false;
        }
        if ((((i28 & 16384) != 0) && !k().equals(g2Var.k())) || y() != g2Var.y()) {
            return false;
        }
        if ((y() && !t().equals(g2Var.t())) || u() != g2Var.u()) {
            return false;
        }
        if ((u() && !p().equals(g2Var.p())) || w() != g2Var.w()) {
            return false;
        }
        if ((w() && !r().equals(g2Var.r())) || v() != g2Var.v()) {
            return false;
        }
        if ((!v() || q().equals(g2Var.q())) && x() == g2Var.x()) {
            return (!x() || s().equals(g2Var.s())) && this.C.equals(g2Var.C) && this.unknownFields.equals(g2Var.unknownFields) && h().equals(g2Var.h());
        }
        return false;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return E;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public int getSerializedSize() {
        int i16 = this.memoizedSize;
        if (i16 != -1) {
            return i16;
        }
        int iComputeStringSize = (this.f26718e & 1) != 0 ? l6.computeStringSize(1, this.f26719f) + 0 : 0;
        if ((this.f26718e & 2) != 0) {
            iComputeStringSize += l6.computeStringSize(8, this.f26720g);
        }
        if ((this.f26718e & 32) != 0) {
            iComputeStringSize += k0.f(9, this.f26724n);
        }
        if ((this.f26718e & 4) != 0) {
            iComputeStringSize += k0.b(10, this.f26721h);
        }
        if ((this.f26718e & 64) != 0) {
            iComputeStringSize += l6.computeStringSize(11, this.f26725o);
        }
        if ((this.f26718e & 128) != 0) {
            iComputeStringSize += k0.b(16, this.f26726p);
        }
        if ((this.f26718e & 256) != 0) {
            iComputeStringSize += k0.b(17, this.f26727q);
        }
        if ((this.f26718e & 512) != 0) {
            iComputeStringSize += k0.b(18, this.f26728r);
        }
        if ((this.f26718e & 8) != 0) {
            iComputeStringSize += k0.b(20, this.f26722i);
        }
        if ((this.f26718e & 2048) != 0) {
            iComputeStringSize += k0.b(23, this.f26730t);
        }
        if ((this.f26718e & 16) != 0) {
            iComputeStringSize += k0.b(27, this.f26723m);
        }
        if ((this.f26718e & 4096) != 0) {
            iComputeStringSize += k0.b(31, this.f26731u);
        }
        if ((this.f26718e & 8192) != 0) {
            iComputeStringSize += l6.computeStringSize(36, this.f26732v);
        }
        if ((this.f26718e & 16384) != 0) {
            iComputeStringSize += l6.computeStringSize(37, this.f26733w);
        }
        if ((this.f26718e & 32768) != 0) {
            iComputeStringSize += l6.computeStringSize(39, this.f26734x);
        }
        if ((this.f26718e & 65536) != 0) {
            iComputeStringSize += l6.computeStringSize(40, this.f26735y);
        }
        if ((this.f26718e & 131072) != 0) {
            iComputeStringSize += l6.computeStringSize(41, this.f26736z);
        }
        if ((this.f26718e & 1024) != 0) {
            iComputeStringSize += k0.b(42, this.f26729s);
        }
        if ((this.f26718e & 262144) != 0) {
            iComputeStringSize += l6.computeStringSize(44, this.A);
        }
        if ((this.f26718e & 524288) != 0) {
            iComputeStringSize += l6.computeStringSize(45, this.B);
        }
        for (int i17 = 0; i17 < this.C.size(); i17++) {
            iComputeStringSize += k0.n(999, (o8) this.C.get(i17));
        }
        int iG = iComputeStringSize + g() + this.unknownFields.getSerializedSize();
        this.memoizedSize = iG;
        return iG;
    }

    @Override // com.google.protobuf.r8
    public final wa getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.google.protobuf.c
    public int hashCode() {
        int i16 = this.memoizedHashCode;
        if (i16 != 0) {
            return i16;
        }
        int iHashCode = p3.f27022y.hashCode() + com.tencent.mm.plugin.appbrand.jsapi.share.i1.CTRL_INDEX;
        if ((this.f26718e & 1) != 0) {
            iHashCode = (((iHashCode * 37) + 1) * 53) + n().hashCode();
        }
        if ((this.f26718e & 2) != 0) {
            iHashCode = (((iHashCode * 37) + 8) * 53) + m().hashCode();
        }
        if ((this.f26718e & 4) != 0) {
            iHashCode = (((iHashCode * 37) + 10) * 53) + w6.a(this.f26721h);
        }
        if ((this.f26718e & 8) != 0) {
            iHashCode = (((iHashCode * 37) + 20) * 53) + w6.a(this.f26722i);
        }
        if ((this.f26718e & 16) != 0) {
            iHashCode = (((iHashCode * 37) + 27) * 53) + w6.a(this.f26723m);
        }
        int i17 = this.f26718e;
        if ((i17 & 32) != 0) {
            iHashCode = (((iHashCode * 37) + 9) * 53) + this.f26724n;
        }
        if ((i17 & 64) != 0) {
            iHashCode = (((iHashCode * 37) + 11) * 53) + l().hashCode();
        }
        if ((this.f26718e & 128) != 0) {
            iHashCode = (((iHashCode * 37) + 16) * 53) + w6.a(this.f26726p);
        }
        if ((this.f26718e & 256) != 0) {
            iHashCode = (((iHashCode * 37) + 17) * 53) + w6.a(this.f26727q);
        }
        if ((this.f26718e & 512) != 0) {
            iHashCode = (((iHashCode * 37) + 18) * 53) + w6.a(this.f26728r);
        }
        if ((this.f26718e & 1024) != 0) {
            iHashCode = (((iHashCode * 37) + 42) * 53) + w6.a(this.f26729s);
        }
        if ((this.f26718e & 2048) != 0) {
            iHashCode = (((iHashCode * 37) + 23) * 53) + w6.a(this.f26730t);
        }
        if ((this.f26718e & 4096) != 0) {
            iHashCode = (((iHashCode * 37) + 31) * 53) + w6.a(this.f26731u);
        }
        if ((this.f26718e & 8192) != 0) {
            iHashCode = (((iHashCode * 37) + 36) * 53) + o().hashCode();
        }
        if ((this.f26718e & 16384) != 0) {
            iHashCode = (((iHashCode * 37) + 37) * 53) + k().hashCode();
        }
        if (y()) {
            iHashCode = (((iHashCode * 37) + 39) * 53) + t().hashCode();
        }
        if (u()) {
            iHashCode = (((iHashCode * 37) + 40) * 53) + p().hashCode();
        }
        if (w()) {
            iHashCode = (((iHashCode * 37) + 41) * 53) + r().hashCode();
        }
        if (v()) {
            iHashCode = (((iHashCode * 37) + 44) * 53) + q().hashCode();
        }
        if (x()) {
            iHashCode = (((iHashCode * 37) + 45) * 53) + s().hashCode();
        }
        if (this.C.size() > 0) {
            iHashCode = (((iHashCode * 37) + 999) * 53) + this.C.hashCode();
        }
        int iHashFields = (c.hashFields(iHashCode, h()) * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashFields;
        return iHashFields;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = p3.f27023z;
        j6Var.c(g2.class, e2.class);
        return j6Var;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.p8
    public final boolean isInitialized() {
        byte b16 = this.D;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        for (int i16 = 0; i16 < this.C.size(); i16++) {
            if (!((o3) this.C.get(i16)).isInitialized()) {
                this.D = (byte) 0;
                return false;
            }
        }
        if (f()) {
            this.D = (byte) 1;
            return true;
        }
        this.D = (byte) 0;
        return false;
    }

    public String k() {
        Object obj = this.f26733w;
        if (obj instanceof String) {
            return (String) obj;
        }
        y yVar = (y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.f26733w = strS;
        }
        return strS;
    }

    public String l() {
        Object obj = this.f26725o;
        if (obj instanceof String) {
            return (String) obj;
        }
        y yVar = (y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.f26725o = strS;
        }
        return strS;
    }

    public String m() {
        Object obj = this.f26720g;
        if (obj instanceof String) {
            return (String) obj;
        }
        y yVar = (y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.f26720g = strS;
        }
        return strS;
    }

    public String n() {
        Object obj = this.f26719f;
        if (obj instanceof String) {
            return (String) obj;
        }
        y yVar = (y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.f26719f = strS;
        }
        return strS;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public j8 newBuilderForType() {
        return E.toBuilder();
    }

    @Override // com.google.protobuf.l6
    public Object newInstance(k6 k6Var) {
        return new g2();
    }

    public String o() {
        Object obj = this.f26732v;
        if (obj instanceof String) {
            return (String) obj;
        }
        y yVar = (y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.f26732v = strS;
        }
        return strS;
    }

    public String p() {
        Object obj = this.f26735y;
        if (obj instanceof String) {
            return (String) obj;
        }
        y yVar = (y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.f26735y = strS;
        }
        return strS;
    }

    public String q() {
        Object obj = this.A;
        if (obj instanceof String) {
            return (String) obj;
        }
        y yVar = (y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.A = strS;
        }
        return strS;
    }

    public String r() {
        Object obj = this.f26736z;
        if (obj instanceof String) {
            return (String) obj;
        }
        y yVar = (y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.f26736z = strS;
        }
        return strS;
    }

    public String s() {
        Object obj = this.B;
        if (obj instanceof String) {
            return (String) obj;
        }
        y yVar = (y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.B = strS;
        }
        return strS;
    }

    public String t() {
        Object obj = this.f26734x;
        if (obj instanceof String) {
            return (String) obj;
        }
        y yVar = (y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.f26734x = strS;
        }
        return strS;
    }

    public boolean u() {
        return (this.f26718e & 65536) != 0;
    }

    public boolean v() {
        return (this.f26718e & 262144) != 0;
    }

    public boolean w() {
        return (this.f26718e & 131072) != 0;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(k0 k0Var) {
        t5 t5VarI = i();
        if ((this.f26718e & 1) != 0) {
            l6.writeString(k0Var, 1, this.f26719f);
        }
        if ((this.f26718e & 2) != 0) {
            l6.writeString(k0Var, 8, this.f26720g);
        }
        if ((this.f26718e & 32) != 0) {
            k0Var.H(9, this.f26724n);
        }
        if ((this.f26718e & 4) != 0) {
            k0Var.x(10, this.f26721h);
        }
        if ((this.f26718e & 64) != 0) {
            l6.writeString(k0Var, 11, this.f26725o);
        }
        if ((this.f26718e & 128) != 0) {
            k0Var.x(16, this.f26726p);
        }
        if ((this.f26718e & 256) != 0) {
            k0Var.x(17, this.f26727q);
        }
        if ((this.f26718e & 512) != 0) {
            k0Var.x(18, this.f26728r);
        }
        if ((this.f26718e & 8) != 0) {
            k0Var.x(20, this.f26722i);
        }
        if ((this.f26718e & 2048) != 0) {
            k0Var.x(23, this.f26730t);
        }
        if ((this.f26718e & 16) != 0) {
            k0Var.x(27, this.f26723m);
        }
        if ((this.f26718e & 4096) != 0) {
            k0Var.x(31, this.f26731u);
        }
        if ((this.f26718e & 8192) != 0) {
            l6.writeString(k0Var, 36, this.f26732v);
        }
        if ((this.f26718e & 16384) != 0) {
            l6.writeString(k0Var, 37, this.f26733w);
        }
        if ((this.f26718e & 32768) != 0) {
            l6.writeString(k0Var, 39, this.f26734x);
        }
        if ((this.f26718e & 65536) != 0) {
            l6.writeString(k0Var, 40, this.f26735y);
        }
        if ((this.f26718e & 131072) != 0) {
            l6.writeString(k0Var, 41, this.f26736z);
        }
        if ((this.f26718e & 1024) != 0) {
            k0Var.x(42, this.f26729s);
        }
        if ((this.f26718e & 262144) != 0) {
            l6.writeString(k0Var, 44, this.A);
        }
        if ((this.f26718e & 524288) != 0) {
            l6.writeString(k0Var, 45, this.B);
        }
        for (int i16 = 0; i16 < this.C.size(); i16++) {
            k0Var.J(999, (o8) this.C.get(i16));
        }
        t5VarI.a(536870912, k0Var);
        this.unknownFields.writeTo(k0Var);
    }

    public boolean x() {
        return (this.f26718e & 524288) != 0;
    }

    public boolean y() {
        return (this.f26718e & 32768) != 0;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    /* renamed from: z */
    public e2 toBuilder() {
        if (this == E) {
            return new e2(null);
        }
        e2 e2Var = new e2(null);
        e2Var.l(this);
        return e2Var;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        return E;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public n8 newBuilderForType() {
        return E.toBuilder();
    }

    public g2() {
        this.D = (byte) -1;
        this.f26719f = "";
        this.f26720g = "";
        this.f26724n = 1;
        this.f26725o = "";
        this.f26731u = true;
        this.f26732v = "";
        this.f26733w = "";
        this.f26734x = "";
        this.f26735y = "";
        this.f26736z = "";
        this.A = "";
        this.B = "";
        this.C = Collections.emptyList();
    }

    @Override // com.google.protobuf.l6
    public j8 newBuilderForType(r5 r5Var) {
        return new e2(r5Var, null);
    }
}
