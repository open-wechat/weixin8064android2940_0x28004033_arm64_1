package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class kg6 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f403106d;

    /* renamed from: e, reason: collision with root package name */
    public String f403107e;

    /* renamed from: f, reason: collision with root package name */
    public int f403108f;

    /* renamed from: g, reason: collision with root package name */
    public int f403109g;

    /* renamed from: h, reason: collision with root package name */
    public int f403110h;

    /* renamed from: i, reason: collision with root package name */
    public int f403111i;

    /* renamed from: m, reason: collision with root package name */
    public int f403112m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof kg6)) {
            return false;
        }
        kg6 kg6Var = (kg6) fVar;
        return oy0.f.a(this.BaseResponse, kg6Var.BaseResponse) && oy0.f.a(this.f403106d, kg6Var.f403106d) && oy0.f.a(this.f403107e, kg6Var.f403107e) && oy0.f.a(Integer.valueOf(this.f403108f), Integer.valueOf(kg6Var.f403108f)) && oy0.f.a(Integer.valueOf(this.f403109g), Integer.valueOf(kg6Var.f403109g)) && oy0.f.a(Integer.valueOf(this.f403110h), Integer.valueOf(kg6Var.f403110h)) && oy0.f.a(Integer.valueOf(this.f403111i), Integer.valueOf(kg6Var.f403111i)) && oy0.f.a(Integer.valueOf(this.f403112m), Integer.valueOf(kg6Var.f403112m));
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
            String str = this.f403106d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f403107e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f403108f);
            aVar.e(5, this.f403109g);
            aVar.e(6, this.f403110h);
            aVar.e(7, this.f403111i);
            aVar.e(8, this.f403112m);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str3 = this.f403106d;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            String str4 = this.f403107e;
            if (str4 != null) {
                i17 += gl5.a.j(3, str4);
            }
            return i17 + gl5.a.e(4, this.f403108f) + gl5.a.e(5, this.f403109g) + gl5.a.e(6, this.f403110h) + gl5.a.e(7, this.f403111i) + gl5.a.e(8, this.f403112m);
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
        kg6 kg6Var = (kg6) objArr[1];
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
                    kg6Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                kg6Var.f403106d = aVar3.k(iIntValue);
                return 0;
            case 3:
                kg6Var.f403107e = aVar3.k(iIntValue);
                return 0;
            case 4:
                kg6Var.f403108f = aVar3.g(iIntValue);
                return 0;
            case 5:
                kg6Var.f403109g = aVar3.g(iIntValue);
                return 0;
            case 6:
                kg6Var.f403110h = aVar3.g(iIntValue);
                return 0;
            case 7:
                kg6Var.f403111i = aVar3.g(iIntValue);
                return 0;
            case 8:
                kg6Var.f403112m = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
