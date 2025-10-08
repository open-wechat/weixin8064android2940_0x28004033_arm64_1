package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class z74 extends df5 {
    public int A;
    public String B;
    public String C;

    /* renamed from: d, reason: collision with root package name */
    public String f415779d;

    /* renamed from: e, reason: collision with root package name */
    public String f415780e;

    /* renamed from: f, reason: collision with root package name */
    public String f415781f;

    /* renamed from: g, reason: collision with root package name */
    public int f415782g;

    /* renamed from: h, reason: collision with root package name */
    public int f415783h;

    /* renamed from: i, reason: collision with root package name */
    public nh5 f415784i;

    /* renamed from: m, reason: collision with root package name */
    public int f415785m;

    /* renamed from: n, reason: collision with root package name */
    public int f415786n;

    /* renamed from: o, reason: collision with root package name */
    public int f415787o;

    /* renamed from: p, reason: collision with root package name */
    public int f415788p;

    /* renamed from: q, reason: collision with root package name */
    public nh5 f415789q;

    /* renamed from: r, reason: collision with root package name */
    public int f415790r;

    /* renamed from: s, reason: collision with root package name */
    public int f415791s;

    /* renamed from: t, reason: collision with root package name */
    public int f415792t;

    /* renamed from: u, reason: collision with root package name */
    public int f415793u;

    /* renamed from: v, reason: collision with root package name */
    public int f415794v;

    /* renamed from: w, reason: collision with root package name */
    public int f415795w;

    /* renamed from: x, reason: collision with root package name */
    public String f415796x;

    /* renamed from: y, reason: collision with root package name */
    public String f415797y;

    /* renamed from: z, reason: collision with root package name */
    public int f415798z;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof z74)) {
            return false;
        }
        z74 z74Var = (z74) fVar;
        return oy0.f.a(this.BaseRequest, z74Var.BaseRequest) && oy0.f.a(this.f415779d, z74Var.f415779d) && oy0.f.a(this.f415780e, z74Var.f415780e) && oy0.f.a(this.f415781f, z74Var.f415781f) && oy0.f.a(Integer.valueOf(this.f415782g), Integer.valueOf(z74Var.f415782g)) && oy0.f.a(Integer.valueOf(this.f415783h), Integer.valueOf(z74Var.f415783h)) && oy0.f.a(this.f415784i, z74Var.f415784i) && oy0.f.a(Integer.valueOf(this.f415785m), Integer.valueOf(z74Var.f415785m)) && oy0.f.a(Integer.valueOf(this.f415786n), Integer.valueOf(z74Var.f415786n)) && oy0.f.a(Integer.valueOf(this.f415787o), Integer.valueOf(z74Var.f415787o)) && oy0.f.a(Integer.valueOf(this.f415788p), Integer.valueOf(z74Var.f415788p)) && oy0.f.a(this.f415789q, z74Var.f415789q) && oy0.f.a(Integer.valueOf(this.f415790r), Integer.valueOf(z74Var.f415790r)) && oy0.f.a(Integer.valueOf(this.f415791s), Integer.valueOf(z74Var.f415791s)) && oy0.f.a(Integer.valueOf(this.f415792t), Integer.valueOf(z74Var.f415792t)) && oy0.f.a(Integer.valueOf(this.f415793u), Integer.valueOf(z74Var.f415793u)) && oy0.f.a(Integer.valueOf(this.f415794v), Integer.valueOf(z74Var.f415794v)) && oy0.f.a(Integer.valueOf(this.f415795w), Integer.valueOf(z74Var.f415795w)) && oy0.f.a(this.f415796x, z74Var.f415796x) && oy0.f.a(this.f415797y, z74Var.f415797y) && oy0.f.a(Integer.valueOf(this.f415798z), Integer.valueOf(z74Var.f415798z)) && oy0.f.a(Integer.valueOf(this.A), Integer.valueOf(z74Var.A)) && oy0.f.a(this.B, z74Var.B) && oy0.f.a(this.C, z74Var.C);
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
            String str = this.f415779d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f415780e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f415781f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.e(5, this.f415782g);
            aVar.e(6, this.f415783h);
            nh5 nh5Var = this.f415784i;
            if (nh5Var != null) {
                aVar.i(7, nh5Var.computeSize());
                this.f415784i.writeFields(aVar);
            }
            aVar.e(8, this.f415785m);
            aVar.e(9, this.f415786n);
            aVar.e(10, this.f415787o);
            aVar.e(11, this.f415788p);
            nh5 nh5Var2 = this.f415789q;
            if (nh5Var2 != null) {
                aVar.i(12, nh5Var2.computeSize());
                this.f415789q.writeFields(aVar);
            }
            aVar.e(13, this.f415790r);
            aVar.e(14, this.f415791s);
            aVar.e(15, this.f415792t);
            aVar.e(16, this.f415793u);
            aVar.e(17, this.f415794v);
            aVar.e(18, this.f415795w);
            String str4 = this.f415796x;
            if (str4 != null) {
                aVar.j(19, str4);
            }
            String str5 = this.f415797y;
            if (str5 != null) {
                aVar.j(20, str5);
            }
            aVar.e(21, this.f415798z);
            aVar.e(22, this.A);
            String str6 = this.B;
            if (str6 != null) {
                aVar.j(23, str6);
            }
            String str7 = this.C;
            if (str7 != null) {
                aVar.j(24, str7);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? gl5.a.i(1, jdVar2.computeSize()) + 0 : 0;
            String str8 = this.f415779d;
            if (str8 != null) {
                i17 += gl5.a.j(2, str8);
            }
            String str9 = this.f415780e;
            if (str9 != null) {
                i17 += gl5.a.j(3, str9);
            }
            String str10 = this.f415781f;
            if (str10 != null) {
                i17 += gl5.a.j(4, str10);
            }
            int iE = i17 + gl5.a.e(5, this.f415782g) + gl5.a.e(6, this.f415783h);
            nh5 nh5Var3 = this.f415784i;
            if (nh5Var3 != null) {
                iE += gl5.a.i(7, nh5Var3.computeSize());
            }
            int iE2 = iE + gl5.a.e(8, this.f415785m) + gl5.a.e(9, this.f415786n) + gl5.a.e(10, this.f415787o) + gl5.a.e(11, this.f415788p);
            nh5 nh5Var4 = this.f415789q;
            if (nh5Var4 != null) {
                iE2 += gl5.a.i(12, nh5Var4.computeSize());
            }
            int iE3 = iE2 + gl5.a.e(13, this.f415790r) + gl5.a.e(14, this.f415791s) + gl5.a.e(15, this.f415792t) + gl5.a.e(16, this.f415793u) + gl5.a.e(17, this.f415794v) + gl5.a.e(18, this.f415795w);
            String str11 = this.f415796x;
            if (str11 != null) {
                iE3 += gl5.a.j(19, str11);
            }
            String str12 = this.f415797y;
            if (str12 != null) {
                iE3 += gl5.a.j(20, str12);
            }
            int iE4 = iE3 + gl5.a.e(21, this.f415798z) + gl5.a.e(22, this.A);
            String str13 = this.B;
            if (str13 != null) {
                iE4 += gl5.a.j(23, str13);
            }
            String str14 = this.C;
            return str14 != null ? iE4 + gl5.a.j(24, str14) : iE4;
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
        z74 z74Var = (z74) objArr[1];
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
                    z74Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                z74Var.f415779d = aVar3.k(iIntValue);
                return 0;
            case 3:
                z74Var.f415780e = aVar3.k(iIntValue);
                return 0;
            case 4:
                z74Var.f415781f = aVar3.k(iIntValue);
                return 0;
            case 5:
                z74Var.f415782g = aVar3.g(iIntValue);
                return 0;
            case 6:
                z74Var.f415783h = aVar3.g(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    nh5 nh5Var5 = new nh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        nh5Var5.b(bArr2);
                    }
                    z74Var.f415784i = nh5Var5;
                }
                return 0;
            case 8:
                z74Var.f415785m = aVar3.g(iIntValue);
                return 0;
            case 9:
                z74Var.f415786n = aVar3.g(iIntValue);
                return 0;
            case 10:
                z74Var.f415787o = aVar3.g(iIntValue);
                return 0;
            case 11:
                z74Var.f415788p = aVar3.g(iIntValue);
                return 0;
            case 12:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    nh5 nh5Var6 = new nh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        nh5Var6.b(bArr3);
                    }
                    z74Var.f415789q = nh5Var6;
                }
                return 0;
            case 13:
                z74Var.f415790r = aVar3.g(iIntValue);
                return 0;
            case 14:
                z74Var.f415791s = aVar3.g(iIntValue);
                return 0;
            case 15:
                z74Var.f415792t = aVar3.g(iIntValue);
                return 0;
            case 16:
                z74Var.f415793u = aVar3.g(iIntValue);
                return 0;
            case 17:
                z74Var.f415794v = aVar3.g(iIntValue);
                return 0;
            case 18:
                z74Var.f415795w = aVar3.g(iIntValue);
                return 0;
            case 19:
                z74Var.f415796x = aVar3.k(iIntValue);
                return 0;
            case 20:
                z74Var.f415797y = aVar3.k(iIntValue);
                return 0;
            case 21:
                z74Var.f415798z = aVar3.g(iIntValue);
                return 0;
            case 22:
                z74Var.A = aVar3.g(iIntValue);
                return 0;
            case 23:
                z74Var.B = aVar3.k(iIntValue);
                return 0;
            case 24:
                z74Var.C = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
