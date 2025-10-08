package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class qb extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public nh5 f408168d;

    /* renamed from: e, reason: collision with root package name */
    public nh5 f408169e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof qb)) {
            return false;
        }
        qb qbVar = (qb) fVar;
        return oy0.f.a(this.f408168d, qbVar.f408168d) && oy0.f.a(this.f408169e, qbVar.f408169e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            nh5 nh5Var = this.f408168d;
            if (nh5Var != null) {
                aVar.i(1, nh5Var.computeSize());
                this.f408168d.writeFields(aVar);
            }
            nh5 nh5Var2 = this.f408169e;
            if (nh5Var2 != null) {
                aVar.i(2, nh5Var2.computeSize());
                this.f408169e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            nh5 nh5Var3 = this.f408168d;
            int i17 = nh5Var3 != null ? 0 + gl5.a.i(1, nh5Var3.computeSize()) : 0;
            nh5 nh5Var4 = this.f408169e;
            return nh5Var4 != null ? i17 + gl5.a.i(2, nh5Var4.computeSize()) : i17;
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
        qb qbVar = (qb) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                nh5 nh5Var5 = new nh5();
                if (bArr != null && bArr.length > 0) {
                    nh5Var5.b(bArr);
                }
                qbVar.f408168d = nh5Var5;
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
            nh5 nh5Var6 = new nh5();
            if (bArr2 != null && bArr2.length > 0) {
                nh5Var6.b(bArr2);
            }
            qbVar.f408169e = nh5Var6;
        }
        return 0;
    }
}
