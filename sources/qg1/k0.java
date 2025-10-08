package qg1;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class k0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f336796d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f336797e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f336798f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public String f336799g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof k0)) {
            return false;
        }
        k0 k0Var = (k0) fVar;
        return oy0.f.a(this.f336796d, k0Var.f336796d) && oy0.f.a(this.f336797e, k0Var.f336797e) && oy0.f.a(this.f336798f, k0Var.f336798f) && oy0.f.a(this.f336799g, k0Var.f336799g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f336798f;
        LinkedList linkedList2 = this.f336797e;
        LinkedList linkedList3 = this.f336796d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 3, linkedList3);
            aVar.g(2, 1, linkedList2);
            aVar.g(3, 1, linkedList);
            String str = this.f336799g;
            if (str != null) {
                aVar.j(4, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 3, linkedList3) + 0 + gl5.a.g(2, 1, linkedList2) + gl5.a.g(3, 1, linkedList);
            String str2 = this.f336799g;
            return str2 != null ? iG + gl5.a.j(4, str2) : iG;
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
        k0 k0Var = (k0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            k0Var.f336796d.add(Long.valueOf(aVar3.i(iIntValue)));
            return 0;
        }
        if (iIntValue == 2) {
            k0Var.f336797e.add(aVar3.k(iIntValue));
            return 0;
        }
        if (iIntValue == 3) {
            k0Var.f336798f.add(aVar3.k(iIntValue));
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        k0Var.f336799g = aVar3.k(iIntValue);
        return 0;
    }
}
