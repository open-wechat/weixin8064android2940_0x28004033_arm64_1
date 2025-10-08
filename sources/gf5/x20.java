package gf5;

/* loaded from: classes2.dex */
public class x20 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f245983d;

    /* renamed from: e, reason: collision with root package name */
    public int f245984e;

    /* renamed from: f, reason: collision with root package name */
    public int f245985f;

    /* renamed from: g, reason: collision with root package name */
    public int f245986g;

    /* renamed from: h, reason: collision with root package name */
    public int f245987h;

    /* renamed from: i, reason: collision with root package name */
    public int f245988i;

    /* renamed from: m, reason: collision with root package name */
    public final boolean[] f245989m = new boolean[7];

    static {
        new x20();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public x20 parseFrom(byte[] bArr) {
        return (x20) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof x20)) {
            return false;
        }
        x20 x20Var = (x20) fVar;
        return oy0.f.a(this.f245983d, x20Var.f245983d) && oy0.f.a(Integer.valueOf(this.f245984e), Integer.valueOf(x20Var.f245984e)) && oy0.f.a(Integer.valueOf(this.f245985f), Integer.valueOf(x20Var.f245985f)) && oy0.f.a(Integer.valueOf(this.f245986g), Integer.valueOf(x20Var.f245986g)) && oy0.f.a(Integer.valueOf(this.f245987h), Integer.valueOf(x20Var.f245987h)) && oy0.f.a(Integer.valueOf(this.f245988i), Integer.valueOf(x20Var.f245988i));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new x20();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        boolean[] zArr = this.f245989m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f245983d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.e(2, this.f245984e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f245985f);
            }
            if (zArr[4]) {
                aVar.e(4, this.f245986g);
            }
            if (zArr[5]) {
                aVar.e(5, this.f245987h);
            }
            if (zArr[6]) {
                aVar.e(6, this.f245988i);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f245983d;
            if (str2 != null && zArr[1]) {
                iE = 0 + gl5.a.j(1, str2);
            }
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f245984e);
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f245985f);
            }
            if (zArr[4]) {
                iE += gl5.a.e(4, this.f245986g);
            }
            if (zArr[5]) {
                iE += gl5.a.e(5, this.f245987h);
            }
            return zArr[6] ? iE + gl5.a.e(6, this.f245988i) : iE;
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                this.f245983d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f245984e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f245985f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f245986g = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f245987h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f245988i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            default:
                return -1;
        }
    }
}
