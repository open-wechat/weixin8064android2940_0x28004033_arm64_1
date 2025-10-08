package wq4;

import java.util.LinkedList;

/* loaded from: classes3.dex */
public class rf1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f409015d;

    /* renamed from: e, reason: collision with root package name */
    public long f409016e;

    /* renamed from: f, reason: collision with root package name */
    public nv3 f409017f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof rf1)) {
            return false;
        }
        rf1 rf1Var = (rf1) fVar;
        return oy0.f.a(Long.valueOf(this.f409015d), Long.valueOf(rf1Var.f409015d)) && oy0.f.a(Long.valueOf(this.f409016e), Long.valueOf(rf1Var.f409016e)) && oy0.f.a(this.f409017f, rf1Var.f409017f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f409015d);
            aVar.h(2, this.f409016e);
            nv3 nv3Var = this.f409017f;
            if (nv3Var != null) {
                aVar.i(3, nv3Var.computeSize());
                this.f409017f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f409015d) + 0 + gl5.a.h(2, this.f409016e);
            nv3 nv3Var2 = this.f409017f;
            return nv3Var2 != null ? iH + gl5.a.i(3, nv3Var2.computeSize()) : iH;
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
        rf1 rf1Var = (rf1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            rf1Var.f409015d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            rf1Var.f409016e = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            nv3 nv3Var3 = new nv3();
            if (bArr != null && bArr.length > 0) {
                nv3Var3.parseFrom(bArr);
            }
            rf1Var.f409017f = nv3Var3;
        }
        return 0;
    }
}
