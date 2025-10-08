package gf5;

/* loaded from: classes2.dex */
public class lm extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f242016d;

    /* renamed from: e, reason: collision with root package name */
    public String f242017e;

    /* renamed from: f, reason: collision with root package name */
    public int f242018f;

    /* renamed from: g, reason: collision with root package name */
    public int f242019g;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f242020h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f242021i = new boolean[6];

    static {
        new lm();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public lm parseFrom(byte[] bArr) {
        return (lm) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof lm)) {
            return false;
        }
        lm lmVar = (lm) fVar;
        return oy0.f.a(Long.valueOf(this.f242016d), Long.valueOf(lmVar.f242016d)) && oy0.f.a(this.f242017e, lmVar.f242017e) && oy0.f.a(Integer.valueOf(this.f242018f), Integer.valueOf(lmVar.f242018f)) && oy0.f.a(Integer.valueOf(this.f242019g), Integer.valueOf(lmVar.f242019g)) && oy0.f.a(this.f242020h, lmVar.f242020h);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new lm();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f242021i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f242016d);
            }
            String str = this.f242017e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            if (zArr[3]) {
                aVar.e(3, this.f242018f);
            }
            if (zArr[4]) {
                aVar.e(4, this.f242019g);
            }
            com.tencent.mm.protobuf.g gVar = this.f242020h;
            if (gVar != null && zArr[5]) {
                aVar.b(5, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? 0 + gl5.a.h(1, this.f242016d) : 0;
            String str2 = this.f242017e;
            if (str2 != null && zArr[2]) {
                iH += gl5.a.j(2, str2);
            }
            if (zArr[3]) {
                iH += gl5.a.e(3, this.f242018f);
            }
            if (zArr[4]) {
                iH += gl5.a.e(4, this.f242019g);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f242020h;
            return (gVar2 == null || !zArr[5]) ? iH : iH + gl5.a.b(5, gVar2);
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
            this.f242016d = aVar3.i(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f242017e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f242018f = aVar3.g(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            this.f242019g = aVar3.g(iIntValue);
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.f242020h = aVar3.d(iIntValue);
        zArr[5] = true;
        return 0;
    }
}
