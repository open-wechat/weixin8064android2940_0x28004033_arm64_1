package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class f64 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f398830d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f398831e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f398832f = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof f64)) {
            return false;
        }
        f64 f64Var = (f64) fVar;
        return oy0.f.a(this.BaseResponse, f64Var.BaseResponse) && oy0.f.a(this.f398830d, f64Var.f398830d) && oy0.f.a(Boolean.valueOf(this.f398831e), Boolean.valueOf(f64Var.f398831e)) && oy0.f.a(this.f398832f, f64Var.f398832f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f398832f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar = this.f398830d;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            aVar.a(3, this.f398831e);
            aVar.g(4, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            com.tencent.mm.protobuf.g gVar2 = this.f398830d;
            if (gVar2 != null) {
                i17 += gl5.a.b(2, gVar2);
            }
            return i17 + gl5.a.a(3, this.f398831e) + gl5.a.g(4, 8, linkedList);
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
        f64 f64Var = (f64) objArr[1];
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
                f64Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            f64Var.f398830d = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            f64Var.f398831e = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
            d64 d64Var = new d64();
            if (bArr3 != null && bArr3.length > 0) {
                d64Var.parseFrom(bArr3);
            }
            f64Var.f398832f.add(d64Var);
        }
        return 0;
    }
}
