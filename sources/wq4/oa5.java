package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class oa5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public pa5 f406396d;

    /* renamed from: e, reason: collision with root package name */
    public pa5 f406397e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f406398f = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof oa5)) {
            return false;
        }
        oa5 oa5Var = (oa5) fVar;
        return oy0.f.a(this.f406396d, oa5Var.f406396d) && oy0.f.a(this.f406397e, oa5Var.f406397e) && oy0.f.a(this.f406398f, oa5Var.f406398f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f406398f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            pa5 pa5Var = this.f406396d;
            if (pa5Var != null) {
                aVar.i(1, pa5Var.computeSize());
                this.f406396d.writeFields(aVar);
            }
            pa5 pa5Var2 = this.f406397e;
            if (pa5Var2 != null) {
                aVar.i(2, pa5Var2.computeSize());
                this.f406397e.writeFields(aVar);
            }
            aVar.g(3, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            pa5 pa5Var3 = this.f406396d;
            int i17 = pa5Var3 != null ? 0 + gl5.a.i(1, pa5Var3.computeSize()) : 0;
            pa5 pa5Var4 = this.f406397e;
            if (pa5Var4 != null) {
                i17 += gl5.a.i(2, pa5Var4.computeSize());
            }
            return i17 + gl5.a.g(3, 8, linkedList);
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
        oa5 oa5Var = (oa5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                pa5 pa5Var5 = new pa5();
                if (bArr2 != null && bArr2.length > 0) {
                    pa5Var5.parseFrom(bArr2);
                }
                oa5Var.f406396d = pa5Var5;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                pa5 pa5Var6 = new pa5();
                if (bArr3 != null && bArr3.length > 0) {
                    pa5Var6.parseFrom(bArr3);
                }
                oa5Var.f406397e = pa5Var6;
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
            na5 na5Var = new na5();
            if (bArr4 != null && bArr4.length > 0) {
                na5Var.parseFrom(bArr4);
            }
            oa5Var.f406398f.add(na5Var);
        }
        return 0;
    }
}
