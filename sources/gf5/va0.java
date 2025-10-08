package gf5;

/* loaded from: classes2.dex */
public class va0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f245343d;

    /* renamed from: e, reason: collision with root package name */
    public int f245344e;

    /* renamed from: f, reason: collision with root package name */
    public String f245345f;

    /* renamed from: g, reason: collision with root package name */
    public int f245346g;

    /* renamed from: h, reason: collision with root package name */
    public float f245347h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f245348i = new boolean[6];

    static {
        new va0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public va0 parseFrom(byte[] bArr) {
        return (va0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof va0)) {
            return false;
        }
        va0 va0Var = (va0) fVar;
        return oy0.f.a(Integer.valueOf(this.f245343d), Integer.valueOf(va0Var.f245343d)) && oy0.f.a(Integer.valueOf(this.f245344e), Integer.valueOf(va0Var.f245344e)) && oy0.f.a(this.f245345f, va0Var.f245345f) && oy0.f.a(Integer.valueOf(this.f245346g), Integer.valueOf(va0Var.f245346g)) && oy0.f.a(Float.valueOf(this.f245347h), Float.valueOf(va0Var.f245347h));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new va0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f245348i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f245343d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f245344e);
            }
            String str = this.f245345f;
            if (str != null && zArr[3]) {
                aVar.j(3, str);
            }
            if (zArr[4]) {
                aVar.e(4, this.f245346g);
            }
            if (zArr[5]) {
                aVar.d(5, this.f245347h);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f245343d) : 0;
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f245344e);
            }
            String str2 = this.f245345f;
            if (str2 != null && zArr[3]) {
                iE += gl5.a.j(3, str2);
            }
            if (zArr[4]) {
                iE += gl5.a.e(4, this.f245346g);
            }
            return zArr[5] ? iE + gl5.a.d(5, this.f245347h) : iE;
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
            this.f245343d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f245344e = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f245345f = aVar3.k(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            this.f245346g = aVar3.g(iIntValue);
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.f245347h = aVar3.f(iIntValue);
        zArr[5] = true;
        return 0;
    }
}
