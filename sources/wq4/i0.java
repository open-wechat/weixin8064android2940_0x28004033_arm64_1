package wq4;

import java.util.LinkedList;

/* loaded from: classes11.dex */
public class i0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f401207d;

    /* renamed from: e, reason: collision with root package name */
    public String f401208e;

    /* renamed from: f, reason: collision with root package name */
    public String f401209f;

    /* renamed from: g, reason: collision with root package name */
    public String f401210g;

    /* renamed from: h, reason: collision with root package name */
    public String f401211h;

    /* renamed from: i, reason: collision with root package name */
    public String f401212i;

    /* renamed from: m, reason: collision with root package name */
    public final LinkedList f401213m = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i0)) {
            return false;
        }
        i0 i0Var = (i0) fVar;
        return oy0.f.a(this.f401207d, i0Var.f401207d) && oy0.f.a(this.f401208e, i0Var.f401208e) && oy0.f.a(this.f401209f, i0Var.f401209f) && oy0.f.a(this.f401210g, i0Var.f401210g) && oy0.f.a(this.f401211h, i0Var.f401211h) && oy0.f.a(this.f401212i, i0Var.f401212i) && oy0.f.a(this.f401213m, i0Var.f401213m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f401213m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f401207d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f401208e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f401209f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f401210g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f401211h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            String str6 = this.f401212i;
            if (str6 != null) {
                aVar.j(6, str6);
            }
            aVar.g(7, 1, linkedList);
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f401207d;
            int iJ = str7 != null ? 0 + gl5.a.j(1, str7) : 0;
            String str8 = this.f401208e;
            if (str8 != null) {
                iJ += gl5.a.j(2, str8);
            }
            String str9 = this.f401209f;
            if (str9 != null) {
                iJ += gl5.a.j(3, str9);
            }
            String str10 = this.f401210g;
            if (str10 != null) {
                iJ += gl5.a.j(4, str10);
            }
            String str11 = this.f401211h;
            if (str11 != null) {
                iJ += gl5.a.j(5, str11);
            }
            String str12 = this.f401212i;
            if (str12 != null) {
                iJ += gl5.a.j(6, str12);
            }
            return iJ + gl5.a.g(7, 1, linkedList);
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
        i0 i0Var = (i0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                i0Var.f401207d = aVar3.k(iIntValue);
                return 0;
            case 2:
                i0Var.f401208e = aVar3.k(iIntValue);
                return 0;
            case 3:
                i0Var.f401209f = aVar3.k(iIntValue);
                return 0;
            case 4:
                i0Var.f401210g = aVar3.k(iIntValue);
                return 0;
            case 5:
                i0Var.f401211h = aVar3.k(iIntValue);
                return 0;
            case 6:
                i0Var.f401212i = aVar3.k(iIntValue);
                return 0;
            case 7:
                i0Var.f401213m.add(aVar3.k(iIntValue));
                return 0;
            default:
                return -1;
        }
    }
}
