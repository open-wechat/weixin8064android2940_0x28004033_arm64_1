package pp;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class n extends com.tencent.mm.protobuf.f {
    public String A = "fa5151";
    public String B = "ffffff";
    public String C = "f2f2f2";
    public String D = "fa5151";
    public String E = "C84040";

    /* renamed from: d, reason: collision with root package name */
    public int f329315d;

    /* renamed from: e, reason: collision with root package name */
    public String f329316e;

    /* renamed from: f, reason: collision with root package name */
    public String f329317f;

    /* renamed from: g, reason: collision with root package name */
    public String f329318g;

    /* renamed from: h, reason: collision with root package name */
    public String f329319h;

    /* renamed from: i, reason: collision with root package name */
    public String f329320i;

    /* renamed from: m, reason: collision with root package name */
    public int f329321m;

    /* renamed from: n, reason: collision with root package name */
    public p f329322n;

    /* renamed from: o, reason: collision with root package name */
    public String f329323o;

    /* renamed from: p, reason: collision with root package name */
    public int f329324p;

    /* renamed from: q, reason: collision with root package name */
    public p f329325q;

    /* renamed from: r, reason: collision with root package name */
    public int f329326r;

    /* renamed from: s, reason: collision with root package name */
    public String f329327s;

    /* renamed from: t, reason: collision with root package name */
    public String f329328t;

    /* renamed from: u, reason: collision with root package name */
    public long f329329u;

    /* renamed from: v, reason: collision with root package name */
    public o f329330v;

    /* renamed from: w, reason: collision with root package name */
    public String f329331w;

    /* renamed from: x, reason: collision with root package name */
    public String f329332x;

    /* renamed from: y, reason: collision with root package name */
    public String f329333y;

    /* renamed from: z, reason: collision with root package name */
    public String f329334z;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof n)) {
            return false;
        }
        n nVar = (n) fVar;
        return oy0.f.a(Integer.valueOf(this.f329315d), Integer.valueOf(nVar.f329315d)) && oy0.f.a(this.f329316e, nVar.f329316e) && oy0.f.a(this.f329317f, nVar.f329317f) && oy0.f.a(this.f329318g, nVar.f329318g) && oy0.f.a(this.f329319h, nVar.f329319h) && oy0.f.a(this.f329320i, nVar.f329320i) && oy0.f.a(Integer.valueOf(this.f329321m), Integer.valueOf(nVar.f329321m)) && oy0.f.a(this.f329322n, nVar.f329322n) && oy0.f.a(this.f329323o, nVar.f329323o) && oy0.f.a(Integer.valueOf(this.f329324p), Integer.valueOf(nVar.f329324p)) && oy0.f.a(this.f329325q, nVar.f329325q) && oy0.f.a(Integer.valueOf(this.f329326r), Integer.valueOf(nVar.f329326r)) && oy0.f.a(this.f329327s, nVar.f329327s) && oy0.f.a(this.f329328t, nVar.f329328t) && oy0.f.a(Long.valueOf(this.f329329u), Long.valueOf(nVar.f329329u)) && oy0.f.a(this.f329330v, nVar.f329330v) && oy0.f.a(this.f329331w, nVar.f329331w) && oy0.f.a(this.f329332x, nVar.f329332x) && oy0.f.a(this.f329333y, nVar.f329333y) && oy0.f.a(this.f329334z, nVar.f329334z) && oy0.f.a(this.A, nVar.A) && oy0.f.a(this.B, nVar.B) && oy0.f.a(this.C, nVar.C) && oy0.f.a(this.D, nVar.D) && oy0.f.a(this.E, nVar.E);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f329315d);
            String str = this.f329316e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f329317f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f329318g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f329319h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f329320i;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            aVar.e(8, this.f329321m);
            p pVar = this.f329322n;
            if (pVar != null) {
                aVar.i(9, pVar.computeSize());
                this.f329322n.writeFields(aVar);
            }
            String str6 = this.f329323o;
            if (str6 != null) {
                aVar.j(10, str6);
            }
            aVar.e(11, this.f329324p);
            p pVar2 = this.f329325q;
            if (pVar2 != null) {
                aVar.i(12, pVar2.computeSize());
                this.f329325q.writeFields(aVar);
            }
            aVar.e(14, this.f329326r);
            String str7 = this.f329327s;
            if (str7 != null) {
                aVar.j(15, str7);
            }
            String str8 = this.f329328t;
            if (str8 != null) {
                aVar.j(16, str8);
            }
            aVar.h(19, this.f329329u);
            o oVar = this.f329330v;
            if (oVar != null) {
                aVar.i(25, oVar.computeSize());
                this.f329330v.writeFields(aVar);
            }
            String str9 = this.f329331w;
            if (str9 != null) {
                aVar.j(6, str9);
            }
            String str10 = this.f329332x;
            if (str10 != null) {
                aVar.j(13, str10);
            }
            String str11 = this.f329333y;
            if (str11 != null) {
                aVar.j(17, str11);
            }
            String str12 = this.f329334z;
            if (str12 != null) {
                aVar.j(18, str12);
            }
            String str13 = this.A;
            if (str13 != null) {
                aVar.j(20, str13);
            }
            String str14 = this.B;
            if (str14 != null) {
                aVar.j(21, str14);
            }
            String str15 = this.C;
            if (str15 != null) {
                aVar.j(22, str15);
            }
            String str16 = this.D;
            if (str16 != null) {
                aVar.j(23, str16);
            }
            String str17 = this.E;
            if (str17 != null) {
                aVar.j(24, str17);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f329315d) + 0;
            String str18 = this.f329316e;
            if (str18 != null) {
                iE += gl5.a.j(2, str18);
            }
            String str19 = this.f329317f;
            if (str19 != null) {
                iE += gl5.a.j(3, str19);
            }
            String str20 = this.f329318g;
            if (str20 != null) {
                iE += gl5.a.j(4, str20);
            }
            String str21 = this.f329319h;
            if (str21 != null) {
                iE += gl5.a.j(5, str21);
            }
            String str22 = this.f329320i;
            if (str22 != null) {
                iE += gl5.a.j(7, str22);
            }
            int iE2 = iE + gl5.a.e(8, this.f329321m);
            p pVar3 = this.f329322n;
            if (pVar3 != null) {
                iE2 += gl5.a.i(9, pVar3.computeSize());
            }
            String str23 = this.f329323o;
            if (str23 != null) {
                iE2 += gl5.a.j(10, str23);
            }
            int iE3 = iE2 + gl5.a.e(11, this.f329324p);
            p pVar4 = this.f329325q;
            if (pVar4 != null) {
                iE3 += gl5.a.i(12, pVar4.computeSize());
            }
            int iE4 = iE3 + gl5.a.e(14, this.f329326r);
            String str24 = this.f329327s;
            if (str24 != null) {
                iE4 += gl5.a.j(15, str24);
            }
            String str25 = this.f329328t;
            if (str25 != null) {
                iE4 += gl5.a.j(16, str25);
            }
            int iH = iE4 + gl5.a.h(19, this.f329329u);
            o oVar2 = this.f329330v;
            if (oVar2 != null) {
                iH += gl5.a.i(25, oVar2.computeSize());
            }
            String str26 = this.f329331w;
            if (str26 != null) {
                iH += gl5.a.j(6, str26);
            }
            String str27 = this.f329332x;
            if (str27 != null) {
                iH += gl5.a.j(13, str27);
            }
            String str28 = this.f329333y;
            if (str28 != null) {
                iH += gl5.a.j(17, str28);
            }
            String str29 = this.f329334z;
            if (str29 != null) {
                iH += gl5.a.j(18, str29);
            }
            String str30 = this.A;
            if (str30 != null) {
                iH += gl5.a.j(20, str30);
            }
            String str31 = this.B;
            if (str31 != null) {
                iH += gl5.a.j(21, str31);
            }
            String str32 = this.C;
            if (str32 != null) {
                iH += gl5.a.j(22, str32);
            }
            String str33 = this.D;
            if (str33 != null) {
                iH += gl5.a.j(23, str33);
            }
            String str34 = this.E;
            return str34 != null ? iH + gl5.a.j(24, str34) : iH;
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
        n nVar = (n) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                nVar.f329315d = aVar3.g(iIntValue);
                return 0;
            case 2:
                nVar.f329316e = aVar3.k(iIntValue);
                return 0;
            case 3:
                nVar.f329317f = aVar3.k(iIntValue);
                return 0;
            case 4:
                nVar.f329318g = aVar3.k(iIntValue);
                return 0;
            case 5:
                nVar.f329319h = aVar3.k(iIntValue);
                return 0;
            case 6:
                nVar.f329331w = aVar3.k(iIntValue);
                return 0;
            case 7:
                nVar.f329320i = aVar3.k(iIntValue);
                return 0;
            case 8:
                nVar.f329321m = aVar3.g(iIntValue);
                return 0;
            case 9:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    p pVar5 = new p();
                    if (bArr != null && bArr.length > 0) {
                        pVar5.parseFrom(bArr);
                    }
                    nVar.f329322n = pVar5;
                }
                return 0;
            case 10:
                nVar.f329323o = aVar3.k(iIntValue);
                return 0;
            case 11:
                nVar.f329324p = aVar3.g(iIntValue);
                return 0;
            case 12:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    p pVar6 = new p();
                    if (bArr2 != null && bArr2.length > 0) {
                        pVar6.parseFrom(bArr2);
                    }
                    nVar.f329325q = pVar6;
                }
                return 0;
            case 13:
                nVar.f329332x = aVar3.k(iIntValue);
                return 0;
            case 14:
                nVar.f329326r = aVar3.g(iIntValue);
                return 0;
            case 15:
                nVar.f329327s = aVar3.k(iIntValue);
                return 0;
            case 16:
                nVar.f329328t = aVar3.k(iIntValue);
                return 0;
            case 17:
                nVar.f329333y = aVar3.k(iIntValue);
                return 0;
            case 18:
                nVar.f329334z = aVar3.k(iIntValue);
                return 0;
            case 19:
                nVar.f329329u = aVar3.i(iIntValue);
                return 0;
            case 20:
                nVar.A = aVar3.k(iIntValue);
                return 0;
            case 21:
                nVar.B = aVar3.k(iIntValue);
                return 0;
            case 22:
                nVar.C = aVar3.k(iIntValue);
                return 0;
            case 23:
                nVar.D = aVar3.k(iIntValue);
                return 0;
            case 24:
                nVar.E = aVar3.k(iIntValue);
                return 0;
            case 25:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    o oVar3 = new o();
                    if (bArr3 != null && bArr3.length > 0) {
                        oVar3.parseFrom(bArr3);
                    }
                    nVar.f329330v = oVar3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
