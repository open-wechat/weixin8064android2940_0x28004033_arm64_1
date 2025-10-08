package gf5;

/* loaded from: classes2.dex */
public class rn extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f244054d;

    /* renamed from: e, reason: collision with root package name */
    public long f244055e;

    /* renamed from: f, reason: collision with root package name */
    public int f244056f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f244057g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f244058h = new boolean[5];

    static {
        new rn();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public rn parseFrom(byte[] bArr) {
        return (rn) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof rn)) {
            return false;
        }
        rn rnVar = (rn) fVar;
        return oy0.f.a(Integer.valueOf(this.f244054d), Integer.valueOf(rnVar.f244054d)) && oy0.f.a(Long.valueOf(this.f244055e), Long.valueOf(rnVar.f244055e)) && oy0.f.a(Integer.valueOf(this.f244056f), Integer.valueOf(rnVar.f244056f)) && oy0.f.a(Boolean.valueOf(this.f244057g), Boolean.valueOf(rnVar.f244057g));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new rn();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f244058h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f244054d);
            }
            if (zArr[2]) {
                aVar.h(2, this.f244055e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f244056f);
            }
            if (zArr[4]) {
                aVar.a(4, this.f244057g);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f244054d) : 0;
            if (zArr[2]) {
                iE += gl5.a.h(2, this.f244055e);
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f244056f);
            }
            return zArr[4] ? iE + gl5.a.a(4, this.f244057g) : iE;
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
            this.f244054d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f244055e = aVar3.i(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f244056f = aVar3.g(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f244057g = aVar3.c(iIntValue);
        zArr[4] = true;
        return 0;
    }
}
