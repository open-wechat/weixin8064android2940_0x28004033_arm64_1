package qg1;

/* loaded from: classes2.dex */
public class s extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f336836d;

    /* renamed from: e, reason: collision with root package name */
    public int f336837e;

    /* renamed from: f, reason: collision with root package name */
    public int f336838f;

    /* renamed from: g, reason: collision with root package name */
    public int f336839g;

    /* renamed from: h, reason: collision with root package name */
    public long f336840h;

    /* renamed from: i, reason: collision with root package name */
    public long f336841i;

    /* renamed from: m, reason: collision with root package name */
    public long f336842m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof s)) {
            return false;
        }
        s sVar = (s) fVar;
        return oy0.f.a(this.f336836d, sVar.f336836d) && oy0.f.a(Integer.valueOf(this.f336837e), Integer.valueOf(sVar.f336837e)) && oy0.f.a(Integer.valueOf(this.f336838f), Integer.valueOf(sVar.f336838f)) && oy0.f.a(Integer.valueOf(this.f336839g), Integer.valueOf(sVar.f336839g)) && oy0.f.a(Long.valueOf(this.f336840h), Long.valueOf(sVar.f336840h)) && oy0.f.a(Long.valueOf(this.f336841i), Long.valueOf(sVar.f336841i)) && oy0.f.a(Long.valueOf(this.f336842m), Long.valueOf(sVar.f336842m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f336836d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f336837e);
            aVar.e(3, this.f336838f);
            aVar.e(4, this.f336839g);
            aVar.h(5, this.f336840h);
            aVar.h(6, this.f336841i);
            aVar.h(7, this.f336842m);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f336836d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.e(2, this.f336837e) + gl5.a.e(3, this.f336838f) + gl5.a.e(4, this.f336839g) + gl5.a.h(5, this.f336840h) + gl5.a.h(6, this.f336841i) + gl5.a.h(7, this.f336842m);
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
        s sVar = (s) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                sVar.f336836d = aVar3.k(iIntValue);
                return 0;
            case 2:
                sVar.f336837e = aVar3.g(iIntValue);
                return 0;
            case 3:
                sVar.f336838f = aVar3.g(iIntValue);
                return 0;
            case 4:
                sVar.f336839g = aVar3.g(iIntValue);
                return 0;
            case 5:
                sVar.f336840h = aVar3.i(iIntValue);
                return 0;
            case 6:
                sVar.f336841i = aVar3.i(iIntValue);
                return 0;
            case 7:
                sVar.f336842m = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
