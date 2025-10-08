package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class pu4 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f407652d;

    /* renamed from: e, reason: collision with root package name */
    public String f407653e;

    /* renamed from: f, reason: collision with root package name */
    public String f407654f;

    /* renamed from: g, reason: collision with root package name */
    public int f407655g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof pu4)) {
            return false;
        }
        pu4 pu4Var = (pu4) fVar;
        return oy0.f.a(this.BaseResponse, pu4Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f407652d), Integer.valueOf(pu4Var.f407652d)) && oy0.f.a(this.f407653e, pu4Var.f407653e) && oy0.f.a(this.f407654f, pu4Var.f407654f) && oy0.f.a(Integer.valueOf(this.f407655g), Integer.valueOf(pu4Var.f407655g));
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
            aVar.e(2, this.f407652d);
            String str = this.f407653e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f407654f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.e(5, this.f407655g);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f407652d);
            String str3 = this.f407653e;
            if (str3 != null) {
                i17 += gl5.a.j(3, str3);
            }
            String str4 = this.f407654f;
            if (str4 != null) {
                i17 += gl5.a.j(4, str4);
            }
            return i17 + gl5.a.e(5, this.f407655g);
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
        pu4 pu4Var = (pu4) objArr[1];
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
                pu4Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            pu4Var.f407652d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            pu4Var.f407653e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            pu4Var.f407654f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        pu4Var.f407655g = aVar3.g(iIntValue);
        return 0;
    }
}
