package gf5;

/* loaded from: classes2.dex */
public class hc extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f240657d;

    /* renamed from: e, reason: collision with root package name */
    public String f240658e;

    /* renamed from: f, reason: collision with root package name */
    public String f240659f;

    /* renamed from: g, reason: collision with root package name */
    public String f240660g;

    /* renamed from: h, reason: collision with root package name */
    public String f240661h;

    /* renamed from: i, reason: collision with root package name */
    public int f240662i;

    /* renamed from: m, reason: collision with root package name */
    public int f240663m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean[] f240664n = new boolean[8];

    static {
        new hc();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public hc parseFrom(byte[] bArr) {
        return (hc) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof hc)) {
            return false;
        }
        hc hcVar = (hc) fVar;
        return oy0.f.a(this.f240657d, hcVar.f240657d) && oy0.f.a(this.f240658e, hcVar.f240658e) && oy0.f.a(this.f240659f, hcVar.f240659f) && oy0.f.a(this.f240660g, hcVar.f240660g) && oy0.f.a(this.f240661h, hcVar.f240661h) && oy0.f.a(Integer.valueOf(this.f240662i), Integer.valueOf(hcVar.f240662i)) && oy0.f.a(Integer.valueOf(this.f240663m), Integer.valueOf(hcVar.f240663m));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new hc();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        boolean[] zArr = this.f240664n;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f240657d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f240658e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f240659f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            String str4 = this.f240660g;
            if (str4 != null && zArr[4]) {
                aVar.j(4, str4);
            }
            String str5 = this.f240661h;
            if (str5 != null && zArr[5]) {
                aVar.j(5, str5);
            }
            if (zArr[6]) {
                aVar.e(6, this.f240662i);
            }
            if (zArr[7]) {
                aVar.e(7, this.f240663m);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f240657d;
            if (str6 != null && zArr[1]) {
                iE = 0 + gl5.a.j(1, str6);
            }
            String str7 = this.f240658e;
            if (str7 != null && zArr[2]) {
                iE += gl5.a.j(2, str7);
            }
            String str8 = this.f240659f;
            if (str8 != null && zArr[3]) {
                iE += gl5.a.j(3, str8);
            }
            String str9 = this.f240660g;
            if (str9 != null && zArr[4]) {
                iE += gl5.a.j(4, str9);
            }
            String str10 = this.f240661h;
            if (str10 != null && zArr[5]) {
                iE += gl5.a.j(5, str10);
            }
            if (zArr[6]) {
                iE += gl5.a.e(6, this.f240662i);
            }
            return zArr[7] ? iE + gl5.a.e(7, this.f240663m) : iE;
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
                this.f240657d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f240658e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f240659f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f240660g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f240661h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f240662i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f240663m = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            default:
                return -1;
        }
    }
}
