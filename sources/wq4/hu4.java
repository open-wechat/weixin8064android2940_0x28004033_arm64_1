package wq4;

/* loaded from: classes10.dex */
public class hu4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f401057d;

    /* renamed from: e, reason: collision with root package name */
    public String f401058e;

    /* renamed from: f, reason: collision with root package name */
    public String f401059f;

    /* renamed from: g, reason: collision with root package name */
    public String f401060g;

    /* renamed from: h, reason: collision with root package name */
    public String f401061h;

    /* renamed from: i, reason: collision with root package name */
    public String f401062i;

    /* renamed from: m, reason: collision with root package name */
    public String f401063m;

    /* renamed from: n, reason: collision with root package name */
    public String f401064n;

    /* renamed from: o, reason: collision with root package name */
    public long f401065o;

    /* renamed from: p, reason: collision with root package name */
    public long f401066p;

    /* renamed from: q, reason: collision with root package name */
    public String f401067q;

    /* renamed from: r, reason: collision with root package name */
    public long f401068r;

    /* renamed from: s, reason: collision with root package name */
    public int f401069s;

    /* renamed from: t, reason: collision with root package name */
    public int f401070t;

    /* renamed from: u, reason: collision with root package name */
    public String f401071u;

    /* renamed from: v, reason: collision with root package name */
    public String f401072v;

    /* renamed from: w, reason: collision with root package name */
    public long f401073w;

    /* renamed from: x, reason: collision with root package name */
    public int f401074x;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof hu4)) {
            return false;
        }
        hu4 hu4Var = (hu4) fVar;
        return oy0.f.a(this.f401057d, hu4Var.f401057d) && oy0.f.a(this.f401058e, hu4Var.f401058e) && oy0.f.a(this.f401059f, hu4Var.f401059f) && oy0.f.a(this.f401060g, hu4Var.f401060g) && oy0.f.a(this.f401061h, hu4Var.f401061h) && oy0.f.a(this.f401062i, hu4Var.f401062i) && oy0.f.a(this.f401063m, hu4Var.f401063m) && oy0.f.a(this.f401064n, hu4Var.f401064n) && oy0.f.a(Long.valueOf(this.f401065o), Long.valueOf(hu4Var.f401065o)) && oy0.f.a(Long.valueOf(this.f401066p), Long.valueOf(hu4Var.f401066p)) && oy0.f.a(this.f401067q, hu4Var.f401067q) && oy0.f.a(Long.valueOf(this.f401068r), Long.valueOf(hu4Var.f401068r)) && oy0.f.a(Integer.valueOf(this.f401069s), Integer.valueOf(hu4Var.f401069s)) && oy0.f.a(Integer.valueOf(this.f401070t), Integer.valueOf(hu4Var.f401070t)) && oy0.f.a(this.f401071u, hu4Var.f401071u) && oy0.f.a(this.f401072v, hu4Var.f401072v) && oy0.f.a(Long.valueOf(this.f401073w), Long.valueOf(hu4Var.f401073w)) && oy0.f.a(Integer.valueOf(this.f401074x), Integer.valueOf(hu4Var.f401074x));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f401057d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f401058e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f401059f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f401060g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f401061h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            String str6 = this.f401062i;
            if (str6 != null) {
                aVar.j(6, str6);
            }
            String str7 = this.f401063m;
            if (str7 != null) {
                aVar.j(7, str7);
            }
            String str8 = this.f401064n;
            if (str8 != null) {
                aVar.j(8, str8);
            }
            aVar.h(9, this.f401065o);
            aVar.h(10, this.f401066p);
            String str9 = this.f401067q;
            if (str9 != null) {
                aVar.j(11, str9);
            }
            aVar.h(12, this.f401068r);
            aVar.e(13, this.f401069s);
            aVar.e(14, this.f401070t);
            String str10 = this.f401071u;
            if (str10 != null) {
                aVar.j(15, str10);
            }
            String str11 = this.f401072v;
            if (str11 != null) {
                aVar.j(16, str11);
            }
            aVar.h(17, this.f401073w);
            aVar.e(18, this.f401074x);
            return 0;
        }
        if (i16 == 1) {
            String str12 = this.f401057d;
            int iJ = str12 != null ? gl5.a.j(1, str12) + 0 : 0;
            String str13 = this.f401058e;
            if (str13 != null) {
                iJ += gl5.a.j(2, str13);
            }
            String str14 = this.f401059f;
            if (str14 != null) {
                iJ += gl5.a.j(3, str14);
            }
            String str15 = this.f401060g;
            if (str15 != null) {
                iJ += gl5.a.j(4, str15);
            }
            String str16 = this.f401061h;
            if (str16 != null) {
                iJ += gl5.a.j(5, str16);
            }
            String str17 = this.f401062i;
            if (str17 != null) {
                iJ += gl5.a.j(6, str17);
            }
            String str18 = this.f401063m;
            if (str18 != null) {
                iJ += gl5.a.j(7, str18);
            }
            String str19 = this.f401064n;
            if (str19 != null) {
                iJ += gl5.a.j(8, str19);
            }
            int iH = iJ + gl5.a.h(9, this.f401065o) + gl5.a.h(10, this.f401066p);
            String str20 = this.f401067q;
            if (str20 != null) {
                iH += gl5.a.j(11, str20);
            }
            int iH2 = iH + gl5.a.h(12, this.f401068r) + gl5.a.e(13, this.f401069s) + gl5.a.e(14, this.f401070t);
            String str21 = this.f401071u;
            if (str21 != null) {
                iH2 += gl5.a.j(15, str21);
            }
            String str22 = this.f401072v;
            if (str22 != null) {
                iH2 += gl5.a.j(16, str22);
            }
            return iH2 + gl5.a.h(17, this.f401073w) + gl5.a.e(18, this.f401074x);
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
        hu4 hu4Var = (hu4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                hu4Var.f401057d = aVar3.k(iIntValue);
                return 0;
            case 2:
                hu4Var.f401058e = aVar3.k(iIntValue);
                return 0;
            case 3:
                hu4Var.f401059f = aVar3.k(iIntValue);
                return 0;
            case 4:
                hu4Var.f401060g = aVar3.k(iIntValue);
                return 0;
            case 5:
                hu4Var.f401061h = aVar3.k(iIntValue);
                return 0;
            case 6:
                hu4Var.f401062i = aVar3.k(iIntValue);
                return 0;
            case 7:
                hu4Var.f401063m = aVar3.k(iIntValue);
                return 0;
            case 8:
                hu4Var.f401064n = aVar3.k(iIntValue);
                return 0;
            case 9:
                hu4Var.f401065o = aVar3.i(iIntValue);
                return 0;
            case 10:
                hu4Var.f401066p = aVar3.i(iIntValue);
                return 0;
            case 11:
                hu4Var.f401067q = aVar3.k(iIntValue);
                return 0;
            case 12:
                hu4Var.f401068r = aVar3.i(iIntValue);
                return 0;
            case 13:
                hu4Var.f401069s = aVar3.g(iIntValue);
                return 0;
            case 14:
                hu4Var.f401070t = aVar3.g(iIntValue);
                return 0;
            case 15:
                hu4Var.f401071u = aVar3.k(iIntValue);
                return 0;
            case 16:
                hu4Var.f401072v = aVar3.k(iIntValue);
                return 0;
            case 17:
                hu4Var.f401073w = aVar3.i(iIntValue);
                return 0;
            case 18:
                hu4Var.f401074x = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
