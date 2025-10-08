package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class hj5 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f400824d;

    /* renamed from: e, reason: collision with root package name */
    public String f400825e;

    /* renamed from: f, reason: collision with root package name */
    public String f400826f;

    /* renamed from: g, reason: collision with root package name */
    public String f400827g;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f400828h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f400829i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof hj5)) {
            return false;
        }
        hj5 hj5Var = (hj5) fVar;
        return oy0.f.a(this.BaseResponse, hj5Var.BaseResponse) && oy0.f.a(this.f400824d, hj5Var.f400824d) && oy0.f.a(this.f400825e, hj5Var.f400825e) && oy0.f.a(this.f400826f, hj5Var.f400826f) && oy0.f.a(this.f400827g, hj5Var.f400827g) && oy0.f.a(this.f400828h, hj5Var.f400828h) && oy0.f.a(Boolean.valueOf(this.f400829i), Boolean.valueOf(hj5Var.f400829i));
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
            String str = this.f400824d;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f400825e;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f400826f;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f400827g;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            com.tencent.mm.protobuf.g gVar = this.f400828h;
            if (gVar != null) {
                aVar.b(7, gVar);
            }
            aVar.a(8, this.f400829i);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str5 = this.f400824d;
            if (str5 != null) {
                i17 += gl5.a.j(3, str5);
            }
            String str6 = this.f400825e;
            if (str6 != null) {
                i17 += gl5.a.j(4, str6);
            }
            String str7 = this.f400826f;
            if (str7 != null) {
                i17 += gl5.a.j(5, str7);
            }
            String str8 = this.f400827g;
            if (str8 != null) {
                i17 += gl5.a.j(6, str8);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f400828h;
            if (gVar2 != null) {
                i17 += gl5.a.b(7, gVar2);
            }
            return i17 + gl5.a.a(8, this.f400829i);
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
        hj5 hj5Var = (hj5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr != null && bArr.length > 0) {
                        kdVar3.parseFrom(bArr);
                    }
                    hj5Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
            default:
                return -1;
            case 3:
                hj5Var.f400824d = aVar3.k(iIntValue);
                return 0;
            case 4:
                hj5Var.f400825e = aVar3.k(iIntValue);
                return 0;
            case 5:
                hj5Var.f400826f = aVar3.k(iIntValue);
                return 0;
            case 6:
                hj5Var.f400827g = aVar3.k(iIntValue);
                return 0;
            case 7:
                hj5Var.f400828h = aVar3.d(iIntValue);
                return 0;
            case 8:
                hj5Var.f400829i = aVar3.c(iIntValue);
                return 0;
        }
    }
}
