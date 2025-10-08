package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class uz6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public rz6 f412120d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f412121e;

    /* renamed from: f, reason: collision with root package name */
    public lx2 f412122f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof uz6)) {
            return false;
        }
        uz6 uz6Var = (uz6) fVar;
        return oy0.f.a(this.f412120d, uz6Var.f412120d) && oy0.f.a(this.f412121e, uz6Var.f412121e) && oy0.f.a(this.f412122f, uz6Var.f412122f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            rz6 rz6Var = this.f412120d;
            if (rz6Var != null) {
                aVar.i(1, rz6Var.computeSize());
                this.f412120d.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar = this.f412121e;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            lx2 lx2Var = this.f412122f;
            if (lx2Var != null) {
                aVar.i(3, lx2Var.computeSize());
                this.f412122f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            rz6 rz6Var2 = this.f412120d;
            int i17 = rz6Var2 != null ? 0 + gl5.a.i(1, rz6Var2.computeSize()) : 0;
            com.tencent.mm.protobuf.g gVar2 = this.f412121e;
            if (gVar2 != null) {
                i17 += gl5.a.b(2, gVar2);
            }
            lx2 lx2Var2 = this.f412122f;
            return lx2Var2 != null ? i17 + gl5.a.i(3, lx2Var2.computeSize()) : i17;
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
        uz6 uz6Var = (uz6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                rz6 rz6Var3 = new rz6();
                if (bArr != null && bArr.length > 0) {
                    rz6Var3.parseFrom(bArr);
                }
                uz6Var.f412120d = rz6Var3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            uz6Var.f412121e = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            lx2 lx2Var3 = new lx2();
            if (bArr2 != null && bArr2.length > 0) {
                lx2Var3.parseFrom(bArr2);
            }
            uz6Var.f412122f = lx2Var3;
        }
        return 0;
    }
}
