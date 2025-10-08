package gf5;

/* loaded from: classes2.dex */
public class xv extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f246217d;

    /* renamed from: e, reason: collision with root package name */
    public String f246218e;

    /* renamed from: f, reason: collision with root package name */
    public String f246219f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f246220g = new boolean[4];

    static {
        new xv();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public xv parseFrom(byte[] bArr) {
        return (xv) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xv)) {
            return false;
        }
        xv xvVar = (xv) fVar;
        return oy0.f.a(Integer.valueOf(this.f246217d), Integer.valueOf(xvVar.f246217d)) && oy0.f.a(this.f246218e, xvVar.f246218e) && oy0.f.a(this.f246219f, xvVar.f246219f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new xv();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f246220g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f246217d);
            }
            String str = this.f246218e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            String str2 = this.f246219f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f246217d) : 0;
            String str3 = this.f246218e;
            if (str3 != null && zArr[2]) {
                iE += gl5.a.j(2, str3);
            }
            String str4 = this.f246219f;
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
            this.f246217d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f246218e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f246219f = aVar3.k(iIntValue);
        zArr[3] = true;
        return 0;
    }
}
