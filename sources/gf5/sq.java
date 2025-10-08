package gf5;

/* loaded from: classes2.dex */
public class sq extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f244375d;

    /* renamed from: e, reason: collision with root package name */
    public String f244376e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f244377f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f244378g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f244379h = new boolean[5];

    static {
        new sq();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public sq parseFrom(byte[] bArr) {
        return (sq) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sq)) {
            return false;
        }
        sq sqVar = (sq) fVar;
        return oy0.f.a(Boolean.valueOf(this.f244375d), Boolean.valueOf(sqVar.f244375d)) && oy0.f.a(this.f244376e, sqVar.f244376e) && oy0.f.a(Boolean.valueOf(this.f244377f), Boolean.valueOf(sqVar.f244377f)) && oy0.f.a(Boolean.valueOf(this.f244378g), Boolean.valueOf(sqVar.f244378g));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new sq();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f244379h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.a(1, this.f244375d);
            }
            String str = this.f244376e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            if (zArr[3]) {
                aVar.a(3, this.f244377f);
            }
            if (zArr[4]) {
                aVar.a(4, this.f244378g);
            }
            return 0;
        }
        if (i16 == 1) {
            int iA = zArr[1] ? 0 + gl5.a.a(1, this.f244375d) : 0;
            String str2 = this.f244376e;
            if (str2 != null && zArr[2]) {
                iA += gl5.a.j(2, str2);
            }
            if (zArr[3]) {
                iA += gl5.a.a(3, this.f244377f);
            }
            return zArr[4] ? iA + gl5.a.a(4, this.f244378g) : iA;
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
            this.f244375d = aVar3.c(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f244376e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f244377f = aVar3.c(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f244378g = aVar3.c(iIntValue);
        zArr[4] = true;
        return 0;
    }
}
