package js1;

import java.util.LinkedList;
import wq4.kd;
import wq4.yf5;

/* loaded from: classes4.dex */
public class q extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public e f283874d;

    /* renamed from: e, reason: collision with root package name */
    public int f283875e;

    /* renamed from: f, reason: collision with root package name */
    public int f283876f;

    /* renamed from: g, reason: collision with root package name */
    public String f283877g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof q)) {
            return false;
        }
        q qVar = (q) fVar;
        return oy0.f.a(this.BaseResponse, qVar.BaseResponse) && oy0.f.a(this.f283874d, qVar.f283874d) && oy0.f.a(Integer.valueOf(this.f283875e), Integer.valueOf(qVar.f283875e)) && oy0.f.a(Integer.valueOf(this.f283876f), Integer.valueOf(qVar.f283876f)) && oy0.f.a(this.f283877g, qVar.f283877g);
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
            e eVar = this.f283874d;
            if (eVar != null) {
                aVar.i(2, eVar.computeSize());
                this.f283874d.writeFields(aVar);
            }
            aVar.e(3, this.f283875e);
            aVar.e(4, this.f283876f);
            String str = this.f283877g;
            if (str != null) {
                aVar.j(5, str);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            e eVar2 = this.f283874d;
            if (eVar2 != null) {
                i17 += gl5.a.i(2, eVar2.computeSize());
            }
            int iE = i17 + gl5.a.e(3, this.f283875e) + gl5.a.e(4, this.f283876f);
            String str2 = this.f283877g;
            return str2 != null ? iE + gl5.a.j(5, str2) : iE;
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
        q qVar = (q) objArr[1];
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
                qVar.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                qVar.f283875e = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue == 4) {
                qVar.f283876f = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 5) {
                return -1;
            }
            qVar.f283877g = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            e eVar3 = new e();
            if (bArr2 != null && bArr2.length > 0) {
                eVar3.parseFrom(bArr2);
            }
            qVar.f283874d = eVar3;
        }
        return 0;
    }
}
