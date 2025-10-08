package wq4;

/* loaded from: classes7.dex */
public class p56 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f407131d;

    /* renamed from: e, reason: collision with root package name */
    public int f407132e;

    /* renamed from: f, reason: collision with root package name */
    public String f407133f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof p56)) {
            return false;
        }
        p56 p56Var = (p56) fVar;
        return oy0.f.a(Integer.valueOf(this.f407131d), Integer.valueOf(p56Var.f407131d)) && oy0.f.a(Integer.valueOf(this.f407132e), Integer.valueOf(p56Var.f407132e)) && oy0.f.a(this.f407133f, p56Var.f407133f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(2, this.f407131d);
            aVar.e(3, this.f407132e);
            String str = this.f407133f;
            if (str != null) {
                aVar.j(4, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(2, this.f407131d) + 0 + gl5.a.e(3, this.f407132e);
            String str2 = this.f407133f;
            return str2 != null ? iE + gl5.a.j(4, str2) : iE;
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
        p56 p56Var = (p56) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 2) {
            p56Var.f407131d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            p56Var.f407132e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        p56Var.f407133f = aVar3.k(iIntValue);
        return 0;
    }
}
