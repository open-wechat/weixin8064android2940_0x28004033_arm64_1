package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class ai extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f394808d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public int f394809e;

    /* renamed from: f, reason: collision with root package name */
    public int f394810f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ai)) {
            return false;
        }
        ai aiVar = (ai) fVar;
        return oy0.f.a(this.BaseResponse, aiVar.BaseResponse) && oy0.f.a(this.f394808d, aiVar.f394808d) && oy0.f.a(Integer.valueOf(this.f394809e), Integer.valueOf(aiVar.f394809e)) && oy0.f.a(Integer.valueOf(this.f394810f), Integer.valueOf(aiVar.f394810f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f394808d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList);
            aVar.e(3, this.f394809e);
            aVar.e(4, this.f394810f);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            return (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.g(2, 8, linkedList) + gl5.a.e(3, this.f394809e) + gl5.a.e(4, this.f394810f);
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
        ai aiVar = (ai) objArr[1];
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
                aiVar.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                aiVar.f394809e = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            aiVar.f394810f = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
            rn0.i0 i0Var = new rn0.i0();
            if (bArr3 != null && bArr3.length > 0) {
                i0Var.parseFrom(bArr3);
            }
            aiVar.f394808d.add(i0Var);
        }
        return 0;
    }
}
