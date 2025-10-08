package wq4;

/* loaded from: classes8.dex */
public class lp3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f404298d;

    /* renamed from: e, reason: collision with root package name */
    public long f404299e;

    /* renamed from: f, reason: collision with root package name */
    public int f404300f;

    /* renamed from: g, reason: collision with root package name */
    public int f404301g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof lp3)) {
            return false;
        }
        lp3 lp3Var = (lp3) fVar;
        return oy0.f.a(Integer.valueOf(this.f404298d), Integer.valueOf(lp3Var.f404298d)) && oy0.f.a(Long.valueOf(this.f404299e), Long.valueOf(lp3Var.f404299e)) && oy0.f.a(Integer.valueOf(this.f404300f), Integer.valueOf(lp3Var.f404300f)) && oy0.f.a(Integer.valueOf(this.f404301g), Integer.valueOf(lp3Var.f404301g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f404298d);
            aVar.h(2, this.f404299e);
            aVar.e(3, this.f404300f);
            aVar.e(4, this.f404301g);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f404298d) + 0 + gl5.a.h(2, this.f404299e) + gl5.a.e(3, this.f404300f) + gl5.a.e(4, this.f404301g);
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
        lp3 lp3Var = (lp3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            lp3Var.f404298d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            lp3Var.f404299e = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            lp3Var.f404300f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        lp3Var.f404301g = aVar3.g(iIntValue);
        return 0;
    }
}
