package wq4;

/* loaded from: classes7.dex */
public class kw extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f403505d;

    /* renamed from: e, reason: collision with root package name */
    public String f403506e;

    /* renamed from: f, reason: collision with root package name */
    public int f403507f;

    /* renamed from: g, reason: collision with root package name */
    public int f403508g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof kw)) {
            return false;
        }
        kw kwVar = (kw) fVar;
        return oy0.f.a(this.f403505d, kwVar.f403505d) && oy0.f.a(this.f403506e, kwVar.f403506e) && oy0.f.a(Integer.valueOf(this.f403507f), Integer.valueOf(kwVar.f403507f)) && oy0.f.a(Integer.valueOf(this.f403508g), Integer.valueOf(kwVar.f403508g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f403505d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f403506e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f403507f);
            aVar.e(4, this.f403508g);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f403505d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f403506e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            return iJ + gl5.a.e(3, this.f403507f) + gl5.a.e(4, this.f403508g);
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
        kw kwVar = (kw) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            kwVar.f403505d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            kwVar.f403506e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            kwVar.f403507f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        kwVar.f403508g = aVar3.g(iIntValue);
        return 0;
    }
}
