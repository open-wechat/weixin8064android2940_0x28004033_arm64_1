package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class nh3 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f405656d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f405657e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof nh3)) {
            return false;
        }
        nh3 nh3Var = (nh3) fVar;
        return oy0.f.a(this.BaseRequest, nh3Var.BaseRequest) && oy0.f.a(this.f405656d, nh3Var.f405656d) && oy0.f.a(this.f405657e, nh3Var.f405657e);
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
            com.tencent.mm.protobuf.g gVar = this.f405656d;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f405657e;
            if (gVar2 != null) {
                aVar.b(3, gVar2);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            com.tencent.mm.protobuf.g gVar3 = this.f405656d;
            if (gVar3 != null) {
                i17 += gl5.a.b(2, gVar3);
            }
            com.tencent.mm.protobuf.g gVar4 = this.f405657e;
            return gVar4 != null ? i17 + gl5.a.b(3, gVar4) : i17;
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
        nh3 nh3Var = (nh3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                nh3Var.f405656d = aVar3.d(iIntValue);
                return 0;
            }
            if (iIntValue != 3) {
                return -1;
            }
            nh3Var.f405657e = aVar3.d(iIntValue);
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
            nh3Var.BaseRequest = jdVar3;
        }
        return 0;
    }
}
