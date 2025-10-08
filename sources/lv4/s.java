package lv4;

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
public final class s extends l6 implements r8 {

    /* renamed from: h, reason: collision with root package name */
    public static final s f301069h = new s();

    /* renamed from: i, reason: collision with root package name */
    public static final e9 f301070i = new q();

    /* renamed from: d, reason: collision with root package name */
    public volatile Object f301071d;

    /* renamed from: e, reason: collision with root package name */
    public long f301072e;

    /* renamed from: f, reason: collision with root package name */
    public long f301073f;

    /* renamed from: g, reason: collision with root package name */
    public byte f301074g;

    public s(q5 q5Var, q qVar) {
        super(q5Var);
        this.f301074g = (byte) -1;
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
        return g().equals(sVar.g()) && this.f301072e == sVar.f301072e && this.f301073f == sVar.f301073f && this.unknownFields.equals(sVar.unknownFields);
    }

    public String g() {
        Object obj = this.f301071d;
        if (obj instanceof String) {
            return (String) obj;
        }
        String strS = ((com.google.protobuf.y) obj).s();
        this.f301071d = strS;
        return strS;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return f301069h;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public int getSerializedSize() {
        com.google.protobuf.y yVarJ;
        int i16 = this.memoizedSize;
        if (i16 != -1) {
            return i16;
        }
        Object obj = this.f301071d;
        if (obj instanceof String) {
            yVarJ = com.google.protobuf.y.j((String) obj);
            this.f301071d = yVarJ;
        } else {
            yVarJ = (com.google.protobuf.y) obj;
        }
        int iComputeStringSize = yVarJ.isEmpty() ? 0 : 0 + l6.computeStringSize(1, this.f301071d);
        long j16 = this.f301072e;
        if (j16 != 0) {
            iComputeStringSize += com.google.protobuf.k0.m(2, j16);
        }
        long j17 = this.f301073f;
        if (j17 != 0) {
            iComputeStringSize += com.google.protobuf.k0.m(3, j17);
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
    public r toBuilder() {
        if (this == f301069h) {
            return new r(null);
        }
        r rVar = new r(null);
        rVar.e(this);
        return rVar;
    }

    @Override // com.google.protobuf.c
    public int hashCode() {
        int i16 = this.memoizedHashCode;
        if (i16 != 0) {
            return i16;
        }
        int iHashCode = ((((((((((((((i1.CTRL_INDEX + r0.f301059q.hashCode()) * 37) + 1) * 53) + g().hashCode()) * 37) + 2) * 53) + w6.b(this.f301072e)) * 37) + 3) * 53) + w6.b(this.f301073f)) * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = r0.f301060r;
        j6Var.c(s.class, r.class);
        return j6Var;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.p8
    public final boolean isInitialized() {
        byte b16 = this.f301074g;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        this.f301074g = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public j8 newBuilderForType() {
        return f301069h.toBuilder();
    }

    @Override // com.google.protobuf.l6
    public Object newInstance(k6 k6Var) {
        return new s();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(com.google.protobuf.k0 k0Var) {
        com.google.protobuf.y yVarJ;
        Object obj = this.f301071d;
        if (obj instanceof String) {
            yVarJ = com.google.protobuf.y.j((String) obj);
            this.f301071d = yVarJ;
        } else {
            yVarJ = (com.google.protobuf.y) obj;
        }
        if (!yVarJ.isEmpty()) {
            l6.writeString(k0Var, 1, this.f301071d);
        }
        long j16 = this.f301072e;
        if (j16 != 0) {
            k0Var.T(2, j16);
        }
        long j17 = this.f301073f;
        if (j17 != 0) {
            k0Var.T(3, j17);
        }
        this.unknownFields.writeTo(k0Var);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        return f301069h;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public n8 newBuilderForType() {
        return f301069h.toBuilder();
    }

    public s() {
        this.f301074g = (byte) -1;
        this.f301071d = "";
    }

    @Override // com.google.protobuf.l6
    public j8 newBuilderForType(r5 r5Var) {
        return new r(r5Var, null);
    }

    public s(com.google.protobuf.d0 d0Var, t4 t4Var, q qVar) {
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
                            this.f301071d = d0Var.E();
                        } else if (iF == 16) {
                            this.f301072e = d0Var.u();
                        } else if (iF != 24) {
                            if (!parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                            }
                        } else {
                            this.f301073f = d0Var.u();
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
