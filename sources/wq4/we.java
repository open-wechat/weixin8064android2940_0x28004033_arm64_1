package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class we extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f413301d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public nh5 f413302e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof we)) {
            return false;
        }
        we weVar = (we) fVar;
        return oy0.f.a(this.BaseRequest, weVar.BaseRequest) && oy0.f.a(this.f413301d, weVar.f413301d) && oy0.f.a(this.f413302e, weVar.f413302e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f413301d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            aVar.g(2, 3, linkedList);
            nh5 nh5Var = this.f413302e;
            if (nh5Var != null) {
                aVar.i(4, nh5Var.computeSize());
                this.f413302e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.g(2, 3, linkedList);
            nh5 nh5Var2 = this.f413302e;
            return nh5Var2 != null ? i17 + gl5.a.i(4, nh5Var2.computeSize()) : i17;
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
        we weVar = (we) objArr[1];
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
                weVar.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            weVar.f413301d.add(Long.valueOf(aVar3.i(iIntValue)));
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
            nh5 nh5Var3 = new nh5();
            if (bArr3 != null && bArr3.length > 0) {
                nh5Var3.b(bArr3);
            }
            weVar.f413302e = nh5Var3;
        }
        return 0;
    }
}
