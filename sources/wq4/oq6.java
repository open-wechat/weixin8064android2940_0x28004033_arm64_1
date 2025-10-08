package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class oq6 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f406745d;

    /* renamed from: e, reason: collision with root package name */
    public long f406746e;

    /* renamed from: f, reason: collision with root package name */
    public int f406747f;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f406748g = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof oq6)) {
            return false;
        }
        oq6 oq6Var = (oq6) fVar;
        return oy0.f.a(this.BaseResponse, oq6Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f406745d), Integer.valueOf(oq6Var.f406745d)) && oy0.f.a(Long.valueOf(this.f406746e), Long.valueOf(oq6Var.f406746e)) && oy0.f.a(Integer.valueOf(this.f406747f), Integer.valueOf(oq6Var.f406747f)) && oy0.f.a(this.f406748g, oq6Var.f406748g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f406748g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f406745d);
            aVar.h(3, this.f406746e);
            aVar.e(4, this.f406747f);
            aVar.g(5, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            return (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f406745d) + gl5.a.h(3, this.f406746e) + gl5.a.e(4, this.f406747f) + gl5.a.g(5, 8, linkedList);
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
        oq6 oq6Var = (oq6) objArr[1];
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
                oq6Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            oq6Var.f406745d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            oq6Var.f406746e = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            oq6Var.f406747f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
            zz5 zz5Var = new zz5();
            if (bArr3 != null && bArr3.length > 0) {
                zz5Var.parseFrom(bArr3);
            }
            oq6Var.f406748g.add(zz5Var);
        }
        return 0;
    }
}
