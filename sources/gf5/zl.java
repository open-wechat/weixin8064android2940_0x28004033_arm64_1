package gf5;

/* loaded from: classes2.dex */
public class zl extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f246689d;

    /* renamed from: e, reason: collision with root package name */
    public String f246690e;

    /* renamed from: f, reason: collision with root package name */
    public int f246691f;

    /* renamed from: g, reason: collision with root package name */
    public int f246692g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f246693h = new boolean[5];

    static {
        new zl();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public zl parseFrom(byte[] bArr) {
        return (zl) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zl)) {
            return false;
        }
        zl zlVar = (zl) fVar;
        return oy0.f.a(this.f246689d, zlVar.f246689d) && oy0.f.a(this.f246690e, zlVar.f246690e) && oy0.f.a(Integer.valueOf(this.f246691f), Integer.valueOf(zlVar.f246691f)) && oy0.f.a(Integer.valueOf(this.f246692g), Integer.valueOf(zlVar.f246692g));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new zl();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        boolean[] zArr = this.f246693h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f246689d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f246690e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            if (zArr[3]) {
                aVar.e(3, this.f246691f);
            }
            if (zArr[4]) {
                aVar.e(4, this.f246692g);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f246689d;
            if (str3 != null && zArr[1]) {
                iE = 0 + gl5.a.j(1, str3);
            }
            String str4 = this.f246690e;
            if (str4 != null && zArr[2]) {
                iE += gl5.a.j(2, str4);
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f246691f);
            }
            return zArr[4] ? iE + gl5.a.e(4, this.f246692g) : iE;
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
            this.f246689d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f246690e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f246691f = aVar3.g(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f246692g = aVar3.g(iIntValue);
        zArr[4] = true;
        return 0;
    }
}
