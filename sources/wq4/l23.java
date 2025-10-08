package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class l23 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public f65 f403684d;

    /* renamed from: e, reason: collision with root package name */
    public String f403685e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l23)) {
            return false;
        }
        l23 l23Var = (l23) fVar;
        return oy0.f.a(this.BaseResponse, l23Var.BaseResponse) && oy0.f.a(this.f403684d, l23Var.f403684d) && oy0.f.a(this.f403685e, l23Var.f403685e);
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
            f65 f65Var = this.f403684d;
            if (f65Var != null) {
                aVar.i(2, f65Var.computeSize());
                this.f403684d.writeFields(aVar);
            }
            String str = this.f403685e;
            if (str != null) {
                aVar.j(3, str);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            f65 f65Var2 = this.f403684d;
            if (f65Var2 != null) {
                i17 += gl5.a.i(2, f65Var2.computeSize());
            }
            String str2 = this.f403685e;
            return str2 != null ? i17 + gl5.a.j(3, str2) : i17;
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
        l23 l23Var = (l23) objArr[1];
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
                l23Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 3) {
                return -1;
            }
            l23Var.f403685e = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            f65 f65Var3 = new f65();
            if (bArr2 != null && bArr2.length > 0) {
                f65Var3.parseFrom(bArr2);
            }
            l23Var.f403684d = f65Var3;
        }
        return 0;
    }
}
