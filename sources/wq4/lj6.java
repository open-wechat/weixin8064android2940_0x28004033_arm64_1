package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class lj6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f404111d;

    /* renamed from: e, reason: collision with root package name */
    public py4 f404112e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof lj6)) {
            return false;
        }
        lj6 lj6Var = (lj6) fVar;
        return oy0.f.a(this.f404111d, lj6Var.f404111d) && oy0.f.a(this.f404112e, lj6Var.f404112e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f404111d;
            if (str != null) {
                aVar.j(1, str);
            }
            py4 py4Var = this.f404112e;
            if (py4Var != null) {
                aVar.i(2, py4Var.computeSize());
                this.f404112e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f404111d;
            int iJ = str2 != null ? 0 + gl5.a.j(1, str2) : 0;
            py4 py4Var2 = this.f404112e;
            return py4Var2 != null ? iJ + gl5.a.i(2, py4Var2.computeSize()) : iJ;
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
        lj6 lj6Var = (lj6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            lj6Var.f404111d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            py4 py4Var3 = new py4();
            if (bArr != null && bArr.length > 0) {
                py4Var3.parseFrom(bArr);
            }
            lj6Var.f404112e = py4Var3;
        }
        return 0;
    }
}
