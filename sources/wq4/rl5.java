package wq4;

/* loaded from: classes11.dex */
public class rl5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f409161d;

    /* renamed from: e, reason: collision with root package name */
    public int f409162e;

    /* renamed from: f, reason: collision with root package name */
    public int f409163f;

    /* renamed from: g, reason: collision with root package name */
    public int f409164g;

    /* renamed from: h, reason: collision with root package name */
    public int f409165h;

    /* renamed from: i, reason: collision with root package name */
    public int f409166i;

    /* renamed from: m, reason: collision with root package name */
    public int f409167m;

    /* renamed from: n, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f409168n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof rl5)) {
            return false;
        }
        rl5 rl5Var = (rl5) fVar;
        return oy0.f.a(Integer.valueOf(this.f409161d), Integer.valueOf(rl5Var.f409161d)) && oy0.f.a(Integer.valueOf(this.f409162e), Integer.valueOf(rl5Var.f409162e)) && oy0.f.a(Integer.valueOf(this.f409163f), Integer.valueOf(rl5Var.f409163f)) && oy0.f.a(Integer.valueOf(this.f409164g), Integer.valueOf(rl5Var.f409164g)) && oy0.f.a(Integer.valueOf(this.f409165h), Integer.valueOf(rl5Var.f409165h)) && oy0.f.a(Integer.valueOf(this.f409166i), Integer.valueOf(rl5Var.f409166i)) && oy0.f.a(Integer.valueOf(this.f409167m), Integer.valueOf(rl5Var.f409167m)) && oy0.f.a(this.f409168n, rl5Var.f409168n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f409161d);
            aVar.e(2, this.f409162e);
            aVar.e(3, this.f409163f);
            aVar.e(4, this.f409164g);
            aVar.e(5, this.f409165h);
            aVar.e(6, this.f409166i);
            aVar.e(7, this.f409167m);
            com.tencent.mm.protobuf.g gVar = this.f409168n;
            if (gVar != null) {
                aVar.b(8, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f409161d) + 0 + gl5.a.e(2, this.f409162e) + gl5.a.e(3, this.f409163f) + gl5.a.e(4, this.f409164g) + gl5.a.e(5, this.f409165h) + gl5.a.e(6, this.f409166i) + gl5.a.e(7, this.f409167m);
            com.tencent.mm.protobuf.g gVar2 = this.f409168n;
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
        rl5 rl5Var = (rl5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                rl5Var.f409161d = aVar3.g(iIntValue);
                return 0;
            case 2:
                rl5Var.f409162e = aVar3.g(iIntValue);
                return 0;
            case 3:
                rl5Var.f409163f = aVar3.g(iIntValue);
                return 0;
            case 4:
                rl5Var.f409164g = aVar3.g(iIntValue);
                return 0;
            case 5:
                rl5Var.f409165h = aVar3.g(iIntValue);
                return 0;
            case 6:
                rl5Var.f409166i = aVar3.g(iIntValue);
                return 0;
            case 7:
                rl5Var.f409167m = aVar3.g(iIntValue);
                return 0;
            case 8:
                rl5Var.f409168n = aVar3.d(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
