package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class h50 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public long f400537d;

    /* renamed from: e, reason: collision with root package name */
    public dg5 f400538e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof h50)) {
            return false;
        }
        h50 h50Var = (h50) fVar;
        return oy0.f.a(this.BaseResponse, h50Var.BaseResponse) && oy0.f.a(Long.valueOf(this.f400537d), Long.valueOf(h50Var.f400537d)) && oy0.f.a(this.f400538e, h50Var.f400538e);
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
            aVar.h(2, this.f400537d);
            dg5 dg5Var = this.f400538e;
            if (dg5Var != null) {
                aVar.i(100, dg5Var.computeSize());
                this.f400538e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.h(2, this.f400537d);
            dg5 dg5Var2 = this.f400538e;
            return dg5Var2 != null ? i17 + gl5.a.i(100, dg5Var2.computeSize()) : i17;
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
        h50 h50Var = (h50) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                kd kdVar3 = new kd();
                if (bArr != null && bArr.length > 0) {
                    kdVar3.parseFrom(bArr);
                }
                h50Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            h50Var.f400537d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 100) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            dg5 dg5Var3 = new dg5();
            if (bArr2 != null && bArr2.length > 0) {
                dg5Var3.parseFrom(bArr2);
            }
            h50Var.f400538e = dg5Var3;
        }
        return 0;
    }
}
