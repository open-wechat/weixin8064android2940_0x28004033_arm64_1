package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class t23 extends yf5 {

    /* renamed from: d */
    public int f410413d;

    /* renamed from: e */
    public final LinkedList f410414e = new LinkedList();

    /* renamed from: f */
    public int f410415f;

    /* renamed from: g */
    public int f410416g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof t23)) {
            return false;
        }
        t23 t23Var = (t23) fVar;
        return oy0.f.a(this.BaseResponse, t23Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f410413d), Integer.valueOf(t23Var.f410413d)) && oy0.f.a(this.f410414e, t23Var.f410414e) && oy0.f.a(Integer.valueOf(this.f410415f), Integer.valueOf(t23Var.f410415f)) && oy0.f.a(Integer.valueOf(this.f410416g), Integer.valueOf(t23Var.f410416g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f410414e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f410413d);
            aVar.g(5, 8, linkedList);
            aVar.e(6, this.f410415f);
            aVar.e(7, this.f410416g);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            return (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f410413d) + gl5.a.g(5, 8, linkedList) + gl5.a.e(6, this.f410415f) + gl5.a.e(7, this.f410416g);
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
        t23 t23Var = (t23) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                kd kdVar3 = new kd();
                if (bArr2 != null && bArr2.length > 0) {
                    kdVar3.parseFrom(bArr2);
                }
                t23Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            t23Var.f410413d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            if (iIntValue == 6) {
                t23Var.f410415f = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 7) {
                return -1;
            }
            t23Var.f410416g = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
            gd4 gd4Var = new gd4();
            if (bArr3 != null && bArr3.length > 0) {
                gd4Var.parseFrom(bArr3);
            }
            t23Var.f410414e.add(gd4Var);
        }
        return 0;
    }
}
