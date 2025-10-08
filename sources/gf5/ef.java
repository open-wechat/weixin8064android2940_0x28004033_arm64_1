package gf5;

/* loaded from: classes2.dex */
public class ef extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f239654d;

    /* renamed from: e, reason: collision with root package name */
    public long f239655e;

    /* renamed from: f, reason: collision with root package name */
    public int f239656f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f239657g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f239658h = new boolean[5];

    static {
        new ef();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ef parseFrom(byte[] bArr) {
        return (ef) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ef)) {
            return false;
        }
        ef efVar = (ef) fVar;
        return oy0.f.a(Long.valueOf(this.f239654d), Long.valueOf(efVar.f239654d)) && oy0.f.a(Long.valueOf(this.f239655e), Long.valueOf(efVar.f239655e)) && oy0.f.a(Integer.valueOf(this.f239656f), Integer.valueOf(efVar.f239656f)) && oy0.f.a(Boolean.valueOf(this.f239657g), Boolean.valueOf(efVar.f239657g));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ef();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f239658h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f239654d);
            }
            if (zArr[2]) {
                aVar.h(2, this.f239655e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f239656f);
            }
            if (zArr[4]) {
                aVar.a(4, this.f239657g);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? 0 + gl5.a.h(1, this.f239654d) : 0;
            if (zArr[2]) {
                iH += gl5.a.h(2, this.f239655e);
            }
            if (zArr[3]) {
                iH += gl5.a.e(3, this.f239656f);
            }
            return zArr[4] ? iH + gl5.a.a(4, this.f239657g) : iH;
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
            this.f239654d = aVar3.i(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f239655e = aVar3.i(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f239656f = aVar3.g(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f239657g = aVar3.c(iIntValue);
        zArr[4] = true;
        return 0;
    }
}
