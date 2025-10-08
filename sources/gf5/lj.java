package gf5;

/* loaded from: classes2.dex */
public class lj extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f241992d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f241993e;

    /* renamed from: f, reason: collision with root package name */
    public String f241994f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f241995g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f241996h;

    /* renamed from: i, reason: collision with root package name */
    public int f241997i;

    /* renamed from: m, reason: collision with root package name */
    public final boolean[] f241998m = new boolean[7];

    static {
        new lj();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public lj parseFrom(byte[] bArr) {
        return (lj) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof lj)) {
            return false;
        }
        lj ljVar = (lj) fVar;
        return oy0.f.a(this.f241992d, ljVar.f241992d) && oy0.f.a(Boolean.valueOf(this.f241993e), Boolean.valueOf(ljVar.f241993e)) && oy0.f.a(this.f241994f, ljVar.f241994f) && oy0.f.a(Boolean.valueOf(this.f241995g), Boolean.valueOf(ljVar.f241995g)) && oy0.f.a(Boolean.valueOf(this.f241996h), Boolean.valueOf(ljVar.f241996h)) && oy0.f.a(Integer.valueOf(this.f241997i), Integer.valueOf(ljVar.f241997i));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new lj();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iA = 0;
        boolean[] zArr = this.f241998m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f241992d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.a(2, this.f241993e);
            }
            String str2 = this.f241994f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            if (zArr[4]) {
                aVar.a(4, this.f241995g);
            }
            if (zArr[5]) {
                aVar.a(5, this.f241996h);
            }
            if (zArr[6]) {
                aVar.e(6, this.f241997i);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f241992d;
            if (str3 != null && zArr[1]) {
                iA = 0 + gl5.a.j(1, str3);
            }
            if (zArr[2]) {
                iA += gl5.a.a(2, this.f241993e);
            }
            String str4 = this.f241994f;
            if (str4 != null && zArr[3]) {
                iA += gl5.a.j(3, str4);
            }
            if (zArr[4]) {
                iA += gl5.a.a(4, this.f241995g);
            }
            if (zArr[5]) {
                iA += gl5.a.a(5, this.f241996h);
            }
            return zArr[6] ? iA + gl5.a.e(6, this.f241997i) : iA;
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
                this.f241992d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f241993e = aVar3.c(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f241994f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f241995g = aVar3.c(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f241996h = aVar3.c(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f241997i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            default:
                return -1;
        }
    }
}
