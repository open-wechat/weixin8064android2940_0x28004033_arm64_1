package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class ds6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public yq6 f397608d;

    /* renamed from: e, reason: collision with root package name */
    public ur6 f397609e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ds6)) {
            return false;
        }
        ds6 ds6Var = (ds6) fVar;
        return oy0.f.a(this.f397608d, ds6Var.f397608d) && oy0.f.a(this.f397609e, ds6Var.f397609e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            yq6 yq6Var = this.f397608d;
            if (yq6Var != null) {
                aVar.i(1, yq6Var.computeSize());
                this.f397608d.writeFields(aVar);
            }
            ur6 ur6Var = this.f397609e;
            if (ur6Var != null) {
                aVar.i(2, ur6Var.computeSize());
                this.f397609e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            yq6 yq6Var2 = this.f397608d;
            int i17 = yq6Var2 != null ? 0 + gl5.a.i(1, yq6Var2.computeSize()) : 0;
            ur6 ur6Var2 = this.f397609e;
            return ur6Var2 != null ? i17 + gl5.a.i(2, ur6Var2.computeSize()) : i17;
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
        ds6 ds6Var = (ds6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                yq6 yq6Var3 = new yq6();
                if (bArr != null && bArr.length > 0) {
                    yq6Var3.parseFrom(bArr);
                }
                ds6Var.f397608d = yq6Var3;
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
            ur6 ur6Var3 = new ur6();
            if (bArr2 != null && bArr2.length > 0) {
                ur6Var3.parseFrom(bArr2);
            }
            ds6Var.f397609e = ur6Var3;
        }
        return 0;
    }
}
