package gf5;

/* loaded from: classes4.dex */
public class tk extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f244721d;

    /* renamed from: e, reason: collision with root package name */
    public String f244722e;

    /* renamed from: f, reason: collision with root package name */
    public String f244723f;

    /* renamed from: g, reason: collision with root package name */
    public String f244724g;

    /* renamed from: h, reason: collision with root package name */
    public int f244725h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f244726i = new boolean[6];

    static {
        new tk();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public tk parseFrom(byte[] bArr) {
        return (tk) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof tk)) {
            return false;
        }
        tk tkVar = (tk) fVar;
        return oy0.f.a(this.f244721d, tkVar.f244721d) && oy0.f.a(this.f244722e, tkVar.f244722e) && oy0.f.a(this.f244723f, tkVar.f244723f) && oy0.f.a(this.f244724g, tkVar.f244724g) && oy0.f.a(Integer.valueOf(this.f244725h), Integer.valueOf(tkVar.f244725h));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new tk();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iJ = 0;
        boolean[] zArr = this.f244726i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f244721d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f244722e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f244723f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            String str4 = this.f244724g;
            if (str4 != null && zArr[4]) {
                aVar.j(4, str4);
            }
            if (zArr[5]) {
                aVar.e(5, this.f244725h);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f244721d;
            if (str5 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str5);
            }
            String str6 = this.f244722e;
            if (str6 != null && zArr[2]) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.f244723f;
            if (str7 != null && zArr[3]) {
                iJ += gl5.a.j(3, str7);
            }
            String str8 = this.f244724g;
            if (str8 != null && zArr[4]) {
                iJ += gl5.a.j(4, str8);
            }
            return zArr[5] ? iJ + gl5.a.e(5, this.f244725h) : iJ;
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
            this.f244721d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f244722e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f244723f = aVar3.k(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            this.f244724g = aVar3.k(iIntValue);
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.f244725h = aVar3.g(iIntValue);
        zArr[5] = true;
        return 0;
    }
}
