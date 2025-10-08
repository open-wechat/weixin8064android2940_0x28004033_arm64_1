package gf5;

/* loaded from: classes2.dex */
public class v30 extends com.tencent.mm.protobuf.f {
    public final boolean[] A = new boolean[28];

    /* renamed from: d, reason: collision with root package name */
    public String f245216d;

    /* renamed from: e, reason: collision with root package name */
    public String f245217e;

    /* renamed from: f, reason: collision with root package name */
    public int f245218f;

    /* renamed from: g, reason: collision with root package name */
    public String f245219g;

    /* renamed from: h, reason: collision with root package name */
    public String f245220h;

    /* renamed from: i, reason: collision with root package name */
    public int f245221i;

    /* renamed from: m, reason: collision with root package name */
    public int f245222m;

    /* renamed from: n, reason: collision with root package name */
    public int f245223n;

    /* renamed from: o, reason: collision with root package name */
    public int f245224o;

    /* renamed from: p, reason: collision with root package name */
    public String f245225p;

    /* renamed from: q, reason: collision with root package name */
    public int f245226q;

    /* renamed from: r, reason: collision with root package name */
    public int f245227r;

    /* renamed from: s, reason: collision with root package name */
    public int f245228s;

    /* renamed from: t, reason: collision with root package name */
    public int f245229t;

    /* renamed from: u, reason: collision with root package name */
    public int f245230u;

    /* renamed from: v, reason: collision with root package name */
    public String f245231v;

    /* renamed from: w, reason: collision with root package name */
    public int f245232w;

    /* renamed from: x, reason: collision with root package name */
    public String f245233x;

    /* renamed from: y, reason: collision with root package name */
    public int f245234y;

    /* renamed from: z, reason: collision with root package name */
    public int f245235z;

