package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class e85 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f398031d;

    /* renamed from: e, reason: collision with root package name */
    public ft3 f398032e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f398033f = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e85)) {
            return false;
        }
        e85 e85Var = (e85) fVar;
        return oy0.f.a(Boolean.valueOf(this.f398031d), Boolean.valueOf(e85Var.f398031d)) && oy0.f.a(this.f398032e, e85Var.f398032e) && oy0.f.a(this.f398033f, e85Var.f398033f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f398033f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.a(1, this.f398031d);
            ft3 ft3Var = this.f398032e;
            if (ft3Var != null) {
                aVar.i(2, ft3Var.computeSize());
                this.f398032e.writeFields(aVar);
            }
            aVar.g(3, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            int iA = gl5.a.a(1, this.f398031d) + 0;
            ft3 ft3Var2 = this.f398032e;
            if (ft3Var2 != null) {
                iA += gl5.a.i(2, ft3Var2.computeSize());
            }
            return iA + gl5.a.g(3, 8, linkedList);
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
        e85 e85Var = (e85) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            e85Var.f398031d = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                ft3 ft3Var3 = new ft3();
                if (bArr2 != null && bArr2.length > 0) {
                    ft3Var3.parseFrom(bArr2);
                }
                e85Var.f398032e = ft3Var3;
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
            ft3 ft3Var4 = new ft3();
            if (bArr3 != null && bArr3.length > 0) {
                ft3Var4.parseFrom(bArr3);
            }
            e85Var.f398033f.add(ft3Var4);
        }
        return 0;
    }
}
