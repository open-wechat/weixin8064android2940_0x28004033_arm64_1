package wq4;

/* loaded from: classes10.dex */
public class c16 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f396076d;

    /* renamed from: e, reason: collision with root package name */
    public int f396077e;

    /* renamed from: f, reason: collision with root package name */
    public int f396078f;

    /* renamed from: g, reason: collision with root package name */
    public int f396079g;

    /* renamed from: h, reason: collision with root package name */
    public int f396080h;

    /* renamed from: i, reason: collision with root package name */
    public int f396081i;

    /* renamed from: m, reason: collision with root package name */
    public int f396082m;

    /* renamed from: n, reason: collision with root package name */
    public int f396083n;

    /* renamed from: o, reason: collision with root package name */
    public String f396084o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c16)) {
            return false;
        }
        c16 c16Var = (c16) fVar;
        return oy0.f.a(Integer.valueOf(this.f396076d), Integer.valueOf(c16Var.f396076d)) && oy0.f.a(Integer.valueOf(this.f396077e), Integer.valueOf(c16Var.f396077e)) && oy0.f.a(Integer.valueOf(this.f396078f), Integer.valueOf(c16Var.f396078f)) && oy0.f.a(Integer.valueOf(this.f396079g), Integer.valueOf(c16Var.f396079g)) && oy0.f.a(Integer.valueOf(this.f396080h), Integer.valueOf(c16Var.f396080h)) && oy0.f.a(Integer.valueOf(this.f396081i), Integer.valueOf(c16Var.f396081i)) && oy0.f.a(Integer.valueOf(this.f396082m), Integer.valueOf(c16Var.f396082m)) && oy0.f.a(Integer.valueOf(this.f396083n), Integer.valueOf(c16Var.f396083n)) && oy0.f.a(this.f396084o, c16Var.f396084o);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f396076d);
            aVar.e(2, this.f396077e);
            aVar.e(3, this.f396078f);
            aVar.e(4, this.f396079g);
            aVar.e(5, this.f396080h);
            aVar.e(6, this.f396081i);
            aVar.e(7, this.f396082m);
            aVar.e(8, this.f396083n);
            String str = this.f396084o;
            if (str != null) {
                aVar.j(9, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f396076d) + 0 + gl5.a.e(2, this.f396077e) + gl5.a.e(3, this.f396078f) + gl5.a.e(4, this.f396079g) + gl5.a.e(5, this.f396080h) + gl5.a.e(6, this.f396081i) + gl5.a.e(7, this.f396082m) + gl5.a.e(8, this.f396083n);
            String str2 = this.f396084o;
            return str2 != null ? iE + gl5.a.j(9, str2) : iE;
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
        c16 c16Var = (c16) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                c16Var.f396076d = aVar3.g(iIntValue);
                return 0;
            case 2:
                c16Var.f396077e = aVar3.g(iIntValue);
                return 0;
            case 3:
                c16Var.f396078f = aVar3.g(iIntValue);
                return 0;
            case 4:
                c16Var.f396079g = aVar3.g(iIntValue);
                return 0;
            case 5:
                c16Var.f396080h = aVar3.g(iIntValue);
                return 0;
            case 6:
                c16Var.f396081i = aVar3.g(iIntValue);
                return 0;
            case 7:
                c16Var.f396082m = aVar3.g(iIntValue);
                return 0;
            case 8:
                c16Var.f396083n = aVar3.g(iIntValue);
                return 0;
            case 9:
                c16Var.f396084o = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
