package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class r76 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f408834d;

    /* renamed from: e */
    public nh5 f408835e;

    /* renamed from: f */
    public int f408836f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof r76)) {
            return false;
        }
        r76 r76Var = (r76) fVar;
        return oy0.f.a(Integer.valueOf(this.f408834d), Integer.valueOf(r76Var.f408834d)) && oy0.f.a(this.f408835e, r76Var.f408835e) && oy0.f.a(Integer.valueOf(this.f408836f), Integer.valueOf(r76Var.f408836f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f408834d);
            nh5 nh5Var = this.f408835e;
            if (nh5Var != null) {
                aVar.i(2, nh5Var.computeSize());
                this.f408835e.writeFields(aVar);
            }
            aVar.e(3, this.f408836f);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f408834d) + 0;
            nh5 nh5Var2 = this.f408835e;
            if (nh5Var2 != null) {
                iE += gl5.a.i(2, nh5Var2.computeSize());
            }
            return iE + gl5.a.e(3, this.f408836f);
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
        r76 r76Var = (r76) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            r76Var.f408834d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 3) {
                return -1;
            }
            r76Var.f408836f = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            nh5 nh5Var3 = new nh5();
            if (bArr != null && bArr.length > 0) {
                nh5Var3.b(bArr);
            }
            r76Var.f408835e = nh5Var3;
        }
        return 0;
    }
}
