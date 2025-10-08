package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class nz6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f406160d;

    /* renamed from: e, reason: collision with root package name */
    public nh5 f406161e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof nz6)) {
            return false;
        }
        nz6 nz6Var = (nz6) fVar;
        return oy0.f.a(this.f406160d, nz6Var.f406160d) && oy0.f.a(this.f406161e, nz6Var.f406161e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f406160d;
            if (str != null) {
                aVar.j(1, str);
            }
            nh5 nh5Var = this.f406161e;
            if (nh5Var != null) {
                aVar.i(2, nh5Var.computeSize());
                this.f406161e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f406160d;
            int iJ = str2 != null ? 0 + gl5.a.j(1, str2) : 0;
            nh5 nh5Var2 = this.f406161e;
            return nh5Var2 != null ? iJ + gl5.a.i(2, nh5Var2.computeSize()) : iJ;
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
        nz6 nz6Var = (nz6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            nz6Var.f406160d = aVar3.k(iIntValue);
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
            nz6Var.f406161e = nh5Var3;
        }
        return 0;
    }
}
