package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class aw3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public qi4 f395138d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f395139e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public xv3 f395140f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof aw3)) {
            return false;
        }
        aw3 aw3Var = (aw3) fVar;
        return oy0.f.a(this.f395138d, aw3Var.f395138d) && oy0.f.a(this.f395139e, aw3Var.f395139e) && oy0.f.a(this.f395140f, aw3Var.f395140f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f395139e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            qi4 qi4Var = this.f395138d;
            if (qi4Var != null) {
                aVar.i(1, qi4Var.computeSize());
                this.f395138d.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList);
            xv3 xv3Var = this.f395140f;
            if (xv3Var != null) {
                aVar.i(3, xv3Var.computeSize());
                this.f395140f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            qi4 qi4Var2 = this.f395138d;
            int i17 = (qi4Var2 != null ? 0 + gl5.a.i(1, qi4Var2.computeSize()) : 0) + gl5.a.g(2, 8, linkedList);
            xv3 xv3Var2 = this.f395140f;
            return xv3Var2 != null ? i17 + gl5.a.i(3, xv3Var2.computeSize()) : i17;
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
        aw3 aw3Var = (aw3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                qi4 qi4Var3 = new qi4();
                if (bArr2 != null && bArr2.length > 0) {
                    qi4Var3.parseFrom(bArr2);
                }
                aw3Var.f395138d = qi4Var3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                zv3 zv3Var = new zv3();
                if (bArr3 != null && bArr3.length > 0) {
                    zv3Var.parseFrom(bArr3);
                }
                aw3Var.f395139e.add(zv3Var);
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
            xv3 xv3Var3 = new xv3();
            if (bArr4 != null && bArr4.length > 0) {
                xv3Var3.parseFrom(bArr4);
            }
            aw3Var.f395140f = xv3Var3;
        }
        return 0;
    }
}
