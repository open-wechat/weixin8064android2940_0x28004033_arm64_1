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
import com.google.protobuf.wa;
import com.google.protobuf.y6;
import com.tencent.mm.plugin.appbrand.jsapi.share.i1;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class s extends l6 implements r8 {

    /* renamed from: h, reason: collision with root package name */
    public static final s f64087h = new s();

    /* renamed from: i, reason: collision with root package name */
    public static final e9 f64088i = new q();

    /* renamed from: d, reason: collision with root package name */
    public int f64089d;

    /* renamed from: e, reason: collision with root package name */
    public volatile Object f64090e;

    /* renamed from: f, reason: collision with root package name */
    public List f64091f;

    /* renamed from: g, reason: collision with root package name */
    public byte f64092g;

    public s(q5 q5Var, g gVar) {
        super(q5Var);
        this.f64092g = (byte) -1;
    }

    @Override // com.google.protobuf.c
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof s)) {
            return super.equals(obj);
        }
        s sVar = (s) obj;
        if (i() != sVar.i()) {
            return false;
        }
        return (!i() || h().equals(sVar.h())) && this.f64091f.equals(sVar.f64091f) && this.unknownFields.equals(sVar.unknownFields);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return f64087h;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public int getSerializedSize() {
        int i16 = this.memoizedSize;
        if (i16 != -1) {
            return i16;
        }
        int iComputeStringSize = (this.f64089d & 1) != 0 ? l6.computeStringSize(1, this.f64090e) + 0 : 0;
        for (int i17 = 0; i17 < this.f64091f.size(); i17++) {
            iComputeStringSize += com.google.protobuf.k0.n(2, (o8) this.f64091f.get(i17));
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
        Object obj = this.f64090e;
        if (obj instanceof String) {
            return (String) obj;
        }
        com.google.protobuf.y yVar = (com.google.protobuf.y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.f64090e = strS;
        }
        return strS;
    }

    @Override // com.google.protobuf.c
    public int hashCode() {
        int i16 = this.memoizedHashCode;
        if (i16 != 0) {
            return i16;
        }
        int iHashCode = l0.f64042s.hashCode() + i1.CTRL_INDEX;
        if (i()) {
            iHashCode = (((iHashCode * 37) + 1) * 53) + h().hashCode();
        }
        if (this.f64091f.size() > 0) {
            iHashCode = (((iHashCode * 37) + 2) * 53) + this.f64091f.hashCode();
        }
        int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    public boolean i() {
        return (this.f64089d & 1) != 0;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = l0.f64043t;
        j6Var.c(s.class, r.class);
        return j6Var;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.p8
    public final boolean isInitialized() {
        byte b16 = this.f64092g;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        if (!i()) {
            this.f64092g = (byte) 0;
            return false;
        }
        for (int i16 = 0; i16 < this.f64091f.size(); i16++) {
            if (!((y) this.f64091f.get(i16)).isInitialized()) {
                this.f64092g = (byte) 0;
                return false;
            }
        }
        this.f64092g = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public r toBuilder() {
        if (this == f64087h) {
            return new r(null);
        }
        r rVar = new r(null);
        rVar.f(this);
        return rVar;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public j8 newBuilderForType() {
        return f64087h.toBuilder();
    }

    @Override // com.google.protobuf.l6
    public Object newInstance(k6 k6Var) {
        return new s();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(com.google.protobuf.k0 k0Var) {
        if ((this.f64089d & 1) != 0) {
            l6.writeString(k0Var, 1, this.f64090e);
        }
        for (int i16 = 0; i16 < this.f64091f.size(); i16++) {
            k0Var.J(2, (o8) this.f64091f.get(i16));
        }
        this.unknownFields.writeTo(k0Var);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        return f64087h;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public n8 newBuilderForType() {
        return f64087h.toBuilder();
    }

    public s() {
        this.f64092g = (byte) -1;
        this.f64090e = "";
        this.f64091f = Collections.emptyList();
    }

    @Override // com.google.protobuf.l6
    public j8 newBuilderForType(r5 r5Var) {
        return new r(r5Var, null);
    }

    public s(com.google.protobuf.d0 d0Var, t4 t4Var, g gVar) {
        this();
        t4Var.getClass();
        sa saVarB = wa.b();
        boolean z16 = false;
        int i16 = 0;
        while (!z16) {
            try {
                try {
                    int iF = d0Var.F();
                    if (iF != 0) {
                        if (iF == 10) {
                            com.google.protobuf.y yVarM = d0Var.m();
                            this.f64089d = 1 | this.f64089d;
                            this.f64090e = yVarM;
                        } else if (iF != 18) {
                            if (!parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                            }
                        } else {
                            if ((i16 & 2) == 0) {
                                this.f64091f = new ArrayList();
                                i16 |= 2;
                            }
                            this.f64091f.add((y) d0Var.v(y.f64111i, t4Var));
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
                if ((i16 & 2) != 0) {
                    this.f64091f = Collections.unmodifiableList(this.f64091f);
                }
                this.unknownFields = saVarB.build();
                makeExtensionsImmutable();
            }
        }
    }
}
