package gf5;

/* loaded from: classes2.dex */
public class z0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f246510d;

    /* renamed from: e, reason: collision with root package name */
    public String f246511e;

    /* renamed from: f, reason: collision with root package name */
    public String f246512f;

    /* renamed from: g, reason: collision with root package name */
    public String f246513g;

    /* renamed from: h, reason: collision with root package name */
    public String f246514h;

    /* renamed from: i, reason: collision with root package name */
    public String f246515i;

    /* renamed from: m, reason: collision with root package name */
    public final boolean[] f246516m = new boolean[7];

    static {
        new z0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public z0 parseFrom(byte[] bArr) {
        return (z0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof z0)) {
            return false;
        }
        z0 z0Var = (z0) fVar;
        return oy0.f.a(this.f246510d, z0Var.f246510d) && oy0.f.a(this.f246511e, z0Var.f246511e) && oy0.f.a(this.f246512f, z0Var.f246512f) && oy0.f.a(this.f246513g, z0Var.f246513g) && oy0.f.a(this.f246514h, z0Var.f246514h) && oy0.f.a(this.f246515i, z0Var.f246515i);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new z0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iJ = 0;
        boolean[] zArr = this.f246516m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f246510d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f246511e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f246512f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            String str4 = this.f246513g;
            if (str4 != null && zArr[4]) {
                aVar.j(4, str4);
            }
            String str5 = this.f246514h;
            if (str5 != null && zArr[5]) {
                aVar.j(5, str5);
            }
            String str6 = this.f246515i;
            if (str6 != null && zArr[6]) {
                aVar.j(6, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f246510d;
            if (str7 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str7);
            }
            String str8 = this.f246511e;
            if (str8 != null && zArr[2]) {
                iJ += gl5.a.j(2, str8);
            }
            String str9 = this.f246512f;
            if (str9 != null && zArr[3]) {
                iJ += gl5.a.j(3, str9);
            }
            String str10 = this.f246513g;
            if (str10 != null && zArr[4]) {
                iJ += gl5.a.j(4, str10);
            }
            String str11 = this.f246514h;
            if (str11 != null && zArr[5]) {
                iJ += gl5.a.j(5, str11);
            }
            String str12 = this.f246515i;
            return (str12 == null || !zArr[6]) ? iJ : iJ + gl5.a.j(6, str12);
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
                this.f246510d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f246511e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f246512f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f246513g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f246514h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f246515i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            default:
                return -1;
        }
    }
}
