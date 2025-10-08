package wq4;

/* loaded from: classes7.dex */
public class at6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f395100d;

    /* renamed from: e, reason: collision with root package name */
    public String f395101e;

    /* renamed from: f, reason: collision with root package name */
    public String f395102f;

    /* renamed from: g, reason: collision with root package name */
    public String f395103g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof at6)) {
            return false;
        }
        at6 at6Var = (at6) fVar;
        return oy0.f.a(Integer.valueOf(this.f395100d), Integer.valueOf(at6Var.f395100d)) && oy0.f.a(this.f395101e, at6Var.f395101e) && oy0.f.a(this.f395102f, at6Var.f395102f) && oy0.f.a(this.f395103g, at6Var.f395103g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f395100d);
            String str = this.f395101e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f395102f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f395103g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f395100d) + 0;
            String str4 = this.f395101e;
            if (str4 != null) {
                iE += gl5.a.j(2, str4);
            }
            String str5 = this.f395102f;
            if (str5 != null) {
                iE += gl5.a.j(3, str5);
            }
            String str6 = this.f395103g;
            return str6 != null ? iE + gl5.a.j(4, str6) : iE;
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
        at6 at6Var = (at6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            at6Var.f395100d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            at6Var.f395101e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            at6Var.f395102f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        at6Var.f395103g = aVar3.k(iIntValue);
        return 0;
    }
}
