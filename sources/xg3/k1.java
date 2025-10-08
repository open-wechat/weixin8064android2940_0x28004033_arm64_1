package xg3;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class k1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f423479d;

    /* renamed from: e, reason: collision with root package name */
    public z0 f423480e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof k1)) {
            return false;
        }
        k1 k1Var = (k1) fVar;
        return oy0.f.a(Long.valueOf(this.f423479d), Long.valueOf(k1Var.f423479d)) && oy0.f.a(this.f423480e, k1Var.f423480e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f423479d);
            z0 z0Var = this.f423480e;
            if (z0Var != null) {
                aVar.i(2, z0Var.computeSize());
                this.f423480e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f423479d) + 0;
            z0 z0Var2 = this.f423480e;
            return z0Var2 != null ? iH + gl5.a.i(2, z0Var2.computeSize()) : iH;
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
        k1 k1Var = (k1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            k1Var.f423479d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            z0 z0Var3 = new z0();
            if (bArr != null && bArr.length > 0) {
                z0Var3.parseFrom(bArr);
            }
            k1Var.f423480e = z0Var3;
        }
        return 0;
    }
}
