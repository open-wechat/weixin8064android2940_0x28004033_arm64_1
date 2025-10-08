package qg1;

/* loaded from: classes7.dex */
public class x extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f336868d;

    /* renamed from: e, reason: collision with root package name */
    public String f336869e;

    /* renamed from: f, reason: collision with root package name */
    public String f336870f;

    /* renamed from: g, reason: collision with root package name */
    public String f336871g;

    /* renamed from: h, reason: collision with root package name */
    public int f336872h;

    /* renamed from: i, reason: collision with root package name */
    public int f336873i;

    /* renamed from: m, reason: collision with root package name */
    public long f336874m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof x)) {
            return false;
        }
        x xVar = (x) fVar;
        return oy0.f.a(Integer.valueOf(this.f336868d), Integer.valueOf(xVar.f336868d)) && oy0.f.a(this.f336869e, xVar.f336869e) && oy0.f.a(this.f336870f, xVar.f336870f) && oy0.f.a(this.f336871g, xVar.f336871g) && oy0.f.a(Integer.valueOf(this.f336872h), Integer.valueOf(xVar.f336872h)) && oy0.f.a(Integer.valueOf(this.f336873i), Integer.valueOf(xVar.f336873i)) && oy0.f.a(Long.valueOf(this.f336874m), Long.valueOf(xVar.f336874m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f336868d);
            String str = this.f336869e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f336870f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f336871g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.e(5, this.f336872h);
            aVar.e(6, this.f336873i);
            aVar.h(7, this.f336874m);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f336868d) + 0;
            String str4 = this.f336869e;
            if (str4 != null) {
                iE += gl5.a.j(2, str4);
            }
            String str5 = this.f336870f;
            if (str5 != null) {
                iE += gl5.a.j(3, str5);
            }
            String str6 = this.f336871g;
            if (str6 != null) {
                iE += gl5.a.j(4, str6);
            }
            return iE + gl5.a.e(5, this.f336872h) + gl5.a.e(6, this.f336873i) + gl5.a.h(7, this.f336874m);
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
        x xVar = (x) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                xVar.f336868d = aVar3.g(iIntValue);
                return 0;
            case 2:
                xVar.f336869e = aVar3.k(iIntValue);
                return 0;
            case 3:
                xVar.f336870f = aVar3.k(iIntValue);
                return 0;
            case 4:
                xVar.f336871g = aVar3.k(iIntValue);
                return 0;
            case 5:
                xVar.f336872h = aVar3.g(iIntValue);
                return 0;
            case 6:
                xVar.f336873i = aVar3.g(iIntValue);
                return 0;
            case 7:
                xVar.f336874m = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
