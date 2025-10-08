package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class qp6 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f408432d;

    /* renamed from: e, reason: collision with root package name */
    public long f408433e;

    /* renamed from: f, reason: collision with root package name */
    public int f408434f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof qp6)) {
            return false;
        }
        qp6 qp6Var = (qp6) fVar;
        return oy0.f.a(this.BaseResponse, qp6Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f408432d), Integer.valueOf(qp6Var.f408432d)) && oy0.f.a(Long.valueOf(this.f408433e), Long.valueOf(qp6Var.f408433e)) && oy0.f.a(Integer.valueOf(this.f408434f), Integer.valueOf(qp6Var.f408434f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f408432d);
            aVar.h(3, this.f408433e);
            aVar.e(4, this.f408434f);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            return (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f408432d) + gl5.a.h(3, this.f408433e) + gl5.a.e(4, this.f408434f);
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
        qp6 qp6Var = (qp6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                qp6Var.f408432d = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue == 3) {
                qp6Var.f408433e = aVar3.i(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            qp6Var.f408434f = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            kd kdVar3 = new kd();
            if (bArr != null && bArr.length > 0) {
                kdVar3.parseFrom(bArr);
            }
            qp6Var.BaseResponse = kdVar3;
        }
        return 0;
    }
}
