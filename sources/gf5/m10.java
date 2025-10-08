package gf5;

/* loaded from: classes2.dex */
public class m10 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f242151d;

    /* renamed from: e, reason: collision with root package name */
    public String f242152e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f242153f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f242154g = new boolean[4];

    static {
        new m10();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public m10 parseFrom(byte[] bArr) {
        return (m10) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof m10)) {
            return false;
        }
        m10 m10Var = (m10) fVar;
        return oy0.f.a(Boolean.valueOf(this.f242151d), Boolean.valueOf(m10Var.f242151d)) && oy0.f.a(this.f242152e, m10Var.f242152e) && oy0.f.a(Boolean.valueOf(this.f242153f), Boolean.valueOf(m10Var.f242153f));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new m10();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f242154g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.a(1, this.f242151d);
            }
            String str = this.f242152e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            if (zArr[3]) {
                aVar.a(3, this.f242153f);
            }
            return 0;
        }
        if (i16 == 1) {
            int iA = zArr[1] ? 0 + gl5.a.a(1, this.f242151d) : 0;
            String str2 = this.f242152e;
            if (str2 != null && zArr[2]) {
                iA += gl5.a.j(2, str2);
            }
            return zArr[3] ? iA + gl5.a.a(3, this.f242153f) : iA;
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
            this.f242151d = aVar3.c(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f242152e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f242153f = aVar3.c(iIntValue);
        zArr[3] = true;
        return 0;
    }
}
