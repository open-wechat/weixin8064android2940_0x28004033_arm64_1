package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class eu5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f398518d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f398519e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f398520f = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof eu5)) {
            return false;
        }
        eu5 eu5Var = (eu5) fVar;
        return oy0.f.a(this.f398518d, eu5Var.f398518d) && oy0.f.a(this.f398519e, eu5Var.f398519e) && oy0.f.a(this.f398520f, eu5Var.f398520f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f398520f;
        LinkedList linkedList2 = this.f398519e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f398518d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.g(2, 8, linkedList2);
            aVar.g(3, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f398518d;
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
        eu5 eu5Var = (eu5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            eu5Var.f398518d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                pb0 pb0Var = new pb0();
                if (bArr2 != null && bArr2.length > 0) {
                    pb0Var.parseFrom(bArr2);
                }
                eu5Var.f398519e.add(pb0Var);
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
            pb0 pb0Var2 = new pb0();
            if (bArr3 != null && bArr3.length > 0) {
                pb0Var2.parseFrom(bArr3);
            }
            eu5Var.f398520f.add(pb0Var2);
        }
        return 0;
    }
}
