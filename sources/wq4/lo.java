package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class lo extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public c50 f404282d;

    /* renamed from: e, reason: collision with root package name */
    public ko f404283e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof lo)) {
            return false;
        }
        lo loVar = (lo) fVar;
        return oy0.f.a(this.f404282d, loVar.f404282d) && oy0.f.a(this.f404283e, loVar.f404283e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            c50 c50Var = this.f404282d;
            if (c50Var != null) {
                aVar.i(1, c50Var.computeSize());
                this.f404282d.writeFields(aVar);
            }
            ko koVar = this.f404283e;
            if (koVar != null) {
                aVar.i(2, koVar.computeSize());
                this.f404283e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            c50 c50Var2 = this.f404282d;
            int i17 = c50Var2 != null ? 0 + gl5.a.i(1, c50Var2.computeSize()) : 0;
            ko koVar2 = this.f404283e;
            return koVar2 != null ? i17 + gl5.a.i(2, koVar2.computeSize()) : i17;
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
        lo loVar = (lo) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                c50 c50Var3 = new c50();
                if (bArr != null && bArr.length > 0) {
                    c50Var3.parseFrom(bArr);
                }
                loVar.f404282d = c50Var3;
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
            ko koVar3 = new ko();
            if (bArr2 != null && bArr2.length > 0) {
                koVar3.parseFrom(bArr2);
            }
            loVar.f404283e = koVar3;
        }
        return 0;
    }
}
