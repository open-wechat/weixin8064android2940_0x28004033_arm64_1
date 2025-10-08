package wq4;

/* loaded from: classes7.dex */
public class nf4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public long f405629d;

    /* renamed from: e */
    public String f405630e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof nf4)) {
            return false;
        }
        nf4 nf4Var = (nf4) fVar;
        return oy0.f.a(Long.valueOf(this.f405629d), Long.valueOf(nf4Var.f405629d)) && oy0.f.a(this.f405630e, nf4Var.f405630e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f405629d);
            String str = this.f405630e;
            if (str != null) {
                aVar.j(2, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f405629d) + 0;
            String str2 = this.f405630e;
            return str2 != null ? iH + gl5.a.j(2, str2) : iH;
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
        nf4 nf4Var = (nf4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            nf4Var.f405629d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        nf4Var.f405630e = aVar3.k(iIntValue);
        return 0;
    }
}
