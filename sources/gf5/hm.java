package gf5;

/* loaded from: classes2.dex */
public class hm extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f240753d;

    /* renamed from: e, reason: collision with root package name */
    public String f240754e;

    /* renamed from: f, reason: collision with root package name */
    public String f240755f;

    /* renamed from: g, reason: collision with root package name */
    public String f240756g;

    /* renamed from: h, reason: collision with root package name */
    public String f240757h;

    /* renamed from: i, reason: collision with root package name */
    public String f240758i;

    /* renamed from: m, reason: collision with root package name */
    public final boolean[] f240759m = new boolean[7];

    static {
        new hm();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public hm parseFrom(byte[] bArr) {
        return (hm) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof hm)) {
            return false;
        }
        hm hmVar = (hm) fVar;
        return oy0.f.a(this.f240753d, hmVar.f240753d) && oy0.f.a(this.f240754e, hmVar.f240754e) && oy0.f.a(this.f240755f, hmVar.f240755f) && oy0.f.a(this.f240756g, hmVar.f240756g) && oy0.f.a(this.f240757h, hmVar.f240757h) && oy0.f.a(this.f240758i, hmVar.f240758i);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new hm();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iJ = 0;
        boolean[] zArr = this.f240759m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f240753d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f240754e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f240755f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            String str4 = this.f240756g;
            if (str4 != null && zArr[4]) {
                aVar.j(4, str4);
            }
            String str5 = this.f240757h;
            if (str5 != null && zArr[5]) {
                aVar.j(5, str5);
            }
            String str6 = this.f240758i;
            if (str6 != null && zArr[6]) {
                aVar.j(6, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f240753d;
            if (str7 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str7);
            }
            String str8 = this.f240754e;
            if (str8 != null && zArr[2]) {
                iJ += gl5.a.j(2, str8);
            }
            String str9 = this.f240755f;
            if (str9 != null && zArr[3]) {
                iJ += gl5.a.j(3, str9);
            }
            String str10 = this.f240756g;
            if (str10 != null && zArr[4]) {
                iJ += gl5.a.j(4, str10);
            }
            String str11 = this.f240757h;
            if (str11 != null && zArr[5]) {
                iJ += gl5.a.j(5, str11);
            }
            String str12 = this.f240758i;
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
                this.f240753d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f240754e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f240755f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f240756g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f240757h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f240758i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            default:
                return -1;
        }
    }
}
