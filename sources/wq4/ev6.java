package wq4;

/* loaded from: classes4.dex */
public class ev6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f398540d;

    /* renamed from: e, reason: collision with root package name */
    public String f398541e;

    /* renamed from: f, reason: collision with root package name */
    public int f398542f;

    /* renamed from: g, reason: collision with root package name */
    public int f398543g;

    /* renamed from: h, reason: collision with root package name */
    public String f398544h;

    /* renamed from: i, reason: collision with root package name */
    public int f398545i;

    /* renamed from: m, reason: collision with root package name */
    public String f398546m;

    /* renamed from: n, reason: collision with root package name */
    public int f398547n;

    /* renamed from: o, reason: collision with root package name */
    public String f398548o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ev6)) {
            return false;
        }
        ev6 ev6Var = (ev6) fVar;
        return oy0.f.a(this.f398540d, ev6Var.f398540d) && oy0.f.a(this.f398541e, ev6Var.f398541e) && oy0.f.a(Integer.valueOf(this.f398542f), Integer.valueOf(ev6Var.f398542f)) && oy0.f.a(Integer.valueOf(this.f398543g), Integer.valueOf(ev6Var.f398543g)) && oy0.f.a(this.f398544h, ev6Var.f398544h) && oy0.f.a(Integer.valueOf(this.f398545i), Integer.valueOf(ev6Var.f398545i)) && oy0.f.a(this.f398546m, ev6Var.f398546m) && oy0.f.a(Integer.valueOf(this.f398547n), Integer.valueOf(ev6Var.f398547n)) && oy0.f.a(this.f398548o, ev6Var.f398548o);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f398540d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f398541e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f398542f);
            aVar.e(4, this.f398543g);
            String str3 = this.f398544h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.e(6, this.f398545i);
            String str4 = this.f398546m;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            aVar.e(8, this.f398547n);
            String str5 = this.f398548o;
            if (str5 != null) {
                aVar.j(9, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f398540d;
            int iJ = str6 != null ? 0 + gl5.a.j(1, str6) : 0;
            String str7 = this.f398541e;
            if (str7 != null) {
                iJ += gl5.a.j(2, str7);
            }
            int iE = iJ + gl5.a.e(3, this.f398542f) + gl5.a.e(4, this.f398543g);
            String str8 = this.f398544h;
            if (str8 != null) {
                iE += gl5.a.j(5, str8);
            }
            int iE2 = iE + gl5.a.e(6, this.f398545i);
            String str9 = this.f398546m;
            if (str9 != null) {
                iE2 += gl5.a.j(7, str9);
            }
            int iE3 = iE2 + gl5.a.e(8, this.f398547n);
            String str10 = this.f398548o;
            return str10 != null ? iE3 + gl5.a.j(9, str10) : iE3;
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
        ev6 ev6Var = (ev6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ev6Var.f398540d = aVar3.k(iIntValue);
                return 0;
            case 2:
                ev6Var.f398541e = aVar3.k(iIntValue);
                return 0;
            case 3:
                ev6Var.f398542f = aVar3.g(iIntValue);
                return 0;
            case 4:
                ev6Var.f398543g = aVar3.g(iIntValue);
                return 0;
            case 5:
                ev6Var.f398544h = aVar3.k(iIntValue);
                return 0;
            case 6:
                ev6Var.f398545i = aVar3.g(iIntValue);
                return 0;
            case 7:
                ev6Var.f398546m = aVar3.k(iIntValue);
                return 0;
            case 8:
                ev6Var.f398547n = aVar3.g(iIntValue);
                return 0;
            case 9:
                ev6Var.f398548o = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
