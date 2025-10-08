package qg1;

/* loaded from: classes13.dex */
public class b0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f336720d;

    /* renamed from: e, reason: collision with root package name */
    public int f336721e;

    /* renamed from: f, reason: collision with root package name */
    public int f336722f;

    /* renamed from: g, reason: collision with root package name */
    public int f336723g;

    /* renamed from: h, reason: collision with root package name */
    public int f336724h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) fVar;
        return oy0.f.a(this.f336720d, b0Var.f336720d) && oy0.f.a(Integer.valueOf(this.f336721e), Integer.valueOf(b0Var.f336721e)) && oy0.f.a(Integer.valueOf(this.f336722f), Integer.valueOf(b0Var.f336722f)) && oy0.f.a(Integer.valueOf(this.f336723g), Integer.valueOf(b0Var.f336723g)) && oy0.f.a(Integer.valueOf(this.f336724h), Integer.valueOf(b0Var.f336724h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f336720d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f336721e);
            aVar.e(3, this.f336722f);
            aVar.e(4, this.f336723g);
            aVar.e(5, this.f336724h);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f336720d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.e(2, this.f336721e) + gl5.a.e(3, this.f336722f) + gl5.a.e(4, this.f336723g) + gl5.a.e(5, this.f336724h);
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
        b0 b0Var = (b0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            b0Var.f336720d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            b0Var.f336721e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            b0Var.f336722f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            b0Var.f336723g = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        b0Var.f336724h = aVar3.g(iIntValue);
        return 0;
    }
}
