package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class g86 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f399719d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public String f399720e;

    /* renamed from: f, reason: collision with root package name */
    public int f399721f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g86)) {
            return false;
        }
        g86 g86Var = (g86) fVar;
        return oy0.f.a(this.f399719d, g86Var.f399719d) && oy0.f.a(this.f399720e, g86Var.f399720e) && oy0.f.a(Integer.valueOf(this.f399721f), Integer.valueOf(g86Var.f399721f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f399719d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList);
            String str = this.f399720e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f399721f);
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, linkedList) + 0;
            String str2 = this.f399720e;
            if (str2 != null) {
                iG += gl5.a.j(2, str2);
            }
            return iG + gl5.a.e(3, this.f399721f);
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
        g86 g86Var = (g86) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                g86Var.f399720e = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue != 3) {
                return -1;
            }
            g86Var.f399721f = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            z76 z76Var = new z76();
            if (bArr2 != null && bArr2.length > 0) {
                z76Var.parseFrom(bArr2);
            }
            g86Var.f399719d.add(z76Var);
        }
        return 0;
    }
}
