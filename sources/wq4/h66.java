package wq4;

/* loaded from: classes4.dex */
public class h66 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f400584d;

    /* renamed from: e, reason: collision with root package name */
    public String f400585e;

    /* renamed from: f, reason: collision with root package name */
    public int f400586f;

    /* renamed from: g, reason: collision with root package name */
    public int f400587g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof h66)) {
            return false;
        }
        h66 h66Var = (h66) fVar;
        return oy0.f.a(this.f400584d, h66Var.f400584d) && oy0.f.a(this.f400585e, h66Var.f400585e) && oy0.f.a(Integer.valueOf(this.f400586f), Integer.valueOf(h66Var.f400586f)) && oy0.f.a(Integer.valueOf(this.f400587g), Integer.valueOf(h66Var.f400587g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f400584d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f400585e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f400586f);
            aVar.e(4, this.f400587g);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f400584d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f400585e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            return iJ + gl5.a.e(3, this.f400586f) + gl5.a.e(4, this.f400587g);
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
        h66 h66Var = (h66) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            h66Var.f400584d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            h66Var.f400585e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            h66Var.f400586f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        h66Var.f400587g = aVar3.g(iIntValue);
        return 0;
    }
}
