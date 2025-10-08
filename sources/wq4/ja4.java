package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ja4 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f402199d;

    /* renamed from: e, reason: collision with root package name */
    public String f402200e;

    /* renamed from: f, reason: collision with root package name */
    public String f402201f;

    /* renamed from: g, reason: collision with root package name */
    public String f402202g;

    /* renamed from: h, reason: collision with root package name */
    public cq3 f402203h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ja4)) {
            return false;
        }
        ja4 ja4Var = (ja4) fVar;
        return oy0.f.a(this.BaseResponse, ja4Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f402199d), Integer.valueOf(ja4Var.f402199d)) && oy0.f.a(this.f402200e, ja4Var.f402200e) && oy0.f.a(this.f402201f, ja4Var.f402201f) && oy0.f.a(this.f402202g, ja4Var.f402202g) && oy0.f.a(this.f402203h, ja4Var.f402203h);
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
            aVar.e(2, this.f402199d);
            String str = this.f402200e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f402201f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f402202g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            cq3 cq3Var = this.f402203h;
            if (cq3Var != null) {
                aVar.i(6, cq3Var.computeSize());
                this.f402203h.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f402199d);
            String str4 = this.f402200e;
            if (str4 != null) {
                i17 += gl5.a.j(3, str4);
            }
            String str5 = this.f402201f;
            if (str5 != null) {
                i17 += gl5.a.j(4, str5);
            }
            String str6 = this.f402202g;
            if (str6 != null) {
                i17 += gl5.a.j(5, str6);
            }
            cq3 cq3Var2 = this.f402203h;
            return cq3Var2 != null ? i17 + gl5.a.i(6, cq3Var2.computeSize()) : i17;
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
        ja4 ja4Var = (ja4) objArr[1];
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
                    ja4Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                ja4Var.f402199d = aVar3.g(iIntValue);
                return 0;
            case 3:
                ja4Var.f402200e = aVar3.k(iIntValue);
                return 0;
            case 4:
                ja4Var.f402201f = aVar3.k(iIntValue);
                return 0;
            case 5:
                ja4Var.f402202g = aVar3.k(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    cq3 cq3Var3 = new cq3();
                    if (bArr2 != null && bArr2.length > 0) {
                        cq3Var3.parseFrom(bArr2);
                    }
                    ja4Var.f402203h = cq3Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
