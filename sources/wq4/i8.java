package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class i8 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f401398d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public h8 f401399e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i8)) {
            return false;
        }
        i8 i8Var = (i8) fVar;
        return oy0.f.a(this.BaseRequest, i8Var.BaseRequest) && oy0.f.a(this.f401398d, i8Var.f401398d) && oy0.f.a(this.f401399e, i8Var.f401399e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f401398d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList);
            h8 h8Var = this.f401399e;
            if (h8Var != null) {
                aVar.i(3, h8Var.computeSize());
                this.f401399e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.g(2, 8, linkedList);
            h8 h8Var2 = this.f401399e;
            return h8Var2 != null ? i17 + gl5.a.i(3, h8Var2.computeSize()) : i17;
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
        i8 i8Var = (i8) objArr[1];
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
                i8Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                h8 h8Var3 = new h8();
                if (bArr3 != null && bArr3.length > 0) {
                    h8Var3.parseFrom(bArr3);
                }
                i8Var.f401398d.add(h8Var3);
            }
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
            h8 h8Var4 = new h8();
            if (bArr4 != null && bArr4.length > 0) {
                h8Var4.parseFrom(bArr4);
            }
            i8Var.f401399e = h8Var4;
        }
        return 0;
    }
}
