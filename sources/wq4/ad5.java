package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class ad5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f394669d;

    /* renamed from: e, reason: collision with root package name */
    public String f394670e;

    /* renamed from: f, reason: collision with root package name */
    public int f394671f;

    /* renamed from: h, reason: collision with root package name */
    public int f394673h;

    /* renamed from: n, reason: collision with root package name */
    public int f394676n;

    /* renamed from: o, reason: collision with root package name */
    public String f394677o;

    /* renamed from: p, reason: collision with root package name */
    public String f394678p;

    /* renamed from: q, reason: collision with root package name */
    public String f394679q;

    /* renamed from: r, reason: collision with root package name */
    public int f394680r;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f394672g = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f394674i = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public final LinkedList f394675m = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ad5)) {
            return false;
        }
        ad5 ad5Var = (ad5) fVar;
        return oy0.f.a(this.f394669d, ad5Var.f394669d) && oy0.f.a(this.f394670e, ad5Var.f394670e) && oy0.f.a(Integer.valueOf(this.f394671f), Integer.valueOf(ad5Var.f394671f)) && oy0.f.a(this.f394672g, ad5Var.f394672g) && oy0.f.a(Integer.valueOf(this.f394673h), Integer.valueOf(ad5Var.f394673h)) && oy0.f.a(this.f394674i, ad5Var.f394674i) && oy0.f.a(this.f394675m, ad5Var.f394675m) && oy0.f.a(Integer.valueOf(this.f394676n), Integer.valueOf(ad5Var.f394676n)) && oy0.f.a(this.f394677o, ad5Var.f394677o) && oy0.f.a(this.f394678p, ad5Var.f394678p) && oy0.f.a(this.f394679q, ad5Var.f394679q) && oy0.f.a(Integer.valueOf(this.f394680r), Integer.valueOf(ad5Var.f394680r));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f394675m;
        LinkedList linkedList2 = this.f394674i;
        LinkedList linkedList3 = this.f394672g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f394669d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f394670e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f394671f);
            aVar.g(4, 1, linkedList3);
            aVar.e(5, this.f394673h);
            aVar.g(6, 8, linkedList2);
            aVar.g(7, 1, linkedList);
            aVar.e(8, this.f394676n);
            String str3 = this.f394677o;
            if (str3 != null) {
                aVar.j(9, str3);
            }
            String str4 = this.f394678p;
            if (str4 != null) {
                aVar.j(10, str4);
            }
            String str5 = this.f394679q;
            if (str5 != null) {
                aVar.j(11, str5);
            }
            aVar.e(12, this.f394680r);
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f394669d;
            int iJ = str6 != null ? gl5.a.j(1, str6) + 0 : 0;
            String str7 = this.f394670e;
            if (str7 != null) {
                iJ += gl5.a.j(2, str7);
            }
            int iE = iJ + gl5.a.e(3, this.f394671f) + gl5.a.g(4, 1, linkedList3) + gl5.a.e(5, this.f394673h) + gl5.a.g(6, 8, linkedList2) + gl5.a.g(7, 1, linkedList) + gl5.a.e(8, this.f394676n);
            String str8 = this.f394677o;
            if (str8 != null) {
                iE += gl5.a.j(9, str8);
            }
            String str9 = this.f394678p;
            if (str9 != null) {
                iE += gl5.a.j(10, str9);
            }
            String str10 = this.f394679q;
            if (str10 != null) {
                iE += gl5.a.j(11, str10);
            }
            return iE + gl5.a.e(12, this.f394680r);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList3.clear();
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
        ad5 ad5Var = (ad5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ad5Var.f394669d = aVar3.k(iIntValue);
                return 0;
            case 2:
                ad5Var.f394670e = aVar3.k(iIntValue);
                return 0;
            case 3:
                ad5Var.f394671f = aVar3.g(iIntValue);
                return 0;
            case 4:
                ad5Var.f394672g.add(aVar3.k(iIntValue));
                return 0;
            case 5:
                ad5Var.f394673h = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    ad5 ad5Var2 = new ad5();
                    if (bArr2 != null && bArr2.length > 0) {
                        ad5Var2.parseFrom(bArr2);
                    }
                    ad5Var.f394674i.add(ad5Var2);
                }
                return 0;
            case 7:
                ad5Var.f394675m.add(aVar3.k(iIntValue));
                return 0;
            case 8:
                ad5Var.f394676n = aVar3.g(iIntValue);
                return 0;
            case 9:
                ad5Var.f394677o = aVar3.k(iIntValue);
                return 0;
            case 10:
                ad5Var.f394678p = aVar3.k(iIntValue);
                return 0;
            case 11:
                ad5Var.f394679q = aVar3.k(iIntValue);
                return 0;
            case 12:
                ad5Var.f394680r = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
