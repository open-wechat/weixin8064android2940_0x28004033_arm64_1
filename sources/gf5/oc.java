package gf5;

/* loaded from: classes2.dex */
public class oc extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f243003d;

    /* renamed from: e, reason: collision with root package name */
    public String f243004e;

    /* renamed from: f, reason: collision with root package name */
    public int f243005f;

    /* renamed from: g, reason: collision with root package name */
    public int f243006g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f243007h = new boolean[5];

    static {
        new oc();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public oc parseFrom(byte[] bArr) {
        return (oc) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof oc)) {
            return false;
        }
        oc ocVar = (oc) fVar;
        return oy0.f.a(this.f243003d, ocVar.f243003d) && oy0.f.a(this.f243004e, ocVar.f243004e) && oy0.f.a(Integer.valueOf(this.f243005f), Integer.valueOf(ocVar.f243005f)) && oy0.f.a(Integer.valueOf(this.f243006g), Integer.valueOf(ocVar.f243006g));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new oc();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        boolean[] zArr = this.f243007h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f243003d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f243004e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            if (zArr[3]) {
                aVar.e(3, this.f243005f);
            }
            if (zArr[4]) {
                aVar.e(4, this.f243006g);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f243003d;
            if (str3 != null && zArr[1]) {
                iE = 0 + gl5.a.j(1, str3);
            }
            String str4 = this.f243004e;
            if (str4 != null && zArr[2]) {
                iE += gl5.a.j(2, str4);
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f243005f);
            }
            return zArr[4] ? iE + gl5.a.e(4, this.f243006g) : iE;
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
            this.f243003d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f243004e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f243005f = aVar3.g(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f243006g = aVar3.g(iIntValue);
        zArr[4] = true;
        return 0;
    }
}
