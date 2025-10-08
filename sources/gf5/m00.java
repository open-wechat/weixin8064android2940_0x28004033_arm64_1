package gf5;

/* loaded from: classes2.dex */
public class m00 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f242130d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f242131e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f242132f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f242133g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f242134h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f242135i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f242136m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f242137n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f242138o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f242139p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f242140q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f242141r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean[] f242142s = new boolean[20];

    static {
        new m00();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public m00 parseFrom(byte[] bArr) {
        return (m00) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof m00)) {
            return false;
        }
        m00 m00Var = (m00) fVar;
        return oy0.f.a(Boolean.valueOf(this.f242130d), Boolean.valueOf(m00Var.f242130d)) && oy0.f.a(Boolean.valueOf(this.f242131e), Boolean.valueOf(m00Var.f242131e)) && oy0.f.a(Boolean.valueOf(this.f242132f), Boolean.valueOf(m00Var.f242132f)) && oy0.f.a(Boolean.valueOf(this.f242133g), Boolean.valueOf(m00Var.f242133g)) && oy0.f.a(Boolean.valueOf(this.f242134h), Boolean.valueOf(m00Var.f242134h)) && oy0.f.a(Boolean.valueOf(this.f242135i), Boolean.valueOf(m00Var.f242135i)) && oy0.f.a(Boolean.valueOf(this.f242136m), Boolean.valueOf(m00Var.f242136m)) && oy0.f.a(Boolean.valueOf(this.f242137n), Boolean.valueOf(m00Var.f242137n)) && oy0.f.a(Boolean.valueOf(this.f242138o), Boolean.valueOf(m00Var.f242138o)) && oy0.f.a(Boolean.valueOf(this.f242139p), Boolean.valueOf(m00Var.f242139p)) && oy0.f.a(Boolean.valueOf(this.f242140q), Boolean.valueOf(m00Var.f242140q)) && oy0.f.a(Boolean.valueOf(this.f242141r), Boolean.valueOf(m00Var.f242141r));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new m00();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f242142s;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.a(1, this.f242130d);
            }
            if (zArr[9]) {
                aVar.a(9, this.f242131e);
            }
            if (zArr[10]) {
                aVar.a(10, this.f242132f);
            }
            if (zArr[11]) {
                aVar.a(11, this.f242133g);
            }
            if (zArr[12]) {
                aVar.a(12, this.f242134h);
            }
            if (zArr[13]) {
                aVar.a(13, this.f242135i);
            }
            if (zArr[14]) {
                aVar.a(14, this.f242136m);
            }
            if (zArr[15]) {
                aVar.a(15, this.f242137n);
            }
            if (zArr[16]) {
                aVar.a(16, this.f242138o);
            }
            if (zArr[17]) {
                aVar.a(17, this.f242139p);
            }
            if (zArr[18]) {
                aVar.a(18, this.f242140q);
            }
            if (!zArr[19]) {
                return 0;
            }
            aVar.a(19, this.f242141r);
            return 0;
        }
        if (i16 == 1) {
            int iA = zArr[1] ? 0 + gl5.a.a(1, this.f242130d) : 0;
            if (zArr[9]) {
                iA += gl5.a.a(9, this.f242131e);
            }
            if (zArr[10]) {
                iA += gl5.a.a(10, this.f242132f);
            }
            if (zArr[11]) {
                iA += gl5.a.a(11, this.f242133g);
            }
            if (zArr[12]) {
                iA += gl5.a.a(12, this.f242134h);
            }
            if (zArr[13]) {
                iA += gl5.a.a(13, this.f242135i);
            }
            if (zArr[14]) {
                iA += gl5.a.a(14, this.f242136m);
            }
            if (zArr[15]) {
                iA += gl5.a.a(15, this.f242137n);
            }
            if (zArr[16]) {
                iA += gl5.a.a(16, this.f242138o);
            }
            if (zArr[17]) {
                iA += gl5.a.a(17, this.f242139p);
            }
            if (zArr[18]) {
                iA += gl5.a.a(18, this.f242140q);
            }
            return zArr[19] ? iA + gl5.a.a(19, this.f242141r) : iA;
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
            this.f242130d = aVar3.c(iIntValue);
            zArr[1] = true;
            return 0;
        }
        switch (iIntValue) {
            case 9:
                this.f242131e = aVar3.c(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f242132f = aVar3.c(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f242133g = aVar3.c(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f242134h = aVar3.c(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f242135i = aVar3.c(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f242136m = aVar3.c(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                this.f242137n = aVar3.c(iIntValue);
                zArr[15] = true;
                return 0;
            case 16:
                this.f242138o = aVar3.c(iIntValue);
                zArr[16] = true;
                return 0;
            case 17:
                this.f242139p = aVar3.c(iIntValue);
                zArr[17] = true;
                return 0;
            case 18:
                this.f242140q = aVar3.c(iIntValue);
                zArr[18] = true;
                return 0;
            case 19:
                this.f242141r = aVar3.c(iIntValue);
                zArr[19] = true;
                return 0;
            default:
                return -1;
        }
    }
}
