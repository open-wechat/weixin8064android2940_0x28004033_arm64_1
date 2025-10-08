package gf5;

/* loaded from: classes4.dex */
public class b2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f238455d;

    /* renamed from: e, reason: collision with root package name */
    public String f238456e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f238457f;

    /* renamed from: g, reason: collision with root package name */
    public int f238458g;

    /* renamed from: h, reason: collision with root package name */
    public int f238459h;

    /* renamed from: i, reason: collision with root package name */
    public String f238460i;

    /* renamed from: m, reason: collision with root package name */
    public final boolean[] f238461m = new boolean[7];

    static {
        new b2();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public b2 parseFrom(byte[] bArr) {
        return (b2) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof b2)) {
            return false;
        }
        b2 b2Var = (b2) fVar;
        return oy0.f.a(Integer.valueOf(this.f238455d), Integer.valueOf(b2Var.f238455d)) && oy0.f.a(this.f238456e, b2Var.f238456e) && oy0.f.a(this.f238457f, b2Var.f238457f) && oy0.f.a(Integer.valueOf(this.f238458g), Integer.valueOf(b2Var.f238458g)) && oy0.f.a(Integer.valueOf(this.f238459h), Integer.valueOf(b2Var.f238459h)) && oy0.f.a(this.f238460i, b2Var.f238460i);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new b2();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f238461m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f238455d);
            }
            String str = this.f238456e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            com.tencent.mm.protobuf.g gVar = this.f238457f;
            if (gVar != null && zArr[3]) {
                aVar.b(3, gVar);
            }
            if (zArr[4]) {
                aVar.e(4, this.f238458g);
            }
            if (zArr[5]) {
                aVar.e(5, this.f238459h);
            }
            String str2 = this.f238460i;
            if (str2 != null && zArr[6]) {
                aVar.j(6, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f238455d) : 0;
            String str3 = this.f238456e;
            if (str3 != null && zArr[2]) {
                iE += gl5.a.j(2, str3);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f238457f;
            if (gVar2 != null && zArr[3]) {
                iE += gl5.a.b(3, gVar2);
            }
            if (zArr[4]) {
                iE += gl5.a.e(4, this.f238458g);
            }
            if (zArr[5]) {
                iE += gl5.a.e(5, this.f238459h);
            }
            String str4 = this.f238460i;
            return (str4 == null || !zArr[6]) ? iE : iE + gl5.a.j(6, str4);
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
                this.f238455d = aVar3.g(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f238456e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f238457f = aVar3.d(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f238458g = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f238459h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f238460i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            default:
                return -1;
        }
    }
}
