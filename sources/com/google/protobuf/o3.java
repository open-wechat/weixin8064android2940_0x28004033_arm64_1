package com.google.protobuf;

import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class o3 extends l6 implements r8 {

    /* renamed from: p, reason: collision with root package name */
    public static final o3 f26968p = new o3();

    /* renamed from: q, reason: collision with root package name */
    public static final e9 f26969q = new j3();

    /* renamed from: d, reason: collision with root package name */
    public int f26970d;

    /* renamed from: e, reason: collision with root package name */
    public List f26971e;

    /* renamed from: f, reason: collision with root package name */
    public volatile Object f26972f;

    /* renamed from: g, reason: collision with root package name */
    public long f26973g;

    /* renamed from: h, reason: collision with root package name */
    public long f26974h;

    /* renamed from: i, reason: collision with root package name */
    public double f26975i;

    /* renamed from: m, reason: collision with root package name */
    public y f26976m;

    /* renamed from: n, reason: collision with root package name */
    public volatile Object f26977n;

    /* renamed from: o, reason: collision with root package name */
    public byte f26978o;

    public o3(q5 q5Var, o0 o0Var) {
        super(q5Var);
        this.f26978o = (byte) -1;
    }

    @Override // com.google.protobuf.c
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof o3)) {
            return super.equals(obj);
        }
        o3 o3Var = (o3) obj;
        if (!this.f26971e.equals(o3Var.f26971e)) {
            return false;
        }
        int i16 = this.f26970d;
        if (((i16 & 1) != 0) != ((o3Var.f26970d & 1) != 0)) {
            return false;
        }
        if (((i16 & 1) != 0) && !g().equals(o3Var.g())) {
            return false;
        }
        int i17 = this.f26970d;
        boolean z16 = (i17 & 2) != 0;
        int i18 = o3Var.f26970d;
        if (z16 != ((i18 & 2) != 0)) {
            return false;
        }
        if (((i17 & 2) != 0) && this.f26973g != o3Var.f26973g) {
            return false;
        }
        if (((i17 & 4) != 0) != ((i18 & 4) != 0)) {
            return false;
        }
        if (((i17 & 4) != 0) && this.f26974h != o3Var.f26974h) {
            return false;
        }
        if (((i17 & 8) != 0) != ((i18 & 8) != 0)) {
            return false;
        }
        if (((i17 & 8) != 0) && Double.doubleToLongBits(this.f26975i) != Double.doubleToLongBits(o3Var.f26975i)) {
            return false;
        }
        int i19 = this.f26970d;
        if (((i19 & 16) != 0) != ((o3Var.f26970d & 16) != 0)) {
            return false;
        }
        if (((i19 & 16) != 0) && !this.f26976m.equals(o3Var.f26976m)) {
            return false;
        }
        int i26 = this.f26970d;
        if (((i26 & 32) != 0) != ((o3Var.f26970d & 32) != 0)) {
            return false;
        }
        return (!((i26 & 32) != 0) || f().equals(o3Var.f())) && this.unknownFields.equals(o3Var.unknownFields);
    }

    public String f() {
        Object obj = this.f26977n;
        if (obj instanceof String) {
            return (String) obj;
        }
        y yVar = (y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.f26977n = strS;
        }
        return strS;
    }

    public String g() {
        Object obj = this.f26972f;
        if (obj instanceof String) {
            return (String) obj;
        }
        y yVar = (y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.f26972f = strS;
        }
        return strS;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return f26968p;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public int getSerializedSize() {
        int i16 = this.memoizedSize;
        if (i16 != -1) {
            return i16;
        }
        int iComputeStringSize = 0;
        for (int i17 = 0; i17 < this.f26971e.size(); i17++) {
            iComputeStringSize += k0.n(2, (o8) this.f26971e.get(i17));
        }
        if ((this.f26970d & 1) != 0) {
            iComputeStringSize += l6.computeStringSize(3, this.f26972f);
        }
        if ((this.f26970d & 2) != 0) {
            iComputeStringSize += k0.s(4, this.f26973g);
        }
        if ((this.f26970d & 4) != 0) {
            iComputeStringSize += k0.m(5, this.f26974h);
        }
        if ((this.f26970d & 8) != 0) {
            iComputeStringSize += k0.e(6, this.f26975i);
        }
        if ((this.f26970d & 16) != 0) {
            iComputeStringSize += k0.c(7, this.f26976m);
        }
        if ((this.f26970d & 32) != 0) {
            iComputeStringSize += l6.computeStringSize(8, this.f26977n);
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
    public k3 toBuilder() {
        if (this == f26968p) {
            return new k3(null);
        }
        k3 k3Var = new k3(null);
        k3Var.f(this);
        return k3Var;
    }

    @Override // com.google.protobuf.c
    public int hashCode() {
        int i16 = this.memoizedHashCode;
        if (i16 != 0) {
            return i16;
        }
        int iHashCode = p3.O.hashCode() + com.tencent.mm.plugin.appbrand.jsapi.share.i1.CTRL_INDEX;
        if (this.f26971e.size() > 0) {
            iHashCode = (((iHashCode * 37) + 2) * 53) + this.f26971e.hashCode();
        }
        if ((this.f26970d & 1) != 0) {
            iHashCode = (((iHashCode * 37) + 3) * 53) + g().hashCode();
        }
        if ((this.f26970d & 2) != 0) {
            iHashCode = (((iHashCode * 37) + 4) * 53) + w6.b(this.f26973g);
        }
        if ((this.f26970d & 4) != 0) {
            iHashCode = (((iHashCode * 37) + 5) * 53) + w6.b(this.f26974h);
        }
        if ((this.f26970d & 8) != 0) {
            iHashCode = (((iHashCode * 37) + 6) * 53) + w6.b(Double.doubleToLongBits(this.f26975i));
        }
        if ((this.f26970d & 16) != 0) {
            iHashCode = (((iHashCode * 37) + 7) * 53) + this.f26976m.hashCode();
        }
        if ((this.f26970d & 32) != 0) {
            iHashCode = (((iHashCode * 37) + 8) * 53) + f().hashCode();
        }
        int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = p3.P;
        j6Var.c(o3.class, k3.class);
        return j6Var;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.p8
    public final boolean isInitialized() {
        byte b16 = this.f26978o;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        for (int i16 = 0; i16 < this.f26971e.size(); i16++) {
            if (!((n3) this.f26971e.get(i16)).isInitialized()) {
                this.f26978o = (byte) 0;
                return false;
            }
        }
        this.f26978o = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public j8 newBuilderForType() {
        return f26968p.toBuilder();
    }

    @Override // com.google.protobuf.l6
    public Object newInstance(k6 k6Var) {
        return new o3();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(k0 k0Var) {
        for (int i16 = 0; i16 < this.f26971e.size(); i16++) {
            k0Var.J(2, (o8) this.f26971e.get(i16));
        }
        if ((this.f26970d & 1) != 0) {
            l6.writeString(k0Var, 3, this.f26972f);
        }
        if ((this.f26970d & 2) != 0) {
            k0Var.T(4, this.f26973g);
        }
        if ((this.f26970d & 4) != 0) {
            k0Var.T(5, this.f26974h);
        }
        if ((this.f26970d & 8) != 0) {
            k0Var.B(6, this.f26975i);
        }
        if ((this.f26970d & 16) != 0) {
            k0Var.z(7, this.f26976m);
        }
        if ((this.f26970d & 32) != 0) {
            l6.writeString(k0Var, 8, this.f26977n);
        }
        this.unknownFields.writeTo(k0Var);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        return f26968p;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public n8 newBuilderForType() {
        return f26968p.toBuilder();
    }

    public o3() {
        this.f26978o = (byte) -1;
        this.f26971e = Collections.emptyList();
        this.f26972f = "";
        this.f26976m = y.f27328e;
        this.f26977n = "";
    }

    @Override // com.google.protobuf.l6
    public j8 newBuilderForType(r5 r5Var) {
        return new k3(r5Var, null);
    }
}
