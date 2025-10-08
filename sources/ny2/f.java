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
public final class f extends l6 implements r8 {

    /* renamed from: i */
    public static final f f315365i = new f();

    /* renamed from: m */
    public static final e9 f315366m = new d();

    /* renamed from: d */
    public int f315367d;

    /* renamed from: e */
    public volatile Object f315368e;

    /* renamed from: f */
    public int f315369f;

    /* renamed from: g */
    public e0 f315370g;

    /* renamed from: h */
    public byte f315371h;

    public f(q5 q5Var, a aVar) {
        super(q5Var);
        this.f315371h = (byte) -1;
    }

    @Override // com.google.protobuf.c
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return super.equals(obj);
        }
        f fVar = (f) obj;
        int i16 = this.f315367d;
        if (((i16 & 1) != 0) != ((fVar.f315367d & 1) != 0)) {
            return false;
        }
        if (((i16 & 1) != 0) && !h().equals(fVar.h())) {
            return false;
        }
        int i17 = this.f315367d;
        boolean z16 = (i17 & 2) != 0;
        int i18 = fVar.f315367d;
        if (z16 != ((i18 & 2) != 0)) {
            return false;
        }
        if (((i17 & 2) != 0) && this.f315369f != fVar.f315369f) {
            return false;
        }
        if (((i17 & 4) != 0) != ((i18 & 4) != 0)) {
            return false;
        }
        return (!((i17 & 4) != 0) || i().equals(fVar.i())) && this.unknownFields.equals(fVar.unknownFields);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return f315365i;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public int getSerializedSize() {
        int i16 = this.memoizedSize;
        if (i16 != -1) {
            return i16;
        }
        int iComputeStringSize = (this.f315367d & 1) != 0 ? 0 + l6.computeStringSize(1, this.f315368e) : 0;
        if ((this.f315367d & 2) != 0) {
            iComputeStringSize += com.google.protobuf.k0.k(2, this.f315369f);
        }
        if ((this.f315367d & 4) != 0) {
            iComputeStringSize += com.google.protobuf.k0.n(3, i());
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
        Object obj = this.f315368e;
        if (obj instanceof String) {
            return (String) obj;
        }
        com.google.protobuf.y yVar = (com.google.protobuf.y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.f315368e = strS;
        }
        return strS;
    }

    @Override // com.google.protobuf.c
    public int hashCode() {
        int i16 = this.memoizedHashCode;
        if (i16 != 0) {
            return i16;
        }
        int iHashCode = o0.f315450s.hashCode() + i1.CTRL_INDEX;
        if ((this.f315367d & 1) != 0) {
            iHashCode = (((iHashCode * 37) + 1) * 53) + h().hashCode();
        }
        int i17 = this.f315367d;
        if ((i17 & 2) != 0) {
            iHashCode = (((iHashCode * 37) + 2) * 53) + this.f315369f;
        }
        if ((i17 & 4) != 0) {
            iHashCode = (((iHashCode * 37) + 3) * 53) + i().hashCode();
        }
        int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    public e0 i() {
        e0 e0Var = this.f315370g;
        return e0Var == null ? e0.f315361f : e0Var;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = o0.f315451t;
        j6Var.c(f.class, e.class);
        return j6Var;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.p8
    public final boolean isInitialized() {
        byte b16 = this.f315371h;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        this.f315371h = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    /* renamed from: j */
    public e toBuilder() {
        if (this == f315365i) {
            return new e(null);
        }
        e eVar = new e(null);
        eVar.e(this);
        return eVar;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public j8 newBuilderForType() {
        return f315365i.toBuilder();
    }

    @Override // com.google.protobuf.l6
    public Object newInstance(k6 k6Var) {
        return new f();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(com.google.protobuf.k0 k0Var) {
        if ((this.f315367d & 1) != 0) {
            l6.writeString(k0Var, 1, this.f315368e);
        }
        if ((this.f315367d & 2) != 0) {
            k0Var.H(2, this.f315369f);
        }
        if ((this.f315367d & 4) != 0) {
            k0Var.J(3, i());
        }
        this.unknownFields.writeTo(k0Var);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        return f315365i;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public n8 newBuilderForType() {
        return f315365i.toBuilder();
    }

    public f() {
        this.f315371h = (byte) -1;
        this.f315368e = "";
    }

    @Override // com.google.protobuf.l6
    public j8 newBuilderForType(r5 r5Var) {
        return new e(r5Var, null);
    }

    public f(com.google.protobuf.d0 d0Var, t4 t4Var, a aVar) {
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
                                this.f315367d = 1 | this.f315367d;
                                this.f315368e = yVarM;
                            } else if (iF == 16) {
                                this.f315367d |= 2;
                                this.f315369f = d0Var.t();
                            } else if (iF != 26) {
                                if (!parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                                }
                            } else {
                                d0 builder = (this.f315367d & 4) != 0 ? this.f315370g.toBuilder() : null;
                                e0 e0Var = (e0) d0Var.v(e0.f315362g, t4Var);
                                this.f315370g = e0Var;
                                if (builder != null) {
                                    builder.f(e0Var);
                                    this.f315370g = builder.buildPartial();
                                }
                                this.f315367d |= 4;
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
