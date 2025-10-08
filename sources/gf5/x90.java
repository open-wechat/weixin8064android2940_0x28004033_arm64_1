package gf5;

/* loaded from: classes10.dex */
public class x90 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f246060d;

    /* renamed from: e, reason: collision with root package name */
    public String f246061e;

    /* renamed from: f, reason: collision with root package name */
    public String f246062f;

    /* renamed from: g, reason: collision with root package name */
    public String f246063g;

    /* renamed from: h, reason: collision with root package name */
    public String f246064h;

    /* renamed from: i, reason: collision with root package name */
    public int f246065i;

    /* renamed from: m, reason: collision with root package name */
    public int f246066m;

    /* renamed from: n, reason: collision with root package name */
    public long f246067n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean[] f246068o = new boolean[9];

    static {
        new x90();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public x90 parseFrom(byte[] bArr) {
        return (x90) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof x90)) {
            return false;
        }
        x90 x90Var = (x90) fVar;
        return oy0.f.a(Integer.valueOf(this.f246060d), Integer.valueOf(x90Var.f246060d)) && oy0.f.a(this.f246061e, x90Var.f246061e) && oy0.f.a(this.f246062f, x90Var.f246062f) && oy0.f.a(this.f246063g, x90Var.f246063g) && oy0.f.a(this.f246064h, x90Var.f246064h) && oy0.f.a(Integer.valueOf(this.f246065i), Integer.valueOf(x90Var.f246065i)) && oy0.f.a(Integer.valueOf(this.f246066m), Integer.valueOf(x90Var.f246066m)) && oy0.f.a(Long.valueOf(this.f246067n), Long.valueOf(x90Var.f246067n));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new x90();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f246068o;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f246060d);
            }
            String str = this.f246061e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            String str2 = this.f246062f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            String str3 = this.f246063g;
            if (str3 != null && zArr[4]) {
                aVar.j(4, str3);
            }
            String str4 = this.f246064h;
            if (str4 != null && zArr[5]) {
                aVar.j(5, str4);
            }
            if (zArr[6]) {
                aVar.e(6, this.f246065i);
            }
            if (zArr[7]) {
                aVar.e(7, this.f246066m);
            }
            if (zArr[8]) {
                aVar.h(8, this.f246067n);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f246060d) : 0;
            String str5 = this.f246061e;
            if (str5 != null && zArr[2]) {
                iE += gl5.a.j(2, str5);
            }
            String str6 = this.f246062f;
            if (str6 != null && zArr[3]) {
                iE += gl5.a.j(3, str6);
            }
            String str7 = this.f246063g;
            if (str7 != null && zArr[4]) {
                iE += gl5.a.j(4, str7);
            }
            String str8 = this.f246064h;
            if (str8 != null && zArr[5]) {
                iE += gl5.a.j(5, str8);
            }
            if (zArr[6]) {
                iE += gl5.a.e(6, this.f246065i);
            }
            if (zArr[7]) {
                iE += gl5.a.e(7, this.f246066m);
            }
            return zArr[8] ? iE + gl5.a.h(8, this.f246067n) : iE;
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
                this.f246060d = aVar3.g(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f246061e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f246062f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f246063g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f246064h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f246065i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f246066m = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f246067n = aVar3.i(iIntValue);
                zArr[8] = true;
                return 0;
            default:
                return -1;
        }
    }
}
