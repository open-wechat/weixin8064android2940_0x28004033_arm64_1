package gf5;

/* loaded from: classes2.dex */
public class px extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f243491d;

    /* renamed from: e, reason: collision with root package name */
    public String f243492e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f243493f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f243494g = new boolean[4];

    static {
        new px();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public px parseFrom(byte[] bArr) {
        return (px) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof px)) {
            return false;
        }
        px pxVar = (px) fVar;
        return oy0.f.a(Integer.valueOf(this.f243491d), Integer.valueOf(pxVar.f243491d)) && oy0.f.a(this.f243492e, pxVar.f243492e) && oy0.f.a(Boolean.valueOf(this.f243493f), Boolean.valueOf(pxVar.f243493f));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new px();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f243494g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f243491d);
            }
            String str = this.f243492e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            if (zArr[3]) {
                aVar.a(3, this.f243493f);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f243491d) : 0;
            String str2 = this.f243492e;
            if (str2 != null && zArr[2]) {
                iE += gl5.a.j(2, str2);
            }
            return zArr[3] ? iE + gl5.a.a(3, this.f243493f) : iE;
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
            this.f243491d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f243492e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f243493f = aVar3.c(iIntValue);
        zArr[3] = true;
        return 0;
    }
}
