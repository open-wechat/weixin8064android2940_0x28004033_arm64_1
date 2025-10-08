package gf5;

/* loaded from: classes8.dex */
public class i4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f240879d;

    /* renamed from: e, reason: collision with root package name */
    public long f240880e;

    /* renamed from: f, reason: collision with root package name */
    public String f240881f;

    /* renamed from: g, reason: collision with root package name */
    public int f240882g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f240883h = new boolean[5];

    static {
        new i4();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public i4 parseFrom(byte[] bArr) {
        return (i4) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i4)) {
            return false;
        }
        i4 i4Var = (i4) fVar;
        return oy0.f.a(Integer.valueOf(this.f240879d), Integer.valueOf(i4Var.f240879d)) && oy0.f.a(Long.valueOf(this.f240880e), Long.valueOf(i4Var.f240880e)) && oy0.f.a(this.f240881f, i4Var.f240881f) && oy0.f.a(Integer.valueOf(this.f240882g), Integer.valueOf(i4Var.f240882g));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new i4();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f240883h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f240879d);
            }
            if (zArr[2]) {
                aVar.h(2, this.f240880e);
            }
            String str = this.f240881f;
            if (str != null && zArr[3]) {
                aVar.j(3, str);
            }
            if (zArr[4]) {
                aVar.e(4, this.f240882g);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f240879d) : 0;
            if (zArr[2]) {
                iE += gl5.a.h(2, this.f240880e);
            }
            String str2 = this.f240881f;
            if (str2 != null && zArr[3]) {
                iE += gl5.a.j(3, str2);
            }
            return zArr[4] ? iE + gl5.a.e(4, this.f240882g) : iE;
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
            this.f240879d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f240880e = aVar3.i(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f240881f = aVar3.k(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f240882g = aVar3.g(iIntValue);
        zArr[4] = true;
        return 0;
    }
}
