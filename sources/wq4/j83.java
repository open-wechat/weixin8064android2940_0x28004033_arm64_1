package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class j83 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f402161d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public int f402162e;

    /* renamed from: f, reason: collision with root package name */
    public int f402163f;

    /* renamed from: g, reason: collision with root package name */
    public String f402164g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof j83)) {
            return false;
        }
        j83 j83Var = (j83) fVar;
        return oy0.f.a(this.BaseResponse, j83Var.BaseResponse) && oy0.f.a(this.f402161d, j83Var.f402161d) && oy0.f.a(Integer.valueOf(this.f402162e), Integer.valueOf(j83Var.f402162e)) && oy0.f.a(Integer.valueOf(this.f402163f), Integer.valueOf(j83Var.f402163f)) && oy0.f.a(this.f402164g, j83Var.f402164g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f402161d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList);
            aVar.e(3, this.f402162e);
            aVar.e(4, this.f402163f);
            String str = this.f402164g;
            if (str != null) {
                aVar.j(5, str);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.g(2, 8, linkedList) + gl5.a.e(3, this.f402162e) + gl5.a.e(4, this.f402163f);
            String str2 = this.f402164g;
            return str2 != null ? i17 + gl5.a.j(5, str2) : i17;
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
        j83 j83Var = (j83) objArr[1];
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
                j83Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                j83Var.f402162e = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue == 4) {
                j83Var.f402163f = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 5) {
                return -1;
            }
            j83Var.f402164g = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
            gi0 gi0Var = new gi0();
            if (bArr3 != null && bArr3.length > 0) {
                gi0Var.parseFrom(bArr3);
            }
            j83Var.f402161d.add(gi0Var);
        }
        return 0;
    }
}
