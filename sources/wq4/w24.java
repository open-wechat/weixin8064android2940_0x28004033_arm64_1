package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class w24 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public qr2 f413096d;

    /* renamed from: e, reason: collision with root package name */
    public qr2 f413097e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof w24)) {
            return false;
        }
        w24 w24Var = (w24) fVar;
        return oy0.f.a(this.f413096d, w24Var.f413096d) && oy0.f.a(this.f413097e, w24Var.f413097e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            qr2 qr2Var = this.f413096d;
            if (qr2Var != null) {
                aVar.i(1, qr2Var.computeSize());
                this.f413096d.writeFields(aVar);
            }
            qr2 qr2Var2 = this.f413097e;
            if (qr2Var2 != null) {
                aVar.i(2, qr2Var2.computeSize());
                this.f413097e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            qr2 qr2Var3 = this.f413096d;
            int i17 = qr2Var3 != null ? 0 + gl5.a.i(1, qr2Var3.computeSize()) : 0;
            qr2 qr2Var4 = this.f413097e;
            return qr2Var4 != null ? i17 + gl5.a.i(2, qr2Var4.computeSize()) : i17;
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
        w24 w24Var = (w24) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                qr2 qr2Var5 = new qr2();
                if (bArr != null && bArr.length > 0) {
                    qr2Var5.parseFrom(bArr);
                }
                w24Var.f413096d = qr2Var5;
            }
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            qr2 qr2Var6 = new qr2();
            if (bArr2 != null && bArr2.length > 0) {
                qr2Var6.parseFrom(bArr2);
            }
            w24Var.f413097e = qr2Var6;
        }
        return 0;
    }
}
