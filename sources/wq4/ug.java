package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class ug extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f411584d;

    /* renamed from: e, reason: collision with root package name */
    public String f411585e;

    /* renamed from: f, reason: collision with root package name */
    public String f411586f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ug)) {
            return false;
        }
        ug ugVar = (ug) fVar;
        return oy0.f.a(this.BaseResponse, ugVar.BaseResponse) && oy0.f.a(this.f411584d, ugVar.f411584d) && oy0.f.a(this.f411585e, ugVar.f411585e) && oy0.f.a(this.f411586f, ugVar.f411586f);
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
            String str = this.f411584d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f411585e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f411586f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str4 = this.f411584d;
            if (str4 != null) {
                i17 += gl5.a.j(2, str4);
            }
            String str5 = this.f411585e;
            if (str5 != null) {
                i17 += gl5.a.j(3, str5);
            }
            String str6 = this.f411586f;
            return str6 != null ? i17 + gl5.a.j(4, str6) : i17;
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
        ug ugVar = (ug) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                ugVar.f411584d = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue == 3) {
                ugVar.f411585e = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            ugVar.f411586f = aVar3.k(iIntValue);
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
            ugVar.BaseResponse = kdVar3;
        }
        return 0;
    }
}
