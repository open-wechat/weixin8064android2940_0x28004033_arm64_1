package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class rk extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f409106d;

    /* renamed from: e, reason: collision with root package name */
    public String f409107e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f409108f = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof rk)) {
            return false;
        }
        rk rkVar = (rk) fVar;
        return oy0.f.a(this.BaseResponse, rkVar.BaseResponse) && oy0.f.a(Integer.valueOf(this.f409106d), Integer.valueOf(rkVar.f409106d)) && oy0.f.a(this.f409107e, rkVar.f409107e) && oy0.f.a(this.f409108f, rkVar.f409108f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f409108f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f409106d);
            String str = this.f409107e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.g(4, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f409106d);
            String str2 = this.f409107e;
            if (str2 != null) {
                i17 += gl5.a.j(3, str2);
            }
            return i17 + gl5.a.g(4, 8, linkedList);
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
        rk rkVar = (rk) objArr[1];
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
                rkVar.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            rkVar.f409106d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            rkVar.f409107e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
            ml mlVar = new ml();
            if (bArr3 != null && bArr3.length > 0) {
                mlVar.parseFrom(bArr3);
            }
            rkVar.f409108f.add(mlVar);
        }
        return 0;
    }
}
