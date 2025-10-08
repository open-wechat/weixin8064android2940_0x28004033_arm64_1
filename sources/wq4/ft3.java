package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class ft3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f399362d;

    /* renamed from: e, reason: collision with root package name */
    public ba4 f399363e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ft3)) {
            return false;
        }
        ft3 ft3Var = (ft3) fVar;
        return oy0.f.a(Long.valueOf(this.f399362d), Long.valueOf(ft3Var.f399362d)) && oy0.f.a(this.f399363e, ft3Var.f399363e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f399362d);
            ba4 ba4Var = this.f399363e;
            if (ba4Var != null) {
                aVar.i(2, ba4Var.computeSize());
                this.f399363e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f399362d) + 0;
            ba4 ba4Var2 = this.f399363e;
            return ba4Var2 != null ? iH + gl5.a.i(2, ba4Var2.computeSize()) : iH;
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
        ft3 ft3Var = (ft3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ft3Var.f399362d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            ba4 ba4Var3 = new ba4();
            if (bArr != null && bArr.length > 0) {
                ba4Var3.parseFrom(bArr);
            }
            ft3Var.f399363e = ba4Var3;
        }
        return 0;
    }
}
