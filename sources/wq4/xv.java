package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class xv extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public vv f414658d;

    /* renamed from: e, reason: collision with root package name */
    public String f414659e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xv)) {
            return false;
        }
        xv xvVar = (xv) fVar;
        return oy0.f.a(this.BaseResponse, xvVar.BaseResponse) && oy0.f.a(this.f414658d, xvVar.f414658d) && oy0.f.a(this.f414659e, xvVar.f414659e);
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
            vv vvVar = this.f414658d;
            if (vvVar != null) {
                aVar.i(2, vvVar.computeSize());
                this.f414658d.writeFields(aVar);
            }
            String str = this.f414659e;
            if (str != null) {
                aVar.j(3, str);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            vv vvVar2 = this.f414658d;
            if (vvVar2 != null) {
                i17 += gl5.a.i(2, vvVar2.computeSize());
            }
            String str2 = this.f414659e;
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
        xv xvVar = (xv) objArr[1];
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
                xvVar.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 3) {
                return -1;
            }
            xvVar.f414659e = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            vv vvVar3 = new vv();
            if (bArr2 != null && bArr2.length > 0) {
                vvVar3.parseFrom(bArr2);
            }
            xvVar.f414658d = vvVar3;
        }
        return 0;
    }
}
