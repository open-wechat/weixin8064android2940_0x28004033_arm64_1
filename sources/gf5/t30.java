package gf5;

/* loaded from: classes2.dex */
public class t30 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public double f244514d;

    /* renamed from: e, reason: collision with root package name */
    public double f244515e;

    /* renamed from: f, reason: collision with root package name */
    public double f244516f;

    /* renamed from: g, reason: collision with root package name */
    public double f244517g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f244518h = new boolean[5];

    static {
        new t30();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public t30 parseFrom(byte[] bArr) {
        return (t30) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof t30)) {
            return false;
        }
        t30 t30Var = (t30) fVar;
        return oy0.f.a(Double.valueOf(this.f244514d), Double.valueOf(t30Var.f244514d)) && oy0.f.a(Double.valueOf(this.f244515e), Double.valueOf(t30Var.f244515e)) && oy0.f.a(Double.valueOf(this.f244516f), Double.valueOf(t30Var.f244516f)) && oy0.f.a(Double.valueOf(this.f244517g), Double.valueOf(t30Var.f244517g));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new t30();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f244518h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.c(1, this.f244514d);
            }
            if (zArr[2]) {
                aVar.c(2, this.f244515e);
            }
            if (zArr[3]) {
                aVar.c(3, this.f244516f);
            }
            if (zArr[4]) {
                aVar.c(4, this.f244517g);
            }
            return 0;
        }
        if (i16 == 1) {
            int iC = zArr[1] ? 0 + gl5.a.c(1, this.f244514d) : 0;
            if (zArr[2]) {
                iC += gl5.a.c(2, this.f244515e);
            }
            if (zArr[3]) {
                iC += gl5.a.c(3, this.f244516f);
            }
            return zArr[4] ? iC + gl5.a.c(4, this.f244517g) : iC;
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
            this.f244514d = aVar3.e(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f244515e = aVar3.e(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f244516f = aVar3.e(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f244517g = aVar3.e(iIntValue);
        zArr[4] = true;
        return 0;
    }
}
