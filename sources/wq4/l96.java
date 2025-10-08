package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class l96 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f403872d;

    /* renamed from: e, reason: collision with root package name */
    public int f403873e;

    /* renamed from: f, reason: collision with root package name */
    public String f403874f;

    /* renamed from: g, reason: collision with root package name */
    public String f403875g;

    /* renamed from: h, reason: collision with root package name */
    public int f403876h;

    /* renamed from: i, reason: collision with root package name */
    public int f403877i;

    /* renamed from: n, reason: collision with root package name */
    public boolean f403879n;

    /* renamed from: o, reason: collision with root package name */
    public String f403880o;

    /* renamed from: q, reason: collision with root package name */
    public String f403882q;

    /* renamed from: m, reason: collision with root package name */
    public final LinkedList f403878m = new LinkedList();

    /* renamed from: p, reason: collision with root package name */
    public final LinkedList f403881p = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l96)) {
            return false;
        }
        l96 l96Var = (l96) fVar;
        return oy0.f.a(Integer.valueOf(this.f403872d), Integer.valueOf(l96Var.f403872d)) && oy0.f.a(Integer.valueOf(this.f403873e), Integer.valueOf(l96Var.f403873e)) && oy0.f.a(this.f403874f, l96Var.f403874f) && oy0.f.a(this.f403875g, l96Var.f403875g) && oy0.f.a(Integer.valueOf(this.f403876h), Integer.valueOf(l96Var.f403876h)) && oy0.f.a(Integer.valueOf(this.f403877i), Integer.valueOf(l96Var.f403877i)) && oy0.f.a(this.f403878m, l96Var.f403878m) && oy0.f.a(Boolean.valueOf(this.f403879n), Boolean.valueOf(l96Var.f403879n)) && oy0.f.a(this.f403880o, l96Var.f403880o) && oy0.f.a(this.f403881p, l96Var.f403881p) && oy0.f.a(this.f403882q, l96Var.f403882q);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f403881p;
        LinkedList linkedList2 = this.f403878m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f403872d);
            aVar.e(2, this.f403873e);
            String str = this.f403874f;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f403875g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.e(5, this.f403876h);
            aVar.e(6, this.f403877i);
            aVar.g(7, 8, linkedList2);
            aVar.a(8, this.f403879n);
            String str3 = this.f403880o;
            if (str3 != null) {
                aVar.j(9, str3);
            }
            aVar.g(10, 8, linkedList);
            String str4 = this.f403882q;
            if (str4 == null) {
                return 0;
            }
            aVar.j(11, str4);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f403872d) + 0 + gl5.a.e(2, this.f403873e);
            String str5 = this.f403874f;
            if (str5 != null) {
                iE += gl5.a.j(3, str5);
            }
            String str6 = this.f403875g;
            if (str6 != null) {
                iE += gl5.a.j(4, str6);
            }
            int iE2 = iE + gl5.a.e(5, this.f403876h) + gl5.a.e(6, this.f403877i) + gl5.a.g(7, 8, linkedList2) + gl5.a.a(8, this.f403879n);
            String str7 = this.f403880o;
            if (str7 != null) {
                iE2 += gl5.a.j(9, str7);
            }
            int iG = iE2 + gl5.a.g(10, 8, linkedList);
            String str8 = this.f403882q;
            return str8 != null ? iG + gl5.a.j(11, str8) : iG;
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
        l96 l96Var = (l96) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                l96Var.f403872d = aVar3.g(iIntValue);
                return 0;
            case 2:
                l96Var.f403873e = aVar3.g(iIntValue);
                return 0;
            case 3:
                l96Var.f403874f = aVar3.k(iIntValue);
                return 0;
            case 4:
                l96Var.f403875g = aVar3.k(iIntValue);
                return 0;
            case 5:
                l96Var.f403876h = aVar3.g(iIntValue);
                return 0;
            case 6:
                l96Var.f403877i = aVar3.g(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    k96 k96Var = new k96();
                    if (bArr2 != null && bArr2.length > 0) {
                        k96Var.parseFrom(bArr2);
                    }
                    l96Var.f403878m.add(k96Var);
                }
                return 0;
            case 8:
                l96Var.f403879n = aVar3.c(iIntValue);
                return 0;
            case 9:
                l96Var.f403880o = aVar3.k(iIntValue);
                return 0;
            case 10:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    n96 n96Var = new n96();
                    if (bArr3 != null && bArr3.length > 0) {
                        n96Var.parseFrom(bArr3);
                    }
                    l96Var.f403881p.add(n96Var);
                }
                return 0;
            case 11:
                l96Var.f403882q = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
