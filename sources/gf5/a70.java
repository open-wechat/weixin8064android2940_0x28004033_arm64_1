package gf5;

/* loaded from: classes2.dex */
public class a70 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f238171d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f238172e;

    /* renamed from: f, reason: collision with root package name */
    public long f238173f;

    /* renamed from: g, reason: collision with root package name */
    public String f238174g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f238175h = new boolean[5];

    static {
        new a70();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public a70 parseFrom(byte[] bArr) {
        return (a70) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a70)) {
            return false;
        }
        a70 a70Var = (a70) fVar;
        return oy0.f.a(Boolean.valueOf(this.f238171d), Boolean.valueOf(a70Var.f238171d)) && oy0.f.a(Boolean.valueOf(this.f238172e), Boolean.valueOf(a70Var.f238172e)) && oy0.f.a(Long.valueOf(this.f238173f), Long.valueOf(a70Var.f238173f)) && oy0.f.a(this.f238174g, a70Var.f238174g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new a70();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f238175h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.a(1, this.f238171d);
            }
            if (zArr[2]) {
                aVar.a(2, this.f238172e);
            }
            if (zArr[3]) {
                aVar.h(3, this.f238173f);
            }
            String str = this.f238174g;
            if (str != null && zArr[4]) {
                aVar.j(4, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iA = zArr[1] ? 0 + gl5.a.a(1, this.f238171d) : 0;
            if (zArr[2]) {
                iA += gl5.a.a(2, this.f238172e);
            }
            if (zArr[3]) {
                iA += gl5.a.h(3, this.f238173f);
            }
            String str2 = this.f238174g;
            return (str2 == null || !zArr[4]) ? iA : iA + gl5.a.j(4, str2);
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
            this.f238171d = aVar3.c(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f238172e = aVar3.c(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f238173f = aVar3.i(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f238174g = aVar3.k(iIntValue);
        zArr[4] = true;
        return 0;
    }
}
