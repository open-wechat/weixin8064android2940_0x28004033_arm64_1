package wq4;

/* loaded from: classes10.dex */
public class kh extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f403113d;

    /* renamed from: e */
    public int f403114e;

    /* renamed from: f */
    public int f403115f;

    /* renamed from: g */
    public String f403116g;

    /* renamed from: h */
    public String f403117h;

    /* renamed from: i */
    public int f403118i;

    /* renamed from: m */
    public String f403119m;

    /* renamed from: n */
    public String f403120n;

    /* renamed from: o */
    public int f403121o;

    /* renamed from: p */
    public long f403122p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof kh)) {
            return false;
        }
        kh khVar = (kh) fVar;
        return oy0.f.a(Integer.valueOf(this.f403113d), Integer.valueOf(khVar.f403113d)) && oy0.f.a(Integer.valueOf(this.f403114e), Integer.valueOf(khVar.f403114e)) && oy0.f.a(Integer.valueOf(this.f403115f), Integer.valueOf(khVar.f403115f)) && oy0.f.a(this.f403116g, khVar.f403116g) && oy0.f.a(this.f403117h, khVar.f403117h) && oy0.f.a(Integer.valueOf(this.f403118i), Integer.valueOf(khVar.f403118i)) && oy0.f.a(this.f403119m, khVar.f403119m) && oy0.f.a(this.f403120n, khVar.f403120n) && oy0.f.a(Integer.valueOf(this.f403121o), Integer.valueOf(khVar.f403121o)) && oy0.f.a(Long.valueOf(this.f403122p), Long.valueOf(khVar.f403122p));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f403113d);
            aVar.e(2, this.f403114e);
            aVar.e(3, this.f403115f);
            String str = this.f403116g;
            if (str != null) {
                aVar.j(4, str);
            }
            String str2 = this.f403117h;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            aVar.e(6, this.f403118i);
            String str3 = this.f403119m;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            String str4 = this.f403120n;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            aVar.e(9, this.f403121o);
            aVar.h(10, this.f403122p);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f403113d) + 0 + gl5.a.e(2, this.f403114e) + gl5.a.e(3, this.f403115f);
            String str5 = this.f403116g;
            if (str5 != null) {
                iE += gl5.a.j(4, str5);
            }
            String str6 = this.f403117h;
            if (str6 != null) {
                iE += gl5.a.j(5, str6);
            }
            int iE2 = iE + gl5.a.e(6, this.f403118i);
            String str7 = this.f403119m;
            if (str7 != null) {
                iE2 += gl5.a.j(7, str7);
            }
            String str8 = this.f403120n;
            if (str8 != null) {
                iE2 += gl5.a.j(8, str8);
            }
            return iE2 + gl5.a.e(9, this.f403121o) + gl5.a.h(10, this.f403122p);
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
        kh khVar = (kh) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                khVar.f403113d = aVar3.g(iIntValue);
                return 0;
            case 2:
                khVar.f403114e = aVar3.g(iIntValue);
                return 0;
            case 3:
                khVar.f403115f = aVar3.g(iIntValue);
                return 0;
            case 4:
                khVar.f403116g = aVar3.k(iIntValue);
                return 0;
            case 5:
                khVar.f403117h = aVar3.k(iIntValue);
                return 0;
            case 6:
                khVar.f403118i = aVar3.g(iIntValue);
                return 0;
            case 7:
                khVar.f403119m = aVar3.k(iIntValue);
                return 0;
            case 8:
                khVar.f403120n = aVar3.k(iIntValue);
                return 0;
            case 9:
                khVar.f403121o = aVar3.g(iIntValue);
                return 0;
            case 10:
                khVar.f403122p = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
