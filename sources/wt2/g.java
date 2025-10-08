package wt2;

/* loaded from: classes8.dex */
public class g extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f417198d;

    /* renamed from: e, reason: collision with root package name */
    public String f417199e;

    /* renamed from: f, reason: collision with root package name */
    public int f417200f;

    /* renamed from: g, reason: collision with root package name */
    public int f417201g;

    /* renamed from: h, reason: collision with root package name */
    public int f417202h;

    /* renamed from: i, reason: collision with root package name */
    public String f417203i;

    /* renamed from: m, reason: collision with root package name */
    public long f417204m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g)) {
            return false;
        }
        g gVar = (g) fVar;
        return oy0.f.a(this.f417198d, gVar.f417198d) && oy0.f.a(this.f417199e, gVar.f417199e) && oy0.f.a(Integer.valueOf(this.f417200f), Integer.valueOf(gVar.f417200f)) && oy0.f.a(Integer.valueOf(this.f417201g), Integer.valueOf(gVar.f417201g)) && oy0.f.a(Integer.valueOf(this.f417202h), Integer.valueOf(gVar.f417202h)) && oy0.f.a(this.f417203i, gVar.f417203i) && oy0.f.a(Long.valueOf(this.f417204m), Long.valueOf(gVar.f417204m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f417198d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f417199e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f417200f);
            aVar.e(4, this.f417201g);
            aVar.e(5, this.f417202h);
            String str3 = this.f417203i;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            aVar.h(7, this.f417204m);
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f417198d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f417199e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            int iE = iJ + gl5.a.e(3, this.f417200f) + gl5.a.e(4, this.f417201g) + gl5.a.e(5, this.f417202h);
            String str6 = this.f417203i;
            if (str6 != null) {
                iE += gl5.a.j(6, str6);
            }
            return iE + gl5.a.h(7, this.f417204m);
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
        g gVar = (g) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                gVar.f417198d = aVar3.k(iIntValue);
                return 0;
            case 2:
                gVar.f417199e = aVar3.k(iIntValue);
                return 0;
            case 3:
                gVar.f417200f = aVar3.g(iIntValue);
                return 0;
            case 4:
                gVar.f417201g = aVar3.g(iIntValue);
                return 0;
            case 5:
                gVar.f417202h = aVar3.g(iIntValue);
                return 0;
            case 6:
                gVar.f417203i = aVar3.k(iIntValue);
                return 0;
            case 7:
                gVar.f417204m = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
