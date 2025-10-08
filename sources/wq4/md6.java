package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class md6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f404858d;

    /* renamed from: e, reason: collision with root package name */
    public ud6 f404859e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof md6)) {
            return false;
        }
        md6 md6Var = (md6) fVar;
        return oy0.f.a(this.f404858d, md6Var.f404858d) && oy0.f.a(this.f404859e, md6Var.f404859e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f404858d;
            if (str != null) {
                aVar.j(1, str);
            }
            ud6 ud6Var = this.f404859e;
            if (ud6Var != null) {
                aVar.i(2, ud6Var.computeSize());
                this.f404859e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f404858d;
            int iJ = str2 != null ? 0 + gl5.a.j(1, str2) : 0;
            ud6 ud6Var2 = this.f404859e;
            return ud6Var2 != null ? iJ + gl5.a.i(2, ud6Var2.computeSize()) : iJ;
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
        md6 md6Var = (md6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            md6Var.f404858d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            ud6 ud6Var3 = new ud6();
            if (bArr != null && bArr.length > 0) {
                ud6Var3.parseFrom(bArr);
            }
            md6Var.f404859e = ud6Var3;
        }
        return 0;
    }
}
