package com.tencent.wechat.mm.brand_service;

import java.util.LinkedList;

/* loaded from: classes12.dex */
public class j extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f203842d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f203843e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f203844f = 0;

    /* renamed from: g, reason: collision with root package name */
    public String f203845g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f203846h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f203847i = "";

    /* renamed from: m, reason: collision with root package name */
    public int f203848m = 0;

    /* renamed from: n, reason: collision with root package name */
    public int f203849n = 0;

    /* renamed from: o, reason: collision with root package name */
    public String f203850o = "";

    /* renamed from: p, reason: collision with root package name */
    public String f203851p = "";

    /* renamed from: q, reason: collision with root package name */
    public int f203852q = 0;

    /* renamed from: r, reason: collision with root package name */
    public boolean f203853r = false;

    /* renamed from: s, reason: collision with root package name */
    public String f203854s = "";

    /* renamed from: t, reason: collision with root package name */
    public int f203855t = 0;

    /* renamed from: u, reason: collision with root package name */
    public int f203856u = 0;

    /* renamed from: v, reason: collision with root package name */
    public String f203857v = "";

    /* renamed from: w, reason: collision with root package name */
    public String f203858w = "";

    /* renamed from: x, reason: collision with root package name */
    public String f203859x = "";

    /* renamed from: y, reason: collision with root package name */
    public int f203860y = 0;

    /* renamed from: z, reason: collision with root package name */
    public final LinkedList f203861z = new LinkedList();
    public int A = 0;
    public String B = "";
    public boolean C = false;
    public final LinkedList D = new LinkedList();
    public f E = new f();
    public int F = 0;
    public String G = "";
    public String H = "";
    public String I = "";

    /* renamed from: J, reason: collision with root package name */
    public String f203841J = "";
    public c1 K = new c1();

    static {
        new j();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public j parseFrom(byte[] bArr) {
        return (j) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof j)) {
            return false;
        }
        j jVar = (j) fVar;
        return oy0.f.a(this.f203842d, jVar.f203842d) && oy0.f.a(this.f203843e, jVar.f203843e) && oy0.f.a(Long.valueOf(this.f203844f), Long.valueOf(jVar.f203844f)) && oy0.f.a(this.f203845g, jVar.f203845g) && oy0.f.a(this.f203846h, jVar.f203846h) && oy0.f.a(this.f203847i, jVar.f203847i) && oy0.f.a(Integer.valueOf(this.f203848m), Integer.valueOf(jVar.f203848m)) && oy0.f.a(Integer.valueOf(this.f203849n), Integer.valueOf(jVar.f203849n)) && oy0.f.a(this.f203850o, jVar.f203850o) && oy0.f.a(this.f203851p, jVar.f203851p) && oy0.f.a(Integer.valueOf(this.f203852q), Integer.valueOf(jVar.f203852q)) && oy0.f.a(Boolean.valueOf(this.f203853r), Boolean.valueOf(jVar.f203853r)) && oy0.f.a(this.f203854s, jVar.f203854s) && oy0.f.a(Integer.valueOf(this.f203855t), Integer.valueOf(jVar.f203855t)) && oy0.f.a(Integer.valueOf(this.f203856u), Integer.valueOf(jVar.f203856u)) && oy0.f.a(this.f203857v, jVar.f203857v) && oy0.f.a(this.f203858w, jVar.f203858w) && oy0.f.a(this.f203859x, jVar.f203859x) && oy0.f.a(Integer.valueOf(this.f203860y), Integer.valueOf(jVar.f203860y)) && oy0.f.a(this.f203861z, jVar.f203861z) && oy0.f.a(Integer.valueOf(this.A), Integer.valueOf(jVar.A)) && oy0.f.a(this.B, jVar.B) && oy0.f.a(Boolean.valueOf(this.C), Boolean.valueOf(jVar.C)) && oy0.f.a(this.D, jVar.D) && oy0.f.a(this.E, jVar.E) && oy0.f.a(Integer.valueOf(this.F), Integer.valueOf(jVar.F)) && oy0.f.a(this.G, jVar.G) && oy0.f.a(this.H, jVar.H) && oy0.f.a(this.I, jVar.I) && oy0.f.a(this.f203841J, jVar.f203841J) && oy0.f.a(this.K, jVar.K);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new j();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.D;
        LinkedList linkedList2 = this.f203861z;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f203842d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f203843e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.h(3, this.f203844f);
            String str3 = this.f203845g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f203846h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f203847i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            aVar.e(7, this.f203848m);
            aVar.e(8, this.f203849n);
            String str6 = this.f203850o;
            if (str6 != null) {
                aVar.j(9, str6);
            }
            String str7 = this.f203851p;
            if (str7 != null) {
                aVar.j(10, str7);
            }
            aVar.e(11, this.f203852q);
            aVar.a(12, this.f203853r);
            String str8 = this.f203854s;
            if (str8 != null) {
                aVar.j(13, str8);
            }
            aVar.e(14, this.f203855t);
            aVar.e(15, this.f203856u);
            String str9 = this.f203857v;
            if (str9 != null) {
                aVar.j(16, str9);
            }
            String str10 = this.f203858w;
            if (str10 != null) {
                aVar.j(17, str10);
            }
            String str11 = this.f203859x;
            if (str11 != null) {
                aVar.j(18, str11);
            }
            aVar.e(19, this.f203860y);
            aVar.g(20, 1, linkedList2);
            aVar.e(21, this.A);
            String str12 = this.B;
            if (str12 != null) {
                aVar.j(22, str12);
            }
            aVar.a(23, this.C);
            aVar.g(24, 1, linkedList);
            f fVar = this.E;
            if (fVar != null) {
                aVar.i(25, fVar.computeSize());
                this.E.writeFields(aVar);
            }
            aVar.e(26, this.F);
            String str13 = this.G;
            if (str13 != null) {
                aVar.j(27, str13);
            }
            String str14 = this.H;
            if (str14 != null) {
                aVar.j(28, str14);
            }
            String str15 = this.I;
            if (str15 != null) {
                aVar.j(29, str15);
            }
            String str16 = this.f203841J;
            if (str16 != null) {
                aVar.j(30, str16);
            }
            c1 c1Var = this.K;
            if (c1Var != null) {
                aVar.i(31, c1Var.computeSize());
                this.K.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str17 = this.f203842d;
            int iJ = str17 != null ? gl5.a.j(1, str17) + 0 : 0;
            String str18 = this.f203843e;
            if (str18 != null) {
                iJ += gl5.a.j(2, str18);
            }
            int iH = iJ + gl5.a.h(3, this.f203844f);
            String str19 = this.f203845g;
            if (str19 != null) {
                iH += gl5.a.j(4, str19);
            }
            String str20 = this.f203846h;
            if (str20 != null) {
                iH += gl5.a.j(5, str20);
            }
            String str21 = this.f203847i;
            if (str21 != null) {
                iH += gl5.a.j(6, str21);
            }
            int iE = iH + gl5.a.e(7, this.f203848m) + gl5.a.e(8, this.f203849n);
            String str22 = this.f203850o;
            if (str22 != null) {
                iE += gl5.a.j(9, str22);
            }
            String str23 = this.f203851p;
            if (str23 != null) {
                iE += gl5.a.j(10, str23);
            }
            int iE2 = iE + gl5.a.e(11, this.f203852q) + gl5.a.a(12, this.f203853r);
            String str24 = this.f203854s;
            if (str24 != null) {
                iE2 += gl5.a.j(13, str24);
            }
            int iE3 = iE2 + gl5.a.e(14, this.f203855t) + gl5.a.e(15, this.f203856u);
            String str25 = this.f203857v;
            if (str25 != null) {
                iE3 += gl5.a.j(16, str25);
            }
            String str26 = this.f203858w;
            if (str26 != null) {
                iE3 += gl5.a.j(17, str26);
            }
            String str27 = this.f203859x;
            if (str27 != null) {
                iE3 += gl5.a.j(18, str27);
            }
            int iE4 = iE3 + gl5.a.e(19, this.f203860y) + gl5.a.g(20, 1, linkedList2) + gl5.a.e(21, this.A);
            String str28 = this.B;
            if (str28 != null) {
                iE4 += gl5.a.j(22, str28);
            }
            int iA = iE4 + gl5.a.a(23, this.C) + gl5.a.g(24, 1, linkedList);
            f fVar2 = this.E;
            if (fVar2 != null) {
                iA += gl5.a.i(25, fVar2.computeSize());
            }
            int iE5 = iA + gl5.a.e(26, this.F);
            String str29 = this.G;
            if (str29 != null) {
                iE5 += gl5.a.j(27, str29);
            }
            String str30 = this.H;
            if (str30 != null) {
                iE5 += gl5.a.j(28, str30);
            }
            String str31 = this.I;
            if (str31 != null) {
                iE5 += gl5.a.j(29, str31);
            }
            String str32 = this.f203841J;
            if (str32 != null) {
                iE5 += gl5.a.j(30, str32);
            }
            c1 c1Var2 = this.K;
            return c1Var2 != null ? iE5 + gl5.a.i(31, c1Var2.computeSize()) : iE5;
        }
        if (i16 == 2) {
            linkedList2.clear();
            linkedList.clear();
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                this.f203842d = aVar3.k(iIntValue);
                return 0;
            case 2:
                this.f203843e = aVar3.k(iIntValue);
                return 0;
            case 3:
                this.f203844f = aVar3.i(iIntValue);
                return 0;
            case 4:
                this.f203845g = aVar3.k(iIntValue);
                return 0;
            case 5:
                this.f203846h = aVar3.k(iIntValue);
                return 0;
            case 6:
                this.f203847i = aVar3.k(iIntValue);
                return 0;
            case 7:
                this.f203848m = aVar3.g(iIntValue);
                return 0;
            case 8:
                this.f203849n = aVar3.g(iIntValue);
                return 0;
            case 9:
                this.f203850o = aVar3.k(iIntValue);
                return 0;
            case 10:
                this.f203851p = aVar3.k(iIntValue);
                return 0;
            case 11:
                this.f203852q = aVar3.g(iIntValue);
                return 0;
            case 12:
                this.f203853r = aVar3.c(iIntValue);
                return 0;
            case 13:
                this.f203854s = aVar3.k(iIntValue);
                return 0;
            case 14:
                this.f203855t = aVar3.g(iIntValue);
                return 0;
            case 15:
                this.f203856u = aVar3.g(iIntValue);
                return 0;
            case 16:
                this.f203857v = aVar3.k(iIntValue);
                return 0;
            case 17:
                this.f203858w = aVar3.k(iIntValue);
                return 0;
            case 18:
                this.f203859x = aVar3.k(iIntValue);
                return 0;
            case 19:
                this.f203860y = aVar3.g(iIntValue);
                return 0;
            case 20:
                linkedList2.add(aVar3.k(iIntValue));
                return 0;
            case 21:
                this.A = aVar3.g(iIntValue);
                return 0;
            case 22:
                this.B = aVar3.k(iIntValue);
                return 0;
            case 23:
                this.C = aVar3.c(iIntValue);
                return 0;
            case 24:
                linkedList.add(aVar3.k(iIntValue));
                return 0;
            case 25:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    f fVar3 = new f();
                    if (bArr != null && bArr.length > 0) {
                        fVar3.parseFrom(bArr);
                    }
                    this.E = fVar3;
                }
                return 0;
            case 26:
                this.F = aVar3.g(iIntValue);
                return 0;
            case 27:
                this.G = aVar3.k(iIntValue);
                return 0;
            case 28:
                this.H = aVar3.k(iIntValue);
                return 0;
            case 29:
                this.I = aVar3.k(iIntValue);
                return 0;
            case 30:
                this.f203841J = aVar3.k(iIntValue);
                return 0;
            case 31:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    c1 c1Var3 = new c1();
                    if (bArr2 != null && bArr2.length > 0) {
                        c1Var3.parseFrom(bArr2);
                    }
                    this.K = c1Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
