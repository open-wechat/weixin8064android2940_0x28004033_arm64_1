package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class mc5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f404843d;

    /* renamed from: e, reason: collision with root package name */
    public kt3 f404844e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof mc5)) {
            return false;
        }
        mc5 mc5Var = (mc5) fVar;
        return oy0.f.a(this.f404843d, mc5Var.f404843d) && oy0.f.a(this.f404844e, mc5Var.f404844e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f404843d;
            if (str != null) {
                aVar.j(1, str);
            }
            kt3 kt3Var = this.f404844e;
            if (kt3Var != null) {
                aVar.i(2, kt3Var.computeSize());
                this.f404844e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f404843d;
            int iJ = str2 != null ? 0 + gl5.a.j(1, str2) : 0;
            kt3 kt3Var2 = this.f404844e;
            return kt3Var2 != null ? iJ + gl5.a.i(2, kt3Var2.computeSize()) : iJ;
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
        mc5 mc5Var = (mc5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            mc5Var.f404843d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            kt3 kt3Var3 = new kt3();
            if (bArr != null && bArr.length > 0) {
                kt3Var3.parseFrom(bArr);
            }
            mc5Var.f404844e = kt3Var3;
        }
        return 0;
    }
}
