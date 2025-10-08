package gf5;

/* loaded from: classes2.dex */
public class os extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f243140d;

    /* renamed from: e, reason: collision with root package name */
    public String f243141e;

    /* renamed from: f, reason: collision with root package name */
    public int f243142f;

    /* renamed from: g, reason: collision with root package name */
    public String f243143g;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f243144h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f243145i = new boolean[6];

    static {
        new os();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public os parseFrom(byte[] bArr) {
        return (os) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof os)) {
            return false;
        }
        os osVar = (os) fVar;
        return oy0.f.a(Long.valueOf(this.f243140d), Long.valueOf(osVar.f243140d)) && oy0.f.a(this.f243141e, osVar.f243141e) && oy0.f.a(Integer.valueOf(this.f243142f), Integer.valueOf(osVar.f243142f)) && oy0.f.a(this.f243143g, osVar.f243143g) && oy0.f.a(this.f243144h, osVar.f243144h);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new os();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f243145i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f243140d);
            }
            String str = this.f243141e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            if (zArr[3]) {
                aVar.e(3, this.f243142f);
            }
            String str2 = this.f243143g;
            if (str2 != null && zArr[4]) {
                aVar.j(4, str2);
            }
            com.tencent.mm.protobuf.g gVar = this.f243144h;
            if (gVar != null && zArr[5]) {
                aVar.b(5, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? 0 + gl5.a.h(1, this.f243140d) : 0;
            String str3 = this.f243141e;
            if (str3 != null && zArr[2]) {
                iH += gl5.a.j(2, str3);
            }
            if (zArr[3]) {
                iH += gl5.a.e(3, this.f243142f);
            }
            String str4 = this.f243143g;
            if (str4 != null && zArr[4]) {
                iH += gl5.a.j(4, str4);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f243144h;
            return (gVar2 == null || !zArr[5]) ? iH : iH + gl5.a.b(5, gVar2);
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
            this.f243140d = aVar3.i(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f243141e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f243142f = aVar3.g(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            this.f243143g = aVar3.k(iIntValue);
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.f243144h = aVar3.d(iIntValue);
        zArr[5] = true;
        return 0;
    }
}
