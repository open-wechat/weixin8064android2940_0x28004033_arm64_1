package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class f84 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f398865d;

    /* renamed from: e, reason: collision with root package name */
    public String f398866e;

    /* renamed from: f, reason: collision with root package name */
    public String f398867f;

    /* renamed from: g, reason: collision with root package name */
    public String f398868g;

    /* renamed from: i, reason: collision with root package name */
    public float f398870i;

    /* renamed from: m, reason: collision with root package name */
    public String f398871m;

    /* renamed from: n, reason: collision with root package name */
    public int f398872n;

    /* renamed from: o, reason: collision with root package name */
    public String f398873o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f398874p;

    /* renamed from: q, reason: collision with root package name */
    public String f398875q;

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f398869h = new LinkedList();

    /* renamed from: r, reason: collision with root package name */
    public final LinkedList f398876r = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof f84)) {
            return false;
        }
        f84 f84Var = (f84) fVar;
        return oy0.f.a(this.f398865d, f84Var.f398865d) && oy0.f.a(this.f398866e, f84Var.f398866e) && oy0.f.a(this.f398867f, f84Var.f398867f) && oy0.f.a(this.f398868g, f84Var.f398868g) && oy0.f.a(this.f398869h, f84Var.f398869h) && oy0.f.a(Float.valueOf(this.f398870i), Float.valueOf(f84Var.f398870i)) && oy0.f.a(this.f398871m, f84Var.f398871m) && oy0.f.a(Integer.valueOf(this.f398872n), Integer.valueOf(f84Var.f398872n)) && oy0.f.a(this.f398873o, f84Var.f398873o) && oy0.f.a(Boolean.valueOf(this.f398874p), Boolean.valueOf(f84Var.f398874p)) && oy0.f.a(this.f398875q, f84Var.f398875q) && oy0.f.a(this.f398876r, f84Var.f398876r);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f398876r;
        LinkedList linkedList2 = this.f398869h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f398865d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f398866e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f398867f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f398868g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            aVar.g(5, 1, linkedList2);
            aVar.d(6, this.f398870i);
            String str5 = this.f398871m;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            aVar.e(8, this.f398872n);
            String str6 = this.f398873o;
            if (str6 != null) {
                aVar.j(9, str6);
            }
            aVar.a(10, this.f398874p);
            String str7 = this.f398875q;
            if (str7 != null) {
                aVar.j(11, str7);
            }
            aVar.g(12, 1, linkedList);
            return 0;
        }
        if (i16 == 1) {
            String str8 = this.f398865d;
            int iJ = str8 != null ? gl5.a.j(1, str8) + 0 : 0;
            String str9 = this.f398866e;
            if (str9 != null) {
                iJ += gl5.a.j(2, str9);
            }
            String str10 = this.f398867f;
            if (str10 != null) {
                iJ += gl5.a.j(3, str10);
            }
            String str11 = this.f398868g;
            if (str11 != null) {
                iJ += gl5.a.j(4, str11);
            }
            int iG = iJ + gl5.a.g(5, 1, linkedList2) + gl5.a.d(6, this.f398870i);
            String str12 = this.f398871m;
            if (str12 != null) {
                iG += gl5.a.j(7, str12);
            }
            int iE = iG + gl5.a.e(8, this.f398872n);
            String str13 = this.f398873o;
            if (str13 != null) {
                iE += gl5.a.j(9, str13);
            }
            int iA = iE + gl5.a.a(10, this.f398874p);
            String str14 = this.f398875q;
            if (str14 != null) {
                iA += gl5.a.j(11, str14);
            }
            return iA + gl5.a.g(12, 1, linkedList);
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
        f84 f84Var = (f84) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                f84Var.f398865d = aVar3.k(iIntValue);
                return 0;
            case 2:
                f84Var.f398866e = aVar3.k(iIntValue);
                return 0;
            case 3:
                f84Var.f398867f = aVar3.k(iIntValue);
                return 0;
            case 4:
                f84Var.f398868g = aVar3.k(iIntValue);
                return 0;
            case 5:
                f84Var.f398869h.add(aVar3.k(iIntValue));
                return 0;
            case 6:
                f84Var.f398870i = aVar3.f(iIntValue);
                return 0;
            case 7:
                f84Var.f398871m = aVar3.k(iIntValue);
                return 0;
            case 8:
                f84Var.f398872n = aVar3.g(iIntValue);
                return 0;
            case 9:
                f84Var.f398873o = aVar3.k(iIntValue);
                return 0;
            case 10:
                f84Var.f398874p = aVar3.c(iIntValue);
                return 0;
            case 11:
                f84Var.f398875q = aVar3.k(iIntValue);
                return 0;
            case 12:
                f84Var.f398876r.add(aVar3.k(iIntValue));
                return 0;
            default:
                return -1;
        }
    }
}
