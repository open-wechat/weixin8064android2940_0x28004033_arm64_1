package gf5;

/* loaded from: classes2.dex */
public class bd0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f238590d;

    /* renamed from: e, reason: collision with root package name */
    public long f238591e;

    /* renamed from: f, reason: collision with root package name */
    public int f238592f;

    /* renamed from: g, reason: collision with root package name */
    public int f238593g;

    /* renamed from: h, reason: collision with root package name */
    public long f238594h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f238595i = new boolean[6];

    static {
        new bd0();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof bd0)) {
            return false;
        }
        bd0 bd0Var = (bd0) fVar;
        return oy0.f.a(Long.valueOf(this.f238590d), Long.valueOf(bd0Var.f238590d)) && oy0.f.a(Long.valueOf(this.f238591e), Long.valueOf(bd0Var.f238591e)) && oy0.f.a(Integer.valueOf(this.f238592f), Integer.valueOf(bd0Var.f238592f)) && oy0.f.a(Integer.valueOf(this.f238593g), Integer.valueOf(bd0Var.f238593g)) && oy0.f.a(Long.valueOf(this.f238594h), Long.valueOf(bd0Var.f238594h));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new bd0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f238595i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f238590d);
            }
            if (zArr[2]) {
                aVar.h(2, this.f238591e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f238592f);
            }
            if (zArr[4]) {
                aVar.e(4, this.f238593g);
            }
            if (zArr[5]) {
                aVar.h(5, this.f238594h);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? 0 + gl5.a.h(1, this.f238590d) : 0;
            if (zArr[2]) {
                iH += gl5.a.h(2, this.f238591e);
            }
            if (zArr[3]) {
                iH += gl5.a.e(3, this.f238592f);
            }
            if (zArr[4]) {
                iH += gl5.a.e(4, this.f238593g);
            }
            return zArr[5] ? iH + gl5.a.h(5, this.f238594h) : iH;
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
            this.f238590d = aVar3.i(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f238591e = aVar3.i(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f238592f = aVar3.g(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            this.f238593g = aVar3.g(iIntValue);
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.f238594h = aVar3.i(iIntValue);
        zArr[5] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (bd0) super.parseFrom(bArr);
    }
}
