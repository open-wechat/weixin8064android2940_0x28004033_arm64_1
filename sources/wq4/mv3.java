package wq4;

/* loaded from: classes8.dex */
public class mv3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public double f405197d;

    /* renamed from: e, reason: collision with root package name */
    public double f405198e;

    /* renamed from: f, reason: collision with root package name */
    public String f405199f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof mv3)) {
            return false;
        }
        mv3 mv3Var = (mv3) fVar;
        return oy0.f.a(Double.valueOf(this.f405197d), Double.valueOf(mv3Var.f405197d)) && oy0.f.a(Double.valueOf(this.f405198e), Double.valueOf(mv3Var.f405198e)) && oy0.f.a(this.f405199f, mv3Var.f405199f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.c(1, this.f405197d);
            aVar.c(2, this.f405198e);
            String str = this.f405199f;
            if (str != null) {
                aVar.j(3, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iC = gl5.a.c(1, this.f405197d) + 0 + gl5.a.c(2, this.f405198e);
            String str2 = this.f405199f;
            return str2 != null ? iC + gl5.a.j(3, str2) : iC;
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
        mv3 mv3Var = (mv3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            mv3Var.f405197d = aVar3.e(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            mv3Var.f405198e = aVar3.e(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        mv3Var.f405199f = aVar3.k(iIntValue);
        return 0;
    }
}
