package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class xj0 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public double f414380d;

    /* renamed from: e, reason: collision with root package name */
    public double f414381e;

    /* renamed from: f, reason: collision with root package name */
    public long f414382f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xj0)) {
            return false;
        }
        xj0 xj0Var = (xj0) fVar;
        return oy0.f.a(this.BaseRequest, xj0Var.BaseRequest) && oy0.f.a(Double.valueOf(this.f414380d), Double.valueOf(xj0Var.f414380d)) && oy0.f.a(Double.valueOf(this.f414381e), Double.valueOf(xj0Var.f414381e)) && oy0.f.a(Long.valueOf(this.f414382f), Long.valueOf(xj0Var.f414382f));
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
            aVar.c(2, this.f414380d);
            aVar.c(3, this.f414381e);
            aVar.h(4, this.f414382f);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            return (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.c(2, this.f414380d) + gl5.a.c(3, this.f414381e) + gl5.a.h(4, this.f414382f);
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
        xj0 xj0Var = (xj0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                xj0Var.f414380d = aVar3.e(iIntValue);
                return 0;
            }
            if (iIntValue == 3) {
                xj0Var.f414381e = aVar3.e(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            xj0Var.f414382f = aVar3.i(iIntValue);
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
            xj0Var.BaseRequest = jdVar3;
        }
        return 0;
    }
}
