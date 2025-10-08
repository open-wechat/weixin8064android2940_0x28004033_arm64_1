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
public final class j extends l6 implements r8 {

    /* renamed from: o, reason: collision with root package name */
    public static final j f63999o = new j();

    /* renamed from: p, reason: collision with root package name */
    public static final e9 f64000p = new h();

    /* renamed from: d, reason: collision with root package name */
    public int f64001d;

    /* renamed from: e, reason: collision with root package name */
    public int f64002e;

    /* renamed from: f, reason: collision with root package name */
    public volatile Object f64003f;

    /* renamed from: g, reason: collision with root package name */
    public volatile Object f64004g;

    /* renamed from: h, reason: collision with root package name */
    public k0 f64005h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f64006i;

    /* renamed from: m, reason: collision with root package name */
    public volatile Object f64007m;

    /* renamed from: n, reason: collision with root package name */
    public byte f64008n;

    public j(q5 q5Var, g gVar) {
        super(q5Var);
        this.f64008n = (byte) -1;
    }

    @Override // com.google.protobuf.c
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof j)) {
            return super.equals(obj);
        }
        j jVar = (j) obj;
        if (m() != jVar.m()) {
            return false;
        }
        if ((m() && this.f64002e != jVar.f64002e) || hasFrameSetName() != jVar.hasFrameSetName()) {
            return false;
        }
        if ((hasFrameSetName() && !getFrameSetName().equals(jVar.getFrameSetName())) || k() != jVar.k()) {
            return false;
        }
        if ((k() && !h().equals(jVar.h())) || hasPosition() != jVar.hasPosition()) {
            return false;
        }
        if ((hasPosition() && !i().equals(jVar.i())) || l() != jVar.l()) {
            return false;
        }
        if (l() && this.f64006i != jVar.f64006i) {
            return false;
        }
        int i16 = this.f64001d;
        if (((i16 & 32) != 0) != ((jVar.f64001d & 32) != 0)) {
            return false;
        }
        return (!((i16 & 32) != 0) || j().equals(jVar.j())) && this.unknownFields.equals(jVar.unknownFields);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return f63999o;
    }

    public String getFrameSetName() {
        Object obj = this.f64003f;
        if (obj instanceof String) {
            return (String) obj;
        }
        com.google.protobuf.y yVar = (com.google.protobuf.y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.f64003f = strS;
        }
        return strS;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public int getSerializedSize() {
        int i16 = this.memoizedSize;
        if (i16 != -1) {
            return i16;
        }
        int iK = (this.f64001d & 1) != 0 ? 0 + com.google.protobuf.k0.k(1, this.f64002e) : 0;
        if ((this.f64001d & 2) != 0) {
            iK += l6.computeStringSize(2, this.f64003f);
        }
        if ((this.f64001d & 4) != 0) {
            iK += l6.computeStringSize(3, this.f64004g);
        }
        if ((this.f64001d & 8) != 0) {
            iK += com.google.protobuf.k0.n(4, i());
        }
        if ((this.f64001d & 16) != 0) {
            iK += com.google.protobuf.k0.b(5, this.f64006i);
        }
        if ((this.f64001d & 32) != 0) {
            iK += l6.computeStringSize(6, this.f64007m);
        }
        int serializedSize = iK + this.unknownFields.getSerializedSize();
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.r8
    public final wa getUnknownFields() {
        return this.unknownFields;
    }

    public String h() {
        Object obj = this.f64004g;
        if (obj instanceof String) {
            return (String) obj;
        }
        com.google.protobuf.y yVar = (com.google.protobuf.y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.f64004g = strS;
        }
        return strS;
    }

    public boolean hasFrameSetName() {
        return (this.f64001d & 2) != 0;
    }

    public boolean hasPosition() {
        return (this.f64001d & 8) != 0;
    }

    @Override // com.google.protobuf.c
    public int hashCode() {
        int i16 = this.memoizedHashCode;
        if (i16 != 0) {
            return i16;
        }
        int iHashCode = l0.f64026c.hashCode() + i1.CTRL_INDEX;
        if (m()) {
            iHashCode = (((iHashCode * 37) + 1) * 53) + this.f64002e;
        }
        if (hasFrameSetName()) {
            iHashCode = (((iHashCode * 37) + 2) * 53) + getFrameSetName().hashCode();
        }
        if (k()) {
            iHashCode = (((iHashCode * 37) + 3) * 53) + h().hashCode();
        }
        if (hasPosition()) {
            iHashCode = (((iHashCode * 37) + 4) * 53) + i().hashCode();
        }
        if (l()) {
            iHashCode = (((iHashCode * 37) + 5) * 53) + w6.a(this.f64006i);
        }
        if ((this.f64001d & 32) != 0) {
            iHashCode = (((iHashCode * 37) + 6) * 53) + j().hashCode();
        }
        int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    public k0 i() {
        k0 k0Var = this.f64005h;
        return k0Var == null ? k0.f64014m : k0Var;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = l0.f64027d;
        j6Var.c(j.class, i.class);
        return j6Var;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.p8
    public final boolean isInitialized() {
        byte b16 = this.f64008n;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        if (!m()) {
            this.f64008n = (byte) 0;
            return false;
        }
        if (!hasFrameSetName()) {
            this.f64008n = (byte) 0;
            return false;
        }
        if (!k()) {
            this.f64008n = (byte) 0;
            return false;
        }
        if (!hasPosition()) {
            this.f64008n = (byte) 0;
            return false;
        }
        if (!l()) {
            this.f64008n = (byte) 0;
            return false;
        }
        if (i().isInitialized()) {
            this.f64008n = (byte) 1;
            return true;
        }
        this.f64008n = (byte) 0;
        return false;
    }

    public String j() {
        Object obj = this.f64007m;
        if (obj instanceof String) {
            return (String) obj;
        }
        com.google.protobuf.y yVar = (com.google.protobuf.y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.f64007m = strS;
        }
        return strS;
    }

    public boolean k() {
        return (this.f64001d & 4) != 0;
    }

    public boolean l() {
        return (this.f64001d & 16) != 0;
    }

    public boolean m() {
        return (this.f64001d & 1) != 0;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public i toBuilder() {
        if (this == f63999o) {
            return new i(null);
        }
        i iVar = new i(null);
        iVar.g(this);
        return iVar;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public j8 newBuilderForType() {
        return f63999o.toBuilder();
    }

    @Override // com.google.protobuf.l6
    public Object newInstance(k6 k6Var) {
        return new j();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(com.google.protobuf.k0 k0Var) {
        if ((this.f64001d & 1) != 0) {
            k0Var.H(1, this.f64002e);
        }
        if ((this.f64001d & 2) != 0) {
            l6.writeString(k0Var, 2, this.f64003f);
        }
        if ((this.f64001d & 4) != 0) {
            l6.writeString(k0Var, 3, this.f64004g);
        }
        if ((this.f64001d & 8) != 0) {
            k0Var.J(4, i());
        }
        if ((this.f64001d & 16) != 0) {
            k0Var.x(5, this.f64006i);
        }
        if ((this.f64001d & 32) != 0) {
            l6.writeString(k0Var, 6, this.f64007m);
        }
        this.unknownFields.writeTo(k0Var);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        return f63999o;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public n8 newBuilderForType() {
        return f63999o.toBuilder();
    }

    public j() {
        this.f64008n = (byte) -1;
        this.f64003f = "";
        this.f64004g = "";
        this.f64007m = "";
    }

    @Override // com.google.protobuf.l6
    public j8 newBuilderForType(r5 r5Var) {
        return new i(r5Var, null);
    }

    public j(com.google.protobuf.d0 d0Var, t4 t4Var, g gVar) {
        this();
        t4Var.getClass();
        sa saVarB = wa.b();
        boolean z16 = false;
        while (!z16) {
            try {
                try {
                    try {
                        int iF = d0Var.F();
                        if (iF != 0) {
                            if (iF == 8) {
                                this.f64001d |= 1;
                                this.f64002e = d0Var.t();
                            } else if (iF == 18) {
                                com.google.protobuf.y yVarM = d0Var.m();
                                this.f64001d |= 2;
                                this.f64003f = yVarM;
                            } else if (iF == 26) {
                                com.google.protobuf.y yVarM2 = d0Var.m();
                                this.f64001d |= 4;
                                this.f64004g = yVarM2;
                            } else if (iF == 34) {
                                j0 builder = (this.f64001d & 8) != 0 ? this.f64005h.toBuilder() : null;
                                k0 k0Var = (k0) d0Var.v(k0.f64015n, t4Var);
                                this.f64005h = k0Var;
                                if (builder != null) {
                                    builder.f(k0Var);
                                    this.f64005h = builder.buildPartial();
                                }
                                this.f64001d |= 8;
                            } else if (iF == 40) {
                                this.f64001d |= 16;
                                this.f64006i = d0Var.l();
                            } else if (iF != 50) {
                                if (!parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                                }
                            } else {
                                com.google.protobuf.y yVarM3 = d0Var.m();
                                this.f64001d |= 32;
                                this.f64007m = yVarM3;
                            }
                        }
                        z16 = true;
                    } catch (IOException e16) {
                        y6 y6Var = new y6(e16);
                        y6Var.f27355d = this;
                        throw y6Var;
                    }
                } catch (y6 e17) {
                    e17.f27355d = this;
                    throw e17;
                }
            } finally {
                this.unknownFields = saVarB.build();
                makeExtensionsImmutable();
            }
        }
    }
}
