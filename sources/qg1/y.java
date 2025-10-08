package qg1;

/* loaded from: classes14.dex */
public class y extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f336875d;

    /* renamed from: e, reason: collision with root package name */
    public String f336876e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f336877f;

    /* renamed from: g, reason: collision with root package name */
    public int f336878g;

    /* renamed from: h, reason: collision with root package name */
    public int f336879h;

    /* renamed from: i, reason: collision with root package name */
    public int f336880i;

    /* renamed from: m, reason: collision with root package name */
    public int f336881m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof y)) {
            return false;
        }
        y yVar = (y) fVar;
        return oy0.f.a(Integer.valueOf(this.f336875d), Integer.valueOf(yVar.f336875d)) && oy0.f.a(this.f336876e, yVar.f336876e) && oy0.f.a(this.f336877f, yVar.f336877f) && oy0.f.a(Integer.valueOf(this.f336878g), Integer.valueOf(yVar.f336878g)) && oy0.f.a(Integer.valueOf(this.f336879h), Integer.valueOf(yVar.f336879h)) && oy0.f.a(Integer.valueOf(this.f336880i), Integer.valueOf(yVar.f336880i)) && oy0.f.a(Integer.valueOf(this.f336881m), Integer.valueOf(yVar.f336881m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f336875d);
            String str = this.f336876e;
            if (str != null) {
                aVar.j(2, str);
            }
            com.tencent.mm.protobuf.g gVar = this.f336877f;
            if (gVar != null) {
                aVar.b(3, gVar);
            }
            aVar.e(4, this.f336878g);
            aVar.e(5, this.f336879h);
            aVar.e(6, this.f336880i);
            aVar.e(7, this.f336881m);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f336875d) + 0;
            String str2 = this.f336876e;
            if (str2 != null) {
                iE += gl5.a.j(2, str2);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f336877f;
            if (gVar2 != null) {
                iE += gl5.a.b(3, gVar2);
            }
            return iE + gl5.a.e(4, this.f336878g) + gl5.a.e(5, this.f336879h) + gl5.a.e(6, this.f336880i) + gl5.a.e(7, this.f336881m);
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
        y yVar = (y) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                yVar.f336875d = aVar3.g(iIntValue);
                return 0;
            case 2:
                yVar.f336876e = aVar3.k(iIntValue);
                return 0;
            case 3:
                yVar.f336877f = aVar3.d(iIntValue);
                return 0;
            case 4:
                yVar.f336878g = aVar3.g(iIntValue);
                return 0;
            case 5:
                yVar.f336879h = aVar3.g(iIntValue);
                return 0;
            case 6:
                yVar.f336880i = aVar3.g(iIntValue);
                return 0;
            case 7:
                yVar.f336881m = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
