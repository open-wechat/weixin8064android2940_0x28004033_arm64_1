package gf5;

/* loaded from: classes2.dex */
public class fo extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f240079d;

    /* renamed from: e, reason: collision with root package name */
    public int f240080e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f240081f;

    /* renamed from: g, reason: collision with root package name */
    public String f240082g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f240083h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f240084i = new boolean[6];

    static {
        new fo();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public fo parseFrom(byte[] bArr) {
        return (fo) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fo)) {
            return false;
        }
        fo foVar = (fo) fVar;
        return oy0.f.a(this.f240079d, foVar.f240079d) && oy0.f.a(Integer.valueOf(this.f240080e), Integer.valueOf(foVar.f240080e)) && oy0.f.a(Boolean.valueOf(this.f240081f), Boolean.valueOf(foVar.f240081f)) && oy0.f.a(this.f240082g, foVar.f240082g) && oy0.f.a(Boolean.valueOf(this.f240083h), Boolean.valueOf(foVar.f240083h));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new fo();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iJ = 0;
        boolean[] zArr = this.f240084i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f240079d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.e(2, this.f240080e);
            }
            if (zArr[3]) {
                aVar.a(3, this.f240081f);
            }
            String str2 = this.f240082g;
            if (str2 != null && zArr[4]) {
                aVar.j(4, str2);
            }
            if (zArr[5]) {
                aVar.a(5, this.f240083h);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f240079d;
            if (str3 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str3);
            }
            if (zArr[2]) {
                iJ += gl5.a.e(2, this.f240080e);
            }
            if (zArr[3]) {
                iJ += gl5.a.a(3, this.f240081f);
            }
            String str4 = this.f240082g;
            if (str4 != null && zArr[4]) {
                iJ += gl5.a.j(4, str4);
            }
            return zArr[5] ? iJ + gl5.a.a(5, this.f240083h) : iJ;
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
            this.f240079d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f240080e = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f240081f = aVar3.c(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            this.f240082g = aVar3.k(iIntValue);
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.f240083h = aVar3.c(iIntValue);
        zArr[5] = true;
        return 0;
    }
}
