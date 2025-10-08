package js1;

import java.util.LinkedList;
import wq4.kd;
import wq4.yf5;

/* loaded from: classes4.dex */
public class m extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f283862d;

    /* renamed from: e, reason: collision with root package name */
    public String f283863e;

    /* renamed from: f, reason: collision with root package name */
    public e f283864f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof m)) {
            return false;
        }
        m mVar = (m) fVar;
        return oy0.f.a(this.BaseResponse, mVar.BaseResponse) && oy0.f.a(Integer.valueOf(this.f283862d), Integer.valueOf(mVar.f283862d)) && oy0.f.a(this.f283863e, mVar.f283863e) && oy0.f.a(this.f283864f, mVar.f283864f);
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
            aVar.e(2, this.f283862d);
            String str = this.f283863e;
            if (str != null) {
                aVar.j(3, str);
            }
            e eVar = this.f283864f;
            if (eVar != null) {
                aVar.i(4, eVar.computeSize());
                this.f283864f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f283862d);
            String str2 = this.f283863e;
            if (str2 != null) {
                i17 += gl5.a.j(3, str2);
            }
            e eVar2 = this.f283864f;
            return eVar2 != null ? i17 + gl5.a.i(4, eVar2.computeSize()) : i17;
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
        m mVar = (m) objArr[1];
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
                mVar.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            mVar.f283862d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            mVar.f283863e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            e eVar3 = new e();
            if (bArr2 != null && bArr2.length > 0) {
                eVar3.parseFrom(bArr2);
            }
            mVar.f283864f = eVar3;
        }
        return 0;
    }
}
