package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class rf5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f409024d;

    /* renamed from: e, reason: collision with root package name */
    public int f409025e;

    /* renamed from: f, reason: collision with root package name */
    public String f409026f;

    /* renamed from: g, reason: collision with root package name */
    public int f409027g;

    /* renamed from: h, reason: collision with root package name */
    public LinkedList f409028h = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f409029i;

    /* renamed from: m, reason: collision with root package name */
    public String f409030m;

    /* renamed from: n, reason: collision with root package name */
    public int f409031n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof rf5)) {
            return false;
        }
        rf5 rf5Var = (rf5) fVar;
        return oy0.f.a(this.f409024d, rf5Var.f409024d) && oy0.f.a(Integer.valueOf(this.f409025e), Integer.valueOf(rf5Var.f409025e)) && oy0.f.a(this.f409026f, rf5Var.f409026f) && oy0.f.a(Integer.valueOf(this.f409027g), Integer.valueOf(rf5Var.f409027g)) && oy0.f.a(this.f409028h, rf5Var.f409028h) && oy0.f.a(this.f409029i, rf5Var.f409029i) && oy0.f.a(this.f409030m, rf5Var.f409030m) && oy0.f.a(Integer.valueOf(this.f409031n), Integer.valueOf(rf5Var.f409031n));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f409024d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f409025e);
            String str2 = this.f409026f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f409027g);
            aVar.g(5, 8, this.f409028h);
            com.tencent.mm.protobuf.g gVar = this.f409029i;
            if (gVar != null) {
                aVar.b(6, gVar);
            }
            String str3 = this.f409030m;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            aVar.e(8, this.f409031n);
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f409024d;
            int iJ = (str4 != null ? 0 + gl5.a.j(1, str4) : 0) + gl5.a.e(2, this.f409025e);
            String str5 = this.f409026f;
            if (str5 != null) {
                iJ += gl5.a.j(3, str5);
            }
            int iE = iJ + gl5.a.e(4, this.f409027g) + gl5.a.g(5, 8, this.f409028h);
            com.tencent.mm.protobuf.g gVar2 = this.f409029i;
            if (gVar2 != null) {
                iE += gl5.a.b(6, gVar2);
            }
            String str6 = this.f409030m;
            if (str6 != null) {
                iE += gl5.a.j(7, str6);
            }
            return iE + gl5.a.e(8, this.f409031n);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f409028h.clear();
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
        rf5 rf5Var = (rf5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                rf5Var.f409024d = aVar3.k(iIntValue);
                return 0;
            case 2:
                rf5Var.f409025e = aVar3.g(iIntValue);
                return 0;
            case 3:
                rf5Var.f409026f = aVar3.k(iIntValue);
                return 0;
            case 4:
                rf5Var.f409027g = aVar3.g(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    ht5 ht5Var = new ht5();
                    if (bArr2 != null && bArr2.length > 0) {
                        ht5Var.parseFrom(bArr2);
                    }
                    rf5Var.f409028h.add(ht5Var);
                }
                return 0;
            case 6:
                rf5Var.f409029i = aVar3.d(iIntValue);
                return 0;
            case 7:
                rf5Var.f409030m = aVar3.k(iIntValue);
                return 0;
            case 8:
                rf5Var.f409031n = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
