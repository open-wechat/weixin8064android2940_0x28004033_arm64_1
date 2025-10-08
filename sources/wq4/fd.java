package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class fd extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f398978d;

    /* renamed from: e, reason: collision with root package name */
    public nh5 f398979e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fd)) {
            return false;
        }
        fd fdVar = (fd) fVar;
        return oy0.f.a(Integer.valueOf(this.f398978d), Integer.valueOf(fdVar.f398978d)) && oy0.f.a(this.f398979e, fdVar.f398979e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f398978d);
            nh5 nh5Var = this.f398979e;
            if (nh5Var != null) {
                aVar.i(2, nh5Var.computeSize());
                this.f398979e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f398978d) + 0;
            nh5 nh5Var2 = this.f398979e;
            return nh5Var2 != null ? iE + gl5.a.i(2, nh5Var2.computeSize()) : iE;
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
        fd fdVar = (fd) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            fdVar.f398978d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            nh5 nh5Var3 = new nh5();
            if (bArr != null && bArr.length > 0) {
                nh5Var3.b(bArr);
            }
            fdVar.f398979e = nh5Var3;
        }
        return 0;
    }
}
