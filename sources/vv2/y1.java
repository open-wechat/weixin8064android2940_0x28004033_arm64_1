package vv2;

import java.util.LinkedList;
import wq4.kd;
import wq4.yf5;

/* loaded from: classes4.dex */
public class y1 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f386913d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f386914e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f386915f;

    /* renamed from: g, reason: collision with root package name */
    public String f386916g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof y1)) {
            return false;
        }
        y1 y1Var = (y1) fVar;
        return oy0.f.a(this.BaseResponse, y1Var.BaseResponse) && oy0.f.a(this.f386913d, y1Var.f386913d) && oy0.f.a(this.f386914e, y1Var.f386914e) && oy0.f.a(Boolean.valueOf(this.f386915f), Boolean.valueOf(y1Var.f386915f)) && oy0.f.a(this.f386916g, y1Var.f386916g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f386913d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList);
            com.tencent.mm.protobuf.g gVar = this.f386914e;
            if (gVar != null) {
                aVar.b(3, gVar);
            }
            aVar.a(4, this.f386915f);
            String str = this.f386916g;
            if (str != null) {
                aVar.j(5, str);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.g(2, 8, linkedList);
            com.tencent.mm.protobuf.g gVar2 = this.f386914e;
            if (gVar2 != null) {
                i17 += gl5.a.b(3, gVar2);
            }
            int iA = i17 + gl5.a.a(4, this.f386915f);
            String str2 = this.f386916g;
            return str2 != null ? iA + gl5.a.j(5, str2) : iA;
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
        y1 y1Var = (y1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                kd kdVar3 = new kd();
                if (bArr2 != null && bArr2.length > 0) {
                    kdVar3.parseFrom(bArr2);
                }
                y1Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                y1Var.f386914e = aVar3.d(iIntValue);
                return 0;
            }
            if (iIntValue == 4) {
                y1Var.f386915f = aVar3.c(iIntValue);
                return 0;
            }
            if (iIntValue != 5) {
                return -1;
            }
            y1Var.f386916g = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
            y0 y0Var = new y0();
            if (bArr3 != null && bArr3.length > 0) {
                y0Var.parseFrom(bArr3);
            }
            y1Var.f386913d.add(y0Var);
        }
        return 0;
    }
}
