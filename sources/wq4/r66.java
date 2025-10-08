package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class r66 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public ci4 f408799d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f408800e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f408801f = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof r66)) {
            return false;
        }
        r66 r66Var = (r66) fVar;
        return oy0.f.a(this.f408799d, r66Var.f408799d) && oy0.f.a(this.f408800e, r66Var.f408800e) && oy0.f.a(this.f408801f, r66Var.f408801f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f408801f;
        LinkedList linkedList2 = this.f408800e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            ci4 ci4Var = this.f408799d;
            if (ci4Var != null) {
                aVar.i(1, ci4Var.computeSize());
                this.f408799d.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList2);
            aVar.g(3, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            ci4 ci4Var2 = this.f408799d;
            return (ci4Var2 != null ? 0 + gl5.a.i(1, ci4Var2.computeSize()) : 0) + gl5.a.g(2, 8, linkedList2) + gl5.a.g(3, 8, linkedList);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList2.clear();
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
        r66 r66Var = (r66) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                ci4 ci4Var3 = new ci4();
                if (bArr2 != null && bArr2.length > 0) {
                    ci4Var3.parseFrom(bArr2);
                }
                r66Var.f408799d = ci4Var3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i18 = 0; i18 < size2; i18++) {
                byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                ar3 ar3Var = new ar3();
                if (bArr3 != null && bArr3.length > 0) {
                    ar3Var.parseFrom(bArr3);
                }
                r66Var.f408800e.add(ar3Var);
            }
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i19 = 0; i19 < size3; i19++) {
            byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
            g86 g86Var = new g86();
            if (bArr4 != null && bArr4.length > 0) {
                g86Var.parseFrom(bArr4);
            }
            r66Var.f408801f.add(g86Var);
        }
        return 0;
    }
}
