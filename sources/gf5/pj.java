package gf5;

/* loaded from: classes2.dex */
public class pj extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f243377d;

    /* renamed from: e, reason: collision with root package name */
    public String f243378e;

    /* renamed from: f, reason: collision with root package name */
    public String f243379f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f243380g = new boolean[4];

    static {
        new pj();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public pj parseFrom(byte[] bArr) {
        return (pj) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof pj)) {
            return false;
        }
        pj pjVar = (pj) fVar;
        return oy0.f.a(Long.valueOf(this.f243377d), Long.valueOf(pjVar.f243377d)) && oy0.f.a(this.f243378e, pjVar.f243378e) && oy0.f.a(this.f243379f, pjVar.f243379f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new pj();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f243380g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f243377d);
            }
            String str = this.f243378e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            String str2 = this.f243379f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? 0 + gl5.a.h(1, this.f243377d) : 0;
            String str3 = this.f243378e;
            if (str3 != null && zArr[2]) {
                iH += gl5.a.j(2, str3);
            }
            String str4 = this.f243379f;
            return (str4 == null || !zArr[3]) ? iH : iH + gl5.a.j(3, str4);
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
            this.f243377d = aVar3.i(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f243378e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f243379f = aVar3.k(iIntValue);
        zArr[3] = true;
        return 0;
    }
}
