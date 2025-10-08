package gf5;

/* loaded from: classes2.dex */
public class y20 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f246283d;

    /* renamed from: e, reason: collision with root package name */
    public int f246284e;

    /* renamed from: f, reason: collision with root package name */
    public String f246285f;

    /* renamed from: g, reason: collision with root package name */
    public String f246286g;

    /* renamed from: h, reason: collision with root package name */
    public int f246287h;

    /* renamed from: i, reason: collision with root package name */
    public int f246288i;

    /* renamed from: m, reason: collision with root package name */
    public final boolean[] f246289m = new boolean[7];

    static {
        new y20();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public y20 parseFrom(byte[] bArr) {
        return (y20) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof y20)) {
            return false;
        }
        y20 y20Var = (y20) fVar;
        return oy0.f.a(Integer.valueOf(this.f246283d), Integer.valueOf(y20Var.f246283d)) && oy0.f.a(Integer.valueOf(this.f246284e), Integer.valueOf(y20Var.f246284e)) && oy0.f.a(this.f246285f, y20Var.f246285f) && oy0.f.a(this.f246286g, y20Var.f246286g) && oy0.f.a(Integer.valueOf(this.f246287h), Integer.valueOf(y20Var.f246287h)) && oy0.f.a(Integer.valueOf(this.f246288i), Integer.valueOf(y20Var.f246288i));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new y20();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f246289m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f246283d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f246284e);
            }
            String str = this.f246285f;
            if (str != null && zArr[3]) {
                aVar.j(3, str);
            }
            String str2 = this.f246286g;
            if (str2 != null && zArr[4]) {
                aVar.j(4, str2);
            }
            if (zArr[5]) {
                aVar.e(5, this.f246287h);
            }
            if (zArr[6]) {
                aVar.e(6, this.f246288i);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f246283d) : 0;
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f246284e);
            }
            String str3 = this.f246285f;
            if (str3 != null && zArr[3]) {
                iE += gl5.a.j(3, str3);
            }
            String str4 = this.f246286g;
            if (str4 != null && zArr[4]) {
                iE += gl5.a.j(4, str4);
            }
            if (zArr[5]) {
                iE += gl5.a.e(5, this.f246287h);
            }
            return zArr[6] ? iE + gl5.a.e(6, this.f246288i) : iE;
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
        switch (iIntValue) {
            case 1:
                this.f246283d = aVar3.g(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f246284e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f246285f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f246286g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f246287h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f246288i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            default:
                return -1;
        }
    }
}
