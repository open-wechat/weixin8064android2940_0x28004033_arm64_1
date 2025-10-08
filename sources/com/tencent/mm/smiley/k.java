package com.tencent.mm.smiley;

/* loaded from: classes2.dex */
public class k extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f182812d;

    /* renamed from: e, reason: collision with root package name */
    public int f182813e;

    /* renamed from: f, reason: collision with root package name */
    public int f182814f;

    /* renamed from: g, reason: collision with root package name */
    public int f182815g = -1;

    /* renamed from: h, reason: collision with root package name */
    public int f182816h;

    /* renamed from: i, reason: collision with root package name */
    public int f182817i;

    /* renamed from: m, reason: collision with root package name */
    public int f182818m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof k)) {
            return false;
        }
        k kVar = (k) fVar;
        return oy0.f.a(Integer.valueOf(this.f182812d), Integer.valueOf(kVar.f182812d)) && oy0.f.a(Integer.valueOf(this.f182813e), Integer.valueOf(kVar.f182813e)) && oy0.f.a(Integer.valueOf(this.f182814f), Integer.valueOf(kVar.f182814f)) && oy0.f.a(Integer.valueOf(this.f182815g), Integer.valueOf(kVar.f182815g)) && oy0.f.a(Integer.valueOf(this.f182816h), Integer.valueOf(kVar.f182816h)) && oy0.f.a(Integer.valueOf(this.f182817i), Integer.valueOf(kVar.f182817i)) && oy0.f.a(Integer.valueOf(this.f182818m), Integer.valueOf(kVar.f182818m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f182812d);
            aVar.e(2, this.f182813e);
            aVar.e(3, this.f182814f);
            aVar.e(41, this.f182815g);
            aVar.e(5, this.f182816h);
            aVar.e(6, this.f182817i);
            aVar.e(7, this.f182818m);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f182812d) + 0 + gl5.a.e(2, this.f182813e) + gl5.a.e(3, this.f182814f) + gl5.a.e(41, this.f182815g) + gl5.a.e(5, this.f182816h) + gl5.a.e(6, this.f182817i) + gl5.a.e(7, this.f182818m);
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
        k kVar = (k) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            kVar.f182812d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            kVar.f182813e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            kVar.f182814f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 5) {
            kVar.f182816h = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 6) {
            kVar.f182817i = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 7) {
            kVar.f182818m = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 41) {
            return -1;
        }
        kVar.f182815g = aVar3.g(iIntValue);
        return 0;
    }
}
