package wq4;

/* loaded from: classes8.dex */
public class io extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f401758d;

    /* renamed from: e, reason: collision with root package name */
    public String f401759e;

    /* renamed from: f, reason: collision with root package name */
    public String f401760f;

    /* renamed from: g, reason: collision with root package name */
    public String f401761g;

    /* renamed from: h, reason: collision with root package name */
    public String f401762h;

    /* renamed from: i, reason: collision with root package name */
    public String f401763i;

    /* renamed from: m, reason: collision with root package name */
    public String f401764m;

    /* renamed from: n, reason: collision with root package name */
    public String f401765n;

    /* renamed from: o, reason: collision with root package name */
    public int f401766o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof io)) {
            return false;
        }
        io ioVar = (io) fVar;
        return oy0.f.a(Integer.valueOf(this.f401758d), Integer.valueOf(ioVar.f401758d)) && oy0.f.a(this.f401759e, ioVar.f401759e) && oy0.f.a(this.f401760f, ioVar.f401760f) && oy0.f.a(this.f401761g, ioVar.f401761g) && oy0.f.a(this.f401762h, ioVar.f401762h) && oy0.f.a(this.f401763i, ioVar.f401763i) && oy0.f.a(this.f401764m, ioVar.f401764m) && oy0.f.a(this.f401765n, ioVar.f401765n) && oy0.f.a(Integer.valueOf(this.f401766o), Integer.valueOf(ioVar.f401766o));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f401758d);
            String str = this.f401759e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f401760f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f401761g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f401762h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f401763i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            String str6 = this.f401764m;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            String str7 = this.f401765n;
            if (str7 != null) {
                aVar.j(8, str7);
            }
            aVar.e(9, this.f401766o);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f401758d) + 0;
            String str8 = this.f401759e;
            if (str8 != null) {
                iE += gl5.a.j(2, str8);
            }
            String str9 = this.f401760f;
            if (str9 != null) {
                iE += gl5.a.j(3, str9);
            }
            String str10 = this.f401761g;
            if (str10 != null) {
                iE += gl5.a.j(4, str10);
            }
            String str11 = this.f401762h;
            if (str11 != null) {
                iE += gl5.a.j(5, str11);
            }
            String str12 = this.f401763i;
            if (str12 != null) {
                iE += gl5.a.j(6, str12);
            }
            String str13 = this.f401764m;
            if (str13 != null) {
                iE += gl5.a.j(7, str13);
            }
            String str14 = this.f401765n;
            if (str14 != null) {
                iE += gl5.a.j(8, str14);
            }
            return iE + gl5.a.e(9, this.f401766o);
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
        io ioVar = (io) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ioVar.f401758d = aVar3.g(iIntValue);
                return 0;
            case 2:
                ioVar.f401759e = aVar3.k(iIntValue);
                return 0;
            case 3:
                ioVar.f401760f = aVar3.k(iIntValue);
                return 0;
            case 4:
                ioVar.f401761g = aVar3.k(iIntValue);
                return 0;
            case 5:
                ioVar.f401762h = aVar3.k(iIntValue);
                return 0;
            case 6:
                ioVar.f401763i = aVar3.k(iIntValue);
                return 0;
            case 7:
                ioVar.f401764m = aVar3.k(iIntValue);
                return 0;
            case 8:
                ioVar.f401765n = aVar3.k(iIntValue);
                return 0;
            case 9:
                ioVar.f401766o = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
