package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class te5 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f410721d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f410722e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof te5)) {
            return false;
        }
        te5 te5Var = (te5) fVar;
        return oy0.f.a(this.BaseRequest, te5Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f410721d), Integer.valueOf(te5Var.f410721d)) && oy0.f.a(this.f410722e, te5Var.f410722e);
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
            aVar.e(2, this.f410721d);
            com.tencent.mm.protobuf.g gVar = this.f410722e;
            if (gVar != null) {
                aVar.b(3, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f410721d);
            com.tencent.mm.protobuf.g gVar2 = this.f410722e;
            return gVar2 != null ? i17 + gl5.a.b(3, gVar2) : i17;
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
        te5 te5Var = (te5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                te5Var.f410721d = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 3) {
                return -1;
            }
            te5Var.f410722e = aVar3.d(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i18 = 0; i18 < size; i18++) {
            byte[] bArr = (byte[]) linkedListJ.get(i18);
            jd jdVar3 = new jd();
            if (bArr != null && bArr.length > 0) {
                jdVar3.parseFrom(bArr);
            }
            te5Var.BaseRequest = jdVar3;
        }
        return 0;
    }
}
