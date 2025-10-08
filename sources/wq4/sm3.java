package wq4;

import java.util.LinkedList;

/* loaded from: classes14.dex */
public class sm3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f410011d = "";

    /* renamed from: e, reason: collision with root package name */
    public long f410012e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f410013f = 0;

    /* renamed from: g, reason: collision with root package name */
    public String f410014g = "";

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f410015h = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public int f410016i = 1;

    /* renamed from: m, reason: collision with root package name */
    public final LinkedList f410017m = new LinkedList();

    /* renamed from: n, reason: collision with root package name */
    public final LinkedList f410018n = new LinkedList();

    /* renamed from: o, reason: collision with root package name */
    public int f410019o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sm3)) {
            return false;
        }
        sm3 sm3Var = (sm3) fVar;
        return oy0.f.a(this.f410011d, sm3Var.f410011d) && oy0.f.a(Long.valueOf(this.f410012e), Long.valueOf(sm3Var.f410012e)) && oy0.f.a(Long.valueOf(this.f410013f), Long.valueOf(sm3Var.f410013f)) && oy0.f.a(this.f410014g, sm3Var.f410014g) && oy0.f.a(this.f410015h, sm3Var.f410015h) && oy0.f.a(Integer.valueOf(this.f410016i), Integer.valueOf(sm3Var.f410016i)) && oy0.f.a(this.f410017m, sm3Var.f410017m) && oy0.f.a(this.f410018n, sm3Var.f410018n) && oy0.f.a(Integer.valueOf(this.f410019o), Integer.valueOf(sm3Var.f410019o));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f410018n;
        LinkedList linkedList2 = this.f410017m;
        LinkedList linkedList3 = this.f410015h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f410011d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.h(2, this.f410012e);
            aVar.h(3, this.f410013f);
            String str2 = this.f410014g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.g(5, 8, linkedList3);
            aVar.e(6, this.f410016i);
            aVar.g(7, 8, linkedList2);
            aVar.g(8, 8, linkedList);
            aVar.e(9, this.f410019o);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f410011d;
            int iJ = (str3 != null ? 0 + gl5.a.j(1, str3) : 0) + gl5.a.h(2, this.f410012e) + gl5.a.h(3, this.f410013f);
            String str4 = this.f410014g;
            if (str4 != null) {
                iJ += gl5.a.j(4, str4);
            }
            return iJ + gl5.a.g(5, 8, linkedList3) + gl5.a.e(6, this.f410016i) + gl5.a.g(7, 8, linkedList2) + gl5.a.g(8, 8, linkedList) + gl5.a.e(9, this.f410019o);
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
        sm3 sm3Var = (sm3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                sm3Var.f410011d = aVar3.k(iIntValue);
                return 0;
            case 2:
                sm3Var.f410012e = aVar3.i(iIntValue);
                return 0;
            case 3:
                sm3Var.f410013f = aVar3.i(iIntValue);
                return 0;
            case 4:
                sm3Var.f410014g = aVar3.k(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    tm3 tm3Var = new tm3();
                    if (bArr2 != null && bArr2.length > 0) {
                        tm3Var.parseFrom(bArr2);
                    }
                    sm3Var.f410015h.add(tm3Var);
                }
                return 0;
            case 6:
                sm3Var.f410016i = aVar3.g(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    tm3 tm3Var2 = new tm3();
                    if (bArr3 != null && bArr3.length > 0) {
                        tm3Var2.parseFrom(bArr3);
                    }
                    sm3Var.f410017m.add(tm3Var2);
                }
                return 0;
            case 8:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    pm6 pm6Var = new pm6();
                    if (bArr4 != null && bArr4.length > 0) {
                        pm6Var.parseFrom(bArr4);
                    }
                    sm3Var.f410018n.add(pm6Var);
                }
                return 0;
            case 9:
                sm3Var.f410019o = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
