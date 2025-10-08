package gf5;

/* loaded from: classes2.dex */
public class vh extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f245516d;

    /* renamed from: e, reason: collision with root package name */
    public float f245517e;

    /* renamed from: f, reason: collision with root package name */
    public float f245518f;

    /* renamed from: g, reason: collision with root package name */
    public String f245519g;

    /* renamed from: h, reason: collision with root package name */
    public long f245520h;

    /* renamed from: i, reason: collision with root package name */
    public String f245521i;

    /* renamed from: m, reason: collision with root package name */
    public int f245522m;

    /* renamed from: n, reason: collision with root package name */
    public int f245523n;

    /* renamed from: o, reason: collision with root package name */
    public String f245524o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean[] f245525p = new boolean[10];

    static {
        new vh();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public vh parseFrom(byte[] bArr) {
        return (vh) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vh)) {
            return false;
        }
        vh vhVar = (vh) fVar;
        return oy0.f.a(this.f245516d, vhVar.f245516d) && oy0.f.a(Float.valueOf(this.f245517e), Float.valueOf(vhVar.f245517e)) && oy0.f.a(Float.valueOf(this.f245518f), Float.valueOf(vhVar.f245518f)) && oy0.f.a(this.f245519g, vhVar.f245519g) && oy0.f.a(Long.valueOf(this.f245520h), Long.valueOf(vhVar.f245520h)) && oy0.f.a(this.f245521i, vhVar.f245521i) && oy0.f.a(Integer.valueOf(this.f245522m), Integer.valueOf(vhVar.f245522m)) && oy0.f.a(Integer.valueOf(this.f245523n), Integer.valueOf(vhVar.f245523n)) && oy0.f.a(this.f245524o, vhVar.f245524o);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new vh();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        boolean[] zArr = this.f245525p;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f245516d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.d(2, this.f245517e);
            }
            if (zArr[3]) {
                aVar.d(3, this.f245518f);
            }
            String str2 = this.f245519g;
            if (str2 != null && zArr[4]) {
                aVar.j(4, str2);
            }
            if (zArr[5]) {
                aVar.h(5, this.f245520h);
            }
            String str3 = this.f245521i;
            if (str3 != null && zArr[6]) {
                aVar.j(6, str3);
            }
            if (zArr[7]) {
                aVar.e(7, this.f245522m);
            }
            if (zArr[8]) {
                aVar.e(8, this.f245523n);
            }
            String str4 = this.f245524o;
            if (str4 != null && zArr[9]) {
                aVar.j(9, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f245516d;
            if (str5 != null && zArr[1]) {
                iE = 0 + gl5.a.j(1, str5);
            }
            if (zArr[2]) {
                iE += gl5.a.d(2, this.f245517e);
            }
            if (zArr[3]) {
                iE += gl5.a.d(3, this.f245518f);
            }
            String str6 = this.f245519g;
            if (str6 != null && zArr[4]) {
                iE += gl5.a.j(4, str6);
            }
            if (zArr[5]) {
                iE += gl5.a.h(5, this.f245520h);
            }
            String str7 = this.f245521i;
            if (str7 != null && zArr[6]) {
                iE += gl5.a.j(6, str7);
            }
            if (zArr[7]) {
                iE += gl5.a.e(7, this.f245522m);
            }
            if (zArr[8]) {
                iE += gl5.a.e(8, this.f245523n);
            }
            String str8 = this.f245524o;
            return (str8 == null || !zArr[9]) ? iE : iE + gl5.a.j(9, str8);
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
                this.f245516d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f245517e = aVar3.f(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f245518f = aVar3.f(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f245519g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f245520h = aVar3.i(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f245521i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f245522m = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f245523n = aVar3.g(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f245524o = aVar3.k(iIntValue);
                zArr[9] = true;
                return 0;
            default:
                return -1;
        }
    }
}
