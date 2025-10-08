package wq4;

/* loaded from: classes7.dex */
public class q extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f407841d;

    /* renamed from: e, reason: collision with root package name */
    public int f407842e;

    /* renamed from: f, reason: collision with root package name */
    public int f407843f;

    /* renamed from: g, reason: collision with root package name */
    public long f407844g;

    /* renamed from: h, reason: collision with root package name */
    public long f407845h;

    /* renamed from: i, reason: collision with root package name */
    public String f407846i;

    /* renamed from: m, reason: collision with root package name */
    public String f407847m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof q)) {
            return false;
        }
        q qVar = (q) fVar;
        return oy0.f.a(Integer.valueOf(this.f407841d), Integer.valueOf(qVar.f407841d)) && oy0.f.a(Integer.valueOf(this.f407842e), Integer.valueOf(qVar.f407842e)) && oy0.f.a(Integer.valueOf(this.f407843f), Integer.valueOf(qVar.f407843f)) && oy0.f.a(Long.valueOf(this.f407844g), Long.valueOf(qVar.f407844g)) && oy0.f.a(Long.valueOf(this.f407845h), Long.valueOf(qVar.f407845h)) && oy0.f.a(this.f407846i, qVar.f407846i) && oy0.f.a(this.f407847m, qVar.f407847m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f407841d);
            aVar.e(2, this.f407842e);
            aVar.e(3, this.f407843f);
            aVar.h(4, this.f407844g);
            aVar.h(5, this.f407845h);
            String str = this.f407846i;
            if (str != null) {
                aVar.j(6, str);
            }
            String str2 = this.f407847m;
            if (str2 != null) {
                aVar.j(7, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f407841d) + 0 + gl5.a.e(2, this.f407842e) + gl5.a.e(3, this.f407843f) + gl5.a.h(4, this.f407844g) + gl5.a.h(5, this.f407845h);
            String str3 = this.f407846i;
            if (str3 != null) {
                iE += gl5.a.j(6, str3);
            }
            String str4 = this.f407847m;
            return str4 != null ? iE + gl5.a.j(7, str4) : iE;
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
        q qVar = (q) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                qVar.f407841d = aVar3.g(iIntValue);
                return 0;
            case 2:
                qVar.f407842e = aVar3.g(iIntValue);
                return 0;
            case 3:
                qVar.f407843f = aVar3.g(iIntValue);
                return 0;
            case 4:
                qVar.f407844g = aVar3.i(iIntValue);
                return 0;
            case 5:
                qVar.f407845h = aVar3.i(iIntValue);
                return 0;
            case 6:
                qVar.f407846i = aVar3.k(iIntValue);
                return 0;
            case 7:
                qVar.f407847m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
