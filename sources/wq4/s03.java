package wq4;

/* loaded from: classes4.dex */
public class s03 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f409486d;

    /* renamed from: e, reason: collision with root package name */
    public int f409487e;

    /* renamed from: f, reason: collision with root package name */
    public int f409488f;

    /* renamed from: g, reason: collision with root package name */
    public int f409489g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof s03)) {
            return false;
        }
        s03 s03Var = (s03) fVar;
        return oy0.f.a(this.f409486d, s03Var.f409486d) && oy0.f.a(Integer.valueOf(this.f409487e), Integer.valueOf(s03Var.f409487e)) && oy0.f.a(Integer.valueOf(this.f409488f), Integer.valueOf(s03Var.f409488f)) && oy0.f.a(Integer.valueOf(this.f409489g), Integer.valueOf(s03Var.f409489g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f409486d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f409487e);
            aVar.e(3, this.f409488f);
            aVar.e(4, this.f409489g);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f409486d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.e(2, this.f409487e) + gl5.a.e(3, this.f409488f) + gl5.a.e(4, this.f409489g);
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
        s03 s03Var = (s03) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            s03Var.f409486d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            s03Var.f409487e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            s03Var.f409488f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        s03Var.f409489g = aVar3.g(iIntValue);
        return 0;
    }
}
