package ks1;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class c extends com.tencent.mm.protobuf.f {
    public String A;

    /* renamed from: d, reason: collision with root package name */
    public String f293866d;

    /* renamed from: e, reason: collision with root package name */
    public String f293867e;

    /* renamed from: f, reason: collision with root package name */
    public long f293868f;

    /* renamed from: g, reason: collision with root package name */
    public String f293869g;

    /* renamed from: h, reason: collision with root package name */
    public int f293870h;

    /* renamed from: i, reason: collision with root package name */
    public int f293871i;

    /* renamed from: m, reason: collision with root package name */
    public String f293872m;

    /* renamed from: n, reason: collision with root package name */
    public o f293873n;

    /* renamed from: o, reason: collision with root package name */
    public String f293874o;

    /* renamed from: p, reason: collision with root package name */
    public String f293875p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f293876q;

    /* renamed from: r, reason: collision with root package name */
    public final LinkedList f293877r = new LinkedList();

    /* renamed from: s, reason: collision with root package name */
    public String f293878s;

    /* renamed from: t, reason: collision with root package name */
    public String f293879t;

    /* renamed from: u, reason: collision with root package name */
    public long f293880u;

    /* renamed from: v, reason: collision with root package name */
    public String f293881v;

    /* renamed from: w, reason: collision with root package name */
    public String f293882w;

    /* renamed from: x, reason: collision with root package name */
    public String f293883x;

    /* renamed from: y, reason: collision with root package name */
    public String f293884y;

    /* renamed from: z, reason: collision with root package name */
    public String f293885z;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c)) {
            return false;
        }
        c cVar = (c) fVar;
        return oy0.f.a(this.f293866d, cVar.f293866d) && oy0.f.a(this.f293867e, cVar.f293867e) && oy0.f.a(Long.valueOf(this.f293868f), Long.valueOf(cVar.f293868f)) && oy0.f.a(this.f293869g, cVar.f293869g) && oy0.f.a(Integer.valueOf(this.f293870h), Integer.valueOf(cVar.f293870h)) && oy0.f.a(Integer.valueOf(this.f293871i), Integer.valueOf(cVar.f293871i)) && oy0.f.a(this.f293872m, cVar.f293872m) && oy0.f.a(this.f293873n, cVar.f293873n) && oy0.f.a(this.f293874o, cVar.f293874o) && oy0.f.a(this.f293875p, cVar.f293875p) && oy0.f.a(Boolean.valueOf(this.f293876q), Boolean.valueOf(cVar.f293876q)) && oy0.f.a(this.f293877r, cVar.f293877r) && oy0.f.a(this.f293878s, cVar.f293878s) && oy0.f.a(this.f293879t, cVar.f293879t) && oy0.f.a(Long.valueOf(this.f293880u), Long.valueOf(cVar.f293880u)) && oy0.f.a(this.f293881v, cVar.f293881v) && oy0.f.a(this.f293882w, cVar.f293882w) && oy0.f.a(this.f293883x, cVar.f293883x) && oy0.f.a(this.f293884y, cVar.f293884y) && oy0.f.a(this.f293885z, cVar.f293885z) && oy0.f.a(this.A, cVar.A);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f293877r;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f293866d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f293867e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.h(3, this.f293868f);
            String str3 = this.f293869g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.e(6, this.f293870h);
            aVar.e(7, this.f293871i);
            String str4 = this.f293872m;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            o oVar = this.f293873n;
            if (oVar != null) {
                aVar.i(9, oVar.computeSize());
                this.f293873n.writeFields(aVar);
            }
            String str5 = this.f293874o;
            if (str5 != null) {
                aVar.j(10, str5);
            }
            String str6 = this.f293875p;
            if (str6 != null) {
                aVar.j(11, str6);
            }
            aVar.a(12, this.f293876q);
            aVar.g(13, 8, linkedList);
            String str7 = this.f293878s;
            if (str7 != null) {
                aVar.j(14, str7);
            }
            String str8 = this.f293879t;
            if (str8 != null) {
                aVar.j(15, str8);
            }
            aVar.h(16, this.f293880u);
            String str9 = this.f293881v;
            if (str9 != null) {
                aVar.j(17, str9);
            }
            String str10 = this.f293882w;
            if (str10 != null) {
                aVar.j(19, str10);
            }
            String str11 = this.f293883x;
            if (str11 != null) {
                aVar.j(20, str11);
            }
            String str12 = this.f293884y;
            if (str12 != null) {
                aVar.j(21, str12);
            }
            String str13 = this.f293885z;
            if (str13 != null) {
                aVar.j(22, str13);
            }
            String str14 = this.A;
            if (str14 != null) {
                aVar.j(23, str14);
            }
            return 0;
        }
        if (i16 == 1) {
            String str15 = this.f293866d;
            int iJ = str15 != null ? gl5.a.j(1, str15) + 0 : 0;
            String str16 = this.f293867e;
            if (str16 != null) {
                iJ += gl5.a.j(2, str16);
            }
            int iH = iJ + gl5.a.h(3, this.f293868f);
            String str17 = this.f293869g;
            if (str17 != null) {
                iH += gl5.a.j(4, str17);
            }
            int iE = iH + gl5.a.e(6, this.f293870h) + gl5.a.e(7, this.f293871i);
            String str18 = this.f293872m;
            if (str18 != null) {
                iE += gl5.a.j(8, str18);
            }
            o oVar2 = this.f293873n;
            if (oVar2 != null) {
                iE += gl5.a.i(9, oVar2.computeSize());
            }
            String str19 = this.f293874o;
            if (str19 != null) {
                iE += gl5.a.j(10, str19);
            }
            String str20 = this.f293875p;
            if (str20 != null) {
                iE += gl5.a.j(11, str20);
            }
            int iA = iE + gl5.a.a(12, this.f293876q) + gl5.a.g(13, 8, linkedList);
            String str21 = this.f293878s;
            if (str21 != null) {
                iA += gl5.a.j(14, str21);
            }
            String str22 = this.f293879t;
            if (str22 != null) {
                iA += gl5.a.j(15, str22);
            }
            int iH2 = iA + gl5.a.h(16, this.f293880u);
            String str23 = this.f293881v;
            if (str23 != null) {
                iH2 += gl5.a.j(17, str23);
            }
            String str24 = this.f293882w;
            if (str24 != null) {
                iH2 += gl5.a.j(19, str24);
            }
            String str25 = this.f293883x;
            if (str25 != null) {
                iH2 += gl5.a.j(20, str25);
            }
            String str26 = this.f293884y;
            if (str26 != null) {
                iH2 += gl5.a.j(21, str26);
            }
            String str27 = this.f293885z;
            if (str27 != null) {
                iH2 += gl5.a.j(22, str27);
            }
            String str28 = this.A;
            return str28 != null ? iH2 + gl5.a.j(23, str28) : iH2;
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
        c cVar = (c) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                cVar.f293866d = aVar3.k(iIntValue);
                return 0;
            case 2:
                cVar.f293867e = aVar3.k(iIntValue);
                return 0;
            case 3:
                cVar.f293868f = aVar3.i(iIntValue);
                return 0;
            case 4:
                cVar.f293869g = aVar3.k(iIntValue);
                return 0;
            case 5:
            case 18:
            default:
                return -1;
            case 6:
                cVar.f293870h = aVar3.g(iIntValue);
                return 0;
            case 7:
                cVar.f293871i = aVar3.g(iIntValue);
                return 0;
            case 8:
                cVar.f293872m = aVar3.k(iIntValue);
                return 0;
            case 9:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    o oVar3 = new o();
                    if (bArr2 != null && bArr2.length > 0) {
                        oVar3.parseFrom(bArr2);
                    }
                    cVar.f293873n = oVar3;
                }
                return 0;
            case 10:
                cVar.f293874o = aVar3.k(iIntValue);
                return 0;
            case 11:
                cVar.f293875p = aVar3.k(iIntValue);
                return 0;
            case 12:
                cVar.f293876q = aVar3.c(iIntValue);
                return 0;
            case 13:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    a aVar4 = new a();
                    if (bArr3 != null && bArr3.length > 0) {
                        aVar4.parseFrom(bArr3);
                    }
                    cVar.f293877r.add(aVar4);
                }
                return 0;
            case 14:
                cVar.f293878s = aVar3.k(iIntValue);
                return 0;
            case 15:
                cVar.f293879t = aVar3.k(iIntValue);
                return 0;
            case 16:
                cVar.f293880u = aVar3.i(iIntValue);
                return 0;
            case 17:
                cVar.f293881v = aVar3.k(iIntValue);
                return 0;
            case 19:
                cVar.f293882w = aVar3.k(iIntValue);
                return 0;
            case 20:
                cVar.f293883x = aVar3.k(iIntValue);
                return 0;
            case 21:
                cVar.f293884y = aVar3.k(iIntValue);
                return 0;
            case 22:
                cVar.f293885z = aVar3.k(iIntValue);
                return 0;
            case 23:
                cVar.A = aVar3.k(iIntValue);
                return 0;
        }
    }
}
