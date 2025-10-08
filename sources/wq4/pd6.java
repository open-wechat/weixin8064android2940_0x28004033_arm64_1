package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class pd6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f407302d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f407303e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f407304f = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof pd6)) {
            return false;
        }
        pd6 pd6Var = (pd6) fVar;
        return oy0.f.a(this.f407302d, pd6Var.f407302d) && oy0.f.a(this.f407303e, pd6Var.f407303e) && oy0.f.a(this.f407304f, pd6Var.f407304f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f407304f;
        LinkedList linkedList2 = this.f407303e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f407302d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.g(2, 8, linkedList2);
            aVar.g(3, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f407302d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.g(2, 8, linkedList2) + gl5.a.g(3, 8, linkedList);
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
        pd6 pd6Var = (pd6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            pd6Var.f407302d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                kd6 kd6Var = new kd6();
                if (bArr2 != null && bArr2.length > 0) {
                    kd6Var.parseFrom(bArr2);
                }
                pd6Var.f407303e.add(kd6Var);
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
            md6 md6Var = new md6();
            if (bArr3 != null && bArr3.length > 0) {
                md6Var.parseFrom(bArr3);
            }
            pd6Var.f407304f.add(md6Var);
        }
        return 0;
    }
}
