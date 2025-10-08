package wq4;

/* loaded from: classes4.dex */
public class ln3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f404258d;

    /* renamed from: e, reason: collision with root package name */
    public String f404259e;

    /* renamed from: f, reason: collision with root package name */
    public long f404260f;

    /* renamed from: g, reason: collision with root package name */
    public int f404261g;

    /* renamed from: h, reason: collision with root package name */
    public int f404262h;

    /* renamed from: i, reason: collision with root package name */
    public int f404263i;

    /* renamed from: m, reason: collision with root package name */
    public int f404264m;

    /* renamed from: n, reason: collision with root package name */
    public int f404265n;

    /* renamed from: o, reason: collision with root package name */
    public String f404266o;

    /* renamed from: p, reason: collision with root package name */
    public String f404267p;

    /* renamed from: q, reason: collision with root package name */
    public String f404268q;

    /* renamed from: r, reason: collision with root package name */
    public String f404269r;

    /* renamed from: s, reason: collision with root package name */
    public String f404270s;

    /* renamed from: t, reason: collision with root package name */
    public String f404271t;

    /* renamed from: u, reason: collision with root package name */
    public int f404272u;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ln3)) {
            return false;
        }
        ln3 ln3Var = (ln3) fVar;
        return oy0.f.a(this.f404258d, ln3Var.f404258d) && oy0.f.a(this.f404259e, ln3Var.f404259e) && oy0.f.a(Long.valueOf(this.f404260f), Long.valueOf(ln3Var.f404260f)) && oy0.f.a(Integer.valueOf(this.f404261g), Integer.valueOf(ln3Var.f404261g)) && oy0.f.a(Integer.valueOf(this.f404262h), Integer.valueOf(ln3Var.f404262h)) && oy0.f.a(Integer.valueOf(this.f404263i), Integer.valueOf(ln3Var.f404263i)) && oy0.f.a(Integer.valueOf(this.f404264m), Integer.valueOf(ln3Var.f404264m)) && oy0.f.a(Integer.valueOf(this.f404265n), Integer.valueOf(ln3Var.f404265n)) && oy0.f.a(this.f404266o, ln3Var.f404266o) && oy0.f.a(this.f404267p, ln3Var.f404267p) && oy0.f.a(this.f404268q, ln3Var.f404268q) && oy0.f.a(this.f404269r, ln3Var.f404269r) && oy0.f.a(this.f404270s, ln3Var.f404270s) && oy0.f.a(this.f404271t, ln3Var.f404271t) && oy0.f.a(Integer.valueOf(this.f404272u), Integer.valueOf(ln3Var.f404272u));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f404258d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f404259e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.h(3, this.f404260f);
            aVar.e(4, this.f404261g);
            aVar.e(5, this.f404262h);
            aVar.e(6, this.f404263i);
            aVar.e(7, this.f404264m);
            aVar.e(8, this.f404265n);
            String str3 = this.f404266o;
            if (str3 != null) {
                aVar.j(9, str3);
            }
            String str4 = this.f404267p;
            if (str4 != null) {
                aVar.j(10, str4);
            }
            String str5 = this.f404268q;
            if (str5 != null) {
                aVar.j(11, str5);
            }
            String str6 = this.f404269r;
            if (str6 != null) {
                aVar.j(12, str6);
            }
            String str7 = this.f404270s;
            if (str7 != null) {
                aVar.j(13, str7);
            }
            String str8 = this.f404271t;
            if (str8 != null) {
                aVar.j(14, str8);
            }
            aVar.e(15, this.f404272u);
            return 0;
        }
        if (i16 == 1) {
            String str9 = this.f404258d;
            int iJ = str9 != null ? gl5.a.j(1, str9) + 0 : 0;
            String str10 = this.f404259e;
            if (str10 != null) {
                iJ += gl5.a.j(2, str10);
            }
            int iH = iJ + gl5.a.h(3, this.f404260f) + gl5.a.e(4, this.f404261g) + gl5.a.e(5, this.f404262h) + gl5.a.e(6, this.f404263i) + gl5.a.e(7, this.f404264m) + gl5.a.e(8, this.f404265n);
            String str11 = this.f404266o;
            if (str11 != null) {
                iH += gl5.a.j(9, str11);
            }
            String str12 = this.f404267p;
            if (str12 != null) {
                iH += gl5.a.j(10, str12);
            }
            String str13 = this.f404268q;
            if (str13 != null) {
                iH += gl5.a.j(11, str13);
            }
            String str14 = this.f404269r;
            if (str14 != null) {
                iH += gl5.a.j(12, str14);
            }
            String str15 = this.f404270s;
            if (str15 != null) {
                iH += gl5.a.j(13, str15);
            }
            String str16 = this.f404271t;
            if (str16 != null) {
                iH += gl5.a.j(14, str16);
            }
            return iH + gl5.a.e(15, this.f404272u);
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
        ln3 ln3Var = (ln3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ln3Var.f404258d = aVar3.k(iIntValue);
                return 0;
            case 2:
                ln3Var.f404259e = aVar3.k(iIntValue);
                return 0;
            case 3:
                ln3Var.f404260f = aVar3.i(iIntValue);
                return 0;
            case 4:
                ln3Var.f404261g = aVar3.g(iIntValue);
                return 0;
            case 5:
                ln3Var.f404262h = aVar3.g(iIntValue);
                return 0;
            case 6:
                ln3Var.f404263i = aVar3.g(iIntValue);
                return 0;
            case 7:
                ln3Var.f404264m = aVar3.g(iIntValue);
                return 0;
            case 8:
                ln3Var.f404265n = aVar3.g(iIntValue);
                return 0;
            case 9:
                ln3Var.f404266o = aVar3.k(iIntValue);
                return 0;
            case 10:
                ln3Var.f404267p = aVar3.k(iIntValue);
                return 0;
            case 11:
                ln3Var.f404268q = aVar3.k(iIntValue);
                return 0;
            case 12:
                ln3Var.f404269r = aVar3.k(iIntValue);
                return 0;
            case 13:
                ln3Var.f404270s = aVar3.k(iIntValue);
                return 0;
            case 14:
                ln3Var.f404271t = aVar3.k(iIntValue);
                return 0;
            case 15:
                ln3Var.f404272u = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
