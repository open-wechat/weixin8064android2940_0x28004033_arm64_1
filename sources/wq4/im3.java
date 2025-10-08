package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class im3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f401718d;

    /* renamed from: e, reason: collision with root package name */
    public gm3 f401719e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof im3)) {
            return false;
        }
        im3 im3Var = (im3) fVar;
        return oy0.f.a(this.f401718d, im3Var.f401718d) && oy0.f.a(this.f401719e, im3Var.f401719e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f401718d;
            if (str != null) {
                aVar.j(1, str);
            }
            gm3 gm3Var = this.f401719e;
            if (gm3Var != null) {
                aVar.i(2, gm3Var.computeSize());
                this.f401719e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f401718d;
            int iJ = str2 != null ? 0 + gl5.a.j(1, str2) : 0;
            gm3 gm3Var2 = this.f401719e;
            return gm3Var2 != null ? iJ + gl5.a.i(2, gm3Var2.computeSize()) : iJ;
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
        im3 im3Var = (im3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            im3Var.f401718d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            gm3 gm3Var3 = new gm3();
            if (bArr != null && bArr.length > 0) {
                gm3Var3.parseFrom(bArr);
            }
            im3Var.f401719e = gm3Var3;
        }
        return 0;
    }
}
