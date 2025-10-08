package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class lj0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f404094d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f404095e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public int f404096f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f404097g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f404098h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f404099i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f404100m;

    /* renamed from: n, reason: collision with root package name */
    public String f404101n;

    /* renamed from: o, reason: collision with root package name */
    public String f404102o;

    /* renamed from: p, reason: collision with root package name */
    public String f404103p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f404104q;

    /* renamed from: r, reason: collision with root package name */
    public int f404105r;

    /* renamed from: s, reason: collision with root package name */
    public int f404106s;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof lj0)) {
            return false;
        }
        lj0 lj0Var = (lj0) fVar;
        return oy0.f.a(Long.valueOf(this.f404094d), Long.valueOf(lj0Var.f404094d)) && oy0.f.a(this.f404095e, lj0Var.f404095e) && oy0.f.a(Integer.valueOf(this.f404096f), Integer.valueOf(lj0Var.f404096f)) && oy0.f.a(Boolean.valueOf(this.f404097g), Boolean.valueOf(lj0Var.f404097g)) && oy0.f.a(Boolean.valueOf(this.f404098h), Boolean.valueOf(lj0Var.f404098h)) && oy0.f.a(Boolean.valueOf(this.f404099i), Boolean.valueOf(lj0Var.f404099i)) && oy0.f.a(Boolean.valueOf(this.f404100m), Boolean.valueOf(lj0Var.f404100m)) && oy0.f.a(this.f404101n, lj0Var.f404101n) && oy0.f.a(this.f404102o, lj0Var.f404102o) && oy0.f.a(this.f404103p, lj0Var.f404103p) && oy0.f.a(Boolean.valueOf(this.f404104q), Boolean.valueOf(lj0Var.f404104q)) && oy0.f.a(Integer.valueOf(this.f404105r), Integer.valueOf(lj0Var.f404105r)) && oy0.f.a(Integer.valueOf(this.f404106s), Integer.valueOf(lj0Var.f404106s));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f404095e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f404094d);
            aVar.g(2, 2, linkedList);
            aVar.e(3, this.f404096f);
            aVar.a(4, this.f404097g);
            aVar.a(5, this.f404098h);
            aVar.a(6, this.f404099i);
            aVar.a(7, this.f404100m);
            String str = this.f404101n;
            if (str != null) {
                aVar.j(8, str);
            }
            String str2 = this.f404102o;
            if (str2 != null) {
                aVar.j(9, str2);
            }
            String str3 = this.f404103p;
            if (str3 != null) {
                aVar.j(10, str3);
            }
            aVar.a(11, this.f404104q);
            aVar.e(12, this.f404105r);
            aVar.e(13, this.f404106s);
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f404094d) + 0 + gl5.a.g(2, 2, linkedList) + gl5.a.e(3, this.f404096f) + gl5.a.a(4, this.f404097g) + gl5.a.a(5, this.f404098h) + gl5.a.a(6, this.f404099i) + gl5.a.a(7, this.f404100m);
            String str4 = this.f404101n;
            if (str4 != null) {
                iH += gl5.a.j(8, str4);
            }
            String str5 = this.f404102o;
            if (str5 != null) {
                iH += gl5.a.j(9, str5);
            }
            String str6 = this.f404103p;
            if (str6 != null) {
                iH += gl5.a.j(10, str6);
            }
            return iH + gl5.a.a(11, this.f404104q) + gl5.a.e(12, this.f404105r) + gl5.a.e(13, this.f404106s);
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
        lj0 lj0Var = (lj0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                lj0Var.f404094d = aVar3.i(iIntValue);
                return 0;
            case 2:
                lj0Var.f404095e.add(Integer.valueOf(aVar3.g(iIntValue)));
                return 0;
            case 3:
                lj0Var.f404096f = aVar3.g(iIntValue);
                return 0;
            case 4:
                lj0Var.f404097g = aVar3.c(iIntValue);
                return 0;
            case 5:
                lj0Var.f404098h = aVar3.c(iIntValue);
                return 0;
            case 6:
                lj0Var.f404099i = aVar3.c(iIntValue);
                return 0;
            case 7:
                lj0Var.f404100m = aVar3.c(iIntValue);
                return 0;
            case 8:
                lj0Var.f404101n = aVar3.k(iIntValue);
                return 0;
            case 9:
                lj0Var.f404102o = aVar3.k(iIntValue);
                return 0;
            case 10:
                lj0Var.f404103p = aVar3.k(iIntValue);
                return 0;
            case 11:
                lj0Var.f404104q = aVar3.c(iIntValue);
                return 0;
            case 12:
                lj0Var.f404105r = aVar3.g(iIntValue);
                return 0;
            case 13:
                lj0Var.f404106s = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
