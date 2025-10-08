package wq4;

/* loaded from: classes4.dex */
public class o0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f406164d;

    /* renamed from: e, reason: collision with root package name */
    public int f406165e;

    /* renamed from: f, reason: collision with root package name */
    public int f406166f;

    /* renamed from: g, reason: collision with root package name */
    public int f406167g;

    /* renamed from: h, reason: collision with root package name */
    public int f406168h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof o0)) {
            return false;
        }
        o0 o0Var = (o0) fVar;
        return oy0.f.a(this.f406164d, o0Var.f406164d) && oy0.f.a(Integer.valueOf(this.f406165e), Integer.valueOf(o0Var.f406165e)) && oy0.f.a(Integer.valueOf(this.f406166f), Integer.valueOf(o0Var.f406166f)) && oy0.f.a(Integer.valueOf(this.f406167g), Integer.valueOf(o0Var.f406167g)) && oy0.f.a(Integer.valueOf(this.f406168h), Integer.valueOf(o0Var.f406168h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f406164d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f406165e);
            aVar.e(3, this.f406166f);
            aVar.e(4, this.f406167g);
            aVar.e(5, this.f406168h);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f406164d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.e(2, this.f406165e) + gl5.a.e(3, this.f406166f) + gl5.a.e(4, this.f406167g) + gl5.a.e(5, this.f406168h);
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
        o0 o0Var = (o0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            o0Var.f406164d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            o0Var.f406165e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            o0Var.f406166f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            o0Var.f406167g = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        o0Var.f406168h = aVar3.g(iIntValue);
        return 0;
    }
}
