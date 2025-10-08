package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class n8 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f405470d;

    /* renamed from: e, reason: collision with root package name */
    public String f405471e;

    /* renamed from: g, reason: collision with root package name */
    public String f405473g;

    /* renamed from: h, reason: collision with root package name */
    public int f405474h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f405475i;

    /* renamed from: m, reason: collision with root package name */
    public int f405476m;

    /* renamed from: n, reason: collision with root package name */
    public int f405477n;

    /* renamed from: o, reason: collision with root package name */
    public int f405478o;

    /* renamed from: p, reason: collision with root package name */
    public int f405479p;

    /* renamed from: q, reason: collision with root package name */
    public int f405480q;

    /* renamed from: f, reason: collision with root package name */
    public int f405472f = 600;

    /* renamed from: r, reason: collision with root package name */
    public int f405481r = -1;

    /* renamed from: s, reason: collision with root package name */
    public boolean f405482s = false;

    /* renamed from: t, reason: collision with root package name */
    public final LinkedList f405483t = new LinkedList();

    /* renamed from: u, reason: collision with root package name */
    public final LinkedList f405484u = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof n8)) {
            return false;
        }
        n8 n8Var = (n8) fVar;
        return oy0.f.a(this.f405470d, n8Var.f405470d) && oy0.f.a(this.f405471e, n8Var.f405471e) && oy0.f.a(Integer.valueOf(this.f405472f), Integer.valueOf(n8Var.f405472f)) && oy0.f.a(this.f405473g, n8Var.f405473g) && oy0.f.a(Integer.valueOf(this.f405474h), Integer.valueOf(n8Var.f405474h)) && oy0.f.a(Boolean.valueOf(this.f405475i), Boolean.valueOf(n8Var.f405475i)) && oy0.f.a(Integer.valueOf(this.f405476m), Integer.valueOf(n8Var.f405476m)) && oy0.f.a(Integer.valueOf(this.f405477n), Integer.valueOf(n8Var.f405477n)) && oy0.f.a(Integer.valueOf(this.f405478o), Integer.valueOf(n8Var.f405478o)) && oy0.f.a(Integer.valueOf(this.f405479p), Integer.valueOf(n8Var.f405479p)) && oy0.f.a(Integer.valueOf(this.f405480q), Integer.valueOf(n8Var.f405480q)) && oy0.f.a(Integer.valueOf(this.f405481r), Integer.valueOf(n8Var.f405481r)) && oy0.f.a(Boolean.valueOf(this.f405482s), Boolean.valueOf(n8Var.f405482s)) && oy0.f.a(this.f405483t, n8Var.f405483t) && oy0.f.a(this.f405484u, n8Var.f405484u);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f405484u;
        LinkedList linkedList2 = this.f405483t;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f405470d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f405471e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f405472f);
            String str3 = this.f405473g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.e(5, this.f405474h);
            aVar.a(6, this.f405475i);
            aVar.e(7, this.f405476m);
            aVar.e(8, this.f405477n);
            aVar.e(9, this.f405478o);
            aVar.e(10, this.f405479p);
            aVar.e(11, this.f405480q);
            aVar.e(12, this.f405481r);
            aVar.a(13, this.f405482s);
            aVar.g(14, 8, linkedList2);
            aVar.g(16, 1, linkedList);
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f405470d;
            int iJ = str4 != null ? gl5.a.j(1, str4) + 0 : 0;
            String str5 = this.f405471e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            int iE = iJ + gl5.a.e(3, this.f405472f);
            String str6 = this.f405473g;
            if (str6 != null) {
                iE += gl5.a.j(4, str6);
            }
            return iE + gl5.a.e(5, this.f405474h) + gl5.a.a(6, this.f405475i) + gl5.a.e(7, this.f405476m) + gl5.a.e(8, this.f405477n) + gl5.a.e(9, this.f405478o) + gl5.a.e(10, this.f405479p) + gl5.a.e(11, this.f405480q) + gl5.a.e(12, this.f405481r) + gl5.a.a(13, this.f405482s) + gl5.a.g(14, 8, linkedList2) + gl5.a.g(16, 1, linkedList);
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
        n8 n8Var = (n8) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                n8Var.f405470d = aVar3.k(iIntValue);
                return 0;
            case 2:
                n8Var.f405471e = aVar3.k(iIntValue);
                return 0;
            case 3:
                n8Var.f405472f = aVar3.g(iIntValue);
                return 0;
            case 4:
                n8Var.f405473g = aVar3.k(iIntValue);
                return 0;
            case 5:
                n8Var.f405474h = aVar3.g(iIntValue);
                return 0;
            case 6:
                n8Var.f405475i = aVar3.c(iIntValue);
                return 0;
            case 7:
                n8Var.f405476m = aVar3.g(iIntValue);
                return 0;
            case 8:
                n8Var.f405477n = aVar3.g(iIntValue);
                return 0;
            case 9:
                n8Var.f405478o = aVar3.g(iIntValue);
                return 0;
            case 10:
                n8Var.f405479p = aVar3.g(iIntValue);
                return 0;
            case 11:
                n8Var.f405480q = aVar3.g(iIntValue);
                return 0;
            case 12:
                n8Var.f405481r = aVar3.g(iIntValue);
                return 0;
            case 13:
                n8Var.f405482s = aVar3.c(iIntValue);
                return 0;
            case 14:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    l96 l96Var = new l96();
                    if (bArr2 != null && bArr2.length > 0) {
                        l96Var.parseFrom(bArr2);
                    }
                    n8Var.f405483t.add(l96Var);
                }
                return 0;
            case 15:
            default:
                return -1;
            case 16:
                n8Var.f405484u.add(aVar3.k(iIntValue));
                return 0;
        }
    }
}
