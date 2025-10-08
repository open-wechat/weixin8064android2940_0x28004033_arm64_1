package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class pz6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f407839d;

    /* renamed from: e, reason: collision with root package name */
    public nh5 f407840e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof pz6)) {
            return false;
        }
        pz6 pz6Var = (pz6) fVar;
        return oy0.f.a(this.f407839d, pz6Var.f407839d) && oy0.f.a(this.f407840e, pz6Var.f407840e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f407839d;
            if (str != null) {
                aVar.j(1, str);
            }
            nh5 nh5Var = this.f407840e;
            if (nh5Var != null) {
                aVar.i(2, nh5Var.computeSize());
                this.f407840e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f407839d;
            int iJ = str2 != null ? 0 + gl5.a.j(1, str2) : 0;
            nh5 nh5Var2 = this.f407840e;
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
        pz6 pz6Var = (pz6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            pz6Var.f407839d = aVar3.k(iIntValue);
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
            pz6Var.f407840e = nh5Var3;
        }
        return 0;
    }
}
