package gf5;

/* loaded from: classes2.dex */
public class sp extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f244367d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f244368e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f244369f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f244370g;

    /* renamed from: h, reason: collision with root package name */
    public int f244371h;

    /* renamed from: i, reason: collision with root package name */
    public int f244372i;

    /* renamed from: m, reason: collision with root package name */
    public int f244373m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean[] f244374n = new boolean[8];

    static {
        new sp();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public sp parseFrom(byte[] bArr) {
        return (sp) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sp)) {
            return false;
        }
        sp spVar = (sp) fVar;
        return oy0.f.a(Boolean.valueOf(this.f244367d), Boolean.valueOf(spVar.f244367d)) && oy0.f.a(Boolean.valueOf(this.f244368e), Boolean.valueOf(spVar.f244368e)) && oy0.f.a(Boolean.valueOf(this.f244369f), Boolean.valueOf(spVar.f244369f)) && oy0.f.a(Boolean.valueOf(this.f244370g), Boolean.valueOf(spVar.f244370g)) && oy0.f.a(Integer.valueOf(this.f244371h), Integer.valueOf(spVar.f244371h)) && oy0.f.a(Integer.valueOf(this.f244372i), Integer.valueOf(spVar.f244372i)) && oy0.f.a(Integer.valueOf(this.f244373m), Integer.valueOf(spVar.f244373m));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new sp();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f244374n;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.a(1, this.f244367d);
            }
            if (zArr[2]) {
                aVar.a(2, this.f244368e);
            }
            if (zArr[3]) {
                aVar.a(3, this.f244369f);
            }
            if (zArr[4]) {
                aVar.a(4, this.f244370g);
            }
            if (zArr[5]) {
                aVar.e(5, this.f244371h);
            }
            if (zArr[6]) {
                aVar.e(6, this.f244372i);
            }
            if (zArr[7]) {
                aVar.e(7, this.f244373m);
            }
            return 0;
        }
        if (i16 == 1) {
            int iA = zArr[1] ? 0 + gl5.a.a(1, this.f244367d) : 0;
            if (zArr[2]) {
                iA += gl5.a.a(2, this.f244368e);
            }
            if (zArr[3]) {
                iA += gl5.a.a(3, this.f244369f);
            }
            if (zArr[4]) {
                iA += gl5.a.a(4, this.f244370g);
            }
            if (zArr[5]) {
                iA += gl5.a.e(5, this.f244371h);
            }
            if (zArr[6]) {
                iA += gl5.a.e(6, this.f244372i);
            }
            return zArr[7] ? iA + gl5.a.e(7, this.f244373m) : iA;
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
                this.f244367d = aVar3.c(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f244368e = aVar3.c(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f244369f = aVar3.c(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f244370g = aVar3.c(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f244371h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f244372i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f244373m = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            default:
                return -1;
        }
    }
}
