package uq4;

/* loaded from: classes8.dex */
public class d extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f375090d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f375091e;

    /* renamed from: f, reason: collision with root package name */
    public int f375092f;

    /* renamed from: g, reason: collision with root package name */
    public int f375093g;

    /* renamed from: h, reason: collision with root package name */
    public int f375094h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof d)) {
            return false;
        }
        d dVar = (d) fVar;
        return oy0.f.a(Integer.valueOf(this.f375090d), Integer.valueOf(dVar.f375090d)) && oy0.f.a(this.f375091e, dVar.f375091e) && oy0.f.a(Integer.valueOf(this.f375092f), Integer.valueOf(dVar.f375092f)) && oy0.f.a(Integer.valueOf(this.f375093g), Integer.valueOf(dVar.f375093g)) && oy0.f.a(Integer.valueOf(this.f375094h), Integer.valueOf(dVar.f375094h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f375090d);
            com.tencent.mm.protobuf.g gVar = this.f375091e;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            aVar.e(3, this.f375092f);
            aVar.e(4, this.f375093g);
            aVar.e(5, this.f375094h);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f375090d) + 0;
            com.tencent.mm.protobuf.g gVar2 = this.f375091e;
            if (gVar2 != null) {
                iE += gl5.a.b(2, gVar2);
            }
            return iE + gl5.a.e(3, this.f375092f) + gl5.a.e(4, this.f375093g) + gl5.a.e(5, this.f375094h);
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
        d dVar = (d) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            dVar.f375090d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            dVar.f375091e = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            dVar.f375092f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            dVar.f375093g = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        dVar.f375094h = aVar3.g(iIntValue);
        return 0;
    }
}
