package ew2;

import java.util.LinkedList;
import wq4.kd;
import wq4.yf5;

/* loaded from: classes4.dex */
public class i extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f224381d;

    /* renamed from: e, reason: collision with root package name */
    public c f224382e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i)) {
            return false;
        }
        i iVar = (i) fVar;
        return oy0.f.a(this.BaseResponse, iVar.BaseResponse) && oy0.f.a(this.f224381d, iVar.f224381d) && oy0.f.a(this.f224382e, iVar.f224382e);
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
            String str = this.f224381d;
            if (str != null) {
                aVar.j(2, str);
            }
            c cVar = this.f224382e;
            if (cVar != null) {
                aVar.i(3, cVar.computeSize());
                this.f224382e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str2 = this.f224381d;
            if (str2 != null) {
                i17 += gl5.a.j(2, str2);
            }
            c cVar2 = this.f224382e;
            return cVar2 != null ? i17 + gl5.a.i(3, cVar2.computeSize()) : i17;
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
        i iVar = (i) objArr[1];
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
                iVar.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            iVar.f224381d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            c cVar3 = new c();
            if (bArr2 != null && bArr2.length > 0) {
                cVar3.parseFrom(bArr2);
            }
            iVar.f224382e = cVar3;
        }
        return 0;
    }
}
