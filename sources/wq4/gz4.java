package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class gz4 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f400420d;

    /* renamed from: e, reason: collision with root package name */
    public int f400421e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f400422f = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gz4)) {
            return false;
        }
        gz4 gz4Var = (gz4) fVar;
        return oy0.f.a(this.BaseResponse, gz4Var.BaseResponse) && oy0.f.a(this.f400420d, gz4Var.f400420d) && oy0.f.a(Integer.valueOf(this.f400421e), Integer.valueOf(gz4Var.f400421e)) && oy0.f.a(this.f400422f, gz4Var.f400422f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f400422f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            String str = this.f400420d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f400421e);
            aVar.g(4, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str2 = this.f400420d;
            if (str2 != null) {
                i17 += gl5.a.j(2, str2);
            }
            return i17 + gl5.a.e(3, this.f400421e) + gl5.a.g(4, 8, linkedList);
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
        gz4 gz4Var = (gz4) objArr[1];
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
                gz4Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            gz4Var.f400420d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            gz4Var.f400421e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
            as4 as4Var = new as4();
            if (bArr3 != null && bArr3.length > 0) {
                as4Var.parseFrom(bArr3);
            }
            gz4Var.f400422f.add(as4Var);
        }
        return 0;
    }
}
