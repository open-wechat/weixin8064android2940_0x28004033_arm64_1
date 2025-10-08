package vv2;

/* loaded from: classes7.dex */
public class q5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f386704d;

    /* renamed from: e, reason: collision with root package name */
    public int f386705e;

    /* renamed from: f, reason: collision with root package name */
    public String f386706f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof q5)) {
            return false;
        }
        q5 q5Var = (q5) fVar;
        return oy0.f.a(Integer.valueOf(this.f386704d), Integer.valueOf(q5Var.f386704d)) && oy0.f.a(Integer.valueOf(this.f386705e), Integer.valueOf(q5Var.f386705e)) && oy0.f.a(this.f386706f, q5Var.f386706f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f386704d);
            aVar.e(2, this.f386705e);
            String str = this.f386706f;
            if (str != null) {
                aVar.j(3, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f386704d) + 0 + gl5.a.e(2, this.f386705e);
            String str2 = this.f386706f;
            return str2 != null ? iE + gl5.a.j(3, str2) : iE;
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
        q5 q5Var = (q5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            q5Var.f386704d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            q5Var.f386705e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        q5Var.f386706f = aVar3.k(iIntValue);
        return 0;
    }
}
