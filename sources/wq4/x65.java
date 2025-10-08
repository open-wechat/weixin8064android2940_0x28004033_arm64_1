package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class x65 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f414057d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f414058e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public int f414059f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof x65)) {
            return false;
        }
        x65 x65Var = (x65) fVar;
        return oy0.f.a(Integer.valueOf(this.f414057d), Integer.valueOf(x65Var.f414057d)) && oy0.f.a(this.f414058e, x65Var.f414058e) && oy0.f.a(Integer.valueOf(this.f414059f), Integer.valueOf(x65Var.f414059f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f414058e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f414057d);
            aVar.g(2, 8, linkedList);
            aVar.e(3, this.f414059f);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f414057d) + 0 + gl5.a.g(2, 8, linkedList) + gl5.a.e(3, this.f414059f);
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
        x65 x65Var = (x65) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            x65Var.f414057d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 3) {
                return -1;
            }
            x65Var.f414059f = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            y65 y65Var = new y65();
            if (bArr2 != null && bArr2.length > 0) {
                y65Var.parseFrom(bArr2);
            }
            x65Var.f414058e.add(y65Var);
        }
        return 0;
    }
}
