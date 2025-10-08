package wq4;

import java.util.LinkedList;

/* loaded from: classes3.dex */
public class rf3 extends yf5 {

    /* renamed from: d */
    public boolean f409018d;

    /* renamed from: e */
    public int f409019e;

    /* renamed from: f */
    public boolean f409020f;

    /* renamed from: g */
    public int f409021g;

    /* renamed from: h */
    public int f409022h;

    /* renamed from: i */
    public int f409023i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof rf3)) {
            return false;
        }
        rf3 rf3Var = (rf3) fVar;
        return oy0.f.a(this.BaseResponse, rf3Var.BaseResponse) && oy0.f.a(Boolean.valueOf(this.f409018d), Boolean.valueOf(rf3Var.f409018d)) && oy0.f.a(Integer.valueOf(this.f409019e), Integer.valueOf(rf3Var.f409019e)) && oy0.f.a(Boolean.valueOf(this.f409020f), Boolean.valueOf(rf3Var.f409020f)) && oy0.f.a(Integer.valueOf(this.f409021g), Integer.valueOf(rf3Var.f409021g)) && oy0.f.a(Integer.valueOf(this.f409022h), Integer.valueOf(rf3Var.f409022h)) && oy0.f.a(Integer.valueOf(this.f409023i), Integer.valueOf(rf3Var.f409023i));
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
            aVar.a(2, this.f409018d);
            aVar.e(3, this.f409019e);
            aVar.a(4, this.f409020f);
            aVar.e(5, this.f409021g);
            aVar.e(6, this.f409022h);
            aVar.e(7, this.f409023i);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            return (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.a(2, this.f409018d) + gl5.a.e(3, this.f409019e) + gl5.a.a(4, this.f409020f) + gl5.a.e(5, this.f409021g) + gl5.a.e(6, this.f409022h) + gl5.a.e(7, this.f409023i);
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
        rf3 rf3Var = (rf3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    kd kdVar3 = new kd();
                    if (bArr != null && bArr.length > 0) {
                        kdVar3.parseFrom(bArr);
                    }
                    rf3Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                rf3Var.f409018d = aVar3.c(iIntValue);
                return 0;
            case 3:
                rf3Var.f409019e = aVar3.g(iIntValue);
                return 0;
            case 4:
                rf3Var.f409020f = aVar3.c(iIntValue);
                return 0;
            case 5:
                rf3Var.f409021g = aVar3.g(iIntValue);
                return 0;
            case 6:
                rf3Var.f409022h = aVar3.g(iIntValue);
                return 0;
            case 7:
                rf3Var.f409023i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
