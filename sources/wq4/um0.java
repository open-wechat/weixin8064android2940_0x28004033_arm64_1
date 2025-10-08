package wq4;

/* loaded from: classes2.dex */
public class um0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f411756d;

    /* renamed from: e, reason: collision with root package name */
    public String f411757e;

    /* renamed from: f, reason: collision with root package name */
    public long f411758f;

    /* renamed from: g, reason: collision with root package name */
    public float f411759g;

    /* renamed from: h, reason: collision with root package name */
    public float f411760h;

    /* renamed from: i, reason: collision with root package name */
    public int f411761i;

    /* renamed from: m, reason: collision with root package name */
    public int f411762m;

    /* renamed from: n, reason: collision with root package name */
    public String f411763n;

    /* renamed from: o, reason: collision with root package name */
    public String f411764o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof um0)) {
            return false;
        }
        um0 um0Var = (um0) fVar;
        return oy0.f.a(this.f411756d, um0Var.f411756d) && oy0.f.a(this.f411757e, um0Var.f411757e) && oy0.f.a(Long.valueOf(this.f411758f), Long.valueOf(um0Var.f411758f)) && oy0.f.a(Float.valueOf(this.f411759g), Float.valueOf(um0Var.f411759g)) && oy0.f.a(Float.valueOf(this.f411760h), Float.valueOf(um0Var.f411760h)) && oy0.f.a(Integer.valueOf(this.f411761i), Integer.valueOf(um0Var.f411761i)) && oy0.f.a(Integer.valueOf(this.f411762m), Integer.valueOf(um0Var.f411762m)) && oy0.f.a(this.f411763n, um0Var.f411763n) && oy0.f.a(this.f411764o, um0Var.f411764o);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f411756d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f411757e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.h(3, this.f411758f);
            aVar.d(4, this.f411759g);
            aVar.d(5, this.f411760h);
            aVar.e(6, this.f411761i);
            aVar.e(7, this.f411762m);
            String str3 = this.f411763n;
            if (str3 != null) {
                aVar.j(8, str3);
            }
            String str4 = this.f411764o;
            if (str4 != null) {
                aVar.j(9, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f411756d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f411757e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            int iH = iJ + gl5.a.h(3, this.f411758f) + gl5.a.d(4, this.f411759g) + gl5.a.d(5, this.f411760h) + gl5.a.e(6, this.f411761i) + gl5.a.e(7, this.f411762m);
            String str7 = this.f411763n;
            if (str7 != null) {
                iH += gl5.a.j(8, str7);
            }
            String str8 = this.f411764o;
            return str8 != null ? iH + gl5.a.j(9, str8) : iH;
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
        um0 um0Var = (um0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                um0Var.f411756d = aVar3.k(iIntValue);
                return 0;
            case 2:
                um0Var.f411757e = aVar3.k(iIntValue);
                return 0;
            case 3:
                um0Var.f411758f = aVar3.i(iIntValue);
                return 0;
            case 4:
                um0Var.f411759g = aVar3.f(iIntValue);
                return 0;
            case 5:
                um0Var.f411760h = aVar3.f(iIntValue);
                return 0;
            case 6:
                um0Var.f411761i = aVar3.g(iIntValue);
                return 0;
            case 7:
                um0Var.f411762m = aVar3.g(iIntValue);
                return 0;
            case 8:
                um0Var.f411763n = aVar3.k(iIntValue);
                return 0;
            case 9:
                um0Var.f411764o = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
