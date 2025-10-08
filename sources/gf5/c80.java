package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class c80 extends com.tencent.mm.protobuf.f {
    public String A;
    public String B;
    public boolean D;
    public long E;
    public long F;
    public int G;
    public int H;
    public long I;

    /* renamed from: J, reason: collision with root package name */
    public l70 f238840J;
    public String K;

    /* renamed from: d, reason: collision with root package name */
    public long f238841d;

    /* renamed from: e, reason: collision with root package name */
    public q1 f238842e;

    /* renamed from: f, reason: collision with root package name */
    public dd0 f238843f;

    /* renamed from: g, reason: collision with root package name */
    public d60 f238844g;

    /* renamed from: h, reason: collision with root package name */
    public String f238845h;

    /* renamed from: i, reason: collision with root package name */
    public String f238846i;

    /* renamed from: m, reason: collision with root package name */
    public long f238847m;

    /* renamed from: n, reason: collision with root package name */
    public int f238848n;

    /* renamed from: o, reason: collision with root package name */
    public String f238849o;

    /* renamed from: p, reason: collision with root package name */
    public long f238850p;

    /* renamed from: q, reason: collision with root package name */
    public int f238851q;

    /* renamed from: r, reason: collision with root package name */
    public long f238852r;

    /* renamed from: s, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f238853s;

    /* renamed from: t, reason: collision with root package name */
    public int f238854t;

    /* renamed from: u, reason: collision with root package name */
    public long f238855u;

    /* renamed from: v, reason: collision with root package name */
    public String f238856v;

    /* renamed from: w, reason: collision with root package name */
    public long f238857w;

    /* renamed from: x, reason: collision with root package name */
    public int f238858x;

    /* renamed from: y, reason: collision with root package name */
    public long f238859y;

    /* renamed from: z, reason: collision with root package name */
    public long f238860z;
    public final LinkedList C = new LinkedList();
    public final boolean[] L = new boolean[33];

    static {
        new c80();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public c80 parseFrom(byte[] bArr) {
        return (c80) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c80)) {
            return false;
        }
        c80 c80Var = (c80) fVar;
        return oy0.f.a(Long.valueOf(this.f238841d), Long.valueOf(c80Var.f238841d)) && oy0.f.a(this.f238842e, c80Var.f238842e) && oy0.f.a(this.f238843f, c80Var.f238843f) && oy0.f.a(this.f238844g, c80Var.f238844g) && oy0.f.a(this.f238845h, c80Var.f238845h) && oy0.f.a(this.f238846i, c80Var.f238846i) && oy0.f.a(Long.valueOf(this.f238847m), Long.valueOf(c80Var.f238847m)) && oy0.f.a(Integer.valueOf(this.f238848n), Integer.valueOf(c80Var.f238848n)) && oy0.f.a(this.f238849o, c80Var.f238849o) && oy0.f.a(Long.valueOf(this.f238850p), Long.valueOf(c80Var.f238850p)) && oy0.f.a(Integer.valueOf(this.f238851q), Integer.valueOf(c80Var.f238851q)) && oy0.f.a(Long.valueOf(this.f238852r), Long.valueOf(c80Var.f238852r)) && oy0.f.a(this.f238853s, c80Var.f238853s) && oy0.f.a(Integer.valueOf(this.f238854t), Integer.valueOf(c80Var.f238854t)) && oy0.f.a(Long.valueOf(this.f238855u), Long.valueOf(c80Var.f238855u)) && oy0.f.a(this.f238856v, c80Var.f238856v) && oy0.f.a(Long.valueOf(this.f238857w), Long.valueOf(c80Var.f238857w)) && oy0.f.a(Integer.valueOf(this.f238858x), Integer.valueOf(c80Var.f238858x)) && oy0.f.a(Long.valueOf(this.f238859y), Long.valueOf(c80Var.f238859y)) && oy0.f.a(Long.valueOf(this.f238860z), Long.valueOf(c80Var.f238860z)) && oy0.f.a(this.A, c80Var.A) && oy0.f.a(this.B, c80Var.B) && oy0.f.a(this.C, c80Var.C) && oy0.f.a(Boolean.valueOf(this.D), Boolean.valueOf(c80Var.D)) && oy0.f.a(Long.valueOf(this.E), Long.valueOf(c80Var.E)) && oy0.f.a(Long.valueOf(this.F), Long.valueOf(c80Var.F)) && oy0.f.a(Integer.valueOf(this.G), Integer.valueOf(c80Var.G)) && oy0.f.a(Integer.valueOf(this.H), Integer.valueOf(c80Var.H)) && oy0.f.a(Long.valueOf(this.I), Long.valueOf(c80Var.I)) && oy0.f.a(this.f238840J, c80Var.f238840J) && oy0.f.a(this.K, c80Var.K);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new c80();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.L;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f238841d);
            }
            q1 q1Var = this.f238842e;
            if (q1Var != null && zArr[2]) {
                aVar.i(2, q1Var.computeSize());
                this.f238842e.writeFields(aVar);
            }
            dd0 dd0Var = this.f238843f;
            if (dd0Var != null && zArr[3]) {
                aVar.i(3, dd0Var.computeSize());
                this.f238843f.writeFields(aVar);
            }
            d60 d60Var = this.f238844g;
            if (d60Var != null && zArr[4]) {
                aVar.i(4, d60Var.computeSize());
                this.f238844g.writeFields(aVar);
            }
            String str = this.f238845h;
            if (str != null && zArr[5]) {
                aVar.j(5, str);
            }
            String str2 = this.f238846i;
            if (str2 != null && zArr[6]) {
                aVar.j(6, str2);
            }
            if (zArr[7]) {
                aVar.h(7, this.f238847m);
            }
            if (zArr[8]) {
                aVar.e(8, this.f238848n);
            }
            String str3 = this.f238849o;
            if (str3 != null && zArr[9]) {
                aVar.j(9, str3);
            }
            if (zArr[10]) {
                aVar.h(10, this.f238850p);
            }
            if (zArr[11]) {
                aVar.e(11, this.f238851q);
            }
            if (zArr[12]) {
                aVar.h(12, this.f238852r);
            }
            com.tencent.mm.protobuf.g gVar = this.f238853s;
            if (gVar != null && zArr[13]) {
                aVar.b(13, gVar);
            }
            if (zArr[14]) {
                aVar.e(14, this.f238854t);
            }
            if (zArr[15]) {
                aVar.h(15, this.f238855u);
            }
            String str4 = this.f238856v;
            if (str4 != null && zArr[16]) {
                aVar.j(16, str4);
            }
            if (zArr[17]) {
                aVar.h(17, this.f238857w);
            }
            if (zArr[18]) {
                aVar.e(18, this.f238858x);
            }
            if (zArr[19]) {
                aVar.h(19, this.f238859y);
            }
            if (zArr[20]) {
                aVar.h(20, this.f238860z);
            }
            String str5 = this.A;
            if (str5 != null && zArr[21]) {
                aVar.j(21, str5);
            }
            String str6 = this.B;
            if (str6 != null && zArr[22]) {
                aVar.j(22, str6);
            }
            aVar.g(23, 3, this.C);
            if (zArr[24]) {
                aVar.a(24, this.D);
            }
            if (zArr[25]) {
                aVar.h(25, this.E);
            }
            if (zArr[26]) {
                aVar.h(26, this.F);
            }
            if (zArr[27]) {
                aVar.e(27, this.G);
            }
            if (zArr[28]) {
                aVar.e(28, this.H);
            }
            if (zArr[29]) {
                aVar.h(29, this.I);
            }
            l70 l70Var = this.f238840J;
            if (l70Var != null && zArr[31]) {
                aVar.i(31, l70Var.computeSize());
                this.f238840J.writeFields(aVar);
            }
            String str7 = this.K;
            if (str7 != null && zArr[32]) {
                aVar.j(32, str7);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? gl5.a.h(1, this.f238841d) + 0 : 0;
            q1 q1Var2 = this.f238842e;
            if (q1Var2 != null && zArr[2]) {
                iH += gl5.a.i(2, q1Var2.computeSize());
            }
            dd0 dd0Var2 = this.f238843f;
            if (dd0Var2 != null && zArr[3]) {
                iH += gl5.a.i(3, dd0Var2.computeSize());
            }
            d60 d60Var2 = this.f238844g;
            if (d60Var2 != null && zArr[4]) {
                iH += gl5.a.i(4, d60Var2.computeSize());
            }
            String str8 = this.f238845h;
            if (str8 != null && zArr[5]) {
                iH += gl5.a.j(5, str8);
            }
            String str9 = this.f238846i;
            if (str9 != null && zArr[6]) {
                iH += gl5.a.j(6, str9);
            }
            if (zArr[7]) {
                iH += gl5.a.h(7, this.f238847m);
            }
            if (zArr[8]) {
                iH += gl5.a.e(8, this.f238848n);
            }
            String str10 = this.f238849o;
            if (str10 != null && zArr[9]) {
                iH += gl5.a.j(9, str10);
            }
            if (zArr[10]) {
                iH += gl5.a.h(10, this.f238850p);
            }
            if (zArr[11]) {
                iH += gl5.a.e(11, this.f238851q);
            }
            if (zArr[12]) {
                iH += gl5.a.h(12, this.f238852r);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f238853s;
            if (gVar2 != null && zArr[13]) {
                iH += gl5.a.b(13, gVar2);
            }
            if (zArr[14]) {
                iH += gl5.a.e(14, this.f238854t);
            }
            if (zArr[15]) {
                iH += gl5.a.h(15, this.f238855u);
            }
            String str11 = this.f238856v;
            if (str11 != null && zArr[16]) {
                iH += gl5.a.j(16, str11);
            }
            if (zArr[17]) {
                iH += gl5.a.h(17, this.f238857w);
            }
            if (zArr[18]) {
                iH += gl5.a.e(18, this.f238858x);
            }
            if (zArr[19]) {
                iH += gl5.a.h(19, this.f238859y);
            }
            if (zArr[20]) {
                iH += gl5.a.h(20, this.f238860z);
            }
            String str12 = this.A;
            if (str12 != null && zArr[21]) {
                iH += gl5.a.j(21, str12);
            }
            String str13 = this.B;
            if (str13 != null && zArr[22]) {
                iH += gl5.a.j(22, str13);
            }
            int iG = iH + gl5.a.g(23, 3, this.C);
            if (zArr[24]) {
                iG += gl5.a.a(24, this.D);
            }
            if (zArr[25]) {
                iG += gl5.a.h(25, this.E);
            }
            if (zArr[26]) {
                iG += gl5.a.h(26, this.F);
            }
            if (zArr[27]) {
                iG += gl5.a.e(27, this.G);
            }
            if (zArr[28]) {
                iG += gl5.a.e(28, this.H);
            }
            if (zArr[29]) {
                iG += gl5.a.h(29, this.I);
            }
            l70 l70Var2 = this.f238840J;
            if (l70Var2 != null && zArr[31]) {
                iG += gl5.a.i(31, l70Var2.computeSize());
            }
            String str14 = this.K;
            return (str14 == null || !zArr[32]) ? iG : iG + gl5.a.j(32, str14);
        }
        if (i16 == 2) {
            this.C.clear();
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
                this.f238841d = aVar3.i(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    q1 q1Var3 = new q1();
                    if (bArr != null && bArr.length > 0) {
                        q1Var3.parseFrom(bArr);
                    }
                    this.f238842e = q1Var3;
                }
                zArr[2] = true;
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    dd0 dd0Var3 = new dd0();
                    if (bArr2 != null && bArr2.length > 0) {
                        dd0Var3.parseFrom(bArr2);
                    }
                    this.f238843f = dd0Var3;
                }
                zArr[3] = true;
                return 0;
            case 4:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    d60 d60Var3 = new d60();
                    if (bArr3 != null && bArr3.length > 0) {
                        d60Var3.parseFrom(bArr3);
                    }
                    this.f238844g = d60Var3;
                }
                zArr[4] = true;
                return 0;
            case 5:
                this.f238845h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f238846i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f238847m = aVar3.i(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f238848n = aVar3.g(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f238849o = aVar3.k(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f238850p = aVar3.i(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f238851q = aVar3.g(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f238852r = aVar3.i(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f238853s = aVar3.d(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f238854t = aVar3.g(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                this.f238855u = aVar3.i(iIntValue);
                zArr[15] = true;
                return 0;
            case 16:
                this.f238856v = aVar3.k(iIntValue);
                zArr[16] = true;
                return 0;
            case 17:
                this.f238857w = aVar3.i(iIntValue);
                zArr[17] = true;
                return 0;
            case 18:
                this.f238858x = aVar3.g(iIntValue);
                zArr[18] = true;
                return 0;
            case 19:
                this.f238859y = aVar3.i(iIntValue);
                zArr[19] = true;
                return 0;
            case 20:
                this.f238860z = aVar3.i(iIntValue);
                zArr[20] = true;
                return 0;
            case 21:
                this.A = aVar3.k(iIntValue);
                zArr[21] = true;
                return 0;
            case 22:
                this.B = aVar3.k(iIntValue);
                zArr[22] = true;
                return 0;
            case 23:
                this.C.add(Long.valueOf(aVar3.i(iIntValue)));
                zArr[23] = true;
                return 0;
            case 24:
                this.D = aVar3.c(iIntValue);
                zArr[24] = true;
                return 0;
            case 25:
                this.E = aVar3.i(iIntValue);
                zArr[25] = true;
                return 0;
            case 26:
                this.F = aVar3.i(iIntValue);
                zArr[26] = true;
                return 0;
            case 27:
                this.G = aVar3.g(iIntValue);
                zArr[27] = true;
                return 0;
            case 28:
                this.H = aVar3.g(iIntValue);
                zArr[28] = true;
                return 0;
            case 29:
                this.I = aVar3.i(iIntValue);
                zArr[29] = true;
                return 0;
            case 30:
            default:
                return -1;
            case 31:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    l70 l70Var3 = new l70();
                    if (bArr4 != null && bArr4.length > 0) {
                        l70Var3.parseFrom(bArr4);
                    }
                    this.f238840J = l70Var3;
                }
                zArr[31] = true;
                return 0;
            case 32:
                this.K = aVar3.k(iIntValue);
                zArr[32] = true;
                return 0;
        }
    }
}
