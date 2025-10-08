package gf5;

/* loaded from: classes2.dex */
public class bf extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f238600d;

    /* renamed from: e, reason: collision with root package name */
    public String f238601e;

    /* renamed from: f, reason: collision with root package name */
    public long f238602f;

    /* renamed from: g, reason: collision with root package name */
    public int f238603g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f238604h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f238605i = new boolean[6];

    static {
        new bf();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public bf parseFrom(byte[] bArr) {
        return (bf) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof bf)) {
            return false;
        }
        bf bfVar = (bf) fVar;
        return oy0.f.a(Long.valueOf(this.f238600d), Long.valueOf(bfVar.f238600d)) && oy0.f.a(this.f238601e, bfVar.f238601e) && oy0.f.a(Long.valueOf(this.f238602f), Long.valueOf(bfVar.f238602f)) && oy0.f.a(Integer.valueOf(this.f238603g), Integer.valueOf(bfVar.f238603g)) && oy0.f.a(Boolean.valueOf(this.f238604h), Boolean.valueOf(bfVar.f238604h));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new bf();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f238605i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f238600d);
            }
            String str = this.f238601e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            if (zArr[3]) {
                aVar.h(3, this.f238602f);
            }
            if (zArr[4]) {
                aVar.e(4, this.f238603g);
            }
            if (zArr[5]) {
                aVar.a(5, this.f238604h);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? 0 + gl5.a.h(1, this.f238600d) : 0;
            String str2 = this.f238601e;
            if (str2 != null && zArr[2]) {
                iH += gl5.a.j(2, str2);
            }
            if (zArr[3]) {
                iH += gl5.a.h(3, this.f238602f);
            }
            if (zArr[4]) {
                iH += gl5.a.e(4, this.f238603g);
            }
            return zArr[5] ? iH + gl5.a.a(5, this.f238604h) : iH;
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
            this.f238600d = aVar3.i(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f238601e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f238602f = aVar3.i(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            this.f238603g = aVar3.g(iIntValue);
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.f238604h = aVar3.c(iIntValue);
        zArr[5] = true;
        return 0;
    }
}
