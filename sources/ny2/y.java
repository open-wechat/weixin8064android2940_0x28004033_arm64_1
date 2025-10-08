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
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class y extends l6 implements r8 {

    /* renamed from: h, reason: collision with root package name */
    public static final y f315487h = new y();

    /* renamed from: i, reason: collision with root package name */
    public static final e9 f315488i = new w();

    /* renamed from: d, reason: collision with root package name */
    public int f315489d;

    /* renamed from: e, reason: collision with root package name */
    public volatile Object f315490e;

    /* renamed from: f, reason: collision with root package name */
    public List f315491f;

    /* renamed from: g, reason: collision with root package name */
    public byte f315492g;

    public y(q5 q5Var, a aVar) {
        super(q5Var);
        this.f315492g = (byte) -1;
    }

    @Override // com.google.protobuf.c
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof y)) {
            return super.equals(obj);
        }
        y yVar = (y) obj;
        int i16 = this.f315489d;
        if (((i16 & 1) != 0) != ((yVar.f315489d & 1) != 0)) {
            return false;
        }
        return (!((i16 & 1) != 0) || i().equals(yVar.i())) && this.f315491f.equals(yVar.f315491f) && this.unknownFields.equals(yVar.unknownFields);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return f315487h;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public int getSerializedSize() {
        int i16 = this.memoizedSize;
        if (i16 != -1) {
            return i16;
        }
        int iComputeStringSize = (this.f315489d & 1) != 0 ? l6.computeStringSize(1, this.f315490e) + 0 : 0;
        for (int i17 = 0; i17 < this.f315491f.size(); i17++) {
            iComputeStringSize += com.google.protobuf.k0.n(2, (o8) this.f315491f.get(i17));
        }
        int serializedSize = iComputeStringSize + this.unknownFields.getSerializedSize();
        this.memoizedSize = serializedSize;
        return serializedSize;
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
        int iHashCode = o0.f315456y.hashCode() + i1.CTRL_INDEX;
        if ((this.f315489d & 1) != 0) {
            iHashCode = (((iHashCode * 37) + 1) * 53) + i().hashCode();
        }
        if (this.f315491f.size() > 0) {
            iHashCode = (((iHashCode * 37) + 2) * 53) + this.f315491f.hashCode();
        }
        int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    public String i() {
        Object obj = this.f315490e;
        if (obj instanceof String) {
            return (String) obj;
        }
        com.google.protobuf.y yVar = (com.google.protobuf.y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.f315490e = strS;
        }
        return strS;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = o0.f315457z;
        j6Var.c(y.class, x.class);
        return j6Var;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.p8
    public final boolean isInitialized() {
        byte b16 = this.f315492g;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        this.f315492g = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public x toBuilder() {
        if (this == f315487h) {
            return new x(null);
        }
        x xVar = new x(null);
        xVar.f(this);
        return xVar;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public j8 newBuilderForType() {
        return f315487h.toBuilder();
    }

    @Override // com.google.protobuf.l6
    public Object newInstance(k6 k6Var) {
        return new y();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(com.google.protobuf.k0 k0Var) {
        if ((this.f315489d & 1) != 0) {
            l6.writeString(k0Var, 1, this.f315490e);
        }
        for (int i16 = 0; i16 < this.f315491f.size(); i16++) {
            k0Var.J(2, (o8) this.f315491f.get(i16));
        }
        this.unknownFields.writeTo(k0Var);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        return f315487h;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public n8 newBuilderForType() {
        return f315487h.toBuilder();
    }

    public y() {
        this.f315492g = (byte) -1;
        this.f315490e = "";
        this.f315491f = Collections.emptyList();
    }

    @Override // com.google.protobuf.l6
    public j8 newBuilderForType(r5 r5Var) {
        return new x(r5Var, null);
    }

    public y(com.google.protobuf.d0 d0Var, t4 t4Var, a aVar) {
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
                            this.f315489d = 1 | this.f315489d;
                            this.f315490e = yVarM;
                        } else if (iF != 18) {
                            if (!parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                            }
                        } else {
                            if ((i16 & 2) == 0) {
                                this.f315491f = new ArrayList();
                                i16 |= 2;
                            }
                            this.f315491f.add((h0) d0Var.v(h0.f315380i, t4Var));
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
                    this.f315491f = Collections.unmodifiableList(this.f315491f);
                }
                this.unknownFields = saVarB.build();
                makeExtensionsImmutable();
            }
        }
    }
}
