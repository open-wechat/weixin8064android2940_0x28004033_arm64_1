package qg1;

/* loaded from: classes13.dex */
public class p extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f336813d;

    /* renamed from: e, reason: collision with root package name */
    public String f336814e;

    /* renamed from: f, reason: collision with root package name */
    public String f336815f;

    /* renamed from: g, reason: collision with root package name */
    public String f336816g;

    /* renamed from: h, reason: collision with root package name */
    public String f336817h;

    /* renamed from: i, reason: collision with root package name */
    public int f336818i;

    /* renamed from: m, reason: collision with root package name */
    public long f336819m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof p)) {
            return false;
        }
        p pVar = (p) fVar;
        return oy0.f.a(this.f336813d, pVar.f336813d) && oy0.f.a(this.f336814e, pVar.f336814e) && oy0.f.a(this.f336815f, pVar.f336815f) && oy0.f.a(this.f336816g, pVar.f336816g) && oy0.f.a(this.f336817h, pVar.f336817h) && oy0.f.a(Integer.valueOf(this.f336818i), Integer.valueOf(pVar.f336818i)) && oy0.f.a(Long.valueOf(this.f336819m), Long.valueOf(pVar.f336819m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f336813d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f336814e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f336815f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f336816g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f336817h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            aVar.e(6, this.f336818i);
            aVar.h(7, this.f336819m);
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f336813d;
            int iJ = str6 != null ? 0 + gl5.a.j(1, str6) : 0;
            String str7 = this.f336814e;
            if (str7 != null) {
                iJ += gl5.a.j(2, str7);
            }
            String str8 = this.f336815f;
            if (str8 != null) {
                iJ += gl5.a.j(3, str8);
            }
            String str9 = this.f336816g;
            if (str9 != null) {
                iJ += gl5.a.j(4, str9);
            }
            String str10 = this.f336817h;
            if (str10 != null) {
                iJ += gl5.a.j(5, str10);
            }
            return iJ + gl5.a.e(6, this.f336818i) + gl5.a.h(7, this.f336819m);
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
        p pVar = (p) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                pVar.f336813d = aVar3.k(iIntValue);
                return 0;
            case 2:
                pVar.f336814e = aVar3.k(iIntValue);
                return 0;
            case 3:
                pVar.f336815f = aVar3.k(iIntValue);
                return 0;
            case 4:
                pVar.f336816g = aVar3.k(iIntValue);
                return 0;
            case 5:
                pVar.f336817h = aVar3.k(iIntValue);
                return 0;
            case 6:
                pVar.f336818i = aVar3.g(iIntValue);
                return 0;
            case 7:
                pVar.f336819m = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
