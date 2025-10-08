package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class b27 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f395261d;

    /* renamed from: e, reason: collision with root package name */
    public qj f395262e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof b27)) {
            return false;
        }
        b27 b27Var = (b27) fVar;
        return oy0.f.a(Boolean.valueOf(this.f395261d), Boolean.valueOf(b27Var.f395261d)) && oy0.f.a(this.f395262e, b27Var.f395262e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.a(1, this.f395261d);
            qj qjVar = this.f395262e;
            if (qjVar != null) {
                aVar.i(2, qjVar.computeSize());
                this.f395262e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iA = gl5.a.a(1, this.f395261d) + 0;
            qj qjVar2 = this.f395262e;
            return qjVar2 != null ? iA + gl5.a.i(2, qjVar2.computeSize()) : iA;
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
        b27 b27Var = (b27) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            b27Var.f395261d = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            qj qjVar3 = new qj();
            if (bArr != null && bArr.length > 0) {
                qjVar3.parseFrom(bArr);
            }
            b27Var.f395262e = qjVar3;
        }
        return 0;
    }
}
