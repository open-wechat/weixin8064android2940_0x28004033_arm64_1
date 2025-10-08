package gf5;

/* loaded from: classes9.dex */
public class b0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public double f238429d;

    /* renamed from: e */
    public double f238430e;

    /* renamed from: f */
    public double f238431f;

    /* renamed from: g */
    public long f238432g;

    /* renamed from: h */
    public final boolean[] f238433h = new boolean[5];

    static {
        new b0();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) fVar;
        return oy0.f.a(Double.valueOf(this.f238429d), Double.valueOf(b0Var.f238429d)) && oy0.f.a(Double.valueOf(this.f238430e), Double.valueOf(b0Var.f238430e)) && oy0.f.a(Double.valueOf(this.f238431f), Double.valueOf(b0Var.f238431f)) && oy0.f.a(Long.valueOf(this.f238432g), Long.valueOf(b0Var.f238432g));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new b0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f238433h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.c(1, this.f238429d);
            }
            if (zArr[2]) {
                aVar.c(2, this.f238430e);
            }
            if (zArr[3]) {
                aVar.c(3, this.f238431f);
            }
            if (zArr[4]) {
                aVar.h(4, this.f238432g);
            }
            return 0;
        }
        if (i16 == 1) {
            int iC = zArr[1] ? 0 + gl5.a.c(1, this.f238429d) : 0;
            if (zArr[2]) {
                iC += gl5.a.c(2, this.f238430e);
            }
            if (zArr[3]) {
                iC += gl5.a.c(3, this.f238431f);
            }
            return zArr[4] ? iC + gl5.a.h(4, this.f238432g) : iC;
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2)) {
                if (!super.populateBuilderWithField(aVar2, this, nextFieldNumber)) {
                    aVar2.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar3 = (hl5.a) objArr[0];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            this.f238429d = aVar3.e(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f238430e = aVar3.e(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f238431f = aVar3.e(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f238432g = aVar3.i(iIntValue);
        zArr[4] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (b0) super.parseFrom(bArr);
    }
}
