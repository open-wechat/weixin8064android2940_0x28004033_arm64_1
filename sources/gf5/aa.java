package gf5;

/* loaded from: classes2.dex */
public class aa extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f238229d;

    /* renamed from: e, reason: collision with root package name */
    public int f238230e;

    /* renamed from: f, reason: collision with root package name */
    public int f238231f;

    /* renamed from: g, reason: collision with root package name */
    public int f238232g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f238233h = new boolean[5];

    static {
        new aa();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public aa parseFrom(byte[] bArr) {
        return (aa) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof aa)) {
            return false;
        }
        aa aaVar = (aa) fVar;
        return oy0.f.a(Integer.valueOf(this.f238229d), Integer.valueOf(aaVar.f238229d)) && oy0.f.a(Integer.valueOf(this.f238230e), Integer.valueOf(aaVar.f238230e)) && oy0.f.a(Integer.valueOf(this.f238231f), Integer.valueOf(aaVar.f238231f)) && oy0.f.a(Integer.valueOf(this.f238232g), Integer.valueOf(aaVar.f238232g));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new aa();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f238233h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f238229d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f238230e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f238231f);
            }
            if (zArr[4]) {
                aVar.e(4, this.f238232g);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f238229d) : 0;
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f238230e);
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f238231f);
            }
            return zArr[4] ? iE + gl5.a.e(4, this.f238232g) : iE;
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
            this.f238229d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f238230e = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f238231f = aVar3.g(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f238232g = aVar3.g(iIntValue);
        zArr[4] = true;
        return 0;
    }
}
