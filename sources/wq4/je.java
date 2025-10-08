package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class je extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f402292d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public int f402293e;

    /* renamed from: f, reason: collision with root package name */
    public u20 f402294f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof je)) {
            return false;
        }
        je jeVar = (je) fVar;
        return oy0.f.a(this.BaseRequest, jeVar.BaseRequest) && oy0.f.a(this.f402292d, jeVar.f402292d) && oy0.f.a(Integer.valueOf(this.f402293e), Integer.valueOf(jeVar.f402293e)) && oy0.f.a(this.f402294f, jeVar.f402294f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f402292d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList);
            aVar.e(3, this.f402293e);
            u20 u20Var = this.f402294f;
            if (u20Var != null) {
                aVar.i(4, u20Var.computeSize());
                this.f402294f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.g(2, 8, linkedList) + gl5.a.e(3, this.f402293e);
            u20 u20Var2 = this.f402294f;
            return u20Var2 != null ? i17 + gl5.a.i(4, u20Var2.computeSize()) : i17;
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
        je jeVar = (je) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                jd jdVar3 = new jd();
                if (bArr2 != null && bArr2.length > 0) {
                    jdVar3.parseFrom(bArr2);
                }
                jeVar.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                k53 k53Var = new k53();
                if (bArr3 != null && bArr3.length > 0) {
                    k53Var.parseFrom(bArr3);
                }
                jeVar.f402292d.add(k53Var);
            }
            return 0;
        }
        if (iIntValue == 3) {
            jeVar.f402293e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
            u20 u20Var3 = new u20();
            if (bArr4 != null && bArr4.length > 0) {
                u20Var3.parseFrom(bArr4);
            }
            jeVar.f402294f = u20Var3;
        }
        return 0;
    }
}
