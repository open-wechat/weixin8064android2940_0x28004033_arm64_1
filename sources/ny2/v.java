package ny2;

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

/* loaded from: classes14.dex */
public final class v extends l6 implements r8 {

    /* renamed from: h, reason: collision with root package name */
    public static final v f315477h = new v();

    /* renamed from: i, reason: collision with root package name */
    public static final e9 f315478i = new t();

    /* renamed from: d, reason: collision with root package name */
    public int f315479d;

    /* renamed from: e, reason: collision with root package name */
    public volatile Object f315480e;

    /* renamed from: f, reason: collision with root package name */
    public n0 f315481f;

    /* renamed from: g, reason: collision with root package name */
    public byte f315482g;

    public v(q5 q5Var, a aVar) {
        super(q5Var);
        this.f315482g = (byte) -1;
    }

    @Override // com.google.protobuf.c
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v)) {
            return super.equals(obj);
        }
        v vVar = (v) obj;
        int i16 = this.f315479d;
        if (((i16 & 1) != 0) != ((vVar.f315479d & 1) != 0)) {
            return false;
        }
        if (((i16 & 1) != 0) && !g().equals(vVar.g())) {
            return false;
        }
        int i17 = this.f315479d;
        if (((i17 & 2) != 0) != ((vVar.f315479d & 2) != 0)) {
            return false;
        }
        return (!((i17 & 2) != 0) || h().equals(vVar.h())) && this.unknownFields.equals(vVar.unknownFields);
    }

    public String g() {
        Object obj = this.f315480e;
        if (obj instanceof String) {
            return (String) obj;
        }
        com.google.protobuf.y yVar = (com.google.protobuf.y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.f315480e = strS;
        }
        return strS;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return f315477h;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public int getSerializedSize() {
        int i16 = this.memoizedSize;
        if (i16 != -1) {
            return i16;
        }
        int iComputeStringSize = (this.f315479d & 1) != 0 ? 0 + l6.computeStringSize(1, this.f315480e) : 0;
        if ((this.f315479d & 2) != 0) {
            iComputeStringSize += com.google.protobuf.k0.n(2, h());
        }
        int serializedSize = iComputeStringSize + this.unknownFields.getSerializedSize();
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.r8
    public final wa getUnknownFields() {
        return this.unknownFields;
    }

    public n0 h() {
        n0 n0Var = this.f315481f;
        return n0Var == null ? n0.f315421m : n0Var;
    }

    @Override // com.google.protobuf.c
    public int hashCode() {
        int i16 = this.memoizedHashCode;
        if (i16 != 0) {
            return i16;
        }
        int iHashCode = o0.f315438g.hashCode() + i1.CTRL_INDEX;
        if ((this.f315479d & 1) != 0) {
            iHashCode = (((iHashCode * 37) + 1) * 53) + g().hashCode();
        }
        if ((this.f315479d & 2) != 0) {
            iHashCode = (((iHashCode * 37) + 2) * 53) + h().hashCode();
        }
        int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public u toBuilder() {
        if (this == f315477h) {
            return new u(null);
        }
        u uVar = new u(null);
        uVar.g(this);
        return uVar;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = o0.f315439h;
        j6Var.c(v.class, u.class);
        return j6Var;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.p8
    public final boolean isInitialized() {
        byte b16 = this.f315482g;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        this.f315482g = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public j8 newBuilderForType() {
        return f315477h.toBuilder();
    }

    @Override // com.google.protobuf.l6
    public Object newInstance(k6 k6Var) {
        return new v();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(com.google.protobuf.k0 k0Var) {
        if ((this.f315479d & 1) != 0) {
            l6.writeString(k0Var, 1, this.f315480e);
        }
        if ((this.f315479d & 2) != 0) {
            k0Var.J(2, h());
        }
        this.unknownFields.writeTo(k0Var);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        return f315477h;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public n8 newBuilderForType() {
        return f315477h.toBuilder();
    }

    public v() {
        this.f315482g = (byte) -1;
        this.f315480e = "";
    }

    @Override // com.google.protobuf.l6
    public j8 newBuilderForType(r5 r5Var) {
        return new u(r5Var, null);
    }

    public v(com.google.protobuf.d0 d0Var, t4 t4Var, a aVar) {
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
                            if (iF == 10) {
                                com.google.protobuf.y yVarM = d0Var.m();
                                this.f315479d = 1 | this.f315479d;
                                this.f315480e = yVarM;
                            } else if (iF != 18) {
                                if (!parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                                }
                            } else {
                                m0 builder = (this.f315479d & 2) != 0 ? this.f315481f.toBuilder() : null;
                                n0 n0Var = (n0) d0Var.v(n0.f315422n, t4Var);
                                this.f315481f = n0Var;
                                if (builder != null) {
                                    builder.f(n0Var);
                                    this.f315481f = builder.buildPartial();
                                }
                                this.f315479d |= 2;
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
