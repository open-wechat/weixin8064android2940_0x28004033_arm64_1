package wq4;

import java.util.LinkedList;

/* loaded from: classes3.dex */
public class zs1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f416357d;

    /* renamed from: e, reason: collision with root package name */
    public b34 f416358e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zs1)) {
            return false;
        }
        zs1 zs1Var = (zs1) fVar;
        return oy0.f.a(Integer.valueOf(this.f416357d), Integer.valueOf(zs1Var.f416357d)) && oy0.f.a(this.f416358e, zs1Var.f416358e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f416357d);
            b34 b34Var = this.f416358e;
            if (b34Var != null) {
                aVar.i(2, b34Var.computeSize());
                this.f416358e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f416357d) + 0;
            b34 b34Var2 = this.f416358e;
            return b34Var2 != null ? iE + gl5.a.i(2, b34Var2.computeSize()) : iE;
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
        zs1 zs1Var = (zs1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            zs1Var.f416357d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            b34 b34Var3 = new b34();
            if (bArr != null && bArr.length > 0) {
                b34Var3.parseFrom(bArr);
            }
            zs1Var.f416358e = b34Var3;
        }
        return 0;
    }
}
