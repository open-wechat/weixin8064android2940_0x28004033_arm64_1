package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class i63 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f401354d;

    /* renamed from: e, reason: collision with root package name */
    public String f401355e;

    /* renamed from: f, reason: collision with root package name */
    public float f401356f;

    /* renamed from: g, reason: collision with root package name */
    public String f401357g;

    /* renamed from: h, reason: collision with root package name */
    public String f401358h;

    /* renamed from: i, reason: collision with root package name */
    public int f401359i;

    /* renamed from: m, reason: collision with root package name */
    public String f401360m;

    /* renamed from: n, reason: collision with root package name */
    public String f401361n;

    /* renamed from: o, reason: collision with root package name */
    public gu4 f401362o;

    /* renamed from: p, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f401363p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f401364q;

    /* renamed from: r, reason: collision with root package name */
    public int f401365r;

    /* renamed from: s, reason: collision with root package name */
    public long f401366s;

    /* renamed from: t, reason: collision with root package name */
    public cd f401367t;

    /* renamed from: u, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f401368u;

    /* renamed from: v, reason: collision with root package name */
    public pk3 f401369v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f401370w;

    /* renamed from: x, reason: collision with root package name */
    public p76 f401371x;

    /* renamed from: y, reason: collision with root package name */
    public String f401372y;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i63)) {
            return false;
        }
        i63 i63Var = (i63) fVar;
        return oy0.f.a(this.BaseRequest, i63Var.BaseRequest) && oy0.f.a(this.f401354d, i63Var.f401354d) && oy0.f.a(this.f401355e, i63Var.f401355e) && oy0.f.a(Float.valueOf(this.f401356f), Float.valueOf(i63Var.f401356f)) && oy0.f.a(this.f401357g, i63Var.f401357g) && oy0.f.a(this.f401358h, i63Var.f401358h) && oy0.f.a(Integer.valueOf(this.f401359i), Integer.valueOf(i63Var.f401359i)) && oy0.f.a(this.f401360m, i63Var.f401360m) && oy0.f.a(this.f401361n, i63Var.f401361n) && oy0.f.a(this.f401362o, i63Var.f401362o) && oy0.f.a(this.f401363p, i63Var.f401363p) && oy0.f.a(Boolean.valueOf(this.f401364q), Boolean.valueOf(i63Var.f401364q)) && oy0.f.a(Integer.valueOf(this.f401365r), Integer.valueOf(i63Var.f401365r)) && oy0.f.a(Long.valueOf(this.f401366s), Long.valueOf(i63Var.f401366s)) && oy0.f.a(this.f401367t, i63Var.f401367t) && oy0.f.a(this.f401368u, i63Var.f401368u) && oy0.f.a(this.f401369v, i63Var.f401369v) && oy0.f.a(Boolean.valueOf(this.f401370w), Boolean.valueOf(i63Var.f401370w)) && oy0.f.a(this.f401371x, i63Var.f401371x) && oy0.f.a(this.f401372y, i63Var.f401372y);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            String str = this.f401354d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f401355e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.d(4, this.f401356f);
            String str3 = this.f401357g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f401358h;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            aVar.e(7, this.f401359i);
            String str5 = this.f401360m;
            if (str5 != null) {
                aVar.j(8, str5);
            }
            String str6 = this.f401361n;
            if (str6 != null) {
                aVar.j(9, str6);
            }
            gu4 gu4Var = this.f401362o;
            if (gu4Var != null) {
                aVar.i(10, gu4Var.computeSize());
                this.f401362o.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar = this.f401363p;
            if (gVar != null) {
                aVar.b(11, gVar);
            }
            aVar.a(12, this.f401364q);
            aVar.e(13, this.f401365r);
            aVar.h(14, this.f401366s);
            cd cdVar = this.f401367t;
            if (cdVar != null) {
                aVar.i(15, cdVar.computeSize());
                this.f401367t.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f401368u;
            if (gVar2 != null) {
                aVar.b(17, gVar2);
            }
            pk3 pk3Var = this.f401369v;
            if (pk3Var != null) {
                aVar.i(18, pk3Var.computeSize());
                this.f401369v.writeFields(aVar);
            }
            aVar.a(19, this.f401370w);
            p76 p76Var = this.f401371x;
            if (p76Var != null) {
                aVar.i(22, p76Var.computeSize());
                this.f401371x.writeFields(aVar);
            }
            String str7 = this.f401372y;
            if (str7 != null) {
                aVar.j(23, str7);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? gl5.a.i(1, jdVar2.computeSize()) + 0 : 0;
            String str8 = this.f401354d;
            if (str8 != null) {
                i17 += gl5.a.j(2, str8);
            }
            String str9 = this.f401355e;
            if (str9 != null) {
                i17 += gl5.a.j(3, str9);
            }
            int iD = i17 + gl5.a.d(4, this.f401356f);
            String str10 = this.f401357g;
            if (str10 != null) {
                iD += gl5.a.j(5, str10);
            }
            String str11 = this.f401358h;
            if (str11 != null) {
                iD += gl5.a.j(6, str11);
            }
            int iE = iD + gl5.a.e(7, this.f401359i);
            String str12 = this.f401360m;
            if (str12 != null) {
                iE += gl5.a.j(8, str12);
            }
            String str13 = this.f401361n;
            if (str13 != null) {
                iE += gl5.a.j(9, str13);
            }
            gu4 gu4Var2 = this.f401362o;
            if (gu4Var2 != null) {
                iE += gl5.a.i(10, gu4Var2.computeSize());
            }
            com.tencent.mm.protobuf.g gVar3 = this.f401363p;
            if (gVar3 != null) {
                iE += gl5.a.b(11, gVar3);
            }
            int iA = iE + gl5.a.a(12, this.f401364q) + gl5.a.e(13, this.f401365r) + gl5.a.h(14, this.f401366s);
            cd cdVar2 = this.f401367t;
            if (cdVar2 != null) {
                iA += gl5.a.i(15, cdVar2.computeSize());
            }
            com.tencent.mm.protobuf.g gVar4 = this.f401368u;
            if (gVar4 != null) {
                iA += gl5.a.b(17, gVar4);
            }
            pk3 pk3Var2 = this.f401369v;
            if (pk3Var2 != null) {
                iA += gl5.a.i(18, pk3Var2.computeSize());
            }
            int iA2 = iA + gl5.a.a(19, this.f401370w);
            p76 p76Var2 = this.f401371x;
            if (p76Var2 != null) {
                iA2 += gl5.a.i(22, p76Var2.computeSize());
            }
            String str14 = this.f401372y;
            return str14 != null ? iA2 + gl5.a.j(23, str14) : iA2;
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
        i63 i63Var = (i63) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr != null && bArr.length > 0) {
                        jdVar3.parseFrom(bArr);
                    }
                    i63Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                i63Var.f401354d = aVar3.k(iIntValue);
                return 0;
            case 3:
                i63Var.f401355e = aVar3.k(iIntValue);
                return 0;
            case 4:
                i63Var.f401356f = aVar3.f(iIntValue);
                return 0;
            case 5:
                i63Var.f401357g = aVar3.k(iIntValue);
                return 0;
            case 6:
                i63Var.f401358h = aVar3.k(iIntValue);
                return 0;
            case 7:
                i63Var.f401359i = aVar3.g(iIntValue);
                return 0;
            case 8:
                i63Var.f401360m = aVar3.k(iIntValue);
                return 0;
            case 9:
                i63Var.f401361n = aVar3.k(iIntValue);
                return 0;
            case 10:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    gu4 gu4Var3 = new gu4();
                    if (bArr2 != null && bArr2.length > 0) {
                        gu4Var3.parseFrom(bArr2);
                    }
                    i63Var.f401362o = gu4Var3;
                }
                return 0;
            case 11:
                i63Var.f401363p = aVar3.d(iIntValue);
                return 0;
            case 12:
                i63Var.f401364q = aVar3.c(iIntValue);
                return 0;
            case 13:
                i63Var.f401365r = aVar3.g(iIntValue);
                return 0;
            case 14:
                i63Var.f401366s = aVar3.i(iIntValue);
                return 0;
            case 15:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    cd cdVar3 = new cd();
                    if (bArr3 != null && bArr3.length > 0) {
                        cdVar3.parseFrom(bArr3);
                    }
                    i63Var.f401367t = cdVar3;
                }
                return 0;
            case 16:
            case 20:
            case 21:
            default:
                return -1;
            case 17:
                i63Var.f401368u = aVar3.d(iIntValue);
                return 0;
            case 18:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    pk3 pk3Var3 = new pk3();
                    if (bArr4 != null && bArr4.length > 0) {
                        pk3Var3.parseFrom(bArr4);
                    }
                    i63Var.f401369v = pk3Var3;
                }
                return 0;
            case 19:
                i63Var.f401370w = aVar3.c(iIntValue);
                return 0;
            case 22:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    p76 p76Var3 = new p76();
                    if (bArr5 != null && bArr5.length > 0) {
                        p76Var3.parseFrom(bArr5);
                    }
                    i63Var.f401371x = p76Var3;
                }
                return 0;
            case 23:
                i63Var.f401372y = aVar3.k(iIntValue);
                return 0;
        }
    }
}
