package gf5;

/* loaded from: classes2.dex */
public class mn extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f242498d;

    /* renamed from: e, reason: collision with root package name */
    public int f242499e;

    /* renamed from: f, reason: collision with root package name */
    public int f242500f;

    /* renamed from: g, reason: collision with root package name */
    public int f242501g;

    /* renamed from: h, reason: collision with root package name */
    public int f242502h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f242503i = new boolean[6];

    static {
        new mn();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public mn parseFrom(byte[] bArr) {
        return (mn) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof mn)) {
            return false;
        }
        mn mnVar = (mn) fVar;
        return oy0.f.a(Integer.valueOf(this.f242498d), Integer.valueOf(mnVar.f242498d)) && oy0.f.a(Integer.valueOf(this.f242499e), Integer.valueOf(mnVar.f242499e)) && oy0.f.a(Integer.valueOf(this.f242500f), Integer.valueOf(mnVar.f242500f)) && oy0.f.a(Integer.valueOf(this.f242501g), Integer.valueOf(mnVar.f242501g)) && oy0.f.a(Integer.valueOf(this.f242502h), Integer.valueOf(mnVar.f242502h));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new mn();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f242503i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f242498d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f242499e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f242500f);
            }
            if (zArr[4]) {
                aVar.e(4, this.f242501g);
            }
            if (zArr[5]) {
                aVar.e(5, this.f242502h);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f242498d) : 0;
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f242499e);
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f242500f);
            }
            if (zArr[4]) {
                iE += gl5.a.e(4, this.f242501g);
            }
            return zArr[5] ? iE + gl5.a.e(5, this.f242502h) : iE;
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
            this.f242498d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f242499e = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f242500f = aVar3.g(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            this.f242501g = aVar3.g(iIntValue);
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.f242502h = aVar3.g(iIntValue);
        zArr[5] = true;
        return 0;
    }
}
