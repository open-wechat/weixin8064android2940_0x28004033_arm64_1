package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class v43 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public d60 f412227d;

    /* renamed from: e, reason: collision with root package name */
    public int f412228e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof v43)) {
            return false;
        }
        v43 v43Var = (v43) fVar;
        return oy0.f.a(this.BaseResponse, v43Var.BaseResponse) && oy0.f.a(this.f412227d, v43Var.f412227d) && oy0.f.a(Integer.valueOf(this.f412228e), Integer.valueOf(v43Var.f412228e));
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
            d60 d60Var = this.f412227d;
            if (d60Var != null) {
                aVar.i(2, d60Var.computeSize());
                this.f412227d.writeFields(aVar);
            }
            aVar.e(3, this.f412228e);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            d60 d60Var2 = this.f412227d;
            if (d60Var2 != null) {
                i17 += gl5.a.i(2, d60Var2.computeSize());
            }
            return i17 + gl5.a.e(3, this.f412228e);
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
        v43 v43Var = (v43) objArr[1];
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
                v43Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 3) {
                return -1;
            }
            v43Var.f412228e = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            d60 d60Var3 = new d60();
            if (bArr2 != null && bArr2.length > 0) {
                d60Var3.parseFrom(bArr2);
            }
            v43Var.f412227d = d60Var3;
        }
        return 0;
    }
}
