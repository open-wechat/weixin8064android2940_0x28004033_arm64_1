package wq4;

/* loaded from: classes8.dex */
public class j17 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f402035d;

    /* renamed from: e */
    public int f402036e;

    /* renamed from: f */
    public int f402037f;

    /* renamed from: g */
    public long f402038g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof j17)) {
            return false;
        }
        j17 j17Var = (j17) fVar;
        return oy0.f.a(this.f402035d, j17Var.f402035d) && oy0.f.a(Integer.valueOf(this.f402036e), Integer.valueOf(j17Var.f402036e)) && oy0.f.a(Integer.valueOf(this.f402037f), Integer.valueOf(j17Var.f402037f)) && oy0.f.a(Long.valueOf(this.f402038g), Long.valueOf(j17Var.f402038g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f402035d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f402036e);
            aVar.e(3, this.f402037f);
            aVar.h(4, this.f402038g);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f402035d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.e(2, this.f402036e) + gl5.a.e(3, this.f402037f) + gl5.a.h(4, this.f402038g);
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
        j17 j17Var = (j17) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            j17Var.f402035d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            j17Var.f402036e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            j17Var.f402037f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        j17Var.f402038g = aVar3.i(iIntValue);
        return 0;
    }
}
