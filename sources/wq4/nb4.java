package wq4;

import java.util.LinkedList;

/* loaded from: classes3.dex */
public class nb4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f405558d;

    /* renamed from: e, reason: collision with root package name */
    public int f405559e;

    /* renamed from: f, reason: collision with root package name */
    public jo1 f405560f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof nb4)) {
            return false;
        }
        nb4 nb4Var = (nb4) fVar;
        return oy0.f.a(this.f405558d, nb4Var.f405558d) && oy0.f.a(Integer.valueOf(this.f405559e), Integer.valueOf(nb4Var.f405559e)) && oy0.f.a(this.f405560f, nb4Var.f405560f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f405558d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f405559e);
            jo1 jo1Var = this.f405560f;
            if (jo1Var != null) {
                aVar.i(3, jo1Var.computeSize());
                this.f405560f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f405558d;
            int iJ = (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.e(2, this.f405559e);
            jo1 jo1Var2 = this.f405560f;
            return jo1Var2 != null ? iJ + gl5.a.i(3, jo1Var2.computeSize()) : iJ;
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
        nb4 nb4Var = (nb4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            nb4Var.f405558d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            nb4Var.f405559e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            jo1 jo1Var3 = new jo1();
            if (bArr != null && bArr.length > 0) {
                jo1Var3.parseFrom(bArr);
            }
            nb4Var.f405560f = jo1Var3;
        }
        return 0;
    }
}
