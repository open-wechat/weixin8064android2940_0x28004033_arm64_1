package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class s65 extends com.tencent.mm.protobuf.f {
    public String A;
    public e47 B;
    public String C;
    public int D;
    public int E;

    /* renamed from: d, reason: collision with root package name */
    public String f409625d;

    /* renamed from: e, reason: collision with root package name */
    public String f409626e;

    /* renamed from: f, reason: collision with root package name */
    public String f409627f;

    /* renamed from: g, reason: collision with root package name */
    public String f409628g;

    /* renamed from: h, reason: collision with root package name */
    public String f409629h;

    /* renamed from: i, reason: collision with root package name */
    public String f409630i;

    /* renamed from: m, reason: collision with root package name */
    public String f409631m;

    /* renamed from: n, reason: collision with root package name */
    public int f409632n;

    /* renamed from: o, reason: collision with root package name */
    public final LinkedList f409633o = new LinkedList();

    /* renamed from: p, reason: collision with root package name */
    public String f409634p;

    /* renamed from: q, reason: collision with root package name */
    public String f409635q;

    /* renamed from: r, reason: collision with root package name */
    public String f409636r;

    /* renamed from: s, reason: collision with root package name */
    public int f409637s;

    /* renamed from: t, reason: collision with root package name */
    public String f409638t;

    /* renamed from: u, reason: collision with root package name */
    public String f409639u;

    /* renamed from: v, reason: collision with root package name */
    public String f409640v;

    /* renamed from: w, reason: collision with root package name */
    public String f409641w;

    /* renamed from: x, reason: collision with root package name */
    public String f409642x;

    /* renamed from: y, reason: collision with root package name */
    public String f409643y;

    /* renamed from: z, reason: collision with root package name */
    public String f409644z;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof s65)) {
            return false;
        }
        s65 s65Var = (s65) fVar;
        return oy0.f.a(this.f409625d, s65Var.f409625d) && oy0.f.a(this.f409626e, s65Var.f409626e) && oy0.f.a(this.f409627f, s65Var.f409627f) && oy0.f.a(this.f409628g, s65Var.f409628g) && oy0.f.a(this.f409629h, s65Var.f409629h) && oy0.f.a(this.f409630i, s65Var.f409630i) && oy0.f.a(this.f409631m, s65Var.f409631m) && oy0.f.a(Integer.valueOf(this.f409632n), Integer.valueOf(s65Var.f409632n)) && oy0.f.a(this.f409633o, s65Var.f409633o) && oy0.f.a(this.f409634p, s65Var.f409634p) && oy0.f.a(this.f409635q, s65Var.f409635q) && oy0.f.a(this.f409636r, s65Var.f409636r) && oy0.f.a(Integer.valueOf(this.f409637s), Integer.valueOf(s65Var.f409637s)) && oy0.f.a(this.f409638t, s65Var.f409638t) && oy0.f.a(this.f409639u, s65Var.f409639u) && oy0.f.a(this.f409640v, s65Var.f409640v) && oy0.f.a(this.f409641w, s65Var.f409641w) && oy0.f.a(this.f409642x, s65Var.f409642x) && oy0.f.a(this.f409643y, s65Var.f409643y) && oy0.f.a(this.f409644z, s65Var.f409644z) && oy0.f.a(this.A, s65Var.A) && oy0.f.a(this.B, s65Var.B) && oy0.f.a(this.C, s65Var.C) && oy0.f.a(Integer.valueOf(this.D), Integer.valueOf(s65Var.D)) && oy0.f.a(Integer.valueOf(this.E), Integer.valueOf(s65Var.E));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f409633o;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f409625d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f409626e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f409627f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f409628g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f409629h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            String str6 = this.f409630i;
            if (str6 != null) {
                aVar.j(6, str6);
            }
            String str7 = this.f409631m;
            if (str7 != null) {
                aVar.j(7, str7);
            }
            aVar.e(8, this.f409632n);
            aVar.g(9, 8, linkedList);
            String str8 = this.f409634p;
            if (str8 != null) {
                aVar.j(10, str8);
            }
            String str9 = this.f409635q;
            if (str9 != null) {
                aVar.j(11, str9);
            }
            String str10 = this.f409636r;
            if (str10 != null) {
                aVar.j(12, str10);
            }
            aVar.e(13, this.f409637s);
            String str11 = this.f409638t;
            if (str11 != null) {
                aVar.j(14, str11);
            }
            String str12 = this.f409639u;
            if (str12 != null) {
                aVar.j(15, str12);
            }
            String str13 = this.f409640v;
            if (str13 != null) {
                aVar.j(16, str13);
            }
            String str14 = this.f409641w;
            if (str14 != null) {
                aVar.j(17, str14);
            }
            String str15 = this.f409642x;
            if (str15 != null) {
                aVar.j(18, str15);
            }
            String str16 = this.f409643y;
            if (str16 != null) {
                aVar.j(19, str16);
            }
            String str17 = this.f409644z;
            if (str17 != null) {
                aVar.j(20, str17);
            }
            String str18 = this.A;
            if (str18 != null) {
                aVar.j(21, str18);
            }
            e47 e47Var = this.B;
            if (e47Var != null) {
                aVar.i(22, e47Var.computeSize());
                this.B.writeFields(aVar);
            }
            String str19 = this.C;
            if (str19 != null) {
                aVar.j(23, str19);
            }
            aVar.e(24, this.D);
            aVar.e(25, this.E);
            return 0;
        }
        if (i16 == 1) {
            String str20 = this.f409625d;
            int iJ = str20 != null ? gl5.a.j(1, str20) + 0 : 0;
            String str21 = this.f409626e;
            if (str21 != null) {
                iJ += gl5.a.j(2, str21);
            }
            String str22 = this.f409627f;
            if (str22 != null) {
                iJ += gl5.a.j(3, str22);
            }
            String str23 = this.f409628g;
            if (str23 != null) {
                iJ += gl5.a.j(4, str23);
            }
            String str24 = this.f409629h;
            if (str24 != null) {
                iJ += gl5.a.j(5, str24);
            }
            String str25 = this.f409630i;
            if (str25 != null) {
                iJ += gl5.a.j(6, str25);
            }
            String str26 = this.f409631m;
            if (str26 != null) {
                iJ += gl5.a.j(7, str26);
            }
            int iE = iJ + gl5.a.e(8, this.f409632n) + gl5.a.g(9, 8, linkedList);
            String str27 = this.f409634p;
            if (str27 != null) {
                iE += gl5.a.j(10, str27);
            }
            String str28 = this.f409635q;
            if (str28 != null) {
                iE += gl5.a.j(11, str28);
            }
            String str29 = this.f409636r;
            if (str29 != null) {
                iE += gl5.a.j(12, str29);
            }
            int iE2 = iE + gl5.a.e(13, this.f409637s);
            String str30 = this.f409638t;
            if (str30 != null) {
                iE2 += gl5.a.j(14, str30);
            }
            String str31 = this.f409639u;
            if (str31 != null) {
                iE2 += gl5.a.j(15, str31);
            }
            String str32 = this.f409640v;
            if (str32 != null) {
                iE2 += gl5.a.j(16, str32);
            }
            String str33 = this.f409641w;
            if (str33 != null) {
                iE2 += gl5.a.j(17, str33);
            }
            String str34 = this.f409642x;
            if (str34 != null) {
                iE2 += gl5.a.j(18, str34);
            }
            String str35 = this.f409643y;
            if (str35 != null) {
                iE2 += gl5.a.j(19, str35);
            }
            String str36 = this.f409644z;
            if (str36 != null) {
                iE2 += gl5.a.j(20, str36);
            }
            String str37 = this.A;
            if (str37 != null) {
                iE2 += gl5.a.j(21, str37);
            }
            e47 e47Var2 = this.B;
            if (e47Var2 != null) {
                iE2 += gl5.a.i(22, e47Var2.computeSize());
            }
            String str38 = this.C;
            if (str38 != null) {
                iE2 += gl5.a.j(23, str38);
            }
            return iE2 + gl5.a.e(24, this.D) + gl5.a.e(25, this.E);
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
        s65 s65Var = (s65) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                s65Var.f409625d = aVar3.k(iIntValue);
                return 0;
            case 2:
                s65Var.f409626e = aVar3.k(iIntValue);
                return 0;
            case 3:
                s65Var.f409627f = aVar3.k(iIntValue);
                return 0;
            case 4:
                s65Var.f409628g = aVar3.k(iIntValue);
                return 0;
            case 5:
                s65Var.f409629h = aVar3.k(iIntValue);
                return 0;
            case 6:
                s65Var.f409630i = aVar3.k(iIntValue);
                return 0;
            case 7:
                s65Var.f409631m = aVar3.k(iIntValue);
                return 0;
            case 8:
                s65Var.f409632n = aVar3.g(iIntValue);
                return 0;
            case 9:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    oh5 oh5Var = new oh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        oh5Var.b(bArr2);
                    }
                    s65Var.f409633o.add(oh5Var);
                }
                return 0;
            case 10:
                s65Var.f409634p = aVar3.k(iIntValue);
                return 0;
            case 11:
                s65Var.f409635q = aVar3.k(iIntValue);
                return 0;
            case 12:
                s65Var.f409636r = aVar3.k(iIntValue);
                return 0;
            case 13:
                s65Var.f409637s = aVar3.g(iIntValue);
                return 0;
            case 14:
                s65Var.f409638t = aVar3.k(iIntValue);
                return 0;
            case 15:
                s65Var.f409639u = aVar3.k(iIntValue);
                return 0;
            case 16:
                s65Var.f409640v = aVar3.k(iIntValue);
                return 0;
            case 17:
                s65Var.f409641w = aVar3.k(iIntValue);
                return 0;
            case 18:
                s65Var.f409642x = aVar3.k(iIntValue);
                return 0;
            case 19:
                s65Var.f409643y = aVar3.k(iIntValue);
                return 0;
            case 20:
                s65Var.f409644z = aVar3.k(iIntValue);
                return 0;
            case 21:
                s65Var.A = aVar3.k(iIntValue);
                return 0;
            case 22:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    e47 e47Var3 = new e47();
                    if (bArr3 != null && bArr3.length > 0) {
                        e47Var3.parseFrom(bArr3);
                    }
                    s65Var.B = e47Var3;
                }
                return 0;
            case 23:
                s65Var.C = aVar3.k(iIntValue);
                return 0;
            case 24:
                s65Var.D = aVar3.g(iIntValue);
                return 0;
            case 25:
                s65Var.E = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
