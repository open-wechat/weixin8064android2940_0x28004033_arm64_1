package wq4;

/* loaded from: classes9.dex */
public class s46 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f409604d;

    /* renamed from: e, reason: collision with root package name */
    public int f409605e;

    /* renamed from: f, reason: collision with root package name */
    public int f409606f;

    /* renamed from: g, reason: collision with root package name */
    public int f409607g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof s46)) {
            return false;
        }
        s46 s46Var = (s46) fVar;
        return oy0.f.a(this.f409604d, s46Var.f409604d) && oy0.f.a(Integer.valueOf(this.f409605e), Integer.valueOf(s46Var.f409605e)) && oy0.f.a(Integer.valueOf(this.f409606f), Integer.valueOf(s46Var.f409606f)) && oy0.f.a(Integer.valueOf(this.f409607g), Integer.valueOf(s46Var.f409607g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f409604d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f409605e);
            aVar.e(3, this.f409606f);
            aVar.e(4, this.f409607g);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f409604d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.e(2, this.f409605e) + gl5.a.e(3, this.f409606f) + gl5.a.e(4, this.f409607g);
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
        s46 s46Var = (s46) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            s46Var.f409604d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            s46Var.f409605e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            s46Var.f409606f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        s46Var.f409607g = aVar3.g(iIntValue);
        return 0;
    }
}
