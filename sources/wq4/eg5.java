package wq4;

/* loaded from: classes2.dex */
public class eg5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f398190d;

    /* renamed from: e, reason: collision with root package name */
    public int f398191e;

    /* renamed from: f, reason: collision with root package name */
    public int f398192f;

    /* renamed from: g, reason: collision with root package name */
    public int f398193g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof eg5)) {
            return false;
        }
        eg5 eg5Var = (eg5) fVar;
        return oy0.f.a(this.f398190d, eg5Var.f398190d) && oy0.f.a(Integer.valueOf(this.f398191e), Integer.valueOf(eg5Var.f398191e)) && oy0.f.a(Integer.valueOf(this.f398192f), Integer.valueOf(eg5Var.f398192f)) && oy0.f.a(Integer.valueOf(this.f398193g), Integer.valueOf(eg5Var.f398193g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f398190d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f398191e);
            aVar.e(3, this.f398192f);
            aVar.e(4, this.f398193g);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f398190d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.e(2, this.f398191e) + gl5.a.e(3, this.f398192f) + gl5.a.e(4, this.f398193g);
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
        eg5 eg5Var = (eg5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            eg5Var.f398190d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            eg5Var.f398191e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            eg5Var.f398192f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        eg5Var.f398193g = aVar3.g(iIntValue);
        return 0;
    }
}
