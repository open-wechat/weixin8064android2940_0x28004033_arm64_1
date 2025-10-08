package com.tencent.mm.flutter.plugin.proto;

import com.google.protobuf.e9;
import com.google.protobuf.j6;
import com.google.protobuf.j8;
import com.google.protobuf.k6;
import com.google.protobuf.k8;
import com.google.protobuf.l6;
import com.google.protobuf.n8;
import com.google.protobuf.o8;
import com.google.protobuf.q5;
import com.google.protobuf.r5;
import com.google.protobuf.r8;
import com.google.protobuf.sa;
import com.google.protobuf.t4;
import com.google.protobuf.w6;
import com.google.protobuf.wa;
import com.google.protobuf.y6;
import com.tencent.mm.plugin.appbrand.jsapi.share.i1;
import java.io.IOException;

/* loaded from: classes14.dex */
public final class e0 extends l6 implements r8 {

    /* renamed from: h, reason: collision with root package name */
    public static final e0 f63972h = new e0();

    /* renamed from: i, reason: collision with root package name */
    public static final e9 f63973i = new c0();

    /* renamed from: d, reason: collision with root package name */
    public int f63974d;

    /* renamed from: e, reason: collision with root package name */
    public volatile Object f63975e;

    /* renamed from: f, reason: collision with root package name */
    public long f63976f;

    /* renamed from: g, reason: collision with root package name */
    public byte f63977g;

    public e0(q5 q5Var, g gVar) {
        super(q5Var);
        this.f63977g = (byte) -1;
    }

    public static d0 j() {
        return f63972h.toBuilder();
    }

    @Override // com.google.protobuf.c
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return super.equals(obj);
        }
        e0 e0Var = (e0) obj;
        if (h() != e0Var.h()) {
            return false;
        }
        if ((!h() || g().equals(e0Var.g())) && i() == e0Var.i()) {
            return (!i() || this.f63976f == e0Var.f63976f) && this.unknownFields.equals(e0Var.unknownFields);
        }
        return false;
    }

    public String g() {
        Object obj = this.f63975e;
        if (obj instanceof String) {
            return (String) obj;
        }
        com.google.protobuf.y yVar = (com.google.protobuf.y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.f63975e = strS;
        }
        return strS;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return f63972h;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public int getSerializedSize() {
        int i16 = this.memoizedSize;
        if (i16 != -1) {
            return i16;
        }
        int iComputeStringSize = (this.f63974d & 1) != 0 ? 0 + l6.computeStringSize(1, this.f63975e) : 0;
        if ((this.f63974d & 2) != 0) {
            iComputeStringSize += com.google.protobuf.k0.s(2, this.f63976f);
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
        return (this.f63974d & 1) != 0;
    }

    @Override // com.google.protobuf.c
    public int hashCode() {
        int i16 = this.memoizedHashCode;
        if (i16 != 0) {
            return i16;
        }
        int iHashCode = i1.CTRL_INDEX + l0.f64036m.hashCode();
        if (h()) {
            iHashCode = (((iHashCode * 37) + 1) * 53) + g().hashCode();
        }
        if (i()) {
            iHashCode = (((iHashCode * 37) + 2) * 53) + w6.b(this.f63976f);
        }
        int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    public boolean i() {
        return (this.f63974d & 2) != 0;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = l0.f64037n;
        j6Var.c(e0.class, d0.class);
        return j6Var;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.p8
    public final boolean isInitialized() {
        byte b16 = this.f63977g;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        if (!h()) {
            this.f63977g = (byte) 0;
            return false;
        }
        if (i()) {
            this.f63977g = (byte) 1;
            return true;
        }
        this.f63977g = (byte) 0;
        return false;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public d0 toBuilder() {
        if (this == f63972h) {
            return new d0(null);
        }
        d0 d0Var = new d0(null);
        d0Var.f(this);
        return d0Var;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public j8 newBuilderForType() {
        return j();
    }

    @Override // com.google.protobuf.l6
    public Object newInstance(k6 k6Var) {
        return new e0();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(com.google.protobuf.k0 k0Var) {
        if ((this.f63974d & 1) != 0) {
            l6.writeString(k0Var, 1, this.f63975e);
        }
        if ((this.f63974d & 2) != 0) {
            k0Var.T(2, this.f63976f);
        }
        this.unknownFields.writeTo(k0Var);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        return f63972h;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public n8 newBuilderForType() {
        return j();
    }

    public e0() {
        this.f63977g = (byte) -1;
        this.f63975e = "";
    }

    @Override // com.google.protobuf.l6
    public j8 newBuilderForType(r5 r5Var) {
        return new d0(r5Var, null);
    }

    public e0(com.google.protobuf.d0 d0Var, t4 t4Var, g gVar) {
        this();
        t4Var.getClass();
        sa saVarB = wa.b();
        boolean z16 = false;
        while (!z16) {
            try {
                try {
                    int iF = d0Var.F();
                    if (iF != 0) {
                        if (iF == 10) {
                            com.google.protobuf.y yVarM = d0Var.m();
                            this.f63974d = 1 | this.f63974d;
                            this.f63975e = yVarM;
                        } else if (iF != 16) {
                            if (!parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                            }
                        } else {
                            this.f63974d |= 2;
                            this.f63976f = d0Var.H();
                        }
                    }
                    z16 = true;
                } catch (y6 e16) {
                    e16.f27355d = this;
                    throw e16;
                } catch (IOException e17) {
                    y6 y6Var = new y6(e17);
                    y6Var.f27355d = this;
                    throw y6Var;
                }
            } finally {
                this.unknownFields = saVarB.build();
                makeExtensionsImmutable();
            }
        }
    }
}
