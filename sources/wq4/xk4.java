package wq4;

/* loaded from: classes8.dex */
public class xk4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f414426d;

    /* renamed from: e, reason: collision with root package name */
    public String f414427e;

    /* renamed from: f, reason: collision with root package name */
    public long f414428f;

    /* renamed from: q2, reason: collision with root package name */
    public String f414429q2;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xk4)) {
            return false;
        }
        xk4 xk4Var = (xk4) fVar;
        return oy0.f.a(Integer.valueOf(this.f414426d), Integer.valueOf(xk4Var.f414426d)) && oy0.f.a(this.f414427e, xk4Var.f414427e) && oy0.f.a(Long.valueOf(this.f414428f), Long.valueOf(xk4Var.f414428f)) && oy0.f.a(this.f414429q2, xk4Var.f414429q2);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f414426d);
            String str = this.f414427e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.h(3, this.f414428f);
            String str2 = this.f414429q2;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f414426d) + 0;
            String str3 = this.f414427e;
            if (str3 != null) {
                iE += gl5.a.j(2, str3);
            }
            int iH = iE + gl5.a.h(3, this.f414428f);
            String str4 = this.f414429q2;
            return str4 != null ? iH + gl5.a.j(4, str4) : iH;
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
        xk4 xk4Var = (xk4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            xk4Var.f414426d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            xk4Var.f414427e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            xk4Var.f414428f = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        xk4Var.f414429q2 = aVar3.k(iIntValue);
        return 0;
    }
}
