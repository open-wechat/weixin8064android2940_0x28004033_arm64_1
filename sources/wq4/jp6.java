package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class jp6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f402613d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f402614e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public int f402615f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof jp6)) {
            return false;
        }
        jp6 jp6Var = (jp6) fVar;
        return oy0.f.a(Integer.valueOf(this.f402613d), Integer.valueOf(jp6Var.f402613d)) && oy0.f.a(this.f402614e, jp6Var.f402614e) && oy0.f.a(Integer.valueOf(this.f402615f), Integer.valueOf(jp6Var.f402615f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f402614e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f402613d);
            aVar.g(2, 8, linkedList);
            aVar.e(3, this.f402615f);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f402613d) + 0 + gl5.a.g(2, 8, linkedList) + gl5.a.e(3, this.f402615f);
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
        jp6 jp6Var = (jp6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            jp6Var.f402613d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 3) {
                return -1;
            }
            jp6Var.f402615f = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            ip6 ip6Var = new ip6();
            if (bArr2 != null && bArr2.length > 0) {
                ip6Var.parseFrom(bArr2);
            }
            jp6Var.f402614e.add(ip6Var);
        }
        return 0;
    }
}
