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
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class f extends l6 implements r8 {

    /* renamed from: i, reason: collision with root package name */
    public static final f f300922i = new f();

    /* renamed from: m, reason: collision with root package name */
    public static final e9 f300923m = new d();

    /* renamed from: d, reason: collision with root package name */
    public y f300924d;

    /* renamed from: e, reason: collision with root package name */
    public List f300925e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f300926f;

    /* renamed from: g, reason: collision with root package name */
    public y f300927g;

    /* renamed from: h, reason: collision with root package name */
    public byte f300928h;

    public f(q5 q5Var, d dVar) {
        super(q5Var);
        this.f300928h = (byte) -1;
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
        y yVar = this.f300924d;
        if ((yVar != null) != (fVar.f300924d != null)) {
            return false;
        }
        if (((yVar != null) && !i().equals(fVar.i())) || !this.f300925e.equals(fVar.f300925e) || this.f300926f != fVar.f300926f) {
            return false;
        }
        y yVar2 = this.f300927g;
        if ((yVar2 != null) != (fVar.f300927g != null)) {
            return false;
        }
        return (!(yVar2 != null) || j().equals(fVar.j())) && this.unknownFields.equals(fVar.unknownFields);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return f300922i;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public int getSerializedSize() {
        int i16 = this.memoizedSize;
        if (i16 != -1) {
            return i16;
        }
        int iN = this.f300924d != null ? com.google.protobuf.k0.n(1, i()) + 0 : 0;
        for (int i17 = 0; i17 < this.f300925e.size(); i17++) {
            iN += com.google.protobuf.k0.n(2, (o8) this.f300925e.get(i17));
        }
        boolean z16 = this.f300926f;
        if (z16) {
            iN += com.google.protobuf.k0.b(3, z16);
        }
        if (this.f300927g != null) {
            iN += com.google.protobuf.k0.n(4, j());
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
        int iHashCode = r0.f301057o.hashCode() + i1.CTRL_INDEX;
        if (this.f300924d != null) {
            iHashCode = (((iHashCode * 37) + 1) * 53) + i().hashCode();
        }
        if (this.f300925e.size() > 0) {
            iHashCode = (((iHashCode * 37) + 2) * 53) + this.f300925e.hashCode();
        }
        int iA = (((iHashCode * 37) + 3) * 53) + w6.a(this.f300926f);
        if (this.f300927g != null) {
            iA = (((iA * 37) + 4) * 53) + j().hashCode();
        }
        int iHashCode2 = (iA * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    public y i() {
        y yVar = this.f300924d;
        return yVar == null ? y.f301107i : yVar;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = r0.f301058p;
        j6Var.c(f.class, e.class);
        return j6Var;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.p8
    public final boolean isInitialized() {
        byte b16 = this.f300928h;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        this.f300928h = (byte) 1;
        return true;
    }

    public y j() {
        y yVar = this.f300927g;
        return yVar == null ? y.f301107i : yVar;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public e toBuilder() {
        if (this == f300922i) {
            return new e(null);
        }
        e eVar = new e(null);
        eVar.f(this);
        return eVar;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public j8 newBuilderForType() {
        return f300922i.toBuilder();
    }

    @Override // com.google.protobuf.l6
    public Object newInstance(k6 k6Var) {
        return new f();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(com.google.protobuf.k0 k0Var) {
        if (this.f300924d != null) {
            k0Var.J(1, i());
        }
        for (int i16 = 0; i16 < this.f300925e.size(); i16++) {
            k0Var.J(2, (o8) this.f300925e.get(i16));
        }
        boolean z16 = this.f300926f;
        if (z16) {
            k0Var.x(3, z16);
        }
        if (this.f300927g != null) {
            k0Var.J(4, j());
        }
        this.unknownFields.writeTo(k0Var);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        return f300922i;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public n8 newBuilderForType() {
        return f300922i.toBuilder();
    }

    public f() {
        this.f300928h = (byte) -1;
        this.f300925e = Collections.emptyList();
    }

    @Override // com.google.protobuf.l6
    public j8 newBuilderForType(r5 r5Var) {
        return new e(r5Var, null);
    }

    public f(com.google.protobuf.d0 d0Var, t4 t4Var, d dVar) {
        x builder;
        this();
        t4Var.getClass();
        sa saVarB = wa.b();
        boolean z16 = false;
        boolean z17 = false;
        while (!z16) {
            try {
                try {
                    try {
                        int iF = d0Var.F();
                        if (iF != 0) {
                            if (iF == 10) {
                                y yVar = this.f300924d;
                                builder = yVar != null ? yVar.toBuilder() : null;
                                y yVar2 = (y) d0Var.v(y.f301108m, t4Var);
                                this.f300924d = yVar2;
                                if (builder != null) {
                                    builder.e(yVar2);
                                    this.f300924d = builder.buildPartial();
                                }
                            } else if (iF == 18) {
                                if (!(z17 & true)) {
                                    this.f300925e = new ArrayList();
                                    z17 |= true;
                                }
                                this.f300925e.add(d0Var.v(c.f300887h, t4Var));
                            } else if (iF == 24) {
                                this.f300926f = d0Var.l();
                            } else if (iF != 34) {
                                if (!parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                                }
                            } else {
                                y yVar3 = this.f300927g;
                                builder = yVar3 != null ? yVar3.toBuilder() : null;
                                y yVar4 = (y) d0Var.v(y.f301108m, t4Var);
                                this.f300927g = yVar4;
                                if (builder != null) {
                                    builder.e(yVar4);
                                    this.f300927g = builder.buildPartial();
                                }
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
                if (z17 & true) {
                    this.f300925e = Collections.unmodifiableList(this.f300925e);
                }
                this.unknownFields = saVarB.build();
                makeExtensionsImmutable();
            }
        }
    }
}
