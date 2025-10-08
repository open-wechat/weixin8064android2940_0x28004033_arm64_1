package gf5;

/* loaded from: classes2.dex */
public class kr extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f241731d;

    /* renamed from: e, reason: collision with root package name */
    public int f241732e;

    /* renamed from: f, reason: collision with root package name */
    public int f241733f;

    /* renamed from: g, reason: collision with root package name */
    public int f241734g;

    /* renamed from: h, reason: collision with root package name */
    public int f241735h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f241736i = new boolean[6];

    static {
        new kr();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public kr parseFrom(byte[] bArr) {
        return (kr) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof kr)) {
            return false;
        }
        kr krVar = (kr) fVar;
        return oy0.f.a(this.f241731d, krVar.f241731d) && oy0.f.a(Integer.valueOf(this.f241732e), Integer.valueOf(krVar.f241732e)) && oy0.f.a(Integer.valueOf(this.f241733f), Integer.valueOf(krVar.f241733f)) && oy0.f.a(Integer.valueOf(this.f241734g), Integer.valueOf(krVar.f241734g)) && oy0.f.a(Integer.valueOf(this.f241735h), Integer.valueOf(krVar.f241735h));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new kr();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        boolean[] zArr = this.f241736i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f241731d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.e(2, this.f241732e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f241733f);
            }
            if (zArr[4]) {
                aVar.e(4, this.f241734g);
            }
            if (zArr[5]) {
                aVar.e(5, this.f241735h);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f241731d;
            if (str2 != null && zArr[1]) {
                iE = 0 + gl5.a.j(1, str2);
            }
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f241732e);
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f241733f);
            }
            if (zArr[4]) {
                iE += gl5.a.e(4, this.f241734g);
            }
            return zArr[5] ? iE + gl5.a.e(5, this.f241735h) : iE;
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
            this.f241731d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f241732e = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f241733f = aVar3.g(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            this.f241734g = aVar3.g(iIntValue);
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.f241735h = aVar3.g(iIntValue);
        zArr[5] = true;
        return 0;
    }
}
