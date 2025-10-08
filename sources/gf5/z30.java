package gf5;

/* loaded from: classes2.dex */
public class z30 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f246549d;

    /* renamed from: e, reason: collision with root package name */
    public int f246550e;

    /* renamed from: f, reason: collision with root package name */
    public int f246551f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f246552g;

    /* renamed from: h, reason: collision with root package name */
    public int f246553h;

    /* renamed from: i, reason: collision with root package name */
    public int f246554i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f246555m;

    /* renamed from: n, reason: collision with root package name */
    public long f246556n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean[] f246557o = new boolean[9];

    static {
        new z30();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public z30 parseFrom(byte[] bArr) {
        return (z30) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof z30)) {
            return false;
        }
        z30 z30Var = (z30) fVar;
        return oy0.f.a(Integer.valueOf(this.f246549d), Integer.valueOf(z30Var.f246549d)) && oy0.f.a(Integer.valueOf(this.f246550e), Integer.valueOf(z30Var.f246550e)) && oy0.f.a(Integer.valueOf(this.f246551f), Integer.valueOf(z30Var.f246551f)) && oy0.f.a(Boolean.valueOf(this.f246552g), Boolean.valueOf(z30Var.f246552g)) && oy0.f.a(Integer.valueOf(this.f246553h), Integer.valueOf(z30Var.f246553h)) && oy0.f.a(Integer.valueOf(this.f246554i), Integer.valueOf(z30Var.f246554i)) && oy0.f.a(Boolean.valueOf(this.f246555m), Boolean.valueOf(z30Var.f246555m)) && oy0.f.a(Long.valueOf(this.f246556n), Long.valueOf(z30Var.f246556n));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new z30();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f246557o;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f246549d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f246550e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f246551f);
            }
            if (zArr[4]) {
                aVar.a(4, this.f246552g);
            }
            if (zArr[5]) {
                aVar.e(5, this.f246553h);
            }
            if (zArr[6]) {
                aVar.e(6, this.f246554i);
            }
            if (zArr[7]) {
                aVar.a(7, this.f246555m);
            }
            if (zArr[8]) {
                aVar.h(8, this.f246556n);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f246549d) : 0;
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f246550e);
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f246551f);
            }
            if (zArr[4]) {
                iE += gl5.a.a(4, this.f246552g);
            }
            if (zArr[5]) {
                iE += gl5.a.e(5, this.f246553h);
            }
            if (zArr[6]) {
                iE += gl5.a.e(6, this.f246554i);
            }
            if (zArr[7]) {
                iE += gl5.a.a(7, this.f246555m);
            }
            return zArr[8] ? iE + gl5.a.h(8, this.f246556n) : iE;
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
                this.f246549d = aVar3.g(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f246550e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f246551f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f246552g = aVar3.c(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f246553h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f246554i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f246555m = aVar3.c(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f246556n = aVar3.i(iIntValue);
                zArr[8] = true;
                return 0;
            default:
                return -1;
        }
    }
}
