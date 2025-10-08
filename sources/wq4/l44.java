package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class l44 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f403741d;

    /* renamed from: e, reason: collision with root package name */
    public String f403742e;

    /* renamed from: f, reason: collision with root package name */
    public String f403743f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l44)) {
            return false;
        }
        l44 l44Var = (l44) fVar;
        return oy0.f.a(this.BaseResponse, l44Var.BaseResponse) && oy0.f.a(this.f403741d, l44Var.f403741d) && oy0.f.a(this.f403742e, l44Var.f403742e) && oy0.f.a(this.f403743f, l44Var.f403743f);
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
            String str = this.f403741d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f403742e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f403743f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str4 = this.f403741d;
            if (str4 != null) {
                i17 += gl5.a.j(2, str4);
            }
            String str5 = this.f403742e;
            if (str5 != null) {
                i17 += gl5.a.j(3, str5);
            }
            String str6 = this.f403743f;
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
        l44 l44Var = (l44) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                l44Var.f403741d = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue == 3) {
                l44Var.f403742e = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            l44Var.f403743f = aVar3.k(iIntValue);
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
            l44Var.BaseResponse = kdVar3;
        }
        return 0;
    }
}
