package o73;

/* loaded from: classes4.dex */
public class b extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f317109d;

    /* renamed from: e, reason: collision with root package name */
    public int f317110e;

    /* renamed from: f, reason: collision with root package name */
    public int f317111f;

    /* renamed from: g, reason: collision with root package name */
    public long f317112g;

    /* renamed from: h, reason: collision with root package name */
    public long f317113h;

    /* renamed from: i, reason: collision with root package name */
    public double f317114i;

    /* renamed from: m, reason: collision with root package name */
    public String f317115m;

    /* renamed from: n, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f317116n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof b)) {
            return false;
        }
        b bVar = (b) fVar;
        return oy0.f.a(Integer.valueOf(this.f317109d), Integer.valueOf(bVar.f317109d)) && oy0.f.a(Integer.valueOf(this.f317110e), Integer.valueOf(bVar.f317110e)) && oy0.f.a(Integer.valueOf(this.f317111f), Integer.valueOf(bVar.f317111f)) && oy0.f.a(Long.valueOf(this.f317112g), Long.valueOf(bVar.f317112g)) && oy0.f.a(Long.valueOf(this.f317113h), Long.valueOf(bVar.f317113h)) && oy0.f.a(Double.valueOf(this.f317114i), Double.valueOf(bVar.f317114i)) && oy0.f.a(this.f317115m, bVar.f317115m) && oy0.f.a(this.f317116n, bVar.f317116n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f317109d);
            aVar.e(2, this.f317110e);
            aVar.e(3, this.f317111f);
            aVar.h(4, this.f317112g);
            aVar.h(5, this.f317113h);
            aVar.c(6, this.f317114i);
            String str = this.f317115m;
            if (str != null) {
                aVar.j(7, str);
            }
            com.tencent.mm.protobuf.g gVar = this.f317116n;
            if (gVar != null) {
                aVar.b(8, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f317109d) + 0 + gl5.a.e(2, this.f317110e) + gl5.a.e(3, this.f317111f) + gl5.a.h(4, this.f317112g) + gl5.a.h(5, this.f317113h) + gl5.a.c(6, this.f317114i);
            String str2 = this.f317115m;
            if (str2 != null) {
                iE += gl5.a.j(7, str2);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f317116n;
            return gVar2 != null ? iE + gl5.a.b(8, gVar2) : iE;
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
        b bVar = (b) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                bVar.f317109d = aVar3.g(iIntValue);
                return 0;
            case 2:
                bVar.f317110e = aVar3.g(iIntValue);
                return 0;
            case 3:
                bVar.f317111f = aVar3.g(iIntValue);
                return 0;
            case 4:
                bVar.f317112g = aVar3.i(iIntValue);
                return 0;
            case 5:
                bVar.f317113h = aVar3.i(iIntValue);
                return 0;
            case 6:
                bVar.f317114i = aVar3.e(iIntValue);
                return 0;
            case 7:
                bVar.f317115m = aVar3.k(iIntValue);
                return 0;
            case 8:
                bVar.f317116n = aVar3.d(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
