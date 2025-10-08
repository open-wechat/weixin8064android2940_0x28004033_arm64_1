package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class wb6 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f413274d;

    /* renamed from: e, reason: collision with root package name */
    public String f413275e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f413276f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public boolean f413277g;

    /* renamed from: h, reason: collision with root package name */
    public String f413278h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wb6)) {
            return false;
        }
        wb6 wb6Var = (wb6) fVar;
        return oy0.f.a(this.BaseResponse, wb6Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f413274d), Integer.valueOf(wb6Var.f413274d)) && oy0.f.a(this.f413275e, wb6Var.f413275e) && oy0.f.a(this.f413276f, wb6Var.f413276f) && oy0.f.a(Boolean.valueOf(this.f413277g), Boolean.valueOf(wb6Var.f413277g)) && oy0.f.a(this.f413278h, wb6Var.f413278h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f413276f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f413274d);
            String str = this.f413275e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.g(4, 8, linkedList);
            aVar.a(5, this.f413277g);
            String str2 = this.f413278h;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f413274d);
            String str3 = this.f413275e;
            if (str3 != null) {
                i17 += gl5.a.j(3, str3);
            }
            int iG = i17 + gl5.a.g(4, 8, linkedList) + gl5.a.a(5, this.f413277g);
            String str4 = this.f413278h;
            return str4 != null ? iG + gl5.a.j(6, str4) : iG;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        wb6 wb6Var = (wb6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr2 != null && bArr2.length > 0) {
                        kdVar3.parseFrom(bArr2);
                    }
                    wb6Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                wb6Var.f413274d = aVar3.g(iIntValue);
                return 0;
            case 3:
                wb6Var.f413275e = aVar3.k(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    xm3 xm3Var = new xm3();
                    if (bArr3 != null && bArr3.length > 0) {
                        xm3Var.parseFrom(bArr3);
                    }
                    wb6Var.f413276f.add(xm3Var);
                }
                return 0;
            case 5:
                wb6Var.f413277g = aVar3.c(iIntValue);
                return 0;
            case 6:
                wb6Var.f413278h = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
