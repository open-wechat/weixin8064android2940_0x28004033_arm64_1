package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class y33 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f414869d;

    /* renamed from: e, reason: collision with root package name */
    public int f414870e;

    /* renamed from: f, reason: collision with root package name */
    public int f414871f;

    /* renamed from: g, reason: collision with root package name */
    public int f414872g;

    /* renamed from: h, reason: collision with root package name */
    public int f414873h;

    /* renamed from: i, reason: collision with root package name */
    public String f414874i;

    /* renamed from: m, reason: collision with root package name */
    public int f414875m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof y33)) {
            return false;
        }
        y33 y33Var = (y33) fVar;
        return oy0.f.a(this.BaseResponse, y33Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f414869d), Integer.valueOf(y33Var.f414869d)) && oy0.f.a(Integer.valueOf(this.f414870e), Integer.valueOf(y33Var.f414870e)) && oy0.f.a(Integer.valueOf(this.f414871f), Integer.valueOf(y33Var.f414871f)) && oy0.f.a(Integer.valueOf(this.f414872g), Integer.valueOf(y33Var.f414872g)) && oy0.f.a(Integer.valueOf(this.f414873h), Integer.valueOf(y33Var.f414873h)) && oy0.f.a(this.f414874i, y33Var.f414874i) && oy0.f.a(Integer.valueOf(this.f414875m), Integer.valueOf(y33Var.f414875m));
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
            aVar.e(2, this.f414869d);
            aVar.e(3, this.f414870e);
            aVar.e(4, this.f414871f);
            aVar.e(5, this.f414872g);
            aVar.e(6, this.f414873h);
            String str = this.f414874i;
            if (str != null) {
                aVar.j(7, str);
            }
            aVar.e(8, this.f414875m);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f414869d) + gl5.a.e(3, this.f414870e) + gl5.a.e(4, this.f414871f) + gl5.a.e(5, this.f414872g) + gl5.a.e(6, this.f414873h);
            String str2 = this.f414874i;
            if (str2 != null) {
                i17 += gl5.a.j(7, str2);
            }
            return i17 + gl5.a.e(8, this.f414875m);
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
        y33 y33Var = (y33) objArr[1];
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
                    y33Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                y33Var.f414869d = aVar3.g(iIntValue);
                return 0;
            case 3:
                y33Var.f414870e = aVar3.g(iIntValue);
                return 0;
            case 4:
                y33Var.f414871f = aVar3.g(iIntValue);
                return 0;
            case 5:
                y33Var.f414872g = aVar3.g(iIntValue);
                return 0;
            case 6:
                y33Var.f414873h = aVar3.g(iIntValue);
                return 0;
            case 7:
                y33Var.f414874i = aVar3.k(iIntValue);
                return 0;
            case 8:
                y33Var.f414875m = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
