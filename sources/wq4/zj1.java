package wq4;

import java.util.LinkedList;

/* loaded from: classes3.dex */
public class zj1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f416059d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f416060e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f416061f = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zj1)) {
            return false;
        }
        zj1 zj1Var = (zj1) fVar;
        return oy0.f.a(Long.valueOf(this.f416059d), Long.valueOf(zj1Var.f416059d)) && oy0.f.a(this.f416060e, zj1Var.f416060e) && oy0.f.a(this.f416061f, zj1Var.f416061f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f416061f;
        LinkedList linkedList2 = this.f416060e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f416059d);
            aVar.g(2, 8, linkedList2);
            aVar.g(3, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.h(1, this.f416059d) + 0 + gl5.a.g(2, 8, linkedList2) + gl5.a.g(3, 8, linkedList);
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
        zj1 zj1Var = (zj1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            zj1Var.f416059d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                yj1 yj1Var = new yj1();
                if (bArr2 != null && bArr2.length > 0) {
                    yj1Var.parseFrom(bArr2);
                }
                zj1Var.f416060e.add(yj1Var);
            }
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
            jo1 jo1Var = new jo1();
            if (bArr3 != null && bArr3.length > 0) {
                jo1Var.parseFrom(bArr3);
            }
            zj1Var.f416061f.add(jo1Var);
        }
        return 0;
    }
}
