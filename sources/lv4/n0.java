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
import com.tencent.qqmusic.mediaplayer.PlayerException;
import java.io.IOException;

/* loaded from: classes14.dex */
public final class n0 extends l6 implements r8 {

    /* renamed from: d */
    public long f301002d;

    /* renamed from: e */
    public volatile Object f301003e;

    /* renamed from: f */
    public int f301004f;

    /* renamed from: g */
    public long f301005g;

    /* renamed from: h */
    public long f301006h;

    /* renamed from: i */
    public long f301007i;

    /* renamed from: m */
    public long f301008m;

    /* renamed from: n */
    public long f301009n;

    /* renamed from: o */
    public int f301010o;

    /* renamed from: p */
    public int f301011p;

    /* renamed from: q */
    public float f301012q;

    /* renamed from: r */
    public float f301013r;

    /* renamed from: s */
    public int f301014s;

    /* renamed from: t */
    public float f301015t;

    /* renamed from: u */
    public o f301016u;

    /* renamed from: v */
    public q0 f301017v;

    /* renamed from: w */
    public int f301018w;

    /* renamed from: x */
    public k0 f301019x;

    /* renamed from: y */
    public byte f301020y;

    /* renamed from: z */
    public static final n0 f301001z = new n0();
    public static final e9 A = new l0();

    public n0(q5 q5Var, l0 l0Var) {
        super(q5Var);
        this.f301020y = (byte) -1;
    }

