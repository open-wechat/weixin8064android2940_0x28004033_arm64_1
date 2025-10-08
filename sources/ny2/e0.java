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
public final class e0 extends l6 implements r8 {

    /* renamed from: f, reason: collision with root package name */
    public static final e0 f315361f = new e0();

    /* renamed from: g, reason: collision with root package name */
    public static final e9 f315362g = new c0();

    /* renamed from: d, reason: collision with root package name */
    public List f315363d;

    /* renamed from: e, reason: collision with root package name */
    public byte f315364e;

    public e0(q5 q5Var, a aVar) {
        super(q5Var);
        this.f315364e = (byte) -1;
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
        return this.f315363d.equals(e0Var.f315363d) && this.unknownFields.equals(e0Var.unknownFields);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return f315361f;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public int getSerializedSize() {
        int i16 = this.memoizedSize;
        if (i16 != -1) {
            return i16;
        }
        int iN = 0;
        for (int i17 = 0; i17 < this.f315363d.size(); i17++) {
            iN += com.google.protobuf.k0.n(1, (o8) this.f315363d.get(i17));
        }
        int serializedSize = iN + this.unknownFields.getSerializedSize();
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
        int iHashCode = i1.CTRL_INDEX + o0.f315446o.hashCode();
        if (this.f315363d.size() > 0) {
            iHashCode = (((iHashCode * 37) + 1) * 53) + this.f315363d.hashCode();
        }
        int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public d0 toBuilder() {
        if (this == f315361f) {
            return new d0(null);
        }
        d0 d0Var = new d0(null);
        d0Var.f(this);
        return d0Var;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = o0.f315447p;
        j6Var.c(e0.class, d0.class);
        return j6Var;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.p8
    public final boolean isInitialized() {
        byte b16 = this.f315364e;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        this.f315364e = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public j8 newBuilderForType() {
        return f315361f.toBuilder();
    }

    @Override // com.google.protobuf.l6
    public Object newInstance(k6 k6Var) {
        return new e0();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(com.google.protobuf.k0 k0Var) {
        for (int i16 = 0; i16 < this.f315363d.size(); i16++) {
            k0Var.J(1, (o8) this.f315363d.get(i16));
        }
        this.unknownFields.writeTo(k0Var);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        return f315361f;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public n8 newBuilderForType() {
        return f315361f.toBuilder();
    }

    public e0() {
        this.f315364e = (byte) -1;
        this.f315363d = Collections.emptyList();
    }

    @Override // com.google.protobuf.l6
    public j8 newBuilderForType(r5 r5Var) {
        return new d0(r5Var, null);
    }

    public e0(com.google.protobuf.d0 d0Var, t4 t4Var, a aVar) {
        this();
        t4Var.getClass();
        sa saVarB = wa.b();
        boolean z16 = false;
        boolean z17 = false;
        while (!z16) {
            try {
                try {
                    int iF = d0Var.F();
                    if (iF != 0) {
                        if (iF != 10) {
                            if (!parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                            }
                        } else {
                            if (!(z17 & true)) {
                                this.f315363d = new ArrayList();
                                z17 |= true;
                            }
                            this.f315363d.add((b0) d0Var.v(b0.f315339r, t4Var));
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
                if (z17 & true) {
                    this.f315363d = Collections.unmodifiableList(this.f315363d);
                }
                this.unknownFields = saVarB.build();
                makeExtensionsImmutable();
            }
        }
    }
}
