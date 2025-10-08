package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class dj3 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public double f397384d;

    /* renamed from: e, reason: collision with root package name */
    public double f397385e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof dj3)) {
            return false;
        }
        dj3 dj3Var = (dj3) fVar;
        return oy0.f.a(this.BaseRequest, dj3Var.BaseRequest) && oy0.f.a(Double.valueOf(this.f397384d), Double.valueOf(dj3Var.f397384d)) && oy0.f.a(Double.valueOf(this.f397385e), Double.valueOf(dj3Var.f397385e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            aVar.c(2, this.f397384d);
            aVar.c(3, this.f397385e);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            return (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.c(2, this.f397384d) + gl5.a.c(3, this.f397385e);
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
        dj3 dj3Var = (dj3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                dj3Var.f397384d = aVar3.e(iIntValue);
                return 0;
            }
            if (iIntValue != 3) {
                return -1;
            }
            dj3Var.f397385e = aVar3.e(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            jd jdVar3 = new jd();
            if (bArr != null && bArr.length > 0) {
                jdVar3.parseFrom(bArr);
            }
            dj3Var.BaseRequest = jdVar3;
        }
        return 0;
    }
}
