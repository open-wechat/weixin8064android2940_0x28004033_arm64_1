package gf5;

/* loaded from: classes10.dex */
public class n90 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f242702d;

    /* renamed from: e, reason: collision with root package name */
    public long f242703e;

    /* renamed from: f, reason: collision with root package name */
    public int f242704f;

    /* renamed from: g, reason: collision with root package name */
    public long f242705g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f242706h = new boolean[5];

    static {
        new n90();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public n90 parseFrom(byte[] bArr) {
        return (n90) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof n90)) {
            return false;
        }
        n90 n90Var = (n90) fVar;
        return oy0.f.a(Integer.valueOf(this.f242702d), Integer.valueOf(n90Var.f242702d)) && oy0.f.a(Long.valueOf(this.f242703e), Long.valueOf(n90Var.f242703e)) && oy0.f.a(Integer.valueOf(this.f242704f), Integer.valueOf(n90Var.f242704f)) && oy0.f.a(Long.valueOf(this.f242705g), Long.valueOf(n90Var.f242705g));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new n90();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f242706h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f242702d);
            }
            if (zArr[2]) {
                aVar.h(2, this.f242703e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f242704f);
            }
            if (zArr[4]) {
                aVar.h(4, this.f242705g);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f242702d) : 0;
            if (zArr[2]) {
                iE += gl5.a.h(2, this.f242703e);
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f242704f);
            }
            return zArr[4] ? iE + gl5.a.h(4, this.f242705g) : iE;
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
            this.f242702d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f242703e = aVar3.i(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f242704f = aVar3.g(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f242705g = aVar3.i(iIntValue);
        zArr[4] = true;
        return 0;
    }
}
