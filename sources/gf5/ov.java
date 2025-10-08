package gf5;

/* loaded from: classes2.dex */
public class ov extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f243160d;

    /* renamed from: e, reason: collision with root package name */
    public int f243161e;

    /* renamed from: f, reason: collision with root package name */
    public int f243162f;

    /* renamed from: g, reason: collision with root package name */
    public int f243163g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f243164h = new boolean[5];

    static {
        new ov();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ov parseFrom(byte[] bArr) {
        return (ov) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ov)) {
            return false;
        }
        ov ovVar = (ov) fVar;
        return oy0.f.a(this.f243160d, ovVar.f243160d) && oy0.f.a(Integer.valueOf(this.f243161e), Integer.valueOf(ovVar.f243161e)) && oy0.f.a(Integer.valueOf(this.f243162f), Integer.valueOf(ovVar.f243162f)) && oy0.f.a(Integer.valueOf(this.f243163g), Integer.valueOf(ovVar.f243163g));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ov();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        boolean[] zArr = this.f243164h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f243160d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.e(2, this.f243161e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f243162f);
            }
            if (zArr[4]) {
                aVar.e(4, this.f243163g);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f243160d;
            if (str2 != null && zArr[1]) {
                iE = 0 + gl5.a.j(1, str2);
            }
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f243161e);
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f243162f);
            }
            return zArr[4] ? iE + gl5.a.e(4, this.f243163g) : iE;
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
            this.f243160d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f243161e = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f243162f = aVar3.g(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f243163g = aVar3.g(iIntValue);
        zArr[4] = true;
        return 0;
    }
}
