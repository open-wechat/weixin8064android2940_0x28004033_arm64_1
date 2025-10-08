package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class pa3 extends com.tencent.mm.protobuf.f implements vt5 {

    /* renamed from: d, reason: collision with root package name */
    public int f407225d;

    /* renamed from: e, reason: collision with root package name */
    public go4 f407226e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof pa3)) {
            return false;
        }
        pa3 pa3Var = (pa3) fVar;
        return oy0.f.a(Integer.valueOf(this.f407225d), Integer.valueOf(pa3Var.f407225d)) && oy0.f.a(this.f407226e, pa3Var.f407226e);
    }

    @Override // wq4.vt5
    public final int getRet() {
        return this.f407225d;
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f407225d);
            go4 go4Var = this.f407226e;
            if (go4Var != null) {
                aVar.i(2, go4Var.computeSize());
                this.f407226e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f407225d) + 0;
            go4 go4Var2 = this.f407226e;
            return go4Var2 != null ? iE + gl5.a.i(2, go4Var2.computeSize()) : iE;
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
        pa3 pa3Var = (pa3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            pa3Var.f407225d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            go4 go4Var3 = new go4();
            if (bArr != null && bArr.length > 0) {
                go4Var3.parseFrom(bArr);
            }
            pa3Var.f407226e = go4Var3;
        }
        return 0;
    }
}
