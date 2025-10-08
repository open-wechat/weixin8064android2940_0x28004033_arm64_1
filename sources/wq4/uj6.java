package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class uj6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public xm6 f411690d;

    /* renamed from: e */
    public int f411691e;

    /* renamed from: f */
    public int f411692f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof uj6)) {
            return false;
        }
        uj6 uj6Var = (uj6) fVar;
        return oy0.f.a(this.f411690d, uj6Var.f411690d) && oy0.f.a(Integer.valueOf(this.f411691e), Integer.valueOf(uj6Var.f411691e)) && oy0.f.a(Integer.valueOf(this.f411692f), Integer.valueOf(uj6Var.f411692f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            xm6 xm6Var = this.f411690d;
            if (xm6Var != null) {
                aVar.i(1, xm6Var.computeSize());
                this.f411690d.writeFields(aVar);
            }
            aVar.e(2, this.f411691e);
            aVar.e(3, this.f411692f);
            return 0;
        }
        if (i16 == 1) {
            xm6 xm6Var2 = this.f411690d;
            return (xm6Var2 != null ? 0 + gl5.a.i(1, xm6Var2.computeSize()) : 0) + gl5.a.e(2, this.f411691e) + gl5.a.e(3, this.f411692f);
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
        uj6 uj6Var = (uj6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                uj6Var.f411691e = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 3) {
                return -1;
            }
            uj6Var.f411692f = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            xm6 xm6Var3 = new xm6();
            if (bArr != null && bArr.length > 0) {
                xm6Var3.parseFrom(bArr);
            }
            uj6Var.f411690d = xm6Var3;
        }
        return 0;
    }
}
