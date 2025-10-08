package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class my4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f405256d;

    /* renamed from: e, reason: collision with root package name */
    public int f405257e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f405258f = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof my4)) {
            return false;
        }
        my4 my4Var = (my4) fVar;
        return oy0.f.a(Integer.valueOf(this.f405256d), Integer.valueOf(my4Var.f405256d)) && oy0.f.a(Integer.valueOf(this.f405257e), Integer.valueOf(my4Var.f405257e)) && oy0.f.a(this.f405258f, my4Var.f405258f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f405258f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f405256d);
            aVar.e(2, this.f405257e);
            aVar.g(3, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f405256d) + 0 + gl5.a.e(2, this.f405257e) + gl5.a.g(3, 8, linkedList);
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
        my4 my4Var = (my4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            my4Var.f405256d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            my4Var.f405257e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            s46 s46Var = new s46();
            if (bArr2 != null && bArr2.length > 0) {
                s46Var.parseFrom(bArr2);
            }
            my4Var.f405258f.add(s46Var);
        }
        return 0;
    }
}
