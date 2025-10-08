package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class kx4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f403541d;

    /* renamed from: e, reason: collision with root package name */
    public float f403542e;

    /* renamed from: f, reason: collision with root package name */
    public String f403543f;

    /* renamed from: g, reason: collision with root package name */
    public String f403544g;

    /* renamed from: h, reason: collision with root package name */
    public String f403545h;

    /* renamed from: i, reason: collision with root package name */
    public String f403546i;

    /* renamed from: m, reason: collision with root package name */
    public String f403547m;

    /* renamed from: n, reason: collision with root package name */
    public String f403548n;

    /* renamed from: o, reason: collision with root package name */
    public String f403549o;

    /* renamed from: p, reason: collision with root package name */
    public String f403550p;

    /* renamed from: q, reason: collision with root package name */
    public float f403551q;

    /* renamed from: r, reason: collision with root package name */
    public int f403552r;

    /* renamed from: s, reason: collision with root package name */
    public String f403553s;

    /* renamed from: t, reason: collision with root package name */
    public final LinkedList f403554t = new LinkedList();

    /* renamed from: u, reason: collision with root package name */
    public String f403555u;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof kx4)) {
            return false;
        }
        kx4 kx4Var = (kx4) fVar;
        return oy0.f.a(this.f403541d, kx4Var.f403541d) && oy0.f.a(Float.valueOf(this.f403542e), Float.valueOf(kx4Var.f403542e)) && oy0.f.a(this.f403543f, kx4Var.f403543f) && oy0.f.a(this.f403544g, kx4Var.f403544g) && oy0.f.a(this.f403545h, kx4Var.f403545h) && oy0.f.a(this.f403546i, kx4Var.f403546i) && oy0.f.a(this.f403547m, kx4Var.f403547m) && oy0.f.a(this.f403548n, kx4Var.f403548n) && oy0.f.a(this.f403549o, kx4Var.f403549o) && oy0.f.a(this.f403550p, kx4Var.f403550p) && oy0.f.a(Float.valueOf(this.f403551q), Float.valueOf(kx4Var.f403551q)) && oy0.f.a(Integer.valueOf(this.f403552r), Integer.valueOf(kx4Var.f403552r)) && oy0.f.a(this.f403553s, kx4Var.f403553s) && oy0.f.a(this.f403554t, kx4Var.f403554t) && oy0.f.a(this.f403555u, kx4Var.f403555u);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f403554t;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f403541d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.d(2, this.f403542e);
            String str2 = this.f403543f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f403544g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f403545h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f403546i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            String str6 = this.f403547m;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            String str7 = this.f403548n;
            if (str7 != null) {
                aVar.j(8, str7);
            }
            String str8 = this.f403549o;
            if (str8 != null) {
                aVar.j(9, str8);
            }
            String str9 = this.f403550p;
            if (str9 != null) {
                aVar.j(10, str9);
            }
            aVar.d(11, this.f403551q);
            aVar.e(12, this.f403552r);
            String str10 = this.f403553s;
            if (str10 != null) {
                aVar.j(13, str10);
            }
            aVar.g(14, 1, linkedList);
            String str11 = this.f403555u;
            if (str11 != null) {
                aVar.j(101, str11);
            }
            return 0;
        }
        if (i16 == 1) {
            String str12 = this.f403541d;
            int iJ = (str12 != null ? gl5.a.j(1, str12) + 0 : 0) + gl5.a.d(2, this.f403542e);
            String str13 = this.f403543f;
            if (str13 != null) {
                iJ += gl5.a.j(3, str13);
            }
            String str14 = this.f403544g;
            if (str14 != null) {
                iJ += gl5.a.j(4, str14);
            }
            String str15 = this.f403545h;
            if (str15 != null) {
                iJ += gl5.a.j(5, str15);
            }
            String str16 = this.f403546i;
            if (str16 != null) {
                iJ += gl5.a.j(6, str16);
            }
            String str17 = this.f403547m;
            if (str17 != null) {
                iJ += gl5.a.j(7, str17);
            }
            String str18 = this.f403548n;
            if (str18 != null) {
                iJ += gl5.a.j(8, str18);
            }
            String str19 = this.f403549o;
            if (str19 != null) {
                iJ += gl5.a.j(9, str19);
            }
            String str20 = this.f403550p;
            if (str20 != null) {
                iJ += gl5.a.j(10, str20);
            }
            int iD = iJ + gl5.a.d(11, this.f403551q) + gl5.a.e(12, this.f403552r);
            String str21 = this.f403553s;
            if (str21 != null) {
                iD += gl5.a.j(13, str21);
            }
            int iG = iD + gl5.a.g(14, 1, linkedList);
            String str22 = this.f403555u;
            return str22 != null ? iG + gl5.a.j(101, str22) : iG;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        kx4 kx4Var = (kx4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 101) {
            kx4Var.f403555u = aVar3.k(iIntValue);
            return 0;
        }
        switch (iIntValue) {
            case 1:
                kx4Var.f403541d = aVar3.k(iIntValue);
                return 0;
            case 2:
                kx4Var.f403542e = aVar3.f(iIntValue);
                return 0;
            case 3:
                kx4Var.f403543f = aVar3.k(iIntValue);
                return 0;
            case 4:
                kx4Var.f403544g = aVar3.k(iIntValue);
                return 0;
            case 5:
                kx4Var.f403545h = aVar3.k(iIntValue);
                return 0;
            case 6:
                kx4Var.f403546i = aVar3.k(iIntValue);
                return 0;
            case 7:
                kx4Var.f403547m = aVar3.k(iIntValue);
                return 0;
            case 8:
                kx4Var.f403548n = aVar3.k(iIntValue);
                return 0;
            case 9:
                kx4Var.f403549o = aVar3.k(iIntValue);
                return 0;
            case 10:
                kx4Var.f403550p = aVar3.k(iIntValue);
                return 0;
            case 11:
                kx4Var.f403551q = aVar3.f(iIntValue);
                return 0;
            case 12:
                kx4Var.f403552r = aVar3.g(iIntValue);
                return 0;
            case 13:
                kx4Var.f403553s = aVar3.k(iIntValue);
                return 0;
            case 14:
                kx4Var.f403554t.add(aVar3.k(iIntValue));
                return 0;
            default:
                return -1;
        }
    }
}
