package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class nn0 extends yf5 {

    /* renamed from: d */
    public int f405818d;

    /* renamed from: e */
    public int f405819e;

    /* renamed from: f */
    public long f405820f;

    /* renamed from: g */
    public long f405821g;

    /* renamed from: h */
    public int f405822h;

    /* renamed from: i */
    public int f405823i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof nn0)) {
            return false;
        }
        nn0 nn0Var = (nn0) fVar;
        return oy0.f.a(this.BaseResponse, nn0Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f405818d), Integer.valueOf(nn0Var.f405818d)) && oy0.f.a(Integer.valueOf(this.f405819e), Integer.valueOf(nn0Var.f405819e)) && oy0.f.a(Long.valueOf(this.f405820f), Long.valueOf(nn0Var.f405820f)) && oy0.f.a(Long.valueOf(this.f405821g), Long.valueOf(nn0Var.f405821g)) && oy0.f.a(Integer.valueOf(this.f405822h), Integer.valueOf(nn0Var.f405822h)) && oy0.f.a(Integer.valueOf(this.f405823i), Integer.valueOf(nn0Var.f405823i));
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
            aVar.e(2, this.f405818d);
            aVar.e(3, this.f405819e);
            aVar.h(4, this.f405820f);
            aVar.h(5, this.f405821g);
            aVar.e(6, this.f405822h);
            aVar.e(7, this.f405823i);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            return (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f405818d) + gl5.a.e(3, this.f405819e) + gl5.a.h(4, this.f405820f) + gl5.a.h(5, this.f405821g) + gl5.a.e(6, this.f405822h) + gl5.a.e(7, this.f405823i);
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
        nn0 nn0Var = (nn0) objArr[1];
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
                    nn0Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                nn0Var.f405818d = aVar3.g(iIntValue);
                return 0;
            case 3:
                nn0Var.f405819e = aVar3.g(iIntValue);
                return 0;
            case 4:
                nn0Var.f405820f = aVar3.i(iIntValue);
                return 0;
            case 5:
                nn0Var.f405821g = aVar3.i(iIntValue);
                return 0;
            case 6:
                nn0Var.f405822h = aVar3.g(iIntValue);
                return 0;
            case 7:
                nn0Var.f405823i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
