package com.google.protobuf;

import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class z2 extends l6 implements r8 {

    /* renamed from: i */
    public static final z2 f27385i = new z2();

    /* renamed from: m */
    public static final e9 f27386m = new x2();

    /* renamed from: d */
    public int f27387d;

    /* renamed from: e */
    public volatile Object f27388e;

    /* renamed from: f */
    public List f27389f;

    /* renamed from: g */
    public c3 f27390g;

    /* renamed from: h */
    public byte f27391h;

    public z2(q5 q5Var, o0 o0Var) {
        super(q5Var);
        this.f27391h = (byte) -1;
    }

    @Override // com.google.protobuf.c
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof z2)) {
            return super.equals(obj);
        }
        z2 z2Var = (z2) obj;
        int i16 = this.f27387d;
        if (((i16 & 1) != 0) != ((z2Var.f27387d & 1) != 0)) {
            return false;
        }
        if ((!((i16 & 1) != 0) || getName().equals(z2Var.getName())) && this.f27389f.equals(z2Var.f27389f) && g() == z2Var.g()) {
            return (!g() || f().equals(z2Var.f())) && this.unknownFields.equals(z2Var.unknownFields);
        }
        return false;
    }

    public c3 f() {
        c3 c3Var = this.f27390g;
        return c3Var == null ? c3.f26583i : c3Var;
    }

    public boolean g() {
        return (this.f27387d & 2) != 0;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return f27385i;
    }

    public String getName() {
        Object obj = this.f27388e;
        if (obj instanceof String) {
            return (String) obj;
        }
        y yVar = (y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.f27388e = strS;
        }
        return strS;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public int getSerializedSize() {
        int i16 = this.memoizedSize;
        if (i16 != -1) {
            return i16;
        }
        int iComputeStringSize = (this.f27387d & 1) != 0 ? l6.computeStringSize(1, this.f27388e) + 0 : 0;
        for (int i17 = 0; i17 < this.f27389f.size(); i17++) {
            iComputeStringSize += k0.n(2, (o8) this.f27389f.get(i17));
        }
        if ((this.f27387d & 2) != 0) {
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
    public y2 toBuilder() {
        if (this == f27385i) {
            return new y2(null);
        }
        y2 y2Var = new y2(null);
        y2Var.f(this);
        return y2Var;
    }

    @Override // com.google.protobuf.c
    public int hashCode() {
        int i16 = this.memoizedHashCode;
        if (i16 != 0) {
            return i16;
        }
        int iHashCode = p3.f27018u.hashCode() + com.tencent.mm.plugin.appbrand.jsapi.share.i1.CTRL_INDEX;
        if ((this.f27387d & 1) != 0) {
            iHashCode = (((iHashCode * 37) + 1) * 53) + getName().hashCode();
        }
        if (this.f27389f.size() > 0) {
            iHashCode = (((iHashCode * 37) + 2) * 53) + this.f27389f.hashCode();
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
        j6 j6Var = p3.f27019v;
        j6Var.c(z2.class, y2.class);
        return j6Var;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.p8
    public final boolean isInitialized() {
        byte b16 = this.f27391h;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        for (int i16 = 0; i16 < this.f27389f.size(); i16++) {
            if (!((m2) this.f27389f.get(i16)).isInitialized()) {
                this.f27391h = (byte) 0;
                return false;
            }
        }
        if (!g() || f().isInitialized()) {
            this.f27391h = (byte) 1;
            return true;
        }
        this.f27391h = (byte) 0;
        return false;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public j8 newBuilderForType() {
        return f27385i.toBuilder();
    }

    @Override // com.google.protobuf.l6
    public Object newInstance(k6 k6Var) {
        return new z2();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(k0 k0Var) {
        if ((this.f27387d & 1) != 0) {
            l6.writeString(k0Var, 1, this.f27388e);
        }
        for (int i16 = 0; i16 < this.f27389f.size(); i16++) {
            k0Var.J(2, (o8) this.f27389f.get(i16));
        }
        if ((this.f27387d & 2) != 0) {
            k0Var.J(3, f());
        }
        this.unknownFields.writeTo(k0Var);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        return f27385i;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public n8 newBuilderForType() {
        return f27385i.toBuilder();
    }

    public z2() {
        this.f27391h = (byte) -1;
        this.f27388e = "";
        this.f27389f = Collections.emptyList();
    }

    @Override // com.google.protobuf.l6
    public j8 newBuilderForType(r5 r5Var) {
        return new y2(r5Var, null);
    }
}
