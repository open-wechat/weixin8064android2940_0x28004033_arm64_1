package wq4;

import java.util.LinkedList;

/* loaded from: classes13.dex */
public class qe0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public LinkedList f408220d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public LinkedList f408221e = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof qe0)) {
            return false;
        }
        qe0 qe0Var = (qe0) fVar;
        return oy0.f.a(this.f408220d, qe0Var.f408220d) && oy0.f.a(this.f408221e, qe0Var.f408221e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, this.f408220d);
            aVar.g(2, 8, this.f408221e);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.g(1, 8, this.f408220d) + 0 + gl5.a.g(2, 8, this.f408221e);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f408220d.clear();
            this.f408221e.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        qe0 qe0Var = (qe0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                ve0 ve0Var = new ve0();
                if (bArr2 != null && bArr2.length > 0) {
                    ve0Var.parseFrom(bArr2);
                }
                qe0Var.f408220d.add(ve0Var);
            }
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
            se0 se0Var = new se0();
            if (bArr3 != null && bArr3.length > 0) {
                se0Var.parseFrom(bArr3);
            }
            qe0Var.f408221e.add(se0Var);
        }
        return 0;
    }
}
