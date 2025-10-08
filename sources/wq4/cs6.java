package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class cs6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public xq6 f396751d;

    /* renamed from: e, reason: collision with root package name */
    public String f396752e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof cs6)) {
            return false;
        }
        cs6 cs6Var = (cs6) fVar;
        return oy0.f.a(this.f396751d, cs6Var.f396751d) && oy0.f.a(this.f396752e, cs6Var.f396752e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            xq6 xq6Var = this.f396751d;
            if (xq6Var != null) {
                aVar.i(1, xq6Var.computeSize());
                this.f396751d.writeFields(aVar);
            }
            String str = this.f396752e;
            if (str != null) {
                aVar.j(2, str);
            }
            return 0;
        }
        if (i16 == 1) {
            xq6 xq6Var2 = this.f396751d;
            int i17 = xq6Var2 != null ? 0 + gl5.a.i(1, xq6Var2.computeSize()) : 0;
            String str2 = this.f396752e;
            return str2 != null ? i17 + gl5.a.j(2, str2) : i17;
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
        cs6 cs6Var = (cs6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                return -1;
            }
            cs6Var.f396752e = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i18 = 0; i18 < size; i18++) {
            byte[] bArr = (byte[]) linkedListJ.get(i18);
            xq6 xq6Var3 = new xq6();
            if (bArr != null && bArr.length > 0) {
                xq6Var3.parseFrom(bArr);
            }
            cs6Var.f396751d = xq6Var3;
        }
        return 0;
    }
}
