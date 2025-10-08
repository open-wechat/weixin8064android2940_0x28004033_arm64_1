package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class dp6 extends yf5 {

    /* renamed from: d */
    public long f397483d;

    /* renamed from: e */
    public long f397484e;

    /* renamed from: f */
    public int f397485f;

    /* renamed from: g */
    public int f397486g;

    /* renamed from: h */
    public int f397487h;

    /* renamed from: i */
    public int f397488i;

    /* renamed from: m */
    public com.tencent.mm.protobuf.g f397489m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof dp6)) {
            return false;
        }
        dp6 dp6Var = (dp6) fVar;
        return oy0.f.a(this.BaseResponse, dp6Var.BaseResponse) && oy0.f.a(Long.valueOf(this.f397483d), Long.valueOf(dp6Var.f397483d)) && oy0.f.a(Long.valueOf(this.f397484e), Long.valueOf(dp6Var.f397484e)) && oy0.f.a(Integer.valueOf(this.f397485f), Integer.valueOf(dp6Var.f397485f)) && oy0.f.a(Integer.valueOf(this.f397486g), Integer.valueOf(dp6Var.f397486g)) && oy0.f.a(Integer.valueOf(this.f397487h), Integer.valueOf(dp6Var.f397487h)) && oy0.f.a(Integer.valueOf(this.f397488i), Integer.valueOf(dp6Var.f397488i)) && oy0.f.a(this.f397489m, dp6Var.f397489m);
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
            aVar.h(2, this.f397483d);
            aVar.h(3, this.f397484e);
            aVar.e(4, this.f397485f);
            aVar.e(5, this.f397486g);
            aVar.e(6, this.f397487h);
            aVar.e(7, this.f397488i);
            com.tencent.mm.protobuf.g gVar = this.f397489m;
            if (gVar != null) {
                aVar.b(8, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.h(2, this.f397483d) + gl5.a.h(3, this.f397484e) + gl5.a.e(4, this.f397485f) + gl5.a.e(5, this.f397486g) + gl5.a.e(6, this.f397487h) + gl5.a.e(7, this.f397488i);
            com.tencent.mm.protobuf.g gVar2 = this.f397489m;
            return gVar2 != null ? i17 + gl5.a.b(8, gVar2) : i17;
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
        dp6 dp6Var = (dp6) objArr[1];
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
                    dp6Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                dp6Var.f397483d = aVar3.i(iIntValue);
                return 0;
            case 3:
                dp6Var.f397484e = aVar3.i(iIntValue);
                return 0;
            case 4:
                dp6Var.f397485f = aVar3.g(iIntValue);
                return 0;
            case 5:
                dp6Var.f397486g = aVar3.g(iIntValue);
                return 0;
            case 6:
                dp6Var.f397487h = aVar3.g(iIntValue);
                return 0;
            case 7:
                dp6Var.f397488i = aVar3.g(iIntValue);
                return 0;
            case 8:
                dp6Var.f397489m = aVar3.d(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
