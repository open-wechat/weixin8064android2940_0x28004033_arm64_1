package gf5;

/* loaded from: classes4.dex */
public class d30 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f239188d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f239189e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f239190f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f239191g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f239192h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f239193i;

    /* renamed from: m, reason: collision with root package name */
    public final boolean[] f239194m = new boolean[7];

    static {
        new d30();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public d30 parseFrom(byte[] bArr) {
        return (d30) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof d30)) {
            return false;
        }
        d30 d30Var = (d30) fVar;
        return oy0.f.a(Boolean.valueOf(this.f239188d), Boolean.valueOf(d30Var.f239188d)) && oy0.f.a(Boolean.valueOf(this.f239189e), Boolean.valueOf(d30Var.f239189e)) && oy0.f.a(Boolean.valueOf(this.f239190f), Boolean.valueOf(d30Var.f239190f)) && oy0.f.a(Boolean.valueOf(this.f239191g), Boolean.valueOf(d30Var.f239191g)) && oy0.f.a(Boolean.valueOf(this.f239192h), Boolean.valueOf(d30Var.f239192h)) && oy0.f.a(Boolean.valueOf(this.f239193i), Boolean.valueOf(d30Var.f239193i));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new d30();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f239194m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.a(1, this.f239188d);
            }
            if (zArr[2]) {
                aVar.a(2, this.f239189e);
            }
            if (zArr[3]) {
                aVar.a(3, this.f239190f);
            }
            if (zArr[4]) {
                aVar.a(4, this.f239191g);
            }
            if (zArr[5]) {
                aVar.a(5, this.f239192h);
            }
            if (zArr[6]) {
                aVar.a(6, this.f239193i);
            }
            return 0;
        }
        if (i16 == 1) {
            int iA = zArr[1] ? 0 + gl5.a.a(1, this.f239188d) : 0;
            if (zArr[2]) {
                iA += gl5.a.a(2, this.f239189e);
            }
            if (zArr[3]) {
                iA += gl5.a.a(3, this.f239190f);
            }
            if (zArr[4]) {
                iA += gl5.a.a(4, this.f239191g);
            }
            if (zArr[5]) {
                iA += gl5.a.a(5, this.f239192h);
            }
            return zArr[6] ? iA + gl5.a.a(6, this.f239193i) : iA;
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
                this.f239188d = aVar3.c(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f239189e = aVar3.c(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f239190f = aVar3.c(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f239191g = aVar3.c(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f239192h = aVar3.c(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f239193i = aVar3.c(iIntValue);
                zArr[6] = true;
                return 0;
            default:
                return -1;
        }
    }
}
