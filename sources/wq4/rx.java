package wq4;

/* loaded from: classes4.dex */
public class rx extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f409373d;

    /* renamed from: e, reason: collision with root package name */
    public String f409374e;

    /* renamed from: f, reason: collision with root package name */
    public String f409375f;

    /* renamed from: g, reason: collision with root package name */
    public int f409376g;

    /* renamed from: h, reason: collision with root package name */
    public int f409377h;

    /* renamed from: i, reason: collision with root package name */
    public String f409378i;

    /* renamed from: m, reason: collision with root package name */
    public String f409379m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof rx)) {
            return false;
        }
        rx rxVar = (rx) fVar;
        return oy0.f.a(this.f409373d, rxVar.f409373d) && oy0.f.a(this.f409374e, rxVar.f409374e) && oy0.f.a(this.f409375f, rxVar.f409375f) && oy0.f.a(Integer.valueOf(this.f409376g), Integer.valueOf(rxVar.f409376g)) && oy0.f.a(Integer.valueOf(this.f409377h), Integer.valueOf(rxVar.f409377h)) && oy0.f.a(this.f409378i, rxVar.f409378i) && oy0.f.a(this.f409379m, rxVar.f409379m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f409373d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f409374e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f409375f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.e(4, this.f409376g);
            aVar.e(5, this.f409377h);
            String str4 = this.f409378i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            String str5 = this.f409379m;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f409373d;
            int iJ = str6 != null ? 0 + gl5.a.j(1, str6) : 0;
            String str7 = this.f409374e;
            if (str7 != null) {
                iJ += gl5.a.j(2, str7);
            }
            String str8 = this.f409375f;
            if (str8 != null) {
                iJ += gl5.a.j(3, str8);
            }
            int iE = iJ + gl5.a.e(4, this.f409376g) + gl5.a.e(5, this.f409377h);
            String str9 = this.f409378i;
            if (str9 != null) {
                iE += gl5.a.j(6, str9);
            }
            String str10 = this.f409379m;
            return str10 != null ? iE + gl5.a.j(7, str10) : iE;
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
        rx rxVar = (rx) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                rxVar.f409373d = aVar3.k(iIntValue);
                return 0;
            case 2:
                rxVar.f409374e = aVar3.k(iIntValue);
                return 0;
            case 3:
                rxVar.f409375f = aVar3.k(iIntValue);
                return 0;
            case 4:
                rxVar.f409376g = aVar3.g(iIntValue);
                return 0;
            case 5:
                rxVar.f409377h = aVar3.g(iIntValue);
                return 0;
            case 6:
                rxVar.f409378i = aVar3.k(iIntValue);
                return 0;
            case 7:
                rxVar.f409379m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
