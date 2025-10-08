package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class ec extends com.tencent.mm.protobuf.f {
    public int A;
    public int B;

    /* renamed from: d, reason: collision with root package name */
    public String f239611d;

    /* renamed from: e, reason: collision with root package name */
    public String f239612e;

    /* renamed from: f, reason: collision with root package name */
    public String f239613f;

    /* renamed from: g, reason: collision with root package name */
    public String f239614g;

    /* renamed from: h, reason: collision with root package name */
    public String f239615h;

    /* renamed from: i, reason: collision with root package name */
    public String f239616i;

    /* renamed from: m, reason: collision with root package name */
    public String f239617m;

    /* renamed from: n, reason: collision with root package name */
    public String f239618n;

    /* renamed from: o, reason: collision with root package name */
    public String f239619o;

    /* renamed from: p, reason: collision with root package name */
    public float f239620p;

    /* renamed from: q, reason: collision with root package name */
    public int f239621q;

    /* renamed from: r, reason: collision with root package name */
    public int f239622r;

    /* renamed from: t, reason: collision with root package name */
    public int f239624t;

    /* renamed from: u, reason: collision with root package name */
    public String f239625u;

    /* renamed from: v, reason: collision with root package name */
    public ud f239626v;

    /* renamed from: w, reason: collision with root package name */
    public ud f239627w;

    /* renamed from: x, reason: collision with root package name */
    public ud f239628x;

    /* renamed from: y, reason: collision with root package name */
    public ud f239629y;

    /* renamed from: z, reason: collision with root package name */
    public ud f239630z;

    /* renamed from: s, reason: collision with root package name */
    public final LinkedList f239623s = new LinkedList();
    public final boolean[] C = new boolean[23];

    static {
        new ec();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ec parseFrom(byte[] bArr) {
        return (ec) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ec)) {
            return false;
        }
        ec ecVar = (ec) fVar;
        return oy0.f.a(this.f239611d, ecVar.f239611d) && oy0.f.a(this.f239612e, ecVar.f239612e) && oy0.f.a(this.f239613f, ecVar.f239613f) && oy0.f.a(this.f239614g, ecVar.f239614g) && oy0.f.a(this.f239615h, ecVar.f239615h) && oy0.f.a(this.f239616i, ecVar.f239616i) && oy0.f.a(this.f239617m, ecVar.f239617m) && oy0.f.a(this.f239618n, ecVar.f239618n) && oy0.f.a(this.f239619o, ecVar.f239619o) && oy0.f.a(Float.valueOf(this.f239620p), Float.valueOf(ecVar.f239620p)) && oy0.f.a(Integer.valueOf(this.f239621q), Integer.valueOf(ecVar.f239621q)) && oy0.f.a(Integer.valueOf(this.f239622r), Integer.valueOf(ecVar.f239622r)) && oy0.f.a(this.f239623s, ecVar.f239623s) && oy0.f.a(Integer.valueOf(this.f239624t), Integer.valueOf(ecVar.f239624t)) && oy0.f.a(this.f239625u, ecVar.f239625u) && oy0.f.a(this.f239626v, ecVar.f239626v) && oy0.f.a(this.f239627w, ecVar.f239627w) && oy0.f.a(this.f239628x, ecVar.f239628x) && oy0.f.a(this.f239629y, ecVar.f239629y) && oy0.f.a(this.f239630z, ecVar.f239630z) && oy0.f.a(Integer.valueOf(this.A), Integer.valueOf(ecVar.A)) && oy0.f.a(Integer.valueOf(this.B), Integer.valueOf(ecVar.B));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ec();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        boolean[] zArr = this.C;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f239611d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f239612e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f239613f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            String str4 = this.f239614g;
            if (str4 != null && zArr[4]) {
                aVar.j(4, str4);
            }
            String str5 = this.f239615h;
            if (str5 != null && zArr[5]) {
                aVar.j(5, str5);
            }
            String str6 = this.f239616i;
            if (str6 != null && zArr[6]) {
                aVar.j(6, str6);
            }
            String str7 = this.f239617m;
            if (str7 != null && zArr[7]) {
                aVar.j(7, str7);
            }
            String str8 = this.f239618n;
            if (str8 != null && zArr[8]) {
                aVar.j(8, str8);
            }
            String str9 = this.f239619o;
            if (str9 != null && zArr[9]) {
                aVar.j(9, str9);
            }
            if (zArr[10]) {
                aVar.d(10, this.f239620p);
            }
            if (zArr[11]) {
                aVar.e(11, this.f239621q);
            }
            if (zArr[12]) {
                aVar.e(12, this.f239622r);
            }
            aVar.g(13, 1, this.f239623s);
            if (zArr[14]) {
                aVar.e(14, this.f239624t);
            }
            String str10 = this.f239625u;
            if (str10 != null && zArr[15]) {
                aVar.j(15, str10);
            }
            ud udVar = this.f239626v;
            if (udVar != null && zArr[16]) {
                aVar.i(16, udVar.computeSize());
                this.f239626v.writeFields(aVar);
            }
            ud udVar2 = this.f239627w;
            if (udVar2 != null && zArr[17]) {
                aVar.i(17, udVar2.computeSize());
                this.f239627w.writeFields(aVar);
            }
            ud udVar3 = this.f239628x;
            if (udVar3 != null && zArr[18]) {
                aVar.i(18, udVar3.computeSize());
                this.f239628x.writeFields(aVar);
            }
            ud udVar4 = this.f239629y;
            if (udVar4 != null && zArr[19]) {
                aVar.i(19, udVar4.computeSize());
                this.f239629y.writeFields(aVar);
            }
            ud udVar5 = this.f239630z;
            if (udVar5 != null && zArr[20]) {
                aVar.i(20, udVar5.computeSize());
                this.f239630z.writeFields(aVar);
            }
            if (zArr[21]) {
                aVar.e(21, this.A);
            }
            if (zArr[22]) {
                aVar.e(22, this.B);
            }
            return 0;
        }
        if (i16 == 1) {
            String str11 = this.f239611d;
            if (str11 != null && zArr[1]) {
                iE = gl5.a.j(1, str11) + 0;
            }
            String str12 = this.f239612e;
            if (str12 != null && zArr[2]) {
                iE += gl5.a.j(2, str12);
            }
            String str13 = this.f239613f;
            if (str13 != null && zArr[3]) {
                iE += gl5.a.j(3, str13);
            }
            String str14 = this.f239614g;
            if (str14 != null && zArr[4]) {
                iE += gl5.a.j(4, str14);
            }
            String str15 = this.f239615h;
            if (str15 != null && zArr[5]) {
                iE += gl5.a.j(5, str15);
            }
            String str16 = this.f239616i;
            if (str16 != null && zArr[6]) {
                iE += gl5.a.j(6, str16);
            }
            String str17 = this.f239617m;
            if (str17 != null && zArr[7]) {
                iE += gl5.a.j(7, str17);
            }
            String str18 = this.f239618n;
            if (str18 != null && zArr[8]) {
                iE += gl5.a.j(8, str18);
            }
            String str19 = this.f239619o;
            if (str19 != null && zArr[9]) {
                iE += gl5.a.j(9, str19);
            }
            if (zArr[10]) {
                iE += gl5.a.d(10, this.f239620p);
            }
            if (zArr[11]) {
                iE += gl5.a.e(11, this.f239621q);
            }
            if (zArr[12]) {
                iE += gl5.a.e(12, this.f239622r);
            }
            int iG = iE + gl5.a.g(13, 1, this.f239623s);
            if (zArr[14]) {
                iG += gl5.a.e(14, this.f239624t);
            }
            String str20 = this.f239625u;
            if (str20 != null && zArr[15]) {
                iG += gl5.a.j(15, str20);
            }
            ud udVar6 = this.f239626v;
            if (udVar6 != null && zArr[16]) {
                iG += gl5.a.i(16, udVar6.computeSize());
            }
            ud udVar7 = this.f239627w;
            if (udVar7 != null && zArr[17]) {
                iG += gl5.a.i(17, udVar7.computeSize());
            }
            ud udVar8 = this.f239628x;
            if (udVar8 != null && zArr[18]) {
                iG += gl5.a.i(18, udVar8.computeSize());
            }
            ud udVar9 = this.f239629y;
            if (udVar9 != null && zArr[19]) {
                iG += gl5.a.i(19, udVar9.computeSize());
            }
            ud udVar10 = this.f239630z;
            if (udVar10 != null && zArr[20]) {
                iG += gl5.a.i(20, udVar10.computeSize());
            }
            if (zArr[21]) {
                iG += gl5.a.e(21, this.A);
            }
            return zArr[22] ? iG + gl5.a.e(22, this.B) : iG;
        }
        if (i16 == 2) {
            this.f239623s.clear();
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
                this.f239611d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f239612e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f239613f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f239614g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f239615h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f239616i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f239617m = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f239618n = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f239619o = aVar3.k(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f239620p = aVar3.f(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f239621q = aVar3.g(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f239622r = aVar3.g(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f239623s.add(aVar3.k(iIntValue));
                zArr[13] = true;
                return 0;
            case 14:
                this.f239624t = aVar3.g(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                this.f239625u = aVar3.k(iIntValue);
                zArr[15] = true;
                return 0;
            case 16:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    ud udVar11 = new ud();
                    if (bArr != null && bArr.length > 0) {
                        udVar11.parseFrom(bArr);
                    }
                    this.f239626v = udVar11;
                }
                zArr[16] = true;
                return 0;
            case 17:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    ud udVar12 = new ud();
                    if (bArr2 != null && bArr2.length > 0) {
                        udVar12.parseFrom(bArr2);
                    }
                    this.f239627w = udVar12;
                }
                zArr[17] = true;
                return 0;
            case 18:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    ud udVar13 = new ud();
                    if (bArr3 != null && bArr3.length > 0) {
                        udVar13.parseFrom(bArr3);
                    }
                    this.f239628x = udVar13;
                }
                zArr[18] = true;
                return 0;
            case 19:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    ud udVar14 = new ud();
                    if (bArr4 != null && bArr4.length > 0) {
                        udVar14.parseFrom(bArr4);
                    }
                    this.f239629y = udVar14;
                }
                zArr[19] = true;
                return 0;
            case 20:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                    ud udVar15 = new ud();
                    if (bArr5 != null && bArr5.length > 0) {
                        udVar15.parseFrom(bArr5);
                    }
                    this.f239630z = udVar15;
                }
                zArr[20] = true;
                return 0;
            case 21:
                this.A = aVar3.g(iIntValue);
                zArr[21] = true;
                return 0;
            case 22:
                this.B = aVar3.g(iIntValue);
                zArr[22] = true;
                return 0;
            default:
                return -1;
        }
    }
}
