package gf5;

/* loaded from: classes2.dex */
public class xp extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f246172d;

    /* renamed from: e, reason: collision with root package name */
    public String f246173e;

    /* renamed from: f, reason: collision with root package name */
    public String f246174f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f246175g = new boolean[4];

    static {
        new xp();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public xp parseFrom(byte[] bArr) {
        return (xp) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xp)) {
            return false;
        }
        xp xpVar = (xp) fVar;
        return oy0.f.a(Integer.valueOf(this.f246172d), Integer.valueOf(xpVar.f246172d)) && oy0.f.a(this.f246173e, xpVar.f246173e) && oy0.f.a(this.f246174f, xpVar.f246174f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new xp();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f246175g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f246172d);
            }
            String str = this.f246173e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            String str2 = this.f246174f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f246172d) : 0;
            String str3 = this.f246173e;
            if (str3 != null && zArr[2]) {
                iE += gl5.a.j(2, str3);
            }
            String str4 = this.f246174f;
            return (str4 == null || !zArr[3]) ? iE : iE + gl5.a.j(3, str4);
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
            this.f246172d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f246173e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f246174f = aVar3.k(iIntValue);
        zArr[3] = true;
        return 0;
    }
}
