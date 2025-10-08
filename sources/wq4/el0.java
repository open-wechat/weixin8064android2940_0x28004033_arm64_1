package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class el0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f398255d;

    /* renamed from: e, reason: collision with root package name */
    public String f398256e;

    /* renamed from: f, reason: collision with root package name */
    public String f398257f;

    /* renamed from: g, reason: collision with root package name */
    public String f398258g;

    /* renamed from: h, reason: collision with root package name */
    public String f398259h;

    /* renamed from: i, reason: collision with root package name */
    public String f398260i;

    /* renamed from: m, reason: collision with root package name */
    public final LinkedList f398261m = new LinkedList();

    /* renamed from: n, reason: collision with root package name */
    public int f398262n;

    /* renamed from: o, reason: collision with root package name */
    public tl0 f398263o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof el0)) {
            return false;
        }
        el0 el0Var = (el0) fVar;
        return oy0.f.a(this.f398255d, el0Var.f398255d) && oy0.f.a(this.f398256e, el0Var.f398256e) && oy0.f.a(this.f398257f, el0Var.f398257f) && oy0.f.a(this.f398258g, el0Var.f398258g) && oy0.f.a(this.f398259h, el0Var.f398259h) && oy0.f.a(this.f398260i, el0Var.f398260i) && oy0.f.a(this.f398261m, el0Var.f398261m) && oy0.f.a(Integer.valueOf(this.f398262n), Integer.valueOf(el0Var.f398262n)) && oy0.f.a(this.f398263o, el0Var.f398263o);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f398261m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f398255d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f398256e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f398257f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f398258g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f398259h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            String str6 = this.f398260i;
            if (str6 != null) {
                aVar.j(6, str6);
            }
            aVar.g(7, 1, linkedList);
            aVar.e(8, this.f398262n);
            tl0 tl0Var = this.f398263o;
            if (tl0Var != null) {
                aVar.i(9, tl0Var.computeSize());
                this.f398263o.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f398255d;
            int iJ = str7 != null ? 0 + gl5.a.j(1, str7) : 0;
            String str8 = this.f398256e;
            if (str8 != null) {
                iJ += gl5.a.j(2, str8);
            }
            String str9 = this.f398257f;
            if (str9 != null) {
                iJ += gl5.a.j(3, str9);
            }
            String str10 = this.f398258g;
            if (str10 != null) {
                iJ += gl5.a.j(4, str10);
            }
            String str11 = this.f398259h;
            if (str11 != null) {
                iJ += gl5.a.j(5, str11);
            }
            String str12 = this.f398260i;
            if (str12 != null) {
                iJ += gl5.a.j(6, str12);
            }
            int iG = iJ + gl5.a.g(7, 1, linkedList) + gl5.a.e(8, this.f398262n);
            tl0 tl0Var2 = this.f398263o;
            return tl0Var2 != null ? iG + gl5.a.i(9, tl0Var2.computeSize()) : iG;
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
        el0 el0Var = (el0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                el0Var.f398255d = aVar3.k(iIntValue);
                return 0;
            case 2:
                el0Var.f398256e = aVar3.k(iIntValue);
                return 0;
            case 3:
                el0Var.f398257f = aVar3.k(iIntValue);
                return 0;
            case 4:
                el0Var.f398258g = aVar3.k(iIntValue);
                return 0;
            case 5:
                el0Var.f398259h = aVar3.k(iIntValue);
                return 0;
            case 6:
                el0Var.f398260i = aVar3.k(iIntValue);
                return 0;
            case 7:
                el0Var.f398261m.add(aVar3.k(iIntValue));
                return 0;
            case 8:
                el0Var.f398262n = aVar3.g(iIntValue);
                return 0;
            case 9:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    tl0 tl0Var3 = new tl0();
                    if (bArr2 != null && bArr2.length > 0) {
                        tl0Var3.parseFrom(bArr2);
                    }
                    el0Var.f398263o = tl0Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
