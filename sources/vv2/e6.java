package vv2;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class e6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f386374d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f386375e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f386376f = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e6)) {
            return false;
        }
        e6 e6Var = (e6) fVar;
        return oy0.f.a(Boolean.valueOf(this.f386374d), Boolean.valueOf(e6Var.f386374d)) && oy0.f.a(this.f386375e, e6Var.f386375e) && oy0.f.a(this.f386376f, e6Var.f386376f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f386376f;
        LinkedList linkedList2 = this.f386375e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.a(1, this.f386374d);
            aVar.g(3, 8, linkedList2);
            aVar.g(4, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.a(1, this.f386374d) + 0 + gl5.a.g(3, 8, linkedList2) + gl5.a.g(4, 8, linkedList);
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
        e6 e6Var = (e6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            e6Var.f386374d = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                m4 m4Var = new m4();
                if (bArr2 != null && bArr2.length > 0) {
                    m4Var.parseFrom(bArr2);
                }
                e6Var.f386375e.add(m4Var);
            }
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
            m4 m4Var2 = new m4();
            if (bArr3 != null && bArr3.length > 0) {
                m4Var2.parseFrom(bArr3);
            }
            e6Var.f386376f.add(m4Var2);
        }
        return 0;
    }
}
