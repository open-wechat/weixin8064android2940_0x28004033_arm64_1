package gf5;

/* loaded from: classes2.dex */
public class n50 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f242649d;

    /* renamed from: e, reason: collision with root package name */
    public long f242650e;

    /* renamed from: f, reason: collision with root package name */
    public long f242651f;

    /* renamed from: g, reason: collision with root package name */
    public int f242652g;

    /* renamed from: h, reason: collision with root package name */
    public int f242653h;

    /* renamed from: i, reason: collision with root package name */
    public String f242654i;

    /* renamed from: m, reason: collision with root package name */
    public String f242655m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean[] f242656n = new boolean[8];

    static {
        new n50();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public n50 parseFrom(byte[] bArr) {
        return (n50) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof n50)) {
            return false;
        }
        n50 n50Var = (n50) fVar;
        return oy0.f.a(this.f242649d, n50Var.f242649d) && oy0.f.a(Long.valueOf(this.f242650e), Long.valueOf(n50Var.f242650e)) && oy0.f.a(Long.valueOf(this.f242651f), Long.valueOf(n50Var.f242651f)) && oy0.f.a(Integer.valueOf(this.f242652g), Integer.valueOf(n50Var.f242652g)) && oy0.f.a(Integer.valueOf(this.f242653h), Integer.valueOf(n50Var.f242653h)) && oy0.f.a(this.f242654i, n50Var.f242654i) && oy0.f.a(this.f242655m, n50Var.f242655m);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new n50();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iJ = 0;
        boolean[] zArr = this.f242656n;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f242649d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.h(2, this.f242650e);
            }
            if (zArr[3]) {
                aVar.h(3, this.f242651f);
            }
            if (zArr[4]) {
                aVar.e(4, this.f242652g);
            }
            if (zArr[5]) {
                aVar.e(5, this.f242653h);
            }
            String str2 = this.f242654i;
            if (str2 != null && zArr[6]) {
                aVar.j(6, str2);
            }
            String str3 = this.f242655m;
            if (str3 != null && zArr[7]) {
                aVar.j(7, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f242649d;
            if (str4 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str4);
            }
            if (zArr[2]) {
                iJ += gl5.a.h(2, this.f242650e);
            }
            if (zArr[3]) {
                iJ += gl5.a.h(3, this.f242651f);
            }
            if (zArr[4]) {
                iJ += gl5.a.e(4, this.f242652g);
            }
            if (zArr[5]) {
                iJ += gl5.a.e(5, this.f242653h);
            }
            String str5 = this.f242654i;
            if (str5 != null && zArr[6]) {
                iJ += gl5.a.j(6, str5);
            }
            String str6 = this.f242655m;
            return (str6 == null || !zArr[7]) ? iJ : iJ + gl5.a.j(7, str6);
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
                this.f242649d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f242650e = aVar3.i(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f242651f = aVar3.i(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f242652g = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f242653h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f242654i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f242655m = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            default:
                return -1;
        }
    }
}