    static {
        new v30();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public v30 parseFrom(byte[] bArr) {
        return (v30) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof v30)) {
            return false;
        }
        v30 v30Var = (v30) fVar;
        return oy0.f.a(this.f245216d, v30Var.f245216d) && oy0.f.a(this.f245217e, v30Var.f245217e) && oy0.f.a(Integer.valueOf(this.f245218f), Integer.valueOf(v30Var.f245218f)) && oy0.f.a(this.f245219g, v30Var.f245219g) && oy0.f.a(this.f245220h, v30Var.f245220h) && oy0.f.a(Integer.valueOf(this.f245221i), Integer.valueOf(v30Var.f245221i)) && oy0.f.a(Integer.valueOf(this.f245222m), Integer.valueOf(v30Var.f245222m)) && oy0.f.a(Integer.valueOf(this.f245223n), Integer.valueOf(v30Var.f245223n)) && oy0.f.a(Integer.valueOf(this.f245224o), Integer.valueOf(v30Var.f245224o)) && oy0.f.a(this.f245225p, v30Var.f245225p) && oy0.f.a(Integer.valueOf(this.f245226q), Integer.valueOf(v30Var.f245226q)) && oy0.f.a(Integer.valueOf(this.f245227r), Integer.valueOf(v30Var.f245227r)) && oy0.f.a(Integer.valueOf(this.f245228s), Integer.valueOf(v30Var.f245228s)) && oy0.f.a(Integer.valueOf(this.f245229t), Integer.valueOf(v30Var.f245229t)) && oy0.f.a(Integer.valueOf(this.f245230u), Integer.valueOf(v30Var.f245230u)) && oy0.f.a(this.f245231v, v30Var.f245231v) && oy0.f.a(Integer.valueOf(this.f245232w), Integer.valueOf(v30Var.f245232w)) && oy0.f.a(this.f245233x, v30Var.f245233x) && oy0.f.a(Integer.valueOf(this.f245234y), Integer.valueOf(v30Var.f245234y)) && oy0.f.a(Integer.valueOf(this.f245235z), Integer.valueOf(v30Var.f245235z));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new v30();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        boolean[] zArr = this.A;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f245216d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f245217e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            if (zArr[3]) {
                aVar.e(3, this.f245218f);
            }
            String str3 = this.f245219g;
            if (str3 != null && zArr[4]) {
                aVar.j(4, str3);
            }
            String str4 = this.f245220h;
            if (str4 != null && zArr[5]) {
                aVar.j(5, str4);
            }
            if (zArr[6]) {
                aVar.e(6, this.f245221i);
            }
            if (zArr[7]) {
                aVar.e(7, this.f245222m);
            }
            if (zArr[8]) {
                aVar.e(8, this.f245223n);
            }
            if (zArr[9]) {
                aVar.e(9, this.f245224o);
            }
            String str5 = this.f245225p;
            if (str5 != null && zArr[10]) {
                aVar.j(10, str5);
            }
            if (zArr[11]) {
                aVar.e(11, this.f245226q);
            }
            if (zArr[12]) {
                aVar.e(12, this.f245227r);
            }
            if (zArr[20]) {
                aVar.e(20, this.f245228s);
            }
            if (zArr[21]) {
                aVar.e(21, this.f245229t);
            }
            if (zArr[22]) {
                aVar.e(22, this.f245230u);
            }
            String str6 = this.f245231v;
            if (str6 != null && zArr[23]) {
                aVar.j(23, str6);
            }
            if (zArr[24]) {
                aVar.e(24, this.f245232w);
            }
            String str7 = this.f245233x;
            if (str7 != null && zArr[25]) {
                aVar.j(25, str7);
            }
            if (zArr[26]) {
                aVar.e(26, this.f245234y);
            }
            if (zArr[27]) {
                aVar.e(27, this.f245235z);
            }
            return 0;
        }
        if (i16 == 1) {
            String str8 = this.f245216d;
            if (str8 != null && zArr[1]) {
                iE = gl5.a.j(1, str8) + 0;
            }
            String str9 = this.f245217e;
            if (str9 != null && zArr[2]) {
                iE += gl5.a.j(2, str9);
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f245218f);
            }
            String str10 = this.f245219g;
            if (str10 != null && zArr[4]) {
                iE += gl5.a.j(4, str10);
            }
            String str11 = this.f245220h;
            if (str11 != null && zArr[5]) {
                iE += gl5.a.j(5, str11);
            }
            if (zArr[6]) {
                iE += gl5.a.e(6, this.f245221i);
            }
            if (zArr[7]) {
                iE += gl5.a.e(7, this.f245222m);
            }
            if (zArr[8]) {
                iE += gl5.a.e(8, this.f245223n);
            }
            if (zArr[9]) {
                iE += gl5.a.e(9, this.f245224o);
            }
            String str12 = this.f245225p;
            if (str12 != null && zArr[10]) {
                iE += gl5.a.j(10, str12);
            }
            if (zArr[11]) {
                iE += gl5.a.e(11, this.f245226q);
            }
            if (zArr[12]) {
                iE += gl5.a.e(12, this.f245227r);
            }
            if (zArr[20]) {
                iE += gl5.a.e(20, this.f245228s);
            }
            if (zArr[21]) {
                iE += gl5.a.e(21, this.f245229t);
            }
            if (zArr[22]) {
                iE += gl5.a.e(22, this.f245230u);
            }
            String str13 = this.f245231v;
            if (str13 != null && zArr[23]) {
                iE += gl5.a.j(23, str13);
            }
            if (zArr[24]) {
                iE += gl5.a.e(24, this.f245232w);
            }
            String str14 = this.f245233x;
            if (str14 != null && zArr[25]) {
                iE += gl5.a.j(25, str14);
            }
            if (zArr[26]) {
                iE += gl5.a.e(26, this.f245234y);
            }
            return zArr[27] ? iE + gl5.a.e(27, this.f245235z) : iE;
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                this.f245216d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f245217e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f245218f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f245219g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f245220h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f245221i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f245222m = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f245223n = aVar3.g(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f245224o = aVar3.g(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f245225p = aVar3.k(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f245226q = aVar3.g(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f245227r = aVar3.g(iIntValue);
                zArr[12] = true;
                return 0;
            default:
                switch (iIntValue) {
                    case 20:
                        this.f245228s = aVar3.g(iIntValue);
                        zArr[20] = true;
                        return 0;
                    case 21:
                        this.f245229t = aVar3.g(iIntValue);
                        zArr[21] = true;
                        return 0;
                    case 22:
                        this.f245230u = aVar3.g(iIntValue);
                        zArr[22] = true;
                        return 0;
                    case 23:
                        this.f245231v = aVar3.k(iIntValue);
                        zArr[23] = true;
                        return 0;
                    case 24:
                        this.f245232w = aVar3.g(iIntValue);
                        zArr[24] = true;
                        return 0;
                    case 25:
                        this.f245233x = aVar3.k(iIntValue);
                        zArr[25] = true;
                        return 0;
                    case 26:
                        this.f245234y = aVar3.g(iIntValue);
                        zArr[26] = true;
                        return 0;
                    case 27:
                        this.f245235z = aVar3.g(iIntValue);
                        zArr[27] = true;
                        return 0;
                    default:
                        return -1;
                }
        }
    }
}
