package gf5;

/* loaded from: classes4.dex */
public class g70 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f240263d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f240264e;

    /* renamed from: f, reason: collision with root package name */
    public long f240265f;

    /* renamed from: g, reason: collision with root package name */
    public int f240266g;

    /* renamed from: h, reason: collision with root package name */
    public String f240267h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f240268i = new boolean[6];

    static {
        new g70();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public g70 parseFrom(byte[] bArr) {
        return (g70) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g70)) {
            return false;
        }
        g70 g70Var = (g70) fVar;
        return oy0.f.a(Integer.valueOf(this.f240263d), Integer.valueOf(g70Var.f240263d)) && oy0.f.a(Boolean.valueOf(this.f240264e), Boolean.valueOf(g70Var.f240264e)) && oy0.f.a(Long.valueOf(this.f240265f), Long.valueOf(g70Var.f240265f)) && oy0.f.a(Integer.valueOf(this.f240266g), Integer.valueOf(g70Var.f240266g)) && oy0.f.a(this.f240267h, g70Var.f240267h);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new g70();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f240268i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f240263d);
            }
            if (zArr[2]) {
                aVar.a(2, this.f240264e);
            }
            if (zArr[3]) {
                aVar.h(3, this.f240265f);
            }
            if (zArr[4]) {
                aVar.e(4, this.f240266g);
            }
            String str = this.f240267h;
            if (str != null && zArr[5]) {
                aVar.j(5, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f240263d) : 0;
            if (zArr[2]) {
                iE += gl5.a.a(2, this.f240264e);
            }
            if (zArr[3]) {
                iE += gl5.a.h(3, this.f240265f);
            }
            if (zArr[4]) {
                iE += gl5.a.e(4, this.f240266g);
            }
            String str2 = this.f240267h;
            return (str2 == null || !zArr[5]) ? iE : iE + gl5.a.j(5, str2);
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
        if (iIntValue == 1) {
            this.f240263d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f240264e = aVar3.c(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f240265f = aVar3.i(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            this.f240266g = aVar3.g(iIntValue);
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.f240267h = aVar3.k(iIntValue);
        zArr[5] = true;
        return 0;
    }
}
