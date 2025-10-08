package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class b93 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f395373d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f395374e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public String f395375f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof b93)) {
            return false;
        }
        b93 b93Var = (b93) fVar;
        return oy0.f.a(this.BaseResponse, b93Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f395373d), Integer.valueOf(b93Var.f395373d)) && oy0.f.a(this.f395374e, b93Var.f395374e) && oy0.f.a(this.f395375f, b93Var.f395375f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f395374e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f395373d);
            aVar.g(3, 8, linkedList);
            String str = this.f395375f;
            if (str != null) {
                aVar.j(4, str);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f395373d) + gl5.a.g(3, 8, linkedList);
            String str2 = this.f395375f;
            return str2 != null ? i17 + gl5.a.j(4, str2) : i17;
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
        b93 b93Var = (b93) objArr[1];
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
                b93Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            b93Var.f395373d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue != 4) {
                return -1;
            }
            b93Var.f395375f = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
            k34 k34Var = new k34();
            if (bArr3 != null && bArr3.length > 0) {
                k34Var.parseFrom(bArr3);
            }
            b93Var.f395374e.add(k34Var);
        }
        return 0;
    }
}
