package gf5;

/* loaded from: classes2.dex */
public class tz extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f244807d;

    /* renamed from: e, reason: collision with root package name */
    public String f244808e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f244809f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f244810g = new boolean[4];

    static {
        new tz();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public tz parseFrom(byte[] bArr) {
        return (tz) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof tz)) {
            return false;
        }
        tz tzVar = (tz) fVar;
        return oy0.f.a(Integer.valueOf(this.f244807d), Integer.valueOf(tzVar.f244807d)) && oy0.f.a(this.f244808e, tzVar.f244808e) && oy0.f.a(Boolean.valueOf(this.f244809f), Boolean.valueOf(tzVar.f244809f));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new tz();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f244810g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f244807d);
            }
            String str = this.f244808e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            if (zArr[3]) {
                aVar.a(3, this.f244809f);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f244807d) : 0;
            String str2 = this.f244808e;
            if (str2 != null && zArr[2]) {
                iE += gl5.a.j(2, str2);
            }
            return zArr[3] ? iE + gl5.a.a(3, this.f244809f) : iE;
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
            this.f244807d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f244808e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f244809f = aVar3.c(iIntValue);
        zArr[3] = true;
        return 0;
    }
}
