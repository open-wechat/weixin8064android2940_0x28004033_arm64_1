package gf5;

/* loaded from: classes2.dex */
public class pb extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f243331d;

    /* renamed from: e, reason: collision with root package name */
    public int f243332e;

    /* renamed from: f, reason: collision with root package name */
    public String f243333f;

    /* renamed from: g, reason: collision with root package name */
    public int f243334g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f243335h = new boolean[5];

    static {
        new pb();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public pb parseFrom(byte[] bArr) {
        return (pb) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof pb)) {
            return false;
        }
        pb pbVar = (pb) fVar;
        return oy0.f.a(this.f243331d, pbVar.f243331d) && oy0.f.a(Integer.valueOf(this.f243332e), Integer.valueOf(pbVar.f243332e)) && oy0.f.a(this.f243333f, pbVar.f243333f) && oy0.f.a(Integer.valueOf(this.f243334g), Integer.valueOf(pbVar.f243334g));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new pb();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iJ = 0;
        boolean[] zArr = this.f243335h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f243331d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.e(2, this.f243332e);
            }
            String str2 = this.f243333f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            if (zArr[4]) {
                aVar.e(4, this.f243334g);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f243331d;
            if (str3 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str3);
            }
            if (zArr[2]) {
                iJ += gl5.a.e(2, this.f243332e);
            }
            String str4 = this.f243333f;
            if (str4 != null && zArr[3]) {
                iJ += gl5.a.j(3, str4);
            }
            return zArr[4] ? iJ + gl5.a.e(4, this.f243334g) : iJ;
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
            this.f243331d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f243332e = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f243333f = aVar3.k(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f243334g = aVar3.g(iIntValue);
        zArr[4] = true;
        return 0;
    }
}
