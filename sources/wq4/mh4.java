package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class mh4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public pt5 f404911d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f404912e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public e54 f404913f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof mh4)) {
            return false;
        }
        mh4 mh4Var = (mh4) fVar;
        return oy0.f.a(this.f404911d, mh4Var.f404911d) && oy0.f.a(this.f404912e, mh4Var.f404912e) && oy0.f.a(this.f404913f, mh4Var.f404913f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f404912e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            pt5 pt5Var = this.f404911d;
            if (pt5Var != null) {
                aVar.i(1, pt5Var.computeSize());
                this.f404911d.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList);
            e54 e54Var = this.f404913f;
            if (e54Var != null) {
                aVar.i(3, e54Var.computeSize());
                this.f404913f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            pt5 pt5Var2 = this.f404911d;
            int i17 = (pt5Var2 != null ? 0 + gl5.a.i(1, pt5Var2.computeSize()) : 0) + gl5.a.g(2, 8, linkedList);
            e54 e54Var2 = this.f404913f;
            return e54Var2 != null ? i17 + gl5.a.i(3, e54Var2.computeSize()) : i17;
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
        mh4 mh4Var = (mh4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                pt5 pt5Var3 = new pt5();
                if (bArr2 != null && bArr2.length > 0) {
                    pt5Var3.parseFrom(bArr2);
                }
                mh4Var.f404911d = pt5Var3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                l54 l54Var = new l54();
                if (bArr3 != null && bArr3.length > 0) {
                    l54Var.parseFrom(bArr3);
                }
                mh4Var.f404912e.add(l54Var);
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
            e54 e54Var3 = new e54();
            if (bArr4 != null && bArr4.length > 0) {
                e54Var3.parseFrom(bArr4);
            }
            mh4Var.f404913f = e54Var3;
        }
        return 0;
    }
}
