package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class yr6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public xq6 f415444d;

    /* renamed from: e, reason: collision with root package name */
    public int f415445e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof yr6)) {
            return false;
        }
        yr6 yr6Var = (yr6) fVar;
        return oy0.f.a(this.f415444d, yr6Var.f415444d) && oy0.f.a(Integer.valueOf(this.f415445e), Integer.valueOf(yr6Var.f415445e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            xq6 xq6Var = this.f415444d;
            if (xq6Var != null) {
                aVar.i(1, xq6Var.computeSize());
                this.f415444d.writeFields(aVar);
            }
            aVar.e(2, this.f415445e);
            return 0;
        }
        if (i16 == 1) {
            xq6 xq6Var2 = this.f415444d;
            return (xq6Var2 != null ? 0 + gl5.a.i(1, xq6Var2.computeSize()) : 0) + gl5.a.e(2, this.f415445e);
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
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
        yr6 yr6Var = (yr6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                return -1;
            }
            yr6Var.f415445e = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            xq6 xq6Var3 = new xq6();
            if (bArr != null && bArr.length > 0) {
                xq6Var3.parseFrom(bArr);
            }
            yr6Var.f415444d = xq6Var3;
        }
        return 0;
    }
}