    @Override // com.google.protobuf.c
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof n0)) {
            return super.equals(obj);
        }
        n0 n0Var = (n0) obj;
        if (this.f301002d != n0Var.f301002d || !i().equals(n0Var.i()) || this.f301004f != n0Var.f301004f || this.f301005g != n0Var.f301005g || this.f301006h != n0Var.f301006h || this.f301007i != n0Var.f301007i || this.f301008m != n0Var.f301008m || this.f301009n != n0Var.f301009n || this.f301010o != n0Var.f301010o || this.f301011p != n0Var.f301011p || Float.floatToIntBits(this.f301012q) != Float.floatToIntBits(n0Var.f301012q) || Float.floatToIntBits(this.f301013r) != Float.floatToIntBits(n0Var.f301013r) || this.f301014s != n0Var.f301014s || Float.floatToIntBits(this.f301015t) != Float.floatToIntBits(n0Var.f301015t)) {
            return false;
        }
        o oVar = this.f301016u;
        if ((oVar != null) != (n0Var.f301016u != null)) {
            return false;
        }
        if ((oVar != null) && !h().equals(n0Var.h())) {
            return false;
        }
        q0 q0Var = this.f301017v;
        if ((q0Var != null) != (n0Var.f301017v != null)) {
            return false;
        }
        if (((q0Var != null) && !j().equals(n0Var.j())) || this.f301018w != n0Var.f301018w) {
            return false;
        }
        k0 k0Var = this.f301019x;
        if ((k0Var != null) != (n0Var.f301019x != null)) {
            return false;
        }
        return (!(k0Var != null) || g().equals(n0Var.g())) && this.unknownFields.equals(n0Var.unknownFields);
    }

    public k0 g() {
        k0 k0Var = this.f301019x;
        return k0Var == null ? k0.f300970g : k0Var;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return f301001z;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public int getSerializedSize() {
        com.google.protobuf.y yVarJ;
        int i16 = this.memoizedSize;
        if (i16 != -1) {
            return i16;
        }
        long j16 = this.f301002d;
        int iS = j16 != 0 ? 0 + com.google.protobuf.k0.s(1, j16) : 0;
        Object obj = this.f301003e;
        if (obj instanceof String) {
            yVarJ = com.google.protobuf.y.j((String) obj);
            this.f301003e = yVarJ;
        } else {
            yVarJ = (com.google.protobuf.y) obj;
        }
        if (!yVarJ.isEmpty()) {
            iS += l6.computeStringSize(2, this.f301003e);
        }
        if (this.f301004f != u.UnknownType.getNumber()) {
            iS += com.google.protobuf.k0.f(3, this.f301004f);
        }
        long j17 = this.f301005g;
        if (j17 != 0) {
            iS += com.google.protobuf.k0.m(4, j17);
        }
        long j18 = this.f301006h;
        if (j18 != 0) {
            iS += com.google.protobuf.k0.m(5, j18);
        }
        long j19 = this.f301007i;
        if (j19 != 0) {
            iS += com.google.protobuf.k0.m(6, j19);
        }
        long j26 = this.f301008m;
        if (j26 != 0) {
            iS += com.google.protobuf.k0.m(7, j26);
        }
        long j27 = this.f301009n;
        if (j27 != 0) {
            iS += com.google.protobuf.k0.m(8, j27);
        }
        int i17 = this.f301010o;
        if (i17 != 0) {
            iS += com.google.protobuf.k0.k(9, i17);
        }
        int i18 = this.f301011p;
        if (i18 != 0) {
            iS += com.google.protobuf.k0.k(10, i18);
        }
        float f16 = this.f301012q;
        if (f16 != 0.0f) {
            iS += com.google.protobuf.k0.i(11, f16);
        }
        float f17 = this.f301013r;
        if (f17 != 0.0f) {
            iS += com.google.protobuf.k0.i(12, f17);
        }
        int i19 = this.f301014s;
        if (i19 != 0) {
            iS += com.google.protobuf.k0.k(13, i19);
        }
        float f18 = this.f301015t;
        if (f18 != 0.0f) {
            iS += com.google.protobuf.k0.i(14, f18);
        }
        if (this.f301016u != null) {
            iS += com.google.protobuf.k0.n(15, h());
        }
        if (this.f301017v != null) {
            iS += com.google.protobuf.k0.n(16, j());
        }
        if (this.f301018w != v.Custom.getNumber()) {
            iS += com.google.protobuf.k0.f(17, this.f301018w);
        }
        if (this.f301019x != null) {
            iS += com.google.protobuf.k0.n(18, g());
        }
        int serializedSize = iS + this.unknownFields.getSerializedSize();
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.r8
    public final wa getUnknownFields() {
        return this.unknownFields;
    }

    public o h() {
        o oVar = this.f301016u;
        return oVar == null ? o.f301021g : oVar;
    }

    @Override // com.google.protobuf.c
    public int hashCode() {
        int i16 = this.memoizedHashCode;
        if (i16 != 0) {
            return i16;
        }
        int iHashCode = ((((((((((((((((((((((((((((((((((((((((((((((((((((((((r0.f301051i.hashCode() + i1.CTRL_INDEX) * 37) + 1) * 53) + w6.b(this.f301002d)) * 37) + 2) * 53) + i().hashCode()) * 37) + 3) * 53) + this.f301004f) * 37) + 4) * 53) + w6.b(this.f301005g)) * 37) + 5) * 53) + w6.b(this.f301006h)) * 37) + 6) * 53) + w6.b(this.f301007i)) * 37) + 7) * 53) + w6.b(this.f301008m)) * 37) + 8) * 53) + w6.b(this.f301009n)) * 37) + 9) * 53) + this.f301010o) * 37) + 10) * 53) + this.f301011p) * 37) + 11) * 53) + Float.floatToIntBits(this.f301012q)) * 37) + 12) * 53) + Float.floatToIntBits(this.f301013r)) * 37) + 13) * 53) + this.f301014s) * 37) + 14) * 53) + Float.floatToIntBits(this.f301015t);
        if (this.f301016u != null) {
            iHashCode = (((iHashCode * 37) + 15) * 53) + h().hashCode();
        }
        if (this.f301017v != null) {
            iHashCode = (((iHashCode * 37) + 16) * 53) + j().hashCode();
        }
        int iHashCode2 = (((iHashCode * 37) + 17) * 53) + this.f301018w;
        if (this.f301019x != null) {
            iHashCode2 = (((iHashCode2 * 37) + 18) * 53) + g().hashCode();
        }
        int iHashCode3 = (iHashCode2 * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode3;
        return iHashCode3;
    }

    public String i() {
        Object obj = this.f301003e;
        if (obj instanceof String) {
            return (String) obj;
        }
        String strS = ((com.google.protobuf.y) obj).s();
        this.f301003e = strS;
        return strS;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = r0.f301052j;
        j6Var.c(n0.class, m0.class);
        return j6Var;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.p8
    public final boolean isInitialized() {
        byte b16 = this.f301020y;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        this.f301020y = (byte) 1;
        return true;
    }

    public q0 j() {
        q0 q0Var = this.f301017v;
        return q0Var == null ? q0.f301034h : q0Var;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    /* renamed from: k */
    public m0 toBuilder() {
        if (this == f301001z) {
            return new m0(null);
        }
        m0 m0Var = new m0(null);
        m0Var.e(this);
        return m0Var;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public j8 newBuilderForType() {
        return f301001z.toBuilder();
    }

    @Override // com.google.protobuf.l6
    public Object newInstance(k6 k6Var) {
        return new n0();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(com.google.protobuf.k0 k0Var) {
        com.google.protobuf.y yVarJ;
        long j16 = this.f301002d;
        if (j16 != 0) {
            k0Var.T(1, j16);
        }
        Object obj = this.f301003e;
        if (obj instanceof String) {
            yVarJ = com.google.protobuf.y.j((String) obj);
            this.f301003e = yVarJ;
        } else {
            yVarJ = (com.google.protobuf.y) obj;
        }
        if (!yVarJ.isEmpty()) {
            l6.writeString(k0Var, 2, this.f301003e);
        }
        if (this.f301004f != u.UnknownType.getNumber()) {
            k0Var.H(3, this.f301004f);
        }
        long j17 = this.f301005g;
        if (j17 != 0) {
            k0Var.T(4, j17);
        }
        long j18 = this.f301006h;
        if (j18 != 0) {
            k0Var.T(5, j18);
        }
        long j19 = this.f301007i;
        if (j19 != 0) {
            k0Var.T(6, j19);
        }
        long j26 = this.f301008m;
        if (j26 != 0) {
            k0Var.T(7, j26);
        }
        long j27 = this.f301009n;
        if (j27 != 0) {
            k0Var.T(8, j27);
        }
        int i16 = this.f301010o;
        if (i16 != 0) {
            k0Var.H(9, i16);
        }
        int i17 = this.f301011p;
        if (i17 != 0) {
            k0Var.H(10, i17);
        }
        float f16 = this.f301012q;
        if (f16 != 0.0f) {
            k0Var.G(11, f16);
        }
        float f17 = this.f301013r;
        if (f17 != 0.0f) {
            k0Var.G(12, f17);
        }
        int i18 = this.f301014s;
        if (i18 != 0) {
            k0Var.H(13, i18);
        }
        float f18 = this.f301015t;
        if (f18 != 0.0f) {
            k0Var.G(14, f18);
        }
        if (this.f301016u != null) {
            k0Var.J(15, h());
        }
        if (this.f301017v != null) {
            k0Var.J(16, j());
        }
        if (this.f301018w != v.Custom.getNumber()) {
            k0Var.H(17, this.f301018w);
        }
        if (this.f301019x != null) {
            k0Var.J(18, g());
        }
        this.unknownFields.writeTo(k0Var);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        return f301001z;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public n8 newBuilderForType() {
        return f301001z.toBuilder();
    }

    public n0() {
        this.f301020y = (byte) -1;
        this.f301003e = "";
        this.f301004f = 0;
        this.f301018w = 0;
    }

    @Override // com.google.protobuf.l6
    public j8 newBuilderForType(r5 r5Var) {
        return new m0(r5Var, null);
    }

    public n0(com.google.protobuf.d0 d0Var, t4 t4Var, l0 l0Var) {
        this();
        t4Var.getClass();
        sa saVarB = wa.b();
        boolean z16 = false;
        while (!z16) {
            try {
                try {
                    int iF = d0Var.F();
                    switch (iF) {
                        case 0:
                            z16 = true;
                        case 8:
                            this.f301002d = d0Var.H();
                        case 18:
                            this.f301003e = d0Var.E();
                        case 24:
                            this.f301004f = d0Var.o();
                        case 32:
                            this.f301005g = d0Var.u();
                        case 40:
                            this.f301006h = d0Var.u();
                        case 48:
                            this.f301007i = d0Var.u();
                        case 56:
                            this.f301008m = d0Var.u();
                        case 64:
                            this.f301009n = d0Var.u();
                        case 72:
                            this.f301010o = d0Var.t();
                        case 80:
                            this.f301011p = d0Var.t();
                        case PlayerException.EXCEPTION_IN_PAUSE /* 93 */:
                            this.f301012q = d0Var.r();
                        case 101:
                            this.f301013r = d0Var.r();
                        case 104:
                            this.f301014s = d0Var.t();
                        case 117:
                            this.f301015t = d0Var.r();
                        case 122:
                            o oVar = this.f301016u;
                            n builder = oVar != null ? oVar.toBuilder() : null;
                            o oVar2 = (o) d0Var.v(o.f301022h, t4Var);
                            this.f301016u = oVar2;
                            if (builder != null) {
                                builder.f(oVar2);
                                this.f301016u = builder.buildPartial();
                            }
                        case 130:
                            q0 q0Var = this.f301017v;
                            p0 builder2 = q0Var != null ? q0Var.toBuilder() : null;
                            q0 q0Var2 = (q0) d0Var.v(q0.f301035i, t4Var);
                            this.f301017v = q0Var2;
                            if (builder2 != null) {
                                builder2.e(q0Var2);
                                this.f301017v = builder2.buildPartial();
                            }
                        case 136:
                            this.f301018w = d0Var.o();
                        case 146:
                            k0 k0Var = this.f301019x;
                            j0 builder3 = k0Var != null ? k0Var.toBuilder() : null;
                            k0 k0Var2 = (k0) d0Var.v(k0.f300971h, t4Var);
                            this.f301019x = k0Var2;
                            if (builder3 != null) {
                                builder3.e(k0Var2);
                                this.f301019x = builder3.buildPartial();
                            }
                        default:
                            if (!parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                                z16 = true;
                            }
                    }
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
