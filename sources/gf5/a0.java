package gf5;

/* loaded from: classes7.dex */
public class a0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f238071d;

    /* renamed from: e, reason: collision with root package name */
    public String f238072e;

    /* renamed from: f, reason: collision with root package name */
    public String f238073f;

    /* renamed from: g, reason: collision with root package name */
    public String f238074g;

    /* renamed from: h, reason: collision with root package name */
    public String f238075h;

    /* renamed from: i, reason: collision with root package name */
    public int f238076i;

    /* renamed from: m, reason: collision with root package name */
    public long f238077m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean[] f238078n = new boolean[8];

    static {
        new a0();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) fVar;
        return oy0.f.a(this.f238071d, a0Var.f238071d) && oy0.f.a(this.f238072e, a0Var.f238072e) && oy0.f.a(this.f238073f, a0Var.f238073f) && oy0.f.a(this.f238074g, a0Var.f238074g) && oy0.f.a(this.f238075h, a0Var.f238075h) && oy0.f.a(Integer.valueOf(this.f238076i), Integer.valueOf(a0Var.f238076i)) && oy0.f.a(Long.valueOf(this.f238077m), Long.valueOf(a0Var.f238077m));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new a0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        boolean[] zArr = this.f238078n;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f238071d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f238072e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f238073f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            String str4 = this.f238074g;
            if (str4 != null && zArr[4]) {
                aVar.j(4, str4);
            }
            String str5 = this.f238075h;
            if (str5 != null && zArr[5]) {
                aVar.j(5, str5);
            }
            if (zArr[6]) {
                aVar.e(6, this.f238076i);
            }
            if (zArr[7]) {
                aVar.h(7, this.f238077m);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f238071d;
            if (str6 != null && zArr[1]) {
                iE = 0 + gl5.a.j(1, str6);
            }
            String str7 = this.f238072e;
            if (str7 != null && zArr[2]) {
                iE += gl5.a.j(2, str7);
            }
            String str8 = this.f238073f;
            if (str8 != null && zArr[3]) {
                iE += gl5.a.j(3, str8);
            }
            String str9 = this.f238074g;
            if (str9 != null && zArr[4]) {
                iE += gl5.a.j(4, str9);
            }
            String str10 = this.f238075h;
            if (str10 != null && zArr[5]) {
                iE += gl5.a.j(5, str10);
            }
            if (zArr[6]) {
                iE += gl5.a.e(6, this.f238076i);
            }
            return zArr[7] ? iE + gl5.a.h(7, this.f238077m) : iE;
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
                this.f238071d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f238072e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f238073f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f238074g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f238075h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f238076i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f238077m = aVar3.i(iIntValue);
                zArr[7] = true;
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (a0) super.parseFrom(bArr);
    }
}
