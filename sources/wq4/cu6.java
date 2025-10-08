package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class cu6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f396781d;

    /* renamed from: e */
    public au6 f396782e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof cu6)) {
            return false;
        }
        cu6 cu6Var = (cu6) fVar;
        return oy0.f.a(this.f396781d, cu6Var.f396781d) && oy0.f.a(this.f396782e, cu6Var.f396782e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f396781d;
            if (str != null) {
                aVar.j(1, str);
            }
            au6 au6Var = this.f396782e;
            if (au6Var != null) {
                aVar.i(2, au6Var.computeSize());
                this.f396782e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f396781d;
            int iJ = str2 != null ? 0 + gl5.a.j(1, str2) : 0;
            au6 au6Var2 = this.f396782e;
            return au6Var2 != null ? iJ + gl5.a.i(2, au6Var2.computeSize()) : iJ;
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
        cu6 cu6Var = (cu6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            cu6Var.f396781d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            au6 au6Var3 = new au6();
            if (bArr != null && bArr.length > 0) {
                au6Var3.parseFrom(bArr);
            }
            cu6Var.f396782e = au6Var3;
        }
        return 0;
    }
}
