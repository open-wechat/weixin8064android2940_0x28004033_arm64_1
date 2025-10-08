package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class hv3 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f401089d;

    /* renamed from: e, reason: collision with root package name */
    public String f401090e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f401091f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f401092g;

    /* renamed from: h, reason: collision with root package name */
    public int f401093h;

    /* renamed from: i, reason: collision with root package name */
    public String f401094i;

    /* renamed from: m, reason: collision with root package name */
    public b27 f401095m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof hv3)) {
            return false;
        }
        hv3 hv3Var = (hv3) fVar;
        return oy0.f.a(this.BaseResponse, hv3Var.BaseResponse) && oy0.f.a(this.f401089d, hv3Var.f401089d) && oy0.f.a(this.f401090e, hv3Var.f401090e) && oy0.f.a(Boolean.valueOf(this.f401091f), Boolean.valueOf(hv3Var.f401091f)) && oy0.f.a(Boolean.valueOf(this.f401092g), Boolean.valueOf(hv3Var.f401092g)) && oy0.f.a(Integer.valueOf(this.f401093h), Integer.valueOf(hv3Var.f401093h)) && oy0.f.a(this.f401094i, hv3Var.f401094i) && oy0.f.a(this.f401095m, hv3Var.f401095m);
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
            String str = this.f401089d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f401090e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.a(4, this.f401091f);
            aVar.a(5, this.f401092g);
            aVar.e(6, this.f401093h);
            String str3 = this.f401094i;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            b27 b27Var = this.f401095m;
            if (b27Var != null) {
                aVar.i(8, b27Var.computeSize());
                this.f401095m.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str4 = this.f401089d;
            if (str4 != null) {
                i17 += gl5.a.j(2, str4);
            }
            String str5 = this.f401090e;
            if (str5 != null) {
                i17 += gl5.a.j(3, str5);
            }
            int iA = i17 + gl5.a.a(4, this.f401091f) + gl5.a.a(5, this.f401092g) + gl5.a.e(6, this.f401093h);
            String str6 = this.f401094i;
            if (str6 != null) {
                iA += gl5.a.j(7, str6);
            }
            b27 b27Var2 = this.f401095m;
            return b27Var2 != null ? iA + gl5.a.i(8, b27Var2.computeSize()) : iA;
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
        hv3 hv3Var = (hv3) objArr[1];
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
                    hv3Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                hv3Var.f401089d = aVar3.k(iIntValue);
                return 0;
            case 3:
                hv3Var.f401090e = aVar3.k(iIntValue);
                return 0;
            case 4:
                hv3Var.f401091f = aVar3.c(iIntValue);
                return 0;
            case 5:
                hv3Var.f401092g = aVar3.c(iIntValue);
                return 0;
            case 6:
                hv3Var.f401093h = aVar3.g(iIntValue);
                return 0;
            case 7:
                hv3Var.f401094i = aVar3.k(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    b27 b27Var3 = new b27();
                    if (bArr2 != null && bArr2.length > 0) {
                        b27Var3.parseFrom(bArr2);
                    }
                    hv3Var.f401095m = b27Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
