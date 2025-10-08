package gf5;

/* loaded from: classes2.dex */
public class mz extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f242551d;

    /* renamed from: e, reason: collision with root package name */
    public String f242552e;

    /* renamed from: f, reason: collision with root package name */
    public String f242553f;

    /* renamed from: g, reason: collision with root package name */
    public String f242554g;

    /* renamed from: h, reason: collision with root package name */
    public int f242555h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f242556i = new boolean[6];

    static {
        new mz();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public mz parseFrom(byte[] bArr) {
        return (mz) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof mz)) {
            return false;
        }
        mz mzVar = (mz) fVar;
        return oy0.f.a(this.f242551d, mzVar.f242551d) && oy0.f.a(this.f242552e, mzVar.f242552e) && oy0.f.a(this.f242553f, mzVar.f242553f) && oy0.f.a(this.f242554g, mzVar.f242554g) && oy0.f.a(Integer.valueOf(this.f242555h), Integer.valueOf(mzVar.f242555h));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new mz();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iJ = 0;
        boolean[] zArr = this.f242556i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f242551d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f242552e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f242553f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            String str4 = this.f242554g;
            if (str4 != null && zArr[4]) {
                aVar.j(4, str4);
            }
            if (zArr[5]) {
                aVar.e(5, this.f242555h);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f242551d;
            if (str5 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str5);
            }
            String str6 = this.f242552e;
            if (str6 != null && zArr[2]) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.f242553f;
            if (str7 != null && zArr[3]) {
                iJ += gl5.a.j(3, str7);
            }
            String str8 = this.f242554g;
            if (str8 != null && zArr[4]) {
                iJ += gl5.a.j(4, str8);
            }
            return zArr[5] ? iJ + gl5.a.e(5, this.f242555h) : iJ;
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
            this.f242551d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f242552e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f242553f = aVar3.k(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            this.f242554g = aVar3.k(iIntValue);
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.f242555h = aVar3.g(iIntValue);
        zArr[5] = true;
        return 0;
    }
}
