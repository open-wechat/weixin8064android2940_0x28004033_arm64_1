package vv2;

/* loaded from: classes7.dex */
public class n extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f386626d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f386627e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f386628f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f386629g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f386630h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f386631i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f386632m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f386633n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof n)) {
            return false;
        }
        n nVar = (n) fVar;
        return oy0.f.a(Boolean.valueOf(this.f386626d), Boolean.valueOf(nVar.f386626d)) && oy0.f.a(Boolean.valueOf(this.f386627e), Boolean.valueOf(nVar.f386627e)) && oy0.f.a(Boolean.valueOf(this.f386628f), Boolean.valueOf(nVar.f386628f)) && oy0.f.a(Boolean.valueOf(this.f386629g), Boolean.valueOf(nVar.f386629g)) && oy0.f.a(Boolean.valueOf(this.f386630h), Boolean.valueOf(nVar.f386630h)) && oy0.f.a(Boolean.valueOf(this.f386631i), Boolean.valueOf(nVar.f386631i)) && oy0.f.a(Boolean.valueOf(this.f386632m), Boolean.valueOf(nVar.f386632m)) && oy0.f.a(Boolean.valueOf(this.f386633n), Boolean.valueOf(nVar.f386633n));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.a(1, this.f386626d);
            aVar.a(2, this.f386627e);
            aVar.a(3, this.f386628f);
            aVar.a(4, this.f386629g);
            aVar.a(5, this.f386630h);
            aVar.a(6, this.f386631i);
            aVar.a(7, this.f386632m);
            aVar.a(8, this.f386633n);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.a(1, this.f386626d) + 0 + gl5.a.a(2, this.f386627e) + gl5.a.a(3, this.f386628f) + gl5.a.a(4, this.f386629g) + gl5.a.a(5, this.f386630h) + gl5.a.a(6, this.f386631i) + gl5.a.a(7, this.f386632m) + gl5.a.a(8, this.f386633n);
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
        n nVar = (n) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                nVar.f386626d = aVar3.c(iIntValue);
                return 0;
            case 2:
                nVar.f386627e = aVar3.c(iIntValue);
                return 0;
            case 3:
                nVar.f386628f = aVar3.c(iIntValue);
                return 0;
            case 4:
                nVar.f386629g = aVar3.c(iIntValue);
                return 0;
            case 5:
                nVar.f386630h = aVar3.c(iIntValue);
                return 0;
            case 6:
                nVar.f386631i = aVar3.c(iIntValue);
                return 0;
            case 7:
                nVar.f386632m = aVar3.c(iIntValue);
                return 0;
            case 8:
                nVar.f386633n = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
