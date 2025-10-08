package wq4;

/* loaded from: classes12.dex */
public class tj extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f410798d;

    /* renamed from: e, reason: collision with root package name */
    public int f410799e;

    /* renamed from: f, reason: collision with root package name */
    public int f410800f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f410801g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f410802h;

    /* renamed from: i, reason: collision with root package name */
    public int f410803i;

    /* renamed from: m, reason: collision with root package name */
    public int f410804m;

    /* renamed from: n, reason: collision with root package name */
    public int f410805n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof tj)) {
            return false;
        }
        tj tjVar = (tj) fVar;
        return oy0.f.a(Boolean.valueOf(this.f410798d), Boolean.valueOf(tjVar.f410798d)) && oy0.f.a(Integer.valueOf(this.f410799e), Integer.valueOf(tjVar.f410799e)) && oy0.f.a(Integer.valueOf(this.f410800f), Integer.valueOf(tjVar.f410800f)) && oy0.f.a(Boolean.valueOf(this.f410801g), Boolean.valueOf(tjVar.f410801g)) && oy0.f.a(Boolean.valueOf(this.f410802h), Boolean.valueOf(tjVar.f410802h)) && oy0.f.a(Integer.valueOf(this.f410803i), Integer.valueOf(tjVar.f410803i)) && oy0.f.a(Integer.valueOf(this.f410804m), Integer.valueOf(tjVar.f410804m)) && oy0.f.a(Integer.valueOf(this.f410805n), Integer.valueOf(tjVar.f410805n));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.a(1, this.f410798d);
            aVar.e(2, this.f410799e);
            aVar.e(3, this.f410800f);
            aVar.a(4, this.f410801g);
            aVar.a(5, this.f410802h);
            aVar.e(6, this.f410803i);
            aVar.e(7, this.f410804m);
            aVar.e(8, this.f410805n);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.a(1, this.f410798d) + 0 + gl5.a.e(2, this.f410799e) + gl5.a.e(3, this.f410800f) + gl5.a.a(4, this.f410801g) + gl5.a.a(5, this.f410802h) + gl5.a.e(6, this.f410803i) + gl5.a.e(7, this.f410804m) + gl5.a.e(8, this.f410805n);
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
        tj tjVar = (tj) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                tjVar.f410798d = aVar3.c(iIntValue);
                return 0;
            case 2:
                tjVar.f410799e = aVar3.g(iIntValue);
                return 0;
            case 3:
                tjVar.f410800f = aVar3.g(iIntValue);
                return 0;
            case 4:
                tjVar.f410801g = aVar3.c(iIntValue);
                return 0;
            case 5:
                tjVar.f410802h = aVar3.c(iIntValue);
                return 0;
            case 6:
                tjVar.f410803i = aVar3.g(iIntValue);
                return 0;
            case 7:
                tjVar.f410804m = aVar3.g(iIntValue);
                return 0;
            case 8:
                tjVar.f410805n = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
