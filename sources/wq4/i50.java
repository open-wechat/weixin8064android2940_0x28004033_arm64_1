package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class i50 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f401339d;

    /* renamed from: e */
    public int f401340e;

    /* renamed from: f */
    public uc4 f401341f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i50)) {
            return false;
        }
        i50 i50Var = (i50) fVar;
        return oy0.f.a(this.f401339d, i50Var.f401339d) && oy0.f.a(Integer.valueOf(this.f401340e), Integer.valueOf(i50Var.f401340e)) && oy0.f.a(this.f401341f, i50Var.f401341f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f401339d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f401340e);
            uc4 uc4Var = this.f401341f;
            if (uc4Var != null) {
                aVar.i(3, uc4Var.computeSize());
                this.f401341f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f401339d;
            int iJ = (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.e(2, this.f401340e);
            uc4 uc4Var2 = this.f401341f;
            return uc4Var2 != null ? iJ + gl5.a.i(3, uc4Var2.computeSize()) : iJ;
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
        i50 i50Var = (i50) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            i50Var.f401339d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            i50Var.f401340e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            uc4 uc4Var3 = new uc4();
            if (bArr != null && bArr.length > 0) {
                uc4Var3.parseFrom(bArr);
            }
            i50Var.f401341f = uc4Var3;
        }
        return 0;
    }
}
