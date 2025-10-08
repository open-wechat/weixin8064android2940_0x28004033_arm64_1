package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class ii3 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f401606d;

    /* renamed from: e, reason: collision with root package name */
    public String f401607e;

    /* renamed from: f, reason: collision with root package name */
    public String f401608f;

    /* renamed from: g, reason: collision with root package name */
    public String f401609g;

    /* renamed from: h, reason: collision with root package name */
    public String f401610h;

    /* renamed from: i, reason: collision with root package name */
    public String f401611i;

    /* renamed from: m, reason: collision with root package name */
    public String f401612m;

    /* renamed from: n, reason: collision with root package name */
    public String f401613n;

    /* renamed from: o, reason: collision with root package name */
    public String f401614o;

    /* renamed from: p, reason: collision with root package name */
    public rs6 f401615p;

    /* renamed from: q, reason: collision with root package name */
    public String f401616q;

    /* renamed from: r, reason: collision with root package name */
    public String f401617r;

    /* renamed from: s, reason: collision with root package name */
    public String f401618s;

    /* renamed from: t, reason: collision with root package name */
    public String f401619t;

    /* renamed from: u, reason: collision with root package name */
    public String f401620u;

    /* renamed from: v, reason: collision with root package name */
    public int f401621v;

    /* renamed from: w, reason: collision with root package name */
    public final LinkedList f401622w = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ii3)) {
            return false;
        }
        ii3 ii3Var = (ii3) fVar;
        return oy0.f.a(this.BaseResponse, ii3Var.BaseResponse) && oy0.f.a(this.f401606d, ii3Var.f401606d) && oy0.f.a(this.f401607e, ii3Var.f401607e) && oy0.f.a(this.f401608f, ii3Var.f401608f) && oy0.f.a(this.f401609g, ii3Var.f401609g) && oy0.f.a(this.f401610h, ii3Var.f401610h) && oy0.f.a(this.f401611i, ii3Var.f401611i) && oy0.f.a(this.f401612m, ii3Var.f401612m) && oy0.f.a(this.f401613n, ii3Var.f401613n) && oy0.f.a(this.f401614o, ii3Var.f401614o) && oy0.f.a(this.f401615p, ii3Var.f401615p) && oy0.f.a(this.f401616q, ii3Var.f401616q) && oy0.f.a(this.f401617r, ii3Var.f401617r) && oy0.f.a(this.f401618s, ii3Var.f401618s) && oy0.f.a(this.f401619t, ii3Var.f401619t) && oy0.f.a(this.f401620u, ii3Var.f401620u) && oy0.f.a(Integer.valueOf(this.f401621v), Integer.valueOf(ii3Var.f401621v)) && oy0.f.a(this.f401622w, ii3Var.f401622w);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f401622w;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            String str = this.f401606d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f401607e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f401608f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f401609g;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f401610h;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            String str6 = this.f401611i;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            String str7 = this.f401612m;
            if (str7 != null) {
                aVar.j(8, str7);
            }
            String str8 = this.f401613n;
            if (str8 != null) {
                aVar.j(9, str8);
            }
            String str9 = this.f401614o;
            if (str9 != null) {
                aVar.j(10, str9);
            }
            rs6 rs6Var = this.f401615p;
            if (rs6Var != null) {
                aVar.i(11, rs6Var.computeSize());
                this.f401615p.writeFields(aVar);
            }
            String str10 = this.f401616q;
            if (str10 != null) {
                aVar.j(12, str10);
            }
            String str11 = this.f401617r;
            if (str11 != null) {
                aVar.j(13, str11);
            }
            String str12 = this.f401618s;
            if (str12 != null) {
                aVar.j(14, str12);
            }
            String str13 = this.f401619t;
            if (str13 != null) {
                aVar.j(15, str13);
            }
            String str14 = this.f401620u;
            if (str14 != null) {
                aVar.j(16, str14);
            }
            aVar.e(17, this.f401621v);
            aVar.g(18, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0;
            String str15 = this.f401606d;
            if (str15 != null) {
                i17 += gl5.a.j(2, str15);
            }
            String str16 = this.f401607e;
            if (str16 != null) {
                i17 += gl5.a.j(3, str16);
            }
            String str17 = this.f401608f;
            if (str17 != null) {
                i17 += gl5.a.j(4, str17);
            }
            String str18 = this.f401609g;
            if (str18 != null) {
                i17 += gl5.a.j(5, str18);
            }
            String str19 = this.f401610h;
            if (str19 != null) {
                i17 += gl5.a.j(6, str19);
            }
            String str20 = this.f401611i;
            if (str20 != null) {
                i17 += gl5.a.j(7, str20);
            }
            String str21 = this.f401612m;
            if (str21 != null) {
                i17 += gl5.a.j(8, str21);
            }
            String str22 = this.f401613n;
            if (str22 != null) {
                i17 += gl5.a.j(9, str22);
            }
            String str23 = this.f401614o;
            if (str23 != null) {
                i17 += gl5.a.j(10, str23);
            }
            rs6 rs6Var2 = this.f401615p;
            if (rs6Var2 != null) {
                i17 += gl5.a.i(11, rs6Var2.computeSize());
            }
            String str24 = this.f401616q;
            if (str24 != null) {
                i17 += gl5.a.j(12, str24);
            }
            String str25 = this.f401617r;
            if (str25 != null) {
                i17 += gl5.a.j(13, str25);
            }
            String str26 = this.f401618s;
            if (str26 != null) {
                i17 += gl5.a.j(14, str26);
            }
            String str27 = this.f401619t;
            if (str27 != null) {
                i17 += gl5.a.j(15, str27);
            }
            String str28 = this.f401620u;
            if (str28 != null) {
                i17 += gl5.a.j(16, str28);
            }
            return i17 + gl5.a.e(17, this.f401621v) + gl5.a.g(18, 8, linkedList);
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
        ii3 ii3Var = (ii3) objArr[1];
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
                    ii3Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                ii3Var.f401606d = aVar3.k(iIntValue);
                return 0;
            case 3:
                ii3Var.f401607e = aVar3.k(iIntValue);
                return 0;
            case 4:
                ii3Var.f401608f = aVar3.k(iIntValue);
                return 0;
            case 5:
                ii3Var.f401609g = aVar3.k(iIntValue);
                return 0;
            case 6:
                ii3Var.f401610h = aVar3.k(iIntValue);
                return 0;
            case 7:
                ii3Var.f401611i = aVar3.k(iIntValue);
                return 0;
            case 8:
                ii3Var.f401612m = aVar3.k(iIntValue);
                return 0;
            case 9:
                ii3Var.f401613n = aVar3.k(iIntValue);
                return 0;
            case 10:
                ii3Var.f401614o = aVar3.k(iIntValue);
                return 0;
            case 11:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    rs6 rs6Var3 = new rs6();
                    if (bArr3 != null && bArr3.length > 0) {
                        rs6Var3.parseFrom(bArr3);
                    }
                    ii3Var.f401615p = rs6Var3;
                }
                return 0;
            case 12:
                ii3Var.f401616q = aVar3.k(iIntValue);
                return 0;
            case 13:
                ii3Var.f401617r = aVar3.k(iIntValue);
                return 0;
            case 14:
                ii3Var.f401618s = aVar3.k(iIntValue);
                return 0;
            case 15:
                ii3Var.f401619t = aVar3.k(iIntValue);
                return 0;
            case 16:
                ii3Var.f401620u = aVar3.k(iIntValue);
                return 0;
            case 17:
                ii3Var.f401621v = aVar3.g(iIntValue);
                return 0;
            case 18:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    ls6 ls6Var = new ls6();
                    if (bArr4 != null && bArr4.length > 0) {
                        ls6Var.parseFrom(bArr4);
                    }
                    ii3Var.f401622w.add(ls6Var);
                }
                return 0;
            default:
                return -1;
        }
    }
}
