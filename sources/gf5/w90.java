package gf5;

/* loaded from: classes2.dex */
public class w90 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f245770d;

    /* renamed from: e, reason: collision with root package name */
    public int f245771e;

    /* renamed from: f, reason: collision with root package name */
    public String f245772f;

    /* renamed from: g, reason: collision with root package name */
    public String f245773g;

    /* renamed from: h, reason: collision with root package name */
    public String f245774h;

    /* renamed from: i, reason: collision with root package name */
    public String f245775i;

    /* renamed from: m, reason: collision with root package name */
    public long f245776m;

    /* renamed from: n, reason: collision with root package name */
    public long f245777n;

    /* renamed from: o, reason: collision with root package name */
    public long f245778o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean[] f245779p = new boolean[10];

    static {
        new w90();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public w90 parseFrom(byte[] bArr) {
        return (w90) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof w90)) {
            return false;
        }
        w90 w90Var = (w90) fVar;
        return oy0.f.a(this.f245770d, w90Var.f245770d) && oy0.f.a(Integer.valueOf(this.f245771e), Integer.valueOf(w90Var.f245771e)) && oy0.f.a(this.f245772f, w90Var.f245772f) && oy0.f.a(this.f245773g, w90Var.f245773g) && oy0.f.a(this.f245774h, w90Var.f245774h) && oy0.f.a(this.f245775i, w90Var.f245775i) && oy0.f.a(Long.valueOf(this.f245776m), Long.valueOf(w90Var.f245776m)) && oy0.f.a(Long.valueOf(this.f245777n), Long.valueOf(w90Var.f245777n)) && oy0.f.a(Long.valueOf(this.f245778o), Long.valueOf(w90Var.f245778o));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new w90();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iH = 0;
        boolean[] zArr = this.f245779p;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f245770d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.e(2, this.f245771e);
            }
            String str2 = this.f245772f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            String str3 = this.f245773g;
            if (str3 != null && zArr[4]) {
                aVar.j(4, str3);
            }
            String str4 = this.f245774h;
            if (str4 != null && zArr[5]) {
                aVar.j(5, str4);
            }
            String str5 = this.f245775i;
            if (str5 != null && zArr[6]) {
                aVar.j(6, str5);
            }
            if (zArr[7]) {
                aVar.h(7, this.f245776m);
            }
            if (zArr[8]) {
                aVar.h(8, this.f245777n);
            }
            if (zArr[9]) {
                aVar.h(9, this.f245778o);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f245770d;
            if (str6 != null && zArr[1]) {
                iH = 0 + gl5.a.j(1, str6);
            }
            if (zArr[2]) {
                iH += gl5.a.e(2, this.f245771e);
            }
            String str7 = this.f245772f;
            if (str7 != null && zArr[3]) {
                iH += gl5.a.j(3, str7);
            }
            String str8 = this.f245773g;
            if (str8 != null && zArr[4]) {
                iH += gl5.a.j(4, str8);
            }
            String str9 = this.f245774h;
            if (str9 != null && zArr[5]) {
                iH += gl5.a.j(5, str9);
            }
            String str10 = this.f245775i;
            if (str10 != null && zArr[6]) {
                iH += gl5.a.j(6, str10);
            }
            if (zArr[7]) {
                iH += gl5.a.h(7, this.f245776m);
            }
            if (zArr[8]) {
                iH += gl5.a.h(8, this.f245777n);
            }
            return zArr[9] ? iH + gl5.a.h(9, this.f245778o) : iH;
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
                this.f245770d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f245771e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f245772f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f245773g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f245774h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f245775i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f245776m = aVar3.i(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f245777n = aVar3.i(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f245778o = aVar3.i(iIntValue);
                zArr[9] = true;
                return 0;
            default:
                return -1;
        }
    }
}
