package gf5;

/* loaded from: classes8.dex */
public class b6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f238488d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f238489e;

    /* renamed from: f, reason: collision with root package name */
    public int f238490f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f238491g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f238492h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f238493i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f238494m;

    /* renamed from: n, reason: collision with root package name */
    public String f238495n;

    /* renamed from: o, reason: collision with root package name */
    public String f238496o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean[] f238497p = new boolean[10];

    static {
        new b6();
    }

    public String b() {
        return this.f238497p[1] ? this.f238488d : "";
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public b6 parseFrom(byte[] bArr) {
        return (b6) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof b6)) {
            return false;
        }
        b6 b6Var = (b6) fVar;
        return oy0.f.a(this.f238488d, b6Var.f238488d) && oy0.f.a(Boolean.valueOf(this.f238489e), Boolean.valueOf(b6Var.f238489e)) && oy0.f.a(Integer.valueOf(this.f238490f), Integer.valueOf(b6Var.f238490f)) && oy0.f.a(Boolean.valueOf(this.f238491g), Boolean.valueOf(b6Var.f238491g)) && oy0.f.a(Boolean.valueOf(this.f238492h), Boolean.valueOf(b6Var.f238492h)) && oy0.f.a(Boolean.valueOf(this.f238493i), Boolean.valueOf(b6Var.f238493i)) && oy0.f.a(Boolean.valueOf(this.f238494m), Boolean.valueOf(b6Var.f238494m)) && oy0.f.a(this.f238495n, b6Var.f238495n) && oy0.f.a(this.f238496o, b6Var.f238496o);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new b6();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iJ = 0;
        boolean[] zArr = this.f238497p;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f238488d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.a(2, this.f238489e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f238490f);
            }
            if (zArr[4]) {
                aVar.a(4, this.f238491g);
            }
            if (zArr[5]) {
                aVar.a(5, this.f238492h);
            }
            if (zArr[6]) {
                aVar.a(6, this.f238493i);
            }
            if (zArr[7]) {
                aVar.a(7, this.f238494m);
            }
            String str2 = this.f238495n;
            if (str2 != null && zArr[8]) {
                aVar.j(8, str2);
            }
            String str3 = this.f238496o;
            if (str3 != null && zArr[9]) {
                aVar.j(9, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f238488d;
            if (str4 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str4);
            }
            if (zArr[2]) {
                iJ += gl5.a.a(2, this.f238489e);
            }
            if (zArr[3]) {
                iJ += gl5.a.e(3, this.f238490f);
            }
            if (zArr[4]) {
                iJ += gl5.a.a(4, this.f238491g);
            }
            if (zArr[5]) {
                iJ += gl5.a.a(5, this.f238492h);
            }
            if (zArr[6]) {
                iJ += gl5.a.a(6, this.f238493i);
            }
            if (zArr[7]) {
                iJ += gl5.a.a(7, this.f238494m);
            }
            String str5 = this.f238495n;
            if (str5 != null && zArr[8]) {
                iJ += gl5.a.j(8, str5);
            }
            String str6 = this.f238496o;
            return (str6 == null || !zArr[9]) ? iJ : iJ + gl5.a.j(9, str6);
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
                this.f238488d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f238489e = aVar3.c(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f238490f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f238491g = aVar3.c(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f238492h = aVar3.c(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f238493i = aVar3.c(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f238494m = aVar3.c(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f238495n = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f238496o = aVar3.k(iIntValue);
                zArr[9] = true;
                return 0;
            default:
                return -1;
        }
    }
}
