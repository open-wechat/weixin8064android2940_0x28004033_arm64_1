package gf5;

/* loaded from: classes4.dex */
public class n2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f242598d;

    /* renamed from: e, reason: collision with root package name */
    public int f242599e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f242600f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f242601g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f242602h = new boolean[5];

    static {
        new n2();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public n2 parseFrom(byte[] bArr) {
        return (n2) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof n2)) {
            return false;
        }
        n2 n2Var = (n2) fVar;
        return oy0.f.a(Integer.valueOf(this.f242598d), Integer.valueOf(n2Var.f242598d)) && oy0.f.a(Integer.valueOf(this.f242599e), Integer.valueOf(n2Var.f242599e)) && oy0.f.a(Boolean.valueOf(this.f242600f), Boolean.valueOf(n2Var.f242600f)) && oy0.f.a(Boolean.valueOf(this.f242601g), Boolean.valueOf(n2Var.f242601g));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new n2();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f242602h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f242598d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f242599e);
            }
            if (zArr[3]) {
                aVar.a(3, this.f242600f);
            }
            if (zArr[4]) {
                aVar.a(4, this.f242601g);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f242598d) : 0;
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f242599e);
            }
            if (zArr[3]) {
                iE += gl5.a.a(3, this.f242600f);
            }
            return zArr[4] ? iE + gl5.a.a(4, this.f242601g) : iE;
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
            this.f242598d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f242599e = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f242600f = aVar3.c(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f242601g = aVar3.c(iIntValue);
        zArr[4] = true;
        return 0;
    }
}
