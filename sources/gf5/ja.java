package gf5;

/* loaded from: classes2.dex */
public class ja extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f241272d;

    /* renamed from: e, reason: collision with root package name */
    public int f241273e;

    /* renamed from: f, reason: collision with root package name */
    public String f241274f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f241275g = new boolean[4];

    static {
        new ja();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ja parseFrom(byte[] bArr) {
        return (ja) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ja)) {
            return false;
        }
        ja jaVar = (ja) fVar;
        return oy0.f.a(this.f241272d, jaVar.f241272d) && oy0.f.a(Integer.valueOf(this.f241273e), Integer.valueOf(jaVar.f241273e)) && oy0.f.a(this.f241274f, jaVar.f241274f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ja();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f241275g;
        int iE = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f241272d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.e(2, this.f241273e);
            }
            String str2 = this.f241274f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f241272d;
            if (str3 != null && zArr[1]) {
                iE = 0 + gl5.a.j(1, str3);
            }
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f241273e);
            }
            String str4 = this.f241274f;
            return (str4 == null || !zArr[3]) ? iE : iE + gl5.a.j(3, str4);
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
            this.f241272d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f241273e = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f241274f = aVar3.k(iIntValue);
        zArr[3] = true;
        return 0;
    }
}
