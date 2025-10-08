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
import com.tencent.thumbplayer.core.common.TPCodecParamers;
import java.io.IOException;

/* loaded from: classes14.dex */
public final class e0 extends l6 implements r8 {

    /* renamed from: s, reason: collision with root package name */
    public static final e0 f300908s = new e0();

    /* renamed from: t, reason: collision with root package name */
    public static final e9 f300909t = new c0();

    /* renamed from: d, reason: collision with root package name */
    public float f300910d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f300911e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f300912f;

    /* renamed from: g, reason: collision with root package name */
    public int f300913g;

    /* renamed from: h, reason: collision with root package name */
    public int f300914h;

    /* renamed from: i, reason: collision with root package name */
    public float f300915i;

    /* renamed from: m, reason: collision with root package name */
    public float f300916m;

    /* renamed from: n, reason: collision with root package name */
    public int f300917n;

    /* renamed from: o, reason: collision with root package name */
    public int f300918o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f300919p;

    /* renamed from: q, reason: collision with root package name */
    public long f300920q;

    /* renamed from: r, reason: collision with root package name */
    public byte f300921r;

    public e0(q5 q5Var, c0 c0Var) {
        super(q5Var);
        this.f300921r = (byte) -1;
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
        return Float.floatToIntBits(this.f300910d) == Float.floatToIntBits(e0Var.f300910d) && this.f300911e == e0Var.f300911e && this.f300912f == e0Var.f300912f && this.f300913g == e0Var.f300913g && this.f300914h == e0Var.f300914h && Float.floatToIntBits(this.f300915i) == Float.floatToIntBits(e0Var.f300915i) && Float.floatToIntBits(this.f300916m) == Float.floatToIntBits(e0Var.f300916m) && this.f300917n == e0Var.f300917n && this.f300918o == e0Var.f300918o && this.f300919p == e0Var.f300919p && this.f300920q == e0Var.f300920q && this.unknownFields.equals(e0Var.unknownFields);
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public d0 toBuilder() {
        if (this == f300908s) {
            return new d0(null);
        }
        d0 d0Var = new d0(null);
        d0Var.e(this);
        return d0Var;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return f300908s;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public int getSerializedSize() {
        int i16 = this.memoizedSize;
        if (i16 != -1) {
            return i16;
        }
        float f16 = this.f300910d;
        int i17 = f16 != 0.0f ? 0 + com.google.protobuf.k0.i(1, f16) : 0;
        boolean z16 = this.f300911e;
        if (z16) {
            i17 += com.google.protobuf.k0.b(2, z16);
        }
        boolean z17 = this.f300912f;
        if (z17) {
            i17 += com.google.protobuf.k0.b(3, z17);
        }
        int i18 = this.f300913g;
        p pVar = p.PbDefault;
        if (i18 != pVar.getNumber()) {
            i17 += com.google.protobuf.k0.f(4, this.f300913g);
        }
        if (this.f300914h != pVar.getNumber()) {
            i17 += com.google.protobuf.k0.f(5, this.f300914h);
        }
        float f17 = this.f300915i;
        if (f17 != 0.0f) {
            i17 += com.google.protobuf.k0.i(6, f17);
        }
        float f18 = this.f300916m;
        if (f18 != 0.0f) {
            i17 += com.google.protobuf.k0.i(7, f18);
        }
        int i19 = this.f300917n;
        if (i19 != 0) {
            i17 += com.google.protobuf.k0.k(8, i19);
        }
        int i26 = this.f300918o;
        if (i26 != 0) {
            i17 += com.google.protobuf.k0.k(9, i26);
        }
        boolean z18 = this.f300919p;
        if (z18) {
            i17 += com.google.protobuf.k0.b(10, z18);
        }
        long j16 = this.f300920q;
        if (j16 != 0) {
            i17 += com.google.protobuf.k0.m(11, j16);
        }
        int serializedSize = i17 + this.unknownFields.getSerializedSize();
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
        int iHashCode = ((((((((((((((((((((((((((((((((((((((((((((((i1.CTRL_INDEX + r0.f301067y.hashCode()) * 37) + 1) * 53) + Float.floatToIntBits(this.f300910d)) * 37) + 2) * 53) + w6.a(this.f300911e)) * 37) + 3) * 53) + w6.a(this.f300912f)) * 37) + 4) * 53) + this.f300913g) * 37) + 5) * 53) + this.f300914h) * 37) + 6) * 53) + Float.floatToIntBits(this.f300915i)) * 37) + 7) * 53) + Float.floatToIntBits(this.f300916m)) * 37) + 8) * 53) + this.f300917n) * 37) + 9) * 53) + this.f300918o) * 37) + 10) * 53) + w6.a(this.f300919p)) * 37) + 11) * 53) + w6.b(this.f300920q)) * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = r0.f301068z;
        j6Var.c(e0.class, d0.class);
        return j6Var;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.p8
    public final boolean isInitialized() {
        byte b16 = this.f300921r;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        this.f300921r = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public j8 newBuilderForType() {
        return f300908s.toBuilder();
    }

    @Override // com.google.protobuf.l6
    public Object newInstance(k6 k6Var) {
        return new e0();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(com.google.protobuf.k0 k0Var) {
        float f16 = this.f300910d;
        if (f16 != 0.0f) {
            k0Var.G(1, f16);
        }
        boolean z16 = this.f300911e;
        if (z16) {
            k0Var.x(2, z16);
        }
        boolean z17 = this.f300912f;
        if (z17) {
            k0Var.x(3, z17);
        }
        int i16 = this.f300913g;
        p pVar = p.PbDefault;
        if (i16 != pVar.getNumber()) {
            k0Var.H(4, this.f300913g);
        }
        if (this.f300914h != pVar.getNumber()) {
            k0Var.H(5, this.f300914h);
        }
        float f17 = this.f300915i;
        if (f17 != 0.0f) {
            k0Var.G(6, f17);
        }
        float f18 = this.f300916m;
        if (f18 != 0.0f) {
            k0Var.G(7, f18);
        }
        int i17 = this.f300917n;
        if (i17 != 0) {
            k0Var.H(8, i17);
        }
        int i18 = this.f300918o;
        if (i18 != 0) {
            k0Var.H(9, i18);
        }
        boolean z18 = this.f300919p;
        if (z18) {
            k0Var.x(10, z18);
        }
        long j16 = this.f300920q;
        if (j16 != 0) {
            k0Var.T(11, j16);
        }
        this.unknownFields.writeTo(k0Var);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        return f300908s;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public n8 newBuilderForType() {
        return f300908s.toBuilder();
    }

    public e0() {
        this.f300921r = (byte) -1;
        this.f300913g = 0;
        this.f300914h = 0;
    }

    @Override // com.google.protobuf.l6
    public j8 newBuilderForType(r5 r5Var) {
        return new d0(r5Var, null);
    }

    public e0(com.google.protobuf.d0 d0Var, t4 t4Var, c0 c0Var) {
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
                        case 13:
                            this.f300910d = d0Var.r();
                        case 16:
                            this.f300911e = d0Var.l();
                        case 24:
                            this.f300912f = d0Var.l();
                        case 32:
                            this.f300913g = d0Var.o();
                        case 40:
                            this.f300914h = d0Var.o();
                        case 53:
                            this.f300915i = d0Var.r();
                        case PlayerException.EXCEPTION_TYPE_INITLIB /* 61 */:
                            this.f300916m = d0Var.r();
                        case 64:
                            this.f300917n = d0Var.t();
                        case 72:
                            this.f300918o = d0Var.t();
                        case 80:
                            this.f300919p = d0Var.l();
                        case TPCodecParamers.TP_PROFILE_H264_EXTENDED /* 88 */:
                            this.f300920q = d0Var.u();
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
