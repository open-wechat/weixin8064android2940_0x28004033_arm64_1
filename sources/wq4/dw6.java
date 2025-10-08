package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class dw6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f397711d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f397712e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public boolean f397713f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof dw6)) {
            return false;
        }
        dw6 dw6Var = (dw6) fVar;
        return oy0.f.a(Boolean.valueOf(this.f397711d), Boolean.valueOf(dw6Var.f397711d)) && oy0.f.a(this.f397712e, dw6Var.f397712e) && oy0.f.a(Boolean.valueOf(this.f397713f), Boolean.valueOf(dw6Var.f397713f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f397712e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.a(1, this.f397711d);
            aVar.g(2, 8, linkedList);
            aVar.a(3, this.f397713f);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.a(1, this.f397711d) + 0 + gl5.a.g(2, 8, linkedList) + gl5.a.a(3, this.f397713f);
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
        dw6 dw6Var = (dw6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            dw6Var.f397711d = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 3) {
                return -1;
            }
            dw6Var.f397713f = aVar3.c(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            bw6 bw6Var = new bw6();
            if (bArr2 != null && bArr2.length > 0) {
                bw6Var.parseFrom(bArr2);
            }
            dw6Var.f397712e.add(bw6Var);
        }
        return 0;
    }
}
