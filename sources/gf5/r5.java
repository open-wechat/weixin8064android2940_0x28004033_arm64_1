package gf5;

/* loaded from: classes4.dex */
public class r5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f243903d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f243904e;

    /* renamed from: f, reason: collision with root package name */
    public int f243905f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f243906g = new boolean[4];

    static {
        new r5();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public r5 parseFrom(byte[] bArr) {
        return (r5) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof r5)) {
            return false;
        }
        r5 r5Var = (r5) fVar;
        return oy0.f.a(this.f243903d, r5Var.f243903d) && oy0.f.a(Boolean.valueOf(this.f243904e), Boolean.valueOf(r5Var.f243904e)) && oy0.f.a(Integer.valueOf(this.f243905f), Integer.valueOf(r5Var.f243905f));
    }

    public String getUrl() {
        return this.f243906g[1] ? this.f243903d : "";
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new r5();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f243906g;
        int iA = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f243903d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.a(2, this.f243904e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f243905f);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f243903d;
            if (str2 != null && zArr[1]) {
                iA = 0 + gl5.a.j(1, str2);
            }
            if (zArr[2]) {
                iA += gl5.a.a(2, this.f243904e);
            }
            return zArr[3] ? iA + gl5.a.e(3, this.f243905f) : iA;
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
            this.f243903d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f243904e = aVar3.c(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f243905f = aVar3.g(iIntValue);
        zArr[3] = true;
        return 0;
    }
}
