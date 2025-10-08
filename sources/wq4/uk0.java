package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class uk0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public qi4 f411695d;

    /* renamed from: e, reason: collision with root package name */
    public int f411696e;

    /* renamed from: f, reason: collision with root package name */
    public int f411697f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof uk0)) {
            return false;
        }
        uk0 uk0Var = (uk0) fVar;
        return oy0.f.a(this.f411695d, uk0Var.f411695d) && oy0.f.a(Integer.valueOf(this.f411696e), Integer.valueOf(uk0Var.f411696e)) && oy0.f.a(Integer.valueOf(this.f411697f), Integer.valueOf(uk0Var.f411697f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            qi4 qi4Var = this.f411695d;
            if (qi4Var != null) {
                aVar.i(1, qi4Var.computeSize());
                this.f411695d.writeFields(aVar);
            }
            aVar.e(2, this.f411696e);
            aVar.e(3, this.f411697f);
            return 0;
        }
        if (i16 == 1) {
            qi4 qi4Var2 = this.f411695d;
            return (qi4Var2 != null ? 0 + gl5.a.i(1, qi4Var2.computeSize()) : 0) + gl5.a.e(2, this.f411696e) + gl5.a.e(3, this.f411697f);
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
        uk0 uk0Var = (uk0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                uk0Var.f411696e = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 3) {
                return -1;
            }
            uk0Var.f411697f = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            qi4 qi4Var3 = new qi4();
            if (bArr != null && bArr.length > 0) {
                qi4Var3.parseFrom(bArr);
            }
            uk0Var.f411695d = qi4Var3;
        }
        return 0;
    }
}
