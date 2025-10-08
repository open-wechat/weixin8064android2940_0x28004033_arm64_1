package gf5;

/* loaded from: classes2.dex */
public class km extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f241707d;

    /* renamed from: e, reason: collision with root package name */
    public int f241708e;

    /* renamed from: f, reason: collision with root package name */
    public int f241709f;

    /* renamed from: g, reason: collision with root package name */
    public int f241710g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f241711h = new boolean[5];

    static {
        new km();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public km parseFrom(byte[] bArr) {
        return (km) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof km)) {
            return false;
        }
        km kmVar = (km) fVar;
        return oy0.f.a(Integer.valueOf(this.f241707d), Integer.valueOf(kmVar.f241707d)) && oy0.f.a(Integer.valueOf(this.f241708e), Integer.valueOf(kmVar.f241708e)) && oy0.f.a(Integer.valueOf(this.f241709f), Integer.valueOf(kmVar.f241709f)) && oy0.f.a(Integer.valueOf(this.f241710g), Integer.valueOf(kmVar.f241710g));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new km();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f241711h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f241707d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f241708e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f241709f);
            }
            if (zArr[4]) {
                aVar.e(4, this.f241710g);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f241707d) : 0;
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f241708e);
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f241709f);
            }
            return zArr[4] ? iE + gl5.a.e(4, this.f241710g) : iE;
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
            this.f241707d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f241708e = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f241709f = aVar3.g(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f241710g = aVar3.g(iIntValue);
        zArr[4] = true;
        return 0;
    }
}
