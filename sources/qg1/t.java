package qg1;

/* loaded from: classes14.dex */
public class t extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f336843d;

    /* renamed from: e, reason: collision with root package name */
    public String f336844e;

    /* renamed from: f, reason: collision with root package name */
    public String f336845f;

    /* renamed from: g, reason: collision with root package name */
    public String f336846g;

    /* renamed from: h, reason: collision with root package name */
    public long f336847h;

    /* renamed from: i, reason: collision with root package name */
    public long f336848i;

    /* renamed from: m, reason: collision with root package name */
    public String f336849m;

    /* renamed from: n, reason: collision with root package name */
    public String f336850n;

    /* renamed from: o, reason: collision with root package name */
    public String f336851o;

    /* renamed from: p, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f336852p;

    /* renamed from: q, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f336853q;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof t)) {
            return false;
        }
        t tVar = (t) fVar;
        return oy0.f.a(this.f336843d, tVar.f336843d) && oy0.f.a(this.f336844e, tVar.f336844e) && oy0.f.a(this.f336845f, tVar.f336845f) && oy0.f.a(this.f336846g, tVar.f336846g) && oy0.f.a(Long.valueOf(this.f336847h), Long.valueOf(tVar.f336847h)) && oy0.f.a(Long.valueOf(this.f336848i), Long.valueOf(tVar.f336848i)) && oy0.f.a(this.f336849m, tVar.f336849m) && oy0.f.a(this.f336850n, tVar.f336850n) && oy0.f.a(this.f336851o, tVar.f336851o) && oy0.f.a(this.f336852p, tVar.f336852p) && oy0.f.a(this.f336853q, tVar.f336853q);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f336843d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f336844e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f336845f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f336846g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            aVar.h(5, this.f336847h);
            aVar.h(6, this.f336848i);
            String str5 = this.f336849m;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            String str6 = this.f336850n;
            if (str6 != null) {
                aVar.j(8, str6);
            }
            String str7 = this.f336851o;
            if (str7 != null) {
                aVar.j(9, str7);
            }
            com.tencent.mm.protobuf.g gVar = this.f336852p;
            if (gVar != null) {
                aVar.b(10, gVar);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f336853q;
            if (gVar2 != null) {
                aVar.b(11, gVar2);
            }
            return 0;
        }
        if (i16 == 1) {
            String str8 = this.f336843d;
            int iJ = str8 != null ? 0 + gl5.a.j(1, str8) : 0;
            String str9 = this.f336844e;
            if (str9 != null) {
                iJ += gl5.a.j(2, str9);
            }
            String str10 = this.f336845f;
            if (str10 != null) {
                iJ += gl5.a.j(3, str10);
            }
            String str11 = this.f336846g;
            if (str11 != null) {
                iJ += gl5.a.j(4, str11);
            }
            int iH = iJ + gl5.a.h(5, this.f336847h) + gl5.a.h(6, this.f336848i);
            String str12 = this.f336849m;
            if (str12 != null) {
                iH += gl5.a.j(7, str12);
            }
            String str13 = this.f336850n;
            if (str13 != null) {
                iH += gl5.a.j(8, str13);
            }
            String str14 = this.f336851o;
            if (str14 != null) {
                iH += gl5.a.j(9, str14);
            }
            com.tencent.mm.protobuf.g gVar3 = this.f336852p;
            if (gVar3 != null) {
                iH += gl5.a.b(10, gVar3);
            }
            com.tencent.mm.protobuf.g gVar4 = this.f336853q;
            return gVar4 != null ? iH + gl5.a.b(11, gVar4) : iH;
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
        t tVar = (t) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                tVar.f336843d = aVar3.k(iIntValue);
                return 0;
            case 2:
                tVar.f336844e = aVar3.k(iIntValue);
                return 0;
            case 3:
                tVar.f336845f = aVar3.k(iIntValue);
                return 0;
            case 4:
                tVar.f336846g = aVar3.k(iIntValue);
                return 0;
            case 5:
                tVar.f336847h = aVar3.i(iIntValue);
                return 0;
            case 6:
                tVar.f336848i = aVar3.i(iIntValue);
                return 0;
            case 7:
                tVar.f336849m = aVar3.k(iIntValue);
                return 0;
            case 8:
                tVar.f336850n = aVar3.k(iIntValue);
                return 0;
            case 9:
                tVar.f336851o = aVar3.k(iIntValue);
                return 0;
            case 10:
                tVar.f336852p = aVar3.d(iIntValue);
                return 0;
            case 11:
                tVar.f336853q = aVar3.d(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
