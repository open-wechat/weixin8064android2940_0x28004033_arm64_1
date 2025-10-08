package pp;

import java.util.LinkedList;
import wq4.kd;
import wq4.yf5;

/* loaded from: classes4.dex */
public class f extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f329294d;

    /* renamed from: e, reason: collision with root package name */
    public int f329295e;

    /* renamed from: f, reason: collision with root package name */
    public int f329296f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof f)) {
            return false;
        }
        f fVar2 = (f) fVar;
        return oy0.f.a(this.BaseResponse, fVar2.BaseResponse) && oy0.f.a(this.f329294d, fVar2.f329294d) && oy0.f.a(Integer.valueOf(this.f329295e), Integer.valueOf(fVar2.f329295e)) && oy0.f.a(Integer.valueOf(this.f329296f), Integer.valueOf(fVar2.f329296f));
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
            String str = this.f329294d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f329295e);
            aVar.e(4, this.f329296f);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str2 = this.f329294d;
            if (str2 != null) {
                i17 += gl5.a.j(2, str2);
            }
            return i17 + gl5.a.e(3, this.f329295e) + gl5.a.e(4, this.f329296f);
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
        f fVar = (f) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                fVar.f329294d = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue == 3) {
                fVar.f329295e = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            fVar.f329296f = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i18 = 0; i18 < size; i18++) {
            byte[] bArr = (byte[]) linkedListJ.get(i18);
            kd kdVar3 = new kd();
            if (bArr != null && bArr.length > 0) {
                kdVar3.parseFrom(bArr);
            }
            fVar.BaseResponse = kdVar3;
        }
        return 0;
    }
}
