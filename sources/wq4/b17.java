package wq4;

/* loaded from: classes4.dex */
public class b17 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f395251d;

    /* renamed from: e, reason: collision with root package name */
    public int f395252e;

    /* renamed from: f, reason: collision with root package name */
    public int f395253f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof b17)) {
            return false;
        }
        b17 b17Var = (b17) fVar;
        return oy0.f.a(Integer.valueOf(this.f395251d), Integer.valueOf(b17Var.f395251d)) && oy0.f.a(Integer.valueOf(this.f395252e), Integer.valueOf(b17Var.f395252e)) && oy0.f.a(Integer.valueOf(this.f395253f), Integer.valueOf(b17Var.f395253f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f395251d);
            aVar.e(2, this.f395252e);
            aVar.e(3, this.f395253f);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f395251d) + 0 + gl5.a.e(2, this.f395252e) + gl5.a.e(3, this.f395253f);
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
        b17 b17Var = (b17) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            b17Var.f395251d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            b17Var.f395252e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        b17Var.f395253f = aVar3.g(iIntValue);
        return 0;
    }
}
