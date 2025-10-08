package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class mn extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f405039d;

    /* renamed from: e, reason: collision with root package name */
    public String f405040e;

    /* renamed from: f, reason: collision with root package name */
    public int f405041f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof mn)) {
            return false;
        }
        mn mnVar = (mn) fVar;
        return oy0.f.a(this.BaseResponse, mnVar.BaseResponse) && oy0.f.a(Integer.valueOf(this.f405039d), Integer.valueOf(mnVar.f405039d)) && oy0.f.a(this.f405040e, mnVar.f405040e) && oy0.f.a(Integer.valueOf(this.f405041f), Integer.valueOf(mnVar.f405041f));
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
            aVar.e(2, this.f405039d);
            String str = this.f405040e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.e(4, this.f405041f);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f405039d);
            String str2 = this.f405040e;
            if (str2 != null) {
                i17 += gl5.a.j(3, str2);
            }
            return i17 + gl5.a.e(4, this.f405041f);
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
        mn mnVar = (mn) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                mnVar.f405039d = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue == 3) {
                mnVar.f405040e = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            mnVar.f405041f = aVar3.g(iIntValue);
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
            mnVar.BaseResponse = kdVar3;
        }
        return 0;
    }
}
