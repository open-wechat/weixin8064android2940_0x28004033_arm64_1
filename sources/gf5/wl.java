package gf5;

/* loaded from: classes4.dex */
public class wl extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f245843d;

    /* renamed from: e, reason: collision with root package name */
    public String f245844e;

    /* renamed from: f, reason: collision with root package name */
    public long f245845f;

    /* renamed from: g, reason: collision with root package name */
    public long f245846g;

    /* renamed from: h, reason: collision with root package name */
    public int f245847h;

    /* renamed from: i, reason: collision with root package name */
    public String f245848i;

    /* renamed from: m, reason: collision with root package name */
    public String f245849m;

    /* renamed from: n, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f245850n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean[] f245851o = new boolean[9];

    static {
        new wl();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public wl parseFrom(byte[] bArr) {
        return (wl) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wl)) {
            return false;
        }
        wl wlVar = (wl) fVar;
        return oy0.f.a(Long.valueOf(this.f245843d), Long.valueOf(wlVar.f245843d)) && oy0.f.a(this.f245844e, wlVar.f245844e) && oy0.f.a(Long.valueOf(this.f245845f), Long.valueOf(wlVar.f245845f)) && oy0.f.a(Long.valueOf(this.f245846g), Long.valueOf(wlVar.f245846g)) && oy0.f.a(Integer.valueOf(this.f245847h), Integer.valueOf(wlVar.f245847h)) && oy0.f.a(this.f245848i, wlVar.f245848i) && oy0.f.a(this.f245849m, wlVar.f245849m) && oy0.f.a(this.f245850n, wlVar.f245850n);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new wl();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f245851o;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f245843d);
            }
            String str = this.f245844e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            if (zArr[3]) {
                aVar.h(3, this.f245845f);
            }
            if (zArr[4]) {
                aVar.h(4, this.f245846g);
            }
            if (zArr[5]) {
                aVar.e(5, this.f245847h);
            }
            String str2 = this.f245848i;
            if (str2 != null && zArr[6]) {
                aVar.j(6, str2);
            }
            String str3 = this.f245849m;
            if (str3 != null && zArr[7]) {
                aVar.j(7, str3);
            }
            com.tencent.mm.protobuf.g gVar = this.f245850n;
            if (gVar != null && zArr[8]) {
                aVar.b(8, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? 0 + gl5.a.h(1, this.f245843d) : 0;
            String str4 = this.f245844e;
            if (str4 != null && zArr[2]) {
                iH += gl5.a.j(2, str4);
            }
            if (zArr[3]) {
                iH += gl5.a.h(3, this.f245845f);
            }
            if (zArr[4]) {
                iH += gl5.a.h(4, this.f245846g);
            }
            if (zArr[5]) {
                iH += gl5.a.e(5, this.f245847h);
            }
            String str5 = this.f245848i;
            if (str5 != null && zArr[6]) {
                iH += gl5.a.j(6, str5);
            }
            String str6 = this.f245849m;
            if (str6 != null && zArr[7]) {
                iH += gl5.a.j(7, str6);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f245850n;
            return (gVar2 == null || !zArr[8]) ? iH : iH + gl5.a.b(8, gVar2);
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
                this.f245843d = aVar3.i(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f245844e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f245845f = aVar3.i(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f245846g = aVar3.i(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f245847h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f245848i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f245849m = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f245850n = aVar3.d(iIntValue);
                zArr[8] = true;
                return 0;
            default:
                return -1;
        }
    }
}
