package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class ah3 extends yf5 {

    /* renamed from: d */
    public String f394772d;

    /* renamed from: e */
    public String f394773e;

    /* renamed from: f */
    public s47 f394774f;

    /* renamed from: i */
    public String f394777i;

    /* renamed from: n */
    public String f394779n;

    /* renamed from: o */
    public String f394780o;

    /* renamed from: r */
    public boolean f394783r;

    /* renamed from: t */
    public boolean f394785t;

    /* renamed from: u */
    public int f394786u;

    /* renamed from: v */
    public String f394787v;

    /* renamed from: x */
    public int f394789x;

    /* renamed from: y */
    public p47 f394790y;

    /* renamed from: z */
    public boolean f394791z;

    /* renamed from: g */
    public final LinkedList f394775g = new LinkedList();

    /* renamed from: h */
    public final LinkedList f394776h = new LinkedList();

    /* renamed from: m */
    public final LinkedList f394778m = new LinkedList();

    /* renamed from: p */
    public final LinkedList f394781p = new LinkedList();

    /* renamed from: q */
    public final LinkedList f394782q = new LinkedList();

    /* renamed from: s */
    public final LinkedList f394784s = new LinkedList();

    /* renamed from: w */
    public final LinkedList f394788w = new LinkedList();
    public final LinkedList A = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ah3)) {
            return false;
        }
        ah3 ah3Var = (ah3) fVar;
        return oy0.f.a(this.BaseResponse, ah3Var.BaseResponse) && oy0.f.a(this.f394772d, ah3Var.f394772d) && oy0.f.a(this.f394773e, ah3Var.f394773e) && oy0.f.a(this.f394774f, ah3Var.f394774f) && oy0.f.a(this.f394775g, ah3Var.f394775g) && oy0.f.a(this.f394776h, ah3Var.f394776h) && oy0.f.a(this.f394777i, ah3Var.f394777i) && oy0.f.a(this.f394778m, ah3Var.f394778m) && oy0.f.a(this.f394779n, ah3Var.f394779n) && oy0.f.a(this.f394780o, ah3Var.f394780o) && oy0.f.a(this.f394781p, ah3Var.f394781p) && oy0.f.a(this.f394782q, ah3Var.f394782q) && oy0.f.a(Boolean.valueOf(this.f394783r), Boolean.valueOf(ah3Var.f394783r)) && oy0.f.a(this.f394784s, ah3Var.f394784s) && oy0.f.a(Boolean.valueOf(this.f394785t), Boolean.valueOf(ah3Var.f394785t)) && oy0.f.a(Integer.valueOf(this.f394786u), Integer.valueOf(ah3Var.f394786u)) && oy0.f.a(this.f394787v, ah3Var.f394787v) && oy0.f.a(this.f394788w, ah3Var.f394788w) && oy0.f.a(Integer.valueOf(this.f394789x), Integer.valueOf(ah3Var.f394789x)) && oy0.f.a(this.f394790y, ah3Var.f394790y) && oy0.f.a(Boolean.valueOf(this.f394791z), Boolean.valueOf(ah3Var.f394791z)) && oy0.f.a(this.A, ah3Var.A);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.A;
        LinkedList linkedList2 = this.f394788w;
        LinkedList linkedList3 = this.f394784s;
        LinkedList linkedList4 = this.f394782q;
        LinkedList linkedList5 = this.f394781p;
        LinkedList linkedList6 = this.f394778m;
        LinkedList linkedList7 = this.f394776h;
        LinkedList linkedList8 = this.f394775g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            String str = this.f394772d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f394773e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            s47 s47Var = this.f394774f;
            if (s47Var != null) {
                aVar.i(4, s47Var.computeSize());
                this.f394774f.writeFields(aVar);
            }
            aVar.g(5, 8, linkedList8);
            aVar.g(6, 8, linkedList7);
            String str3 = this.f394777i;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            aVar.g(8, 1, linkedList6);
            String str4 = this.f394779n;
            if (str4 != null) {
                aVar.j(9, str4);
            }
            String str5 = this.f394780o;
            if (str5 != null) {
                aVar.j(10, str5);
            }
            aVar.g(14, 8, linkedList5);
            aVar.g(15, 8, linkedList4);
            aVar.a(16, this.f394783r);
            aVar.g(17, 8, linkedList3);
            aVar.a(18, this.f394785t);
            aVar.e(19, this.f394786u);
            String str6 = this.f394787v;
            if (str6 != null) {
                aVar.j(20, str6);
            }
            aVar.g(21, 8, linkedList2);
            aVar.e(22, this.f394789x);
            p47 p47Var = this.f394790y;
            if (p47Var != null) {
                aVar.i(23, p47Var.computeSize());
                this.f394790y.writeFields(aVar);
            }
            aVar.a(24, this.f394791z);
            aVar.g(25, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0;
            String str7 = this.f394772d;
            if (str7 != null) {
                i17 += gl5.a.j(2, str7);
            }
            String str8 = this.f394773e;
            if (str8 != null) {
                i17 += gl5.a.j(3, str8);
            }
            s47 s47Var2 = this.f394774f;
            if (s47Var2 != null) {
                i17 += gl5.a.i(4, s47Var2.computeSize());
            }
            int iG = i17 + gl5.a.g(5, 8, linkedList8) + gl5.a.g(6, 8, linkedList7);
            String str9 = this.f394777i;
            if (str9 != null) {
                iG += gl5.a.j(7, str9);
            }
            int iG2 = iG + gl5.a.g(8, 1, linkedList6);
            String str10 = this.f394779n;
            if (str10 != null) {
                iG2 += gl5.a.j(9, str10);
            }
            String str11 = this.f394780o;
            if (str11 != null) {
                iG2 += gl5.a.j(10, str11);
            }
            int iG3 = iG2 + gl5.a.g(14, 8, linkedList5) + gl5.a.g(15, 8, linkedList4) + gl5.a.a(16, this.f394783r) + gl5.a.g(17, 8, linkedList3) + gl5.a.a(18, this.f394785t) + gl5.a.e(19, this.f394786u);
            String str12 = this.f394787v;
            if (str12 != null) {
                iG3 += gl5.a.j(20, str12);
            }
            int iG4 = iG3 + gl5.a.g(21, 8, linkedList2) + gl5.a.e(22, this.f394789x);
            p47 p47Var2 = this.f394790y;
            if (p47Var2 != null) {
                iG4 += gl5.a.i(23, p47Var2.computeSize());
            }
            return iG4 + gl5.a.a(24, this.f394791z) + gl5.a.g(25, 8, linkedList);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList8.clear();
            linkedList7.clear();
            linkedList6.clear();
            linkedList5.clear();
            linkedList4.clear();
            linkedList3.clear();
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
        ah3 ah3Var = (ah3) objArr[1];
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
                    ah3Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                ah3Var.f394772d = aVar3.k(iIntValue);
                return 0;
            case 3:
                ah3Var.f394773e = aVar3.k(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    s47 s47Var3 = new s47();
                    if (bArr3 != null && bArr3.length > 0) {
                        s47Var3.parseFrom(bArr3);
                    }
                    ah3Var.f394774f = s47Var3;
                }
                return 0;
            case 5:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    u47 u47Var = new u47();
                    if (bArr4 != null && bArr4.length > 0) {
                        u47Var.parseFrom(bArr4);
                    }
                    ah3Var.f394775g.add(u47Var);
                }
                return 0;
            case 6:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    t47 t47Var = new t47();
                    if (bArr5 != null && bArr5.length > 0) {
                        t47Var.parseFrom(bArr5);
                    }
                    ah3Var.f394776h.add(t47Var);
                }
                return 0;
            case 7:
                ah3Var.f394777i = aVar3.k(iIntValue);
                return 0;
            case 8:
                ah3Var.f394778m.add(aVar3.k(iIntValue));
                return 0;
            case 9:
                ah3Var.f394779n = aVar3.k(iIntValue);
                return 0;
            case 10:
                ah3Var.f394780o = aVar3.k(iIntValue);
                return 0;
            case 11:
            case 12:
            case 13:
            default:
                return -1;
            case 14:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i28);
                    d16 d16Var = new d16();
                    if (bArr6 != null && bArr6.length > 0) {
                        d16Var.parseFrom(bArr6);
                    }
                    ah3Var.f394781p.add(d16Var);
                }
                return 0;
            case 15:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i29);
                    dv2 dv2Var = new dv2();
                    if (bArr7 != null && bArr7.length > 0) {
                        dv2Var.parseFrom(bArr7);
                    }
                    ah3Var.f394782q.add(dv2Var);
                }
                return 0;
            case 16:
                ah3Var.f394783r = aVar3.c(iIntValue);
                return 0;
            case 17:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr8 = (byte[]) linkedListJ7.get(i36);
                    go goVar = new go();
                    if (bArr8 != null && bArr8.length > 0) {
                        goVar.parseFrom(bArr8);
                    }
                    ah3Var.f394784s.add(goVar);
                }
                return 0;
            case 18:
                ah3Var.f394785t = aVar3.c(iIntValue);
                return 0;
            case 19:
                ah3Var.f394786u = aVar3.g(iIntValue);
                return 0;
            case 20:
                ah3Var.f394787v = aVar3.k(iIntValue);
                return 0;
            case 21:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i37 = 0; i37 < size8; i37++) {
                    byte[] bArr9 = (byte[]) linkedListJ8.get(i37);
                    c06 c06Var = new c06();
                    if (bArr9 != null && bArr9.length > 0) {
                        c06Var.parseFrom(bArr9);
                    }
                    ah3Var.f394788w.add(c06Var);
                }
                return 0;
            case 22:
                ah3Var.f394789x = aVar3.g(iIntValue);
                return 0;
            case 23:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i38 = 0; i38 < size9; i38++) {
                    byte[] bArr10 = (byte[]) linkedListJ9.get(i38);
                    p47 p47Var3 = new p47();
                    if (bArr10 != null && bArr10.length > 0) {
                        p47Var3.parseFrom(bArr10);
                    }
                    ah3Var.f394790y = p47Var3;
                }
                return 0;
            case 24:
                ah3Var.f394791z = aVar3.c(iIntValue);
                return 0;
            case 25:
                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i39 = 0; i39 < size10; i39++) {
                    byte[] bArr11 = (byte[]) linkedListJ10.get(i39);
                    b06 b06Var = new b06();
                    if (bArr11 != null && bArr11.length > 0) {
                        b06Var.parseFrom(bArr11);
                    }
                    ah3Var.A.add(b06Var);
                }
                return 0;
        }
    }
}
