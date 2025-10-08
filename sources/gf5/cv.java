package gf5;

/* loaded from: classes8.dex */
public class cv extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f239068d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f239069e;

    /* renamed from: f, reason: collision with root package name */
    public long f239070f;

    /* renamed from: g, reason: collision with root package name */
    public int f239071g;

    /* renamed from: h, reason: collision with root package name */
    public String f239072h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f239073i = new boolean[6];

    static {
        new cv();
    }

    public com.tencent.mm.protobuf.g b() {
        return this.f239073i[2] ? this.f239069e : com.tencent.mm.protobuf.g.f181695b;
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public cv parseFrom(byte[] bArr) {
        return (cv) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof cv)) {
            return false;
        }
        cv cvVar = (cv) fVar;
        return oy0.f.a(Integer.valueOf(this.f239068d), Integer.valueOf(cvVar.f239068d)) && oy0.f.a(this.f239069e, cvVar.f239069e) && oy0.f.a(Long.valueOf(this.f239070f), Long.valueOf(cvVar.f239070f)) && oy0.f.a(Integer.valueOf(this.f239071g), Integer.valueOf(cvVar.f239071g)) && oy0.f.a(this.f239072h, cvVar.f239072h);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new cv();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f239073i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f239068d);
            }
            com.tencent.mm.protobuf.g gVar = this.f239069e;
            if (gVar != null && zArr[2]) {
                aVar.b(2, gVar);
            }
            if (zArr[3]) {
                aVar.h(3, this.f239070f);
            }
            if (zArr[4]) {
                aVar.e(4, this.f239071g);
            }
            String str = this.f239072h;
            if (str != null && zArr[5]) {
                aVar.j(5, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f239068d) : 0;
            com.tencent.mm.protobuf.g gVar2 = this.f239069e;
            if (gVar2 != null && zArr[2]) {
                iE += gl5.a.b(2, gVar2);
            }
            if (zArr[3]) {
                iE += gl5.a.h(3, this.f239070f);
            }
            if (zArr[4]) {
                iE += gl5.a.e(4, this.f239071g);
            }
            String str2 = this.f239072h;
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
            this.f239068d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f239069e = aVar3.d(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f239070f = aVar3.i(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            this.f239071g = aVar3.g(iIntValue);
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.f239072h = aVar3.k(iIntValue);
        zArr[5] = true;
        return 0;
    }
}
