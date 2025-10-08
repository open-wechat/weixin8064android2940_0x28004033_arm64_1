package wq4;

import java.util.LinkedList;

/* loaded from: classes11.dex */
public class r74 extends df5 {
    public nh5 A;
    public nh5 B;
    public String C;
    public z25 D;
    public String E;

    /* renamed from: d, reason: collision with root package name */
    public bd f408810d;

    /* renamed from: e, reason: collision with root package name */
    public String f408811e;

    /* renamed from: f, reason: collision with root package name */
    public String f408812f;

    /* renamed from: g, reason: collision with root package name */
    public int f408813g;

    /* renamed from: h, reason: collision with root package name */
    public String f408814h;

    /* renamed from: i, reason: collision with root package name */
    public String f408815i;

    /* renamed from: m, reason: collision with root package name */
    public String f408816m;

    /* renamed from: n, reason: collision with root package name */
    public String f408817n;

    /* renamed from: o, reason: collision with root package name */
    public String f408818o;

    /* renamed from: p, reason: collision with root package name */
    public String f408819p;

    /* renamed from: q, reason: collision with root package name */
    public int f408820q;

    /* renamed from: r, reason: collision with root package name */
    public int f408821r;

    /* renamed from: s, reason: collision with root package name */
    public String f408822s;

    /* renamed from: t, reason: collision with root package name */
    public String f408823t;

    /* renamed from: u, reason: collision with root package name */
    public String f408824u;

    /* renamed from: v, reason: collision with root package name */
    public String f408825v;

    /* renamed from: w, reason: collision with root package name */
    public String f408826w;

    /* renamed from: x, reason: collision with root package name */
    public String f408827x;

    /* renamed from: y, reason: collision with root package name */
    public String f408828y;

