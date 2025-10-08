package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class jj5 extends yf5 {
    public com.tencent.mm.protobuf.g A;
    public boolean B;
    public com.tencent.mm.protobuf.g C;

    /* renamed from: e, reason: collision with root package name */
    public String f402443e;

    /* renamed from: f, reason: collision with root package name */
    public String f402444f;

    /* renamed from: g, reason: collision with root package name */
    public String f402445g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f402446h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f402447i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f402448m;

    /* renamed from: o, reason: collision with root package name */
    public boolean f402450o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f402451p;

    /* renamed from: q, reason: collision with root package name */
    public int f402452q;

    /* renamed from: r, reason: collision with root package name */
    public int f402453r;

    /* renamed from: s, reason: collision with root package name */
    public String f402454s;

    /* renamed from: t, reason: collision with root package name */
    public String f402455t;

    /* renamed from: u, reason: collision with root package name */
    public String f402456u;

    /* renamed from: v, reason: collision with root package name */
    public String f402457v;

    /* renamed from: w, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f402458w;

    /* renamed from: x, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f402459x;

    /* renamed from: y, reason: collision with root package name */
    public zl4 f402460y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f402461z;

    /* renamed from: d, reason: collision with root package name */
    public LinkedList f402442d = new LinkedList();

    /* renamed from: n, reason: collision with root package name */
    public LinkedList f402449n = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof jj5)) {
            return false;
        }
        jj5 jj5Var = (jj5) fVar;
        return oy0.f.a(this.BaseResponse, jj5Var.BaseResponse) && oy0.f.a(this.f402442d, jj5Var.f402442d) && oy0.f.a(this.f402443e, jj5Var.f402443e) && oy0.f.a(this.f402444f, jj5Var.f402444f) && oy0.f.a(this.f402445g, jj5Var.f402445g) && oy0.f.a(Boolean.valueOf(this.f402446h), Boolean.valueOf(jj5Var.f402446h)) && oy0.f.a(Boolean.valueOf(this.f402447i), Boolean.valueOf(jj5Var.f402447i)) && oy0.f.a(Boolean.valueOf(this.f402448m), Boolean.valueOf(jj5Var.f402448m)) && oy0.f.a(this.f402449n, jj5Var.f402449n) && oy0.f.a(Boolean.valueOf(this.f402450o), Boolean.valueOf(jj5Var.f402450o)) && oy0.f.a(Boolean.valueOf(this.f402451p), Boolean.valueOf(jj5Var.f402451p)) && oy0.f.a(Integer.valueOf(this.f402452q), Integer.valueOf(jj5Var.f402452q)) && oy0.f.a(Integer.valueOf(this.f402453r), Integer.valueOf(jj5Var.f402453r)) && oy0.f.a(this.f402454s, jj5Var.f402454s) && oy0.f.a(this.f402455t, jj5Var.f402455t) && oy0.f.a(this.f402456u, jj5Var.f402456u) && oy0.f.a(this.f402457v, jj5Var.f402457v) && oy0.f.a(this.f402458w, jj5Var.f402458w) && oy0.f.a(this.f402459x, jj5Var.f402459x) && oy0.f.a(this.f402460y, jj5Var.f402460y) && oy0.f.a(Boolean.valueOf(this.f402461z), Boolean.valueOf(jj5Var.f402461z)) && oy0.f.a(this.A, jj5Var.A) && oy0.f.a(Boolean.valueOf(this.B), Boolean.valueOf(jj5Var.B)) && oy0.f.a(this.C, jj5Var.C);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.g(3, 8, this.f402442d);
            String str = this.f402443e;
            if (str != null) {
                aVar.j(4, str);
            }
            String str2 = this.f402444f;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f402445g;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            aVar.a(8, this.f402446h);
            aVar.a(9, this.f402447i);
            aVar.a(10, this.f402448m);
            aVar.g(11, 8, this.f402449n);
            aVar.a(12, this.f402450o);
            aVar.a(13, this.f402451p);
            aVar.e(14, this.f402452q);
            aVar.e(15, this.f402453r);
            String str4 = this.f402454s;
            if (str4 != null) {
                aVar.j(16, str4);
            }
            String str5 = this.f402455t;
            if (str5 != null) {
                aVar.j(17, str5);
            }
            String str6 = this.f402456u;
            if (str6 != null) {
                aVar.j(20, str6);
            }
            String str7 = this.f402457v;
            if (str7 != null) {
                aVar.j(21, str7);
            }
            com.tencent.mm.protobuf.g gVar = this.f402458w;
            if (gVar != null) {
                aVar.b(22, gVar);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f402459x;
            if (gVar2 != null) {
                aVar.b(24, gVar2);
            }
            zl4 zl4Var = this.f402460y;
            if (zl4Var != null) {
                aVar.i(25, zl4Var.computeSize());
                this.f402460y.writeFields(aVar);
            }
            aVar.a(26, this.f402461z);
            com.tencent.mm.protobuf.g gVar3 = this.A;
            if (gVar3 != null) {
                aVar.b(27, gVar3);
            }
            aVar.a(28, this.B);
            com.tencent.mm.protobuf.g gVar4 = this.C;
            if (gVar4 != null) {
                aVar.b(29, gVar4);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0) + gl5.a.g(3, 8, this.f402442d);
            String str8 = this.f402443e;
            if (str8 != null) {
                i17 += gl5.a.j(4, str8);
            }
            String str9 = this.f402444f;
            if (str9 != null) {
                i17 += gl5.a.j(5, str9);
            }
            String str10 = this.f402445g;
            if (str10 != null) {
                i17 += gl5.a.j(6, str10);
            }
            int iA = i17 + gl5.a.a(8, this.f402446h) + gl5.a.a(9, this.f402447i) + gl5.a.a(10, this.f402448m) + gl5.a.g(11, 8, this.f402449n) + gl5.a.a(12, this.f402450o) + gl5.a.a(13, this.f402451p) + gl5.a.e(14, this.f402452q) + gl5.a.e(15, this.f402453r);
            String str11 = this.f402454s;
            if (str11 != null) {
                iA += gl5.a.j(16, str11);
            }
            String str12 = this.f402455t;
            if (str12 != null) {
                iA += gl5.a.j(17, str12);
            }
            String str13 = this.f402456u;
            if (str13 != null) {
                iA += gl5.a.j(20, str13);
            }
            String str14 = this.f402457v;
            if (str14 != null) {
                iA += gl5.a.j(21, str14);
            }
            com.tencent.mm.protobuf.g gVar5 = this.f402458w;
            if (gVar5 != null) {
                iA += gl5.a.b(22, gVar5);
            }
            com.tencent.mm.protobuf.g gVar6 = this.f402459x;
            if (gVar6 != null) {
                iA += gl5.a.b(24, gVar6);
            }
            zl4 zl4Var2 = this.f402460y;
            if (zl4Var2 != null) {
                iA += gl5.a.i(25, zl4Var2.computeSize());
            }
            int iA2 = iA + gl5.a.a(26, this.f402461z);
            com.tencent.mm.protobuf.g gVar7 = this.A;
            if (gVar7 != null) {
                iA2 += gl5.a.b(27, gVar7);
            }
            int iA3 = iA2 + gl5.a.a(28, this.B);
            com.tencent.mm.protobuf.g gVar8 = this.C;
            return gVar8 != null ? iA3 + gl5.a.b(29, gVar8) : iA3;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f402442d.clear();
            this.f402449n.clear();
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
        jj5 jj5Var = (jj5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr2 != null && bArr2.length > 0) {
                        kdVar3.parseFrom(bArr2);
                    }
                    jj5Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
            case 7:
            case 18:
            case 19:
            case 23:
            default:
                return -1;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    yl4 yl4Var = new yl4();
                    if (bArr3 != null && bArr3.length > 0) {
                        yl4Var.parseFrom(bArr3);
                    }
                    jj5Var.f402442d.add(yl4Var);
                }
                return 0;
            case 4:
                jj5Var.f402443e = aVar3.k(iIntValue);
                return 0;
            case 5:
                jj5Var.f402444f = aVar3.k(iIntValue);
                return 0;
            case 6:
                jj5Var.f402445g = aVar3.k(iIntValue);
                return 0;
            case 8:
                jj5Var.f402446h = aVar3.c(iIntValue);
                return 0;
            case 9:
                jj5Var.f402447i = aVar3.c(iIntValue);
                return 0;
            case 10:
                jj5Var.f402448m = aVar3.c(iIntValue);
                return 0;
            case 11:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    vl4 vl4Var = new vl4();
                    if (bArr4 != null && bArr4.length > 0) {
                        vl4Var.parseFrom(bArr4);
                    }
                    jj5Var.f402449n.add(vl4Var);
                }
                return 0;
            case 12:
                jj5Var.f402450o = aVar3.c(iIntValue);
                return 0;
            case 13:
                jj5Var.f402451p = aVar3.c(iIntValue);
                return 0;
            case 14:
                jj5Var.f402452q = aVar3.g(iIntValue);
                return 0;
            case 15:
                jj5Var.f402453r = aVar3.g(iIntValue);
                return 0;
            case 16:
                jj5Var.f402454s = aVar3.k(iIntValue);
                return 0;
            case 17:
                jj5Var.f402455t = aVar3.k(iIntValue);
                return 0;
            case 20:
                jj5Var.f402456u = aVar3.k(iIntValue);
                return 0;
            case 21:
                jj5Var.f402457v = aVar3.k(iIntValue);
                return 0;
            case 22:
                jj5Var.f402458w = aVar3.d(iIntValue);
                return 0;
            case 24:
                jj5Var.f402459x = aVar3.d(iIntValue);
                return 0;
            case 25:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    zl4 zl4Var3 = new zl4();
                    if (bArr5 != null && bArr5.length > 0) {
                        zl4Var3.parseFrom(bArr5);
                    }
                    jj5Var.f402460y = zl4Var3;
                }
                return 0;
            case 26:
                jj5Var.f402461z = aVar3.c(iIntValue);
                return 0;
            case 27:
                jj5Var.A = aVar3.d(iIntValue);
                return 0;
            case 28:
                jj5Var.B = aVar3.c(iIntValue);
                return 0;
            case 29:
                jj5Var.C = aVar3.d(iIntValue);
                return 0;
        }
    }
}
