package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class th extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f410753d;

    /* renamed from: e, reason: collision with root package name */
    public long f410754e;

    /* renamed from: f, reason: collision with root package name */
    public int f410755f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof th)) {
            return false;
        }
        th thVar = (th) fVar;
        return oy0.f.a(this.BaseResponse, thVar.BaseResponse) && oy0.f.a(this.f410753d, thVar.f410753d) && oy0.f.a(Long.valueOf(this.f410754e), Long.valueOf(thVar.f410754e)) && oy0.f.a(Integer.valueOf(this.f410755f), Integer.valueOf(thVar.f410755f));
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
            String str = this.f410753d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.h(11, this.f410754e);
            aVar.e(15, this.f410755f);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str2 = this.f410753d;
            if (str2 != null) {
                i17 += gl5.a.j(2, str2);
            }
            return i17 + gl5.a.h(11, this.f410754e) + gl5.a.e(15, this.f410755f);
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
        th thVar = (th) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                thVar.f410753d = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue == 11) {
                thVar.f410754e = aVar3.i(iIntValue);
                return 0;
            }
            if (iIntValue != 15) {
                return -1;
            }
            thVar.f410755f = aVar3.g(iIntValue);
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
            thVar.BaseResponse = kdVar3;
        }
        return 0;
    }
}