    /* renamed from: z, reason: collision with root package name */
    public int f408829z;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof r74)) {
            return false;
        }
        r74 r74Var = (r74) fVar;
        return oy0.f.a(this.BaseRequest, r74Var.BaseRequest) && oy0.f.a(this.f408810d, r74Var.f408810d) && oy0.f.a(this.f408811e, r74Var.f408811e) && oy0.f.a(this.f408812f, r74Var.f408812f) && oy0.f.a(Integer.valueOf(this.f408813g), Integer.valueOf(r74Var.f408813g)) && oy0.f.a(this.f408814h, r74Var.f408814h) && oy0.f.a(this.f408815i, r74Var.f408815i) && oy0.f.a(this.f408816m, r74Var.f408816m) && oy0.f.a(this.f408817n, r74Var.f408817n) && oy0.f.a(this.f408818o, r74Var.f408818o) && oy0.f.a(this.f408819p, r74Var.f408819p) && oy0.f.a(Integer.valueOf(this.f408820q), Integer.valueOf(r74Var.f408820q)) && oy0.f.a(Integer.valueOf(this.f408821r), Integer.valueOf(r74Var.f408821r)) && oy0.f.a(this.f408822s, r74Var.f408822s) && oy0.f.a(this.f408823t, r74Var.f408823t) && oy0.f.a(this.f408824u, r74Var.f408824u) && oy0.f.a(this.f408825v, r74Var.f408825v) && oy0.f.a(this.f408826w, r74Var.f408826w) && oy0.f.a(this.f408827x, r74Var.f408827x) && oy0.f.a(this.f408828y, r74Var.f408828y) && oy0.f.a(Integer.valueOf(this.f408829z), Integer.valueOf(r74Var.f408829z)) && oy0.f.a(this.A, r74Var.A) && oy0.f.a(this.B, r74Var.B) && oy0.f.a(this.C, r74Var.C) && oy0.f.a(this.D, r74Var.D) && oy0.f.a(this.E, r74Var.E);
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
            bd bdVar = this.f408810d;
            if (bdVar != null) {
                aVar.i(2, bdVar.computeSize());
                this.f408810d.writeFields(aVar);
            }
            String str = this.f408811e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f408812f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.e(5, this.f408813g);
            String str3 = this.f408814h;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            String str4 = this.f408815i;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            String str5 = this.f408816m;
            if (str5 != null) {
                aVar.j(8, str5);
            }
            String str6 = this.f408817n;
            if (str6 != null) {
                aVar.j(9, str6);
            }
            String str7 = this.f408818o;
            if (str7 != null) {
                aVar.j(10, str7);
            }
            String str8 = this.f408819p;
            if (str8 != null) {
                aVar.j(11, str8);
            }
            aVar.e(13, this.f408820q);
            aVar.e(14, this.f408821r);
            String str9 = this.f408822s;
            if (str9 != null) {
                aVar.j(15, str9);
            }
            String str10 = this.f408823t;
            if (str10 != null) {
                aVar.j(16, str10);
            }
            String str11 = this.f408824u;
            if (str11 != null) {
                aVar.j(17, str11);
            }
            String str12 = this.f408825v;
            if (str12 != null) {
                aVar.j(18, str12);
            }
            String str13 = this.f408826w;
            if (str13 != null) {
                aVar.j(19, str13);
            }
            String str14 = this.f408827x;
            if (str14 != null) {
                aVar.j(20, str14);
            }
            String str15 = this.f408828y;
            if (str15 != null) {
                aVar.j(21, str15);
            }
            aVar.e(22, this.f408829z);
            nh5 nh5Var = this.A;
            if (nh5Var != null) {
                aVar.i(23, nh5Var.computeSize());
                this.A.writeFields(aVar);
            }
            nh5 nh5Var2 = this.B;
            if (nh5Var2 != null) {
                aVar.i(24, nh5Var2.computeSize());
                this.B.writeFields(aVar);
            }
            String str16 = this.C;
            if (str16 != null) {
                aVar.j(25, str16);
            }
            z25 z25Var = this.D;
            if (z25Var != null) {
                aVar.i(26, z25Var.computeSize());
                this.D.writeFields(aVar);
            }
            String str17 = this.E;
            if (str17 != null) {
                aVar.j(32, str17);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? gl5.a.i(1, jdVar2.computeSize()) + 0 : 0;
            bd bdVar2 = this.f408810d;
            if (bdVar2 != null) {
                i17 += gl5.a.i(2, bdVar2.computeSize());
            }
            String str18 = this.f408811e;
            if (str18 != null) {
                i17 += gl5.a.j(3, str18);
            }
            String str19 = this.f408812f;
            if (str19 != null) {
                i17 += gl5.a.j(4, str19);
            }
            int iE = i17 + gl5.a.e(5, this.f408813g);
            String str20 = this.f408814h;
            if (str20 != null) {
                iE += gl5.a.j(6, str20);
            }
            String str21 = this.f408815i;
            if (str21 != null) {
                iE += gl5.a.j(7, str21);
            }
            String str22 = this.f408816m;
            if (str22 != null) {
                iE += gl5.a.j(8, str22);
            }
            String str23 = this.f408817n;
            if (str23 != null) {
                iE += gl5.a.j(9, str23);
            }
            String str24 = this.f408818o;
            if (str24 != null) {
                iE += gl5.a.j(10, str24);
            }
            String str25 = this.f408819p;
            if (str25 != null) {
                iE += gl5.a.j(11, str25);
            }
            int iE2 = iE + gl5.a.e(13, this.f408820q) + gl5.a.e(14, this.f408821r);
            String str26 = this.f408822s;
            if (str26 != null) {
                iE2 += gl5.a.j(15, str26);
            }
            String str27 = this.f408823t;
            if (str27 != null) {
                iE2 += gl5.a.j(16, str27);
            }
            String str28 = this.f408824u;
            if (str28 != null) {
                iE2 += gl5.a.j(17, str28);
            }
            String str29 = this.f408825v;
            if (str29 != null) {
                iE2 += gl5.a.j(18, str29);
            }
            String str30 = this.f408826w;
            if (str30 != null) {
                iE2 += gl5.a.j(19, str30);
            }
            String str31 = this.f408827x;
            if (str31 != null) {
                iE2 += gl5.a.j(20, str31);
            }
            String str32 = this.f408828y;
            if (str32 != null) {
                iE2 += gl5.a.j(21, str32);
            }
            int iE3 = iE2 + gl5.a.e(22, this.f408829z);
            nh5 nh5Var3 = this.A;
            if (nh5Var3 != null) {
                iE3 += gl5.a.i(23, nh5Var3.computeSize());
            }
            nh5 nh5Var4 = this.B;
            if (nh5Var4 != null) {
                iE3 += gl5.a.i(24, nh5Var4.computeSize());
            }
            String str33 = this.C;
            if (str33 != null) {
                iE3 += gl5.a.j(25, str33);
            }
            z25 z25Var2 = this.D;
            if (z25Var2 != null) {
                iE3 += gl5.a.i(26, z25Var2.computeSize());
            }
            String str34 = this.E;
            return str34 != null ? iE3 + gl5.a.j(32, str34) : iE3;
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
        r74 r74Var = (r74) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 32) {
            r74Var.E = aVar3.k(iIntValue);
            return 0;
        }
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
                    r74Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    bd bdVar3 = new bd();
                    if (bArr2 != null && bArr2.length > 0) {
                        bdVar3.parseFrom(bArr2);
                    }
                    r74Var.f408810d = bdVar3;
                }
                return 0;
            case 3:
                r74Var.f408811e = aVar3.k(iIntValue);
                return 0;
            case 4:
                r74Var.f408812f = aVar3.k(iIntValue);
                return 0;
            case 5:
                r74Var.f408813g = aVar3.g(iIntValue);
                return 0;
            case 6:
                r74Var.f408814h = aVar3.k(iIntValue);
                return 0;
            case 7:
                r74Var.f408815i = aVar3.k(iIntValue);
                return 0;
            case 8:
                r74Var.f408816m = aVar3.k(iIntValue);
                return 0;
            case 9:
                r74Var.f408817n = aVar3.k(iIntValue);
                return 0;
            case 10:
                r74Var.f408818o = aVar3.k(iIntValue);
                return 0;
            case 11:
                r74Var.f408819p = aVar3.k(iIntValue);
                return 0;
            default:
                switch (iIntValue) {
                    case 13:
                        r74Var.f408820q = aVar3.g(iIntValue);
                        return 0;
                    case 14:
                        r74Var.f408821r = aVar3.g(iIntValue);
                        return 0;
                    case 15:
                        r74Var.f408822s = aVar3.k(iIntValue);
                        return 0;
                    case 16:
                        r74Var.f408823t = aVar3.k(iIntValue);
                        return 0;
                    case 17:
                        r74Var.f408824u = aVar3.k(iIntValue);
                        return 0;
                    case 18:
                        r74Var.f408825v = aVar3.k(iIntValue);
                        return 0;
                    case 19:
                        r74Var.f408826w = aVar3.k(iIntValue);
                        return 0;
                    case 20:
                        r74Var.f408827x = aVar3.k(iIntValue);
                        return 0;
                    case 21:
                        r74Var.f408828y = aVar3.k(iIntValue);
                        return 0;
                    case 22:
                        r74Var.f408829z = aVar3.g(iIntValue);
                        return 0;
                    case 23:
                        LinkedList linkedListJ3 = aVar3.j(iIntValue);
                        int size3 = linkedListJ3.size();
                        for (int i26 = 0; i26 < size3; i26++) {
                            byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                            nh5 nh5Var5 = new nh5();
                            if (bArr3 != null && bArr3.length > 0) {
                                nh5Var5.b(bArr3);
                            }
                            r74Var.A = nh5Var5;
                        }
                        return 0;
                    case 24:
                        LinkedList linkedListJ4 = aVar3.j(iIntValue);
                        int size4 = linkedListJ4.size();
                        for (int i27 = 0; i27 < size4; i27++) {
                            byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                            nh5 nh5Var6 = new nh5();
                            if (bArr4 != null && bArr4.length > 0) {
                                nh5Var6.b(bArr4);
                            }
                            r74Var.B = nh5Var6;
                        }
                        return 0;
                    case 25:
                        r74Var.C = aVar3.k(iIntValue);
                        return 0;
                    case 26:
                        LinkedList linkedListJ5 = aVar3.j(iIntValue);
                        int size5 = linkedListJ5.size();
                        for (int i28 = 0; i28 < size5; i28++) {
                            byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                            z25 z25Var3 = new z25();
                            if (bArr5 != null && bArr5.length > 0) {
                                z25Var3.parseFrom(bArr5);
                            }
                            r74Var.D = z25Var3;
                        }
                        return 0;
                    default:
                        return -1;
                }
        }
    }
}
