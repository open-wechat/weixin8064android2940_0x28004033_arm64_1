package gf5;

/* loaded from: classes2.dex */
public class uc extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f244982d;

    /* renamed from: e, reason: collision with root package name */
    public int f244983e;

    /* renamed from: f, reason: collision with root package name */
    public int f244984f;

    /* renamed from: g, reason: collision with root package name */
    public String f244985g;

    /* renamed from: h, reason: collision with root package name */
    public String f244986h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f244987i = new boolean[6];

    static {
        new uc();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public uc parseFrom(byte[] bArr) {
        return (uc) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof uc)) {
            return false;
        }
        uc ucVar = (uc) fVar;
        return oy0.f.a(this.f244982d, ucVar.f244982d) && oy0.f.a(Integer.valueOf(this.f244983e), Integer.valueOf(ucVar.f244983e)) && oy0.f.a(Integer.valueOf(this.f244984f), Integer.valueOf(ucVar.f244984f)) && oy0.f.a(this.f244985g, ucVar.f244985g) && oy0.f.a(this.f244986h, ucVar.f244986h);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new uc();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iJ = 0;
        boolean[] zArr = this.f244987i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f244982d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.e(2, this.f244983e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f244984f);
            }
            String str2 = this.f244985g;
            if (str2 != null && zArr[4]) {
                aVar.j(4, str2);
            }
            String str3 = this.f244986h;
            if (str3 != null && zArr[5]) {
                aVar.j(5, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f244982d;
            if (str4 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str4);
            }
            if (zArr[2]) {
                iJ += gl5.a.e(2, this.f244983e);
            }
            if (zArr[3]) {
                iJ += gl5.a.e(3, this.f244984f);
            }
            String str5 = this.f244985g;
            if (str5 != null && zArr[4]) {
                iJ += gl5.a.j(4, str5);
            }
            String str6 = this.f244986h;
            return (str6 == null || !zArr[5]) ? iJ : iJ + gl5.a.j(5, str6);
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
            this.f244982d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f244983e = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f244984f = aVar3.g(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            this.f244985g = aVar3.k(iIntValue);
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.f244986h = aVar3.k(iIntValue);
        zArr[5] = true;
        return 0;
    }
}
