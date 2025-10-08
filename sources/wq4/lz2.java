package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class lz2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f404521d;

    /* renamed from: e */
    public final LinkedList f404522e = new LinkedList();

    /* renamed from: f */
    public LinkedList f404523f = new LinkedList();

    /* renamed from: g */
    public int f404524g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof lz2)) {
            return false;
        }
        lz2 lz2Var = (lz2) fVar;
        return oy0.f.a(this.f404521d, lz2Var.f404521d) && oy0.f.a(this.f404522e, lz2Var.f404522e) && oy0.f.a(this.f404523f, lz2Var.f404523f) && oy0.f.a(Integer.valueOf(this.f404524g), Integer.valueOf(lz2Var.f404524g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f404522e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f404521d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.g(2, 1, linkedList);
            aVar.g(3, 8, this.f404523f);
            aVar.e(4, this.f404524g);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f404521d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.g(2, 1, linkedList) + gl5.a.g(3, 8, this.f404523f) + gl5.a.e(4, this.f404524g);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
            this.f404523f.clear();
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
        lz2 lz2Var = (lz2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            lz2Var.f404521d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            lz2Var.f404522e.add(aVar3.k(iIntValue));
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue != 4) {
                return -1;
            }
            lz2Var.f404524g = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            mz2 mz2Var = new mz2();
            if (bArr2 != null && bArr2.length > 0) {
                mz2Var.parseFrom(bArr2);
            }
            lz2Var.f404523f.add(mz2Var);
        }
        return 0;
    }
}
