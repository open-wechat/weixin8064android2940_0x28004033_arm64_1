package qg1;

/* loaded from: classes9.dex */
public class i0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f336780d;

    /* renamed from: e, reason: collision with root package name */
    public int f336781e;

    /* renamed from: f, reason: collision with root package name */
    public int f336782f;

    /* renamed from: g, reason: collision with root package name */
    public int f336783g;

    /* renamed from: h, reason: collision with root package name */
    public int f336784h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i0)) {
            return false;
        }
        i0 i0Var = (i0) fVar;
        return oy0.f.a(this.f336780d, i0Var.f336780d) && oy0.f.a(Integer.valueOf(this.f336781e), Integer.valueOf(i0Var.f336781e)) && oy0.f.a(Integer.valueOf(this.f336782f), Integer.valueOf(i0Var.f336782f)) && oy0.f.a(Integer.valueOf(this.f336783g), Integer.valueOf(i0Var.f336783g)) && oy0.f.a(Integer.valueOf(this.f336784h), Integer.valueOf(i0Var.f336784h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f336780d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f336781e);
            aVar.e(3, this.f336782f);
            aVar.e(4, this.f336783g);
            aVar.e(5, this.f336784h);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f336780d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.e(2, this.f336781e) + gl5.a.e(3, this.f336782f) + gl5.a.e(4, this.f336783g) + gl5.a.e(5, this.f336784h);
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
        i0 i0Var = (i0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            i0Var.f336780d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            i0Var.f336781e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            i0Var.f336782f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            i0Var.f336783g = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        i0Var.f336784h = aVar3.g(iIntValue);
        return 0;
    }
}
