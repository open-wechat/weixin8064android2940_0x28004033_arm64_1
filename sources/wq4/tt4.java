package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class tt4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f411047d;

    /* renamed from: e, reason: collision with root package name */
    public st4 f411048e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof tt4)) {
            return false;
        }
        tt4 tt4Var = (tt4) fVar;
        return oy0.f.a(Long.valueOf(this.f411047d), Long.valueOf(tt4Var.f411047d)) && oy0.f.a(this.f411048e, tt4Var.f411048e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f411047d);
            st4 st4Var = this.f411048e;
            if (st4Var != null) {
                aVar.i(2, st4Var.computeSize());
                this.f411048e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f411047d) + 0;
            st4 st4Var2 = this.f411048e;
            return st4Var2 != null ? iH + gl5.a.i(2, st4Var2.computeSize()) : iH;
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
        tt4 tt4Var = (tt4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            tt4Var.f411047d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            st4 st4Var3 = new st4();
            if (bArr != null && bArr.length > 0) {
                st4Var3.parseFrom(bArr);
            }
            tt4Var.f411048e = st4Var3;
        }
        return 0;
    }
}
