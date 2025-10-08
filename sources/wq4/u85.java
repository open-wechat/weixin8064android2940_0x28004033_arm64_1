package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class u85 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f411411d;

    /* renamed from: e, reason: collision with root package name */
    public k10 f411412e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof u85)) {
            return false;
        }
        u85 u85Var = (u85) fVar;
        return oy0.f.a(Long.valueOf(this.f411411d), Long.valueOf(u85Var.f411411d)) && oy0.f.a(this.f411412e, u85Var.f411412e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f411411d);
            k10 k10Var = this.f411412e;
            if (k10Var != null) {
                aVar.i(2, k10Var.computeSize());
                this.f411412e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f411411d) + 0;
            k10 k10Var2 = this.f411412e;
            return k10Var2 != null ? iH + gl5.a.i(2, k10Var2.computeSize()) : iH;
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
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
        u85 u85Var = (u85) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            u85Var.f411411d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            k10 k10Var3 = new k10();
            if (bArr != null && bArr.length > 0) {
                k10Var3.parseFrom(bArr);
            }
            u85Var.f411412e = k10Var3;
        }
        return 0;
    }
}
