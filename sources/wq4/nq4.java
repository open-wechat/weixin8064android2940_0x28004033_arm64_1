package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class nq4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f405926d;

    /* renamed from: e, reason: collision with root package name */
    public oq4 f405927e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof nq4)) {
            return false;
        }
        nq4 nq4Var = (nq4) fVar;
        return oy0.f.a(Integer.valueOf(this.f405926d), Integer.valueOf(nq4Var.f405926d)) && oy0.f.a(this.f405927e, nq4Var.f405927e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f405926d);
            oq4 oq4Var = this.f405927e;
            if (oq4Var != null) {
                aVar.i(2, oq4Var.computeSize());
                this.f405927e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f405926d) + 0;
            oq4 oq4Var2 = this.f405927e;
            return oq4Var2 != null ? iE + gl5.a.i(2, oq4Var2.computeSize()) : iE;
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
        nq4 nq4Var = (nq4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            nq4Var.f405926d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            oq4 oq4Var3 = new oq4();
            if (bArr != null && bArr.length > 0) {
                oq4Var3.parseFrom(bArr);
            }
            nq4Var.f405927e = oq4Var3;
        }
        return 0;
    }
}
