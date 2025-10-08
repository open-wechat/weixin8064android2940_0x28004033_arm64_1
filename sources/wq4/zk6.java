package wq4;

import java.util.LinkedList;

/* loaded from: classes13.dex */
public class zk6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f416143d;

    /* renamed from: e, reason: collision with root package name */
    public String f416144e;

    /* renamed from: f, reason: collision with root package name */
    public String f416145f;

    /* renamed from: g, reason: collision with root package name */
    public int f416146g;

    /* renamed from: h, reason: collision with root package name */
    public String f416147h;

    /* renamed from: i, reason: collision with root package name */
    public String f416148i;

    /* renamed from: m, reason: collision with root package name */
    public String f416149m;

    /* renamed from: n, reason: collision with root package name */
    public int f416150n;

    /* renamed from: o, reason: collision with root package name */
    public String f416151o;

    /* renamed from: p, reason: collision with root package name */
    public int f416152p;

    /* renamed from: q, reason: collision with root package name */
    public nh5 f416153q;

    /* renamed from: r, reason: collision with root package name */
    public String f416154r;

    /* renamed from: s, reason: collision with root package name */
    public int f416155s;

    /* renamed from: t, reason: collision with root package name */
    public nh5 f416156t;

    /* renamed from: u, reason: collision with root package name */
    public int f416157u;

    /* renamed from: v, reason: collision with root package name */
    public String f416158v;

    /* renamed from: w, reason: collision with root package name */
    public String f416159w;

    /* renamed from: x, reason: collision with root package name */
    public dw4 f416160x;

    /* renamed from: y, reason: collision with root package name */
    public dp3 f416161y;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zk6)) {
            return false;
        }
        zk6 zk6Var = (zk6) fVar;
        return oy0.f.a(this.f416143d, zk6Var.f416143d) && oy0.f.a(this.f416144e, zk6Var.f416144e) && oy0.f.a(this.f416145f, zk6Var.f416145f) && oy0.f.a(Integer.valueOf(this.f416146g), Integer.valueOf(zk6Var.f416146g)) && oy0.f.a(this.f416147h, zk6Var.f416147h) && oy0.f.a(this.f416148i, zk6Var.f416148i) && oy0.f.a(this.f416149m, zk6Var.f416149m) && oy0.f.a(Integer.valueOf(this.f416150n), Integer.valueOf(zk6Var.f416150n)) && oy0.f.a(this.f416151o, zk6Var.f416151o) && oy0.f.a(Integer.valueOf(this.f416152p), Integer.valueOf(zk6Var.f416152p)) && oy0.f.a(this.f416153q, zk6Var.f416153q) && oy0.f.a(this.f416154r, zk6Var.f416154r) && oy0.f.a(Integer.valueOf(this.f416155s), Integer.valueOf(zk6Var.f416155s)) && oy0.f.a(this.f416156t, zk6Var.f416156t) && oy0.f.a(Integer.valueOf(this.f416157u), Integer.valueOf(zk6Var.f416157u)) && oy0.f.a(this.f416158v, zk6Var.f416158v) && oy0.f.a(this.f416159w, zk6Var.f416159w) && oy0.f.a(this.f416160x, zk6Var.f416160x) && oy0.f.a(this.f416161y, zk6Var.f416161y);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f416143d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f416144e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f416145f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.e(4, this.f416146g);
            String str4 = this.f416147h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f416148i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            String str6 = this.f416149m;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            aVar.e(8, this.f416150n);
            String str7 = this.f416151o;
            if (str7 != null) {
                aVar.j(9, str7);
            }
            aVar.e(10, this.f416152p);
            nh5 nh5Var = this.f416153q;
            if (nh5Var != null) {
                aVar.i(11, nh5Var.computeSize());
                this.f416153q.writeFields(aVar);
            }
            String str8 = this.f416154r;
            if (str8 != null) {
                aVar.j(12, str8);
            }
            aVar.e(13, this.f416155s);
            nh5 nh5Var2 = this.f416156t;
            if (nh5Var2 != null) {
                aVar.i(14, nh5Var2.computeSize());
                this.f416156t.writeFields(aVar);
            }
            aVar.e(15, this.f416157u);
            String str9 = this.f416158v;
            if (str9 != null) {
                aVar.j(16, str9);
            }
            String str10 = this.f416159w;
            if (str10 != null) {
                aVar.j(17, str10);
            }
            dw4 dw4Var = this.f416160x;
            if (dw4Var != null) {
                aVar.i(18, dw4Var.computeSize());
                this.f416160x.writeFields(aVar);
            }
            dp3 dp3Var = this.f416161y;
            if (dp3Var != null) {
                aVar.i(19, dp3Var.computeSize());
                this.f416161y.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str11 = this.f416143d;
            int iJ = str11 != null ? gl5.a.j(1, str11) + 0 : 0;
            String str12 = this.f416144e;
            if (str12 != null) {
                iJ += gl5.a.j(2, str12);
            }
            String str13 = this.f416145f;
            if (str13 != null) {
                iJ += gl5.a.j(3, str13);
            }
            int iE = iJ + gl5.a.e(4, this.f416146g);
            String str14 = this.f416147h;
            if (str14 != null) {
                iE += gl5.a.j(5, str14);
            }
            String str15 = this.f416148i;
            if (str15 != null) {
                iE += gl5.a.j(6, str15);
            }
            String str16 = this.f416149m;
            if (str16 != null) {
                iE += gl5.a.j(7, str16);
            }
            int iE2 = iE + gl5.a.e(8, this.f416150n);
            String str17 = this.f416151o;
            if (str17 != null) {
                iE2 += gl5.a.j(9, str17);
            }
            int iE3 = iE2 + gl5.a.e(10, this.f416152p);
            nh5 nh5Var3 = this.f416153q;
            if (nh5Var3 != null) {
                iE3 += gl5.a.i(11, nh5Var3.computeSize());
            }
            String str18 = this.f416154r;
            if (str18 != null) {
                iE3 += gl5.a.j(12, str18);
            }
            int iE4 = iE3 + gl5.a.e(13, this.f416155s);
            nh5 nh5Var4 = this.f416156t;
            if (nh5Var4 != null) {
                iE4 += gl5.a.i(14, nh5Var4.computeSize());
            }
            int iE5 = iE4 + gl5.a.e(15, this.f416157u);
            String str19 = this.f416158v;
            if (str19 != null) {
                iE5 += gl5.a.j(16, str19);
            }
            String str20 = this.f416159w;
            if (str20 != null) {
                iE5 += gl5.a.j(17, str20);
            }
            dw4 dw4Var2 = this.f416160x;
            if (dw4Var2 != null) {
                iE5 += gl5.a.i(18, dw4Var2.computeSize());
            }
            dp3 dp3Var2 = this.f416161y;
            return dp3Var2 != null ? iE5 + gl5.a.i(19, dp3Var2.computeSize()) : iE5;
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
        zk6 zk6Var = (zk6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                zk6Var.f416143d = aVar3.k(iIntValue);
                return 0;
            case 2:
                zk6Var.f416144e = aVar3.k(iIntValue);
                return 0;
            case 3:
                zk6Var.f416145f = aVar3.k(iIntValue);
                return 0;
            case 4:
                zk6Var.f416146g = aVar3.g(iIntValue);
                return 0;
            case 5:
                zk6Var.f416147h = aVar3.k(iIntValue);
                return 0;
            case 6:
                zk6Var.f416148i = aVar3.k(iIntValue);
                return 0;
            case 7:
                zk6Var.f416149m = aVar3.k(iIntValue);
                return 0;
            case 8:
                zk6Var.f416150n = aVar3.g(iIntValue);
                return 0;
            case 9:
                zk6Var.f416151o = aVar3.k(iIntValue);
                return 0;
            case 10:
                zk6Var.f416152p = aVar3.g(iIntValue);
                return 0;
            case 11:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    nh5 nh5Var5 = new nh5();
                    if (bArr != null && bArr.length > 0) {
                        nh5Var5.b(bArr);
                    }
                    zk6Var.f416153q = nh5Var5;
                }
                return 0;
            case 12:
                zk6Var.f416154r = aVar3.k(iIntValue);
                return 0;
            case 13:
                zk6Var.f416155s = aVar3.g(iIntValue);
                return 0;
            case 14:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    nh5 nh5Var6 = new nh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        nh5Var6.b(bArr2);
                    }
                    zk6Var.f416156t = nh5Var6;
                }
                return 0;
            case 15:
                zk6Var.f416157u = aVar3.g(iIntValue);
                return 0;
            case 16:
                zk6Var.f416158v = aVar3.k(iIntValue);
                return 0;
            case 17:
                zk6Var.f416159w = aVar3.k(iIntValue);
                return 0;
            case 18:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    dw4 dw4Var3 = new dw4();
                    if (bArr3 != null && bArr3.length > 0) {
                        dw4Var3.parseFrom(bArr3);
                    }
                    zk6Var.f416160x = dw4Var3;
                }
                return 0;
            case 19:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    dp3 dp3Var3 = new dp3();
                    if (bArr4 != null && bArr4.length > 0) {
                        dp3Var3.parseFrom(bArr4);
                    }
                    zk6Var.f416161y = dp3Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
