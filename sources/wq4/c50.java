package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class c50 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public t56 f396161d;

    /* renamed from: e, reason: collision with root package name */
    public g86 f396162e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c50)) {
            return false;
        }
        c50 c50Var = (c50) fVar;
        return oy0.f.a(this.f396161d, c50Var.f396161d) && oy0.f.a(this.f396162e, c50Var.f396162e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            t56 t56Var = this.f396161d;
            if (t56Var != null) {
                aVar.i(1, t56Var.computeSize());
                this.f396161d.writeFields(aVar);
            }
            g86 g86Var = this.f396162e;
            if (g86Var != null) {
                aVar.i(2, g86Var.computeSize());
                this.f396162e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            t56 t56Var2 = this.f396161d;
            int i17 = t56Var2 != null ? 0 + gl5.a.i(1, t56Var2.computeSize()) : 0;
            g86 g86Var2 = this.f396162e;
            return g86Var2 != null ? i17 + gl5.a.i(2, g86Var2.computeSize()) : i17;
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
        c50 c50Var = (c50) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                t56 t56Var3 = new t56();
                if (bArr != null && bArr.length > 0) {
                    t56Var3.parseFrom(bArr);
                }
                c50Var.f396161d = t56Var3;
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
            g86 g86Var3 = new g86();
            if (bArr2 != null && bArr2.length > 0) {
                g86Var3.parseFrom(bArr2);
            }
            c50Var.f396162e = g86Var3;
        }
        return 0;
    }
}
