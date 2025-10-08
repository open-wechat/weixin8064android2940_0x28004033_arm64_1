package wq4;

/* loaded from: classes8.dex */
public class fr3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f399330d;

    /* renamed from: e */
    public String f399331e;

    /* renamed from: f */
    public int f399332f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fr3)) {
            return false;
        }
        fr3 fr3Var = (fr3) fVar;
        return oy0.f.a(Integer.valueOf(this.f399330d), Integer.valueOf(fr3Var.f399330d)) && oy0.f.a(this.f399331e, fr3Var.f399331e) && oy0.f.a(Integer.valueOf(this.f399332f), Integer.valueOf(fr3Var.f399332f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f399330d);
            String str = this.f399331e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f399332f);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f399330d) + 0;
            String str2 = this.f399331e;
            if (str2 != null) {
                iE += gl5.a.j(2, str2);
            }
            return iE + gl5.a.e(3, this.f399332f);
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
        fr3 fr3Var = (fr3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            fr3Var.f399330d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            fr3Var.f399331e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        fr3Var.f399332f = aVar3.g(iIntValue);
        return 0;
    }
}
