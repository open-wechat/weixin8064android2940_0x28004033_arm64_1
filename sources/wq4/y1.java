package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class y1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public z30 f414823d;

    /* renamed from: e, reason: collision with root package name */
    public z30 f414824e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof y1)) {
            return false;
        }
        y1 y1Var = (y1) fVar;
        return oy0.f.a(this.f414823d, y1Var.f414823d) && oy0.f.a(this.f414824e, y1Var.f414824e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            z30 z30Var = this.f414823d;
            if (z30Var != null) {
                aVar.i(1, z30Var.computeSize());
                this.f414823d.writeFields(aVar);
            }
            z30 z30Var2 = this.f414824e;
            if (z30Var2 != null) {
                aVar.i(2, z30Var2.computeSize());
                this.f414824e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            z30 z30Var3 = this.f414823d;
            int i17 = z30Var3 != null ? 0 + gl5.a.i(1, z30Var3.computeSize()) : 0;
            z30 z30Var4 = this.f414824e;
            return z30Var4 != null ? i17 + gl5.a.i(2, z30Var4.computeSize()) : i17;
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
        y1 y1Var = (y1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                z30 z30Var5 = new z30();
                if (bArr != null && bArr.length > 0) {
                    z30Var5.parseFrom(bArr);
                }
                y1Var.f414823d = z30Var5;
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
            z30 z30Var6 = new z30();
            if (bArr2 != null && bArr2.length > 0) {
                z30Var6.parseFrom(bArr2);
            }
            y1Var.f414824e = z30Var6;
        }
        return 0;
    }
}
