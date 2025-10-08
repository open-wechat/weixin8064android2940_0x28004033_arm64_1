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
public final class k0 extends l6 implements r8 {

    /* renamed from: h, reason: collision with root package name */
    public static final k0 f315395h = new k0();

    /* renamed from: i, reason: collision with root package name */
    public static final e9 f315396i = new i0();

    /* renamed from: d, reason: collision with root package name */
    public int f315397d;

    /* renamed from: e, reason: collision with root package name */
    public volatile Object f315398e;

    /* renamed from: f, reason: collision with root package name */
    public volatile Object f315399f;

    /* renamed from: g, reason: collision with root package name */
    public byte f315400g;

    public k0(q5 q5Var, a aVar) {
        super(q5Var);
        this.f315400g = (byte) -1;
    }

    @Override // com.google.protobuf.c
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof k0)) {
            return super.equals(obj);
        }
        k0 k0Var = (k0) obj;
        int i16 = this.f315397d;
        if (((i16 & 1) != 0) != ((k0Var.f315397d & 1) != 0)) {
            return false;
        }
        if (((i16 & 1) != 0) && !g().equals(k0Var.g())) {
            return false;
        }
        int i17 = this.f315397d;
        if (((i17 & 2) != 0) != ((k0Var.f315397d & 2) != 0)) {
            return false;
        }
        return (!((i17 & 2) != 0) || h().equals(k0Var.h())) && this.unknownFields.equals(k0Var.unknownFields);
    }

    public String g() {
        Object obj = this.f315398e;
        if (obj instanceof String) {
            return (String) obj;
        }
        com.google.protobuf.y yVar = (com.google.protobuf.y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.f315398e = strS;
        }
        return strS;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return f315395h;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public int getSerializedSize() {
        int i16 = this.memoizedSize;
        if (i16 != -1) {
            return i16;
        }
        int iComputeStringSize = (this.f315397d & 1) != 0 ? 0 + l6.computeStringSize(1, this.f315398e) : 0;
        if ((this.f315397d & 2) != 0) {
            iComputeStringSize += l6.computeStringSize(2, this.f315399f);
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
        Object obj = this.f315399f;
        if (obj instanceof String) {
            return (String) obj;
        }
        com.google.protobuf.y yVar = (com.google.protobuf.y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.f315399f = strS;
        }
        return strS;
    }

    @Override // com.google.protobuf.c
    public int hashCode() {
        int i16 = this.memoizedHashCode;
        if (i16 != 0) {
            return i16;
        }
        int iHashCode = o0.f315434c.hashCode() + i1.CTRL_INDEX;
        if ((this.f315397d & 1) != 0) {
            iHashCode = (((iHashCode * 37) + 1) * 53) + g().hashCode();
        }
        if ((this.f315397d & 2) != 0) {
            iHashCode = (((iHashCode * 37) + 2) * 53) + h().hashCode();
        }
        int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public j0 toBuilder() {
        if (this == f315395h) {
            return new j0(null);
        }
        j0 j0Var = new j0(null);
        j0Var.e(this);
        return j0Var;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = o0.f315435d;
        j6Var.c(k0.class, j0.class);
        return j6Var;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.p8
    public final boolean isInitialized() {
        byte b16 = this.f315400g;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        this.f315400g = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public j8 newBuilderForType() {
        return f315395h.toBuilder();
    }

    @Override // com.google.protobuf.l6
    public Object newInstance(k6 k6Var) {
        return new k0();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(com.google.protobuf.k0 k0Var) {
        if ((this.f315397d & 1) != 0) {
            l6.writeString(k0Var, 1, this.f315398e);
        }
        if ((this.f315397d & 2) != 0) {
            l6.writeString(k0Var, 2, this.f315399f);
        }
        this.unknownFields.writeTo(k0Var);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        return f315395h;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public n8 newBuilderForType() {
        return f315395h.toBuilder();
    }

    public k0() {
        this.f315400g = (byte) -1;
        this.f315398e = "";
        this.f315399f = "";
    }

    @Override // com.google.protobuf.l6
    public j8 newBuilderForType(r5 r5Var) {
        return new j0(r5Var, null);
    }

    public k0(com.google.protobuf.d0 d0Var, t4 t4Var, a aVar) {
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
                            this.f315397d = 1 | this.f315397d;
                            this.f315398e = yVarM;
                        } else if (iF != 18) {
                            if (!parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                            }
                        } else {
                            com.google.protobuf.y yVarM2 = d0Var.m();
                            this.f315397d |= 2;
                            this.f315399f = yVarM2;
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
