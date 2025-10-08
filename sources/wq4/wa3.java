package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class wa3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f413236d;

    /* renamed from: e, reason: collision with root package name */
    public w0 f413237e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wa3)) {
            return false;
        }
        wa3 wa3Var = (wa3) fVar;
        return oy0.f.a(Integer.valueOf(this.f413236d), Integer.valueOf(wa3Var.f413236d)) && oy0.f.a(this.f413237e, wa3Var.f413237e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f413236d);
            w0 w0Var = this.f413237e;
            if (w0Var != null) {
                aVar.i(2, w0Var.computeSize());
                this.f413237e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f413236d) + 0;
            w0 w0Var2 = this.f413237e;
            return w0Var2 != null ? iE + gl5.a.i(2, w0Var2.computeSize()) : iE;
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
        wa3 wa3Var = (wa3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            wa3Var.f413236d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            w0 w0Var3 = new w0();
            if (bArr != null && bArr.length > 0) {
                w0Var3.parseFrom(bArr);
            }
            wa3Var.f413237e = w0Var3;
        }
        return 0;
    }
}
