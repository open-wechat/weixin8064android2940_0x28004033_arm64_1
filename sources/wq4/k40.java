package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class k40 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f402872d;

    /* renamed from: e, reason: collision with root package name */
    public long f402873e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f402874f = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof k40)) {
            return false;
        }
        k40 k40Var = (k40) fVar;
        return oy0.f.a(Long.valueOf(this.f402872d), Long.valueOf(k40Var.f402872d)) && oy0.f.a(Long.valueOf(this.f402873e), Long.valueOf(k40Var.f402873e)) && oy0.f.a(this.f402874f, k40Var.f402874f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f402874f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f402872d);
            aVar.h(2, this.f402873e);
            aVar.g(3, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.h(1, this.f402872d) + 0 + gl5.a.h(2, this.f402873e) + gl5.a.g(3, 8, linkedList);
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
        k40 k40Var = (k40) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            k40Var.f402872d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            k40Var.f402873e = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            j40 j40Var = new j40();
            if (bArr2 != null && bArr2.length > 0) {
                j40Var.parseFrom(bArr2);
            }
            k40Var.f402874f.add(j40Var);
        }
        return 0;
    }
}
