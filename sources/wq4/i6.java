package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class i6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public ea f401349d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f401350e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public String f401351f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i6)) {
            return false;
        }
        i6 i6Var = (i6) fVar;
        return oy0.f.a(this.f401349d, i6Var.f401349d) && oy0.f.a(this.f401350e, i6Var.f401350e) && oy0.f.a(this.f401351f, i6Var.f401351f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f401350e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            ea eaVar = this.f401349d;
            if (eaVar != null) {
                aVar.i(1, eaVar.computeSize());
                this.f401349d.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList);
            String str = this.f401351f;
            if (str != null) {
                aVar.j(3, str);
            }
            return 0;
        }
        if (i16 == 1) {
            ea eaVar2 = this.f401349d;
            int i17 = (eaVar2 != null ? 0 + gl5.a.i(1, eaVar2.computeSize()) : 0) + gl5.a.g(2, 8, linkedList);
            String str2 = this.f401351f;
            return str2 != null ? i17 + gl5.a.j(3, str2) : i17;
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
        i6 i6Var = (i6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                ea eaVar3 = new ea();
                if (bArr2 != null && bArr2.length > 0) {
                    eaVar3.parseFrom(bArr2);
                }
                i6Var.f401349d = eaVar3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 3) {
                return -1;
            }
            i6Var.f401351f = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
            fk3 fk3Var = new fk3();
            if (bArr3 != null && bArr3.length > 0) {
                fk3Var.parseFrom(bArr3);
            }
            i6Var.f401350e.add(fk3Var);
        }
        return 0;
    }
}
