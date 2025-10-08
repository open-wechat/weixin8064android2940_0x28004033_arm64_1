package gf5;

/* loaded from: classes2.dex */
public class e60 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f239538d;

    /* renamed from: e, reason: collision with root package name */
    public String f239539e;

    /* renamed from: f, reason: collision with root package name */
    public String f239540f;

    /* renamed from: g, reason: collision with root package name */
    public String f239541g;

    /* renamed from: h, reason: collision with root package name */
    public String f239542h;

    /* renamed from: i, reason: collision with root package name */
    public long f239543i;

    /* renamed from: m, reason: collision with root package name */
    public final boolean[] f239544m = new boolean[7];

    static {
        new e60();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public e60 parseFrom(byte[] bArr) {
        return (e60) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e60)) {
            return false;
        }
        e60 e60Var = (e60) fVar;
        return oy0.f.a(this.f239538d, e60Var.f239538d) && oy0.f.a(this.f239539e, e60Var.f239539e) && oy0.f.a(this.f239540f, e60Var.f239540f) && oy0.f.a(this.f239541g, e60Var.f239541g) && oy0.f.a(this.f239542h, e60Var.f239542h) && oy0.f.a(Long.valueOf(this.f239543i), Long.valueOf(e60Var.f239543i));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new e60();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iJ = 0;
        boolean[] zArr = this.f239544m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f239538d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f239539e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f239540f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            String str4 = this.f239541g;
            if (str4 != null && zArr[4]) {
                aVar.j(4, str4);
            }
            String str5 = this.f239542h;
            if (str5 != null && zArr[5]) {
                aVar.j(5, str5);
            }
            if (zArr[6]) {
                aVar.h(6, this.f239543i);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f239538d;
            if (str6 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str6);
            }
            String str7 = this.f239539e;
            if (str7 != null && zArr[2]) {
                iJ += gl5.a.j(2, str7);
            }
            String str8 = this.f239540f;
            if (str8 != null && zArr[3]) {
                iJ += gl5.a.j(3, str8);
            }
            String str9 = this.f239541g;
            if (str9 != null && zArr[4]) {
                iJ += gl5.a.j(4, str9);
            }
            String str10 = this.f239542h;
            if (str10 != null && zArr[5]) {
                iJ += gl5.a.j(5, str10);
            }
            return zArr[6] ? iJ + gl5.a.h(6, this.f239543i) : iJ;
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
                this.f239538d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f239539e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f239540f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f239541g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f239542h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f239543i = aVar3.i(iIntValue);
                zArr[6] = true;
                return 0;
            default:
                return -1;
        }
    }
}
