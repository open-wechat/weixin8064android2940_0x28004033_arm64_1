package me4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class a extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f304469d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public v0 f304470e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a)) {
            return false;
        }
        a aVar = (a) fVar;
        return oy0.f.a(this.f304469d, aVar.f304469d) && oy0.f.a(this.f304470e, aVar.f304470e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f304469d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList);
            v0 v0Var = this.f304470e;
            if (v0Var != null) {
                aVar.i(2, v0Var.computeSize());
                this.f304470e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, linkedList) + 0;
            v0 v0Var2 = this.f304470e;
            return v0Var2 != null ? iG + gl5.a.i(2, v0Var2.computeSize()) : iG;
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
        a aVar4 = (a) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                c cVar = new c();
                if (bArr2 != null && bArr2.length > 0) {
                    cVar.parseFrom(bArr2);
                }
                aVar4.f304469d.add(cVar);
            }
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
            v0 v0Var3 = new v0();
            if (bArr3 != null && bArr3.length > 0) {
                v0Var3.parseFrom(bArr3);
            }
            aVar4.f304470e = v0Var3;
        }
        return 0;
    }
}
