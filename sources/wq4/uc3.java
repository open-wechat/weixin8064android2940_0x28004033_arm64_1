package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class uc3 extends yf5 {
    public nt3 A;
    public boolean B;
    public boolean C;
    public boolean D;
    public String F;
    public String G;
    public boolean H;
    public qz5 I;

    /* renamed from: d */
    public int f411486d;

    /* renamed from: e */
    public String f411487e;

    /* renamed from: f */
    public String f411488f;

    /* renamed from: g */
    public String f411489g;

    /* renamed from: h */
    public String f411490h;

    /* renamed from: i */
    public String f411491i;

    /* renamed from: m */
    public String f411492m;

    /* renamed from: n */
    public boolean f411493n;

    /* renamed from: o */
    public String f411494o;

    /* renamed from: p */
    public long f411495p;

    /* renamed from: q */
    public boolean f411496q;

    /* renamed from: r */
    public boolean f411497r;

    /* renamed from: s */
    public boolean f411498s;

    /* renamed from: t */
    public String f411499t;

    /* renamed from: u */
    public String f411500u;

    /* renamed from: v */
    public String f411501v;

    /* renamed from: w */
    public String f411502w;

    /* renamed from: x */
    public boolean f411503x;

    /* renamed from: z */
    public boolean f411505z;

    /* renamed from: y */
    public final LinkedList f411504y = new LinkedList();
    public final LinkedList E = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof uc3)) {
            return false;
        }
        uc3 uc3Var = (uc3) fVar;
        return oy0.f.a(this.BaseResponse, uc3Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f411486d), Integer.valueOf(uc3Var.f411486d)) && oy0.f.a(this.f411487e, uc3Var.f411487e) && oy0.f.a(this.f411488f, uc3Var.f411488f) && oy0.f.a(this.f411489g, uc3Var.f411489g) && oy0.f.a(this.f411490h, uc3Var.f411490h) && oy0.f.a(this.f411491i, uc3Var.f411491i) && oy0.f.a(this.f411492m, uc3Var.f411492m) && oy0.f.a(Boolean.valueOf(this.f411493n), Boolean.valueOf(uc3Var.f411493n)) && oy0.f.a(this.f411494o, uc3Var.f411494o) && oy0.f.a(Long.valueOf(this.f411495p), Long.valueOf(uc3Var.f411495p)) && oy0.f.a(Boolean.valueOf(this.f411496q), Boolean.valueOf(uc3Var.f411496q)) && oy0.f.a(Boolean.valueOf(this.f411497r), Boolean.valueOf(uc3Var.f411497r)) && oy0.f.a(Boolean.valueOf(this.f411498s), Boolean.valueOf(uc3Var.f411498s)) && oy0.f.a(this.f411499t, uc3Var.f411499t) && oy0.f.a(this.f411500u, uc3Var.f411500u) && oy0.f.a(this.f411501v, uc3Var.f411501v) && oy0.f.a(this.f411502w, uc3Var.f411502w) && oy0.f.a(Boolean.valueOf(this.f411503x), Boolean.valueOf(uc3Var.f411503x)) && oy0.f.a(this.f411504y, uc3Var.f411504y) && oy0.f.a(Boolean.valueOf(this.f411505z), Boolean.valueOf(uc3Var.f411505z)) && oy0.f.a(this.A, uc3Var.A) && oy0.f.a(Boolean.valueOf(this.B), Boolean.valueOf(uc3Var.B)) && oy0.f.a(Boolean.valueOf(this.C), Boolean.valueOf(uc3Var.C)) && oy0.f.a(Boolean.valueOf(this.D), Boolean.valueOf(uc3Var.D)) && oy0.f.a(this.E, uc3Var.E) && oy0.f.a(this.F, uc3Var.F) && oy0.f.a(this.G, uc3Var.G) && oy0.f.a(Boolean.valueOf(this.H), Boolean.valueOf(uc3Var.H)) && oy0.f.a(this.I, uc3Var.I);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.E;
        LinkedList linkedList2 = this.f411504y;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f411486d);
            String str = this.f411487e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f411488f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f411489g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f411490h;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            String str5 = this.f411491i;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            String str6 = this.f411492m;
            if (str6 != null) {
                aVar.j(8, str6);
            }
            aVar.a(9, this.f411493n);
            String str7 = this.f411494o;
            if (str7 != null) {
                aVar.j(10, str7);
            }
            aVar.h(11, this.f411495p);
            aVar.a(12, this.f411496q);
            aVar.a(13, this.f411497r);
            aVar.a(14, this.f411498s);
            String str8 = this.f411499t;
            if (str8 != null) {
                aVar.j(15, str8);
            }
            String str9 = this.f411500u;
            if (str9 != null) {
                aVar.j(16, str9);
            }
            String str10 = this.f411501v;
            if (str10 != null) {
                aVar.j(17, str10);
            }
            String str11 = this.f411502w;
            if (str11 != null) {
                aVar.j(18, str11);
            }
            aVar.a(19, this.f411503x);
            aVar.g(20, 1, linkedList2);
            aVar.a(21, this.f411505z);
            nt3 nt3Var = this.A;
            if (nt3Var != null) {
                aVar.i(22, nt3Var.computeSize());
                this.A.writeFields(aVar);
            }
            aVar.a(23, this.B);
            aVar.a(26, this.C);
            aVar.a(27, this.D);
            aVar.g(28, 8, linkedList);
            String str12 = this.F;
            if (str12 != null) {
                aVar.j(29, str12);
            }
            String str13 = this.G;
            if (str13 != null) {
                aVar.j(30, str13);
            }
            aVar.a(31, this.H);
            qz5 qz5Var = this.I;
            if (qz5Var != null) {
                aVar.i(32, qz5Var.computeSize());
                this.I.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0) + gl5.a.e(2, this.f411486d);
            String str14 = this.f411487e;
            if (str14 != null) {
                i17 += gl5.a.j(3, str14);
            }
            String str15 = this.f411488f;
            if (str15 != null) {
                i17 += gl5.a.j(4, str15);
            }
            String str16 = this.f411489g;
            if (str16 != null) {
                i17 += gl5.a.j(5, str16);
            }
            String str17 = this.f411490h;
            if (str17 != null) {
                i17 += gl5.a.j(6, str17);
            }
            String str18 = this.f411491i;
            if (str18 != null) {
                i17 += gl5.a.j(7, str18);
            }
            String str19 = this.f411492m;
            if (str19 != null) {
                i17 += gl5.a.j(8, str19);
            }
            int iA = i17 + gl5.a.a(9, this.f411493n);
            String str20 = this.f411494o;
            if (str20 != null) {
                iA += gl5.a.j(10, str20);
            }
            int iH = iA + gl5.a.h(11, this.f411495p) + gl5.a.a(12, this.f411496q) + gl5.a.a(13, this.f411497r) + gl5.a.a(14, this.f411498s);
            String str21 = this.f411499t;
            if (str21 != null) {
                iH += gl5.a.j(15, str21);
            }
            String str22 = this.f411500u;
            if (str22 != null) {
                iH += gl5.a.j(16, str22);
            }
            String str23 = this.f411501v;
            if (str23 != null) {
                iH += gl5.a.j(17, str23);
            }
            String str24 = this.f411502w;
            if (str24 != null) {
                iH += gl5.a.j(18, str24);
            }
            int iA2 = iH + gl5.a.a(19, this.f411503x) + gl5.a.g(20, 1, linkedList2) + gl5.a.a(21, this.f411505z);
            nt3 nt3Var2 = this.A;
            if (nt3Var2 != null) {
                iA2 += gl5.a.i(22, nt3Var2.computeSize());
            }
            int iA3 = iA2 + gl5.a.a(23, this.B) + gl5.a.a(26, this.C) + gl5.a.a(27, this.D) + gl5.a.g(28, 8, linkedList);
            String str25 = this.F;
            if (str25 != null) {
                iA3 += gl5.a.j(29, str25);
            }
            String str26 = this.G;
            if (str26 != null) {
                iA3 += gl5.a.j(30, str26);
            }
            int iA4 = iA3 + gl5.a.a(31, this.H);
            qz5 qz5Var2 = this.I;
            return qz5Var2 != null ? iA4 + gl5.a.i(32, qz5Var2.computeSize()) : iA4;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList2.clear();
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
        uc3 uc3Var = (uc3) objArr[1];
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
                    uc3Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                uc3Var.f411486d = aVar3.g(iIntValue);
                return 0;
            case 3:
                uc3Var.f411487e = aVar3.k(iIntValue);
                return 0;
            case 4:
                uc3Var.f411488f = aVar3.k(iIntValue);
                return 0;
            case 5:
                uc3Var.f411489g = aVar3.k(iIntValue);
                return 0;
            case 6:
                uc3Var.f411490h = aVar3.k(iIntValue);
                return 0;
            case 7:
                uc3Var.f411491i = aVar3.k(iIntValue);
                return 0;
            case 8:
                uc3Var.f411492m = aVar3.k(iIntValue);
                return 0;
            case 9:
                uc3Var.f411493n = aVar3.c(iIntValue);
                return 0;
            case 10:
                uc3Var.f411494o = aVar3.k(iIntValue);
                return 0;
            case 11:
                uc3Var.f411495p = aVar3.i(iIntValue);
                return 0;
            case 12:
                uc3Var.f411496q = aVar3.c(iIntValue);
                return 0;
            case 13:
                uc3Var.f411497r = aVar3.c(iIntValue);
                return 0;
            case 14:
                uc3Var.f411498s = aVar3.c(iIntValue);
                return 0;
            case 15:
                uc3Var.f411499t = aVar3.k(iIntValue);
                return 0;
            case 16:
                uc3Var.f411500u = aVar3.k(iIntValue);
                return 0;
            case 17:
                uc3Var.f411501v = aVar3.k(iIntValue);
                return 0;
            case 18:
                uc3Var.f411502w = aVar3.k(iIntValue);
                return 0;
            case 19:
                uc3Var.f411503x = aVar3.c(iIntValue);
                return 0;
            case 20:
                uc3Var.f411504y.add(aVar3.k(iIntValue));
                return 0;
            case 21:
                uc3Var.f411505z = aVar3.c(iIntValue);
                return 0;
            case 22:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    nt3 nt3Var3 = new nt3();
                    if (bArr3 != null && bArr3.length > 0) {
                        nt3Var3.parseFrom(bArr3);
                    }
                    uc3Var.A = nt3Var3;
                }
                return 0;
            case 23:
                uc3Var.B = aVar3.c(iIntValue);
                return 0;
            case 24:
            case 25:
            default:
                return -1;
            case 26:
                uc3Var.C = aVar3.c(iIntValue);
                return 0;
            case 27:
                uc3Var.D = aVar3.c(iIntValue);
                return 0;
            case 28:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    l75 l75Var = new l75();
                    if (bArr4 != null && bArr4.length > 0) {
                        l75Var.parseFrom(bArr4);
                    }
                    uc3Var.E.add(l75Var);
                }
                return 0;
            case 29:
                uc3Var.F = aVar3.k(iIntValue);
                return 0;
            case 30:
                uc3Var.G = aVar3.k(iIntValue);
                return 0;
            case 31:
                uc3Var.H = aVar3.c(iIntValue);
                return 0;
            case 32:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    qz5 qz5Var3 = new qz5();
                    if (bArr5 != null && bArr5.length > 0) {
                        qz5Var3.parseFrom(bArr5);
                    }
                    uc3Var.I = qz5Var3;
                }
                return 0;
        }
    }
}
