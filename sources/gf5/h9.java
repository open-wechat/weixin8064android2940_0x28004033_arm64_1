package gf5;

/* loaded from: classes2.dex */
public class h9 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f240620d;

    /* renamed from: e, reason: collision with root package name */
    public String f240621e;

    /* renamed from: f, reason: collision with root package name */
    public String f240622f;

    /* renamed from: g, reason: collision with root package name */
    public int f240623g;

    /* renamed from: h, reason: collision with root package name */
    public int f240624h;

    /* renamed from: i, reason: collision with root package name */
    public int f240625i;

    /* renamed from: m, reason: collision with root package name */
    public int f240626m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean[] f240627n = new boolean[8];

    static {
        new h9();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public h9 parseFrom(byte[] bArr) {
        return (h9) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof h9)) {
            return false;
        }
        h9 h9Var = (h9) fVar;
        return oy0.f.a(this.f240620d, h9Var.f240620d) && oy0.f.a(this.f240621e, h9Var.f240621e) && oy0.f.a(this.f240622f, h9Var.f240622f) && oy0.f.a(Integer.valueOf(this.f240623g), Integer.valueOf(h9Var.f240623g)) && oy0.f.a(Integer.valueOf(this.f240624h), Integer.valueOf(h9Var.f240624h)) && oy0.f.a(Integer.valueOf(this.f240625i), Integer.valueOf(h9Var.f240625i)) && oy0.f.a(Integer.valueOf(this.f240626m), Integer.valueOf(h9Var.f240626m));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new h9();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        boolean[] zArr = this.f240627n;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f240620d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f240621e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f240622f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            if (zArr[4]) {
                aVar.e(4, this.f240623g);
            }
            if (zArr[5]) {
                aVar.e(5, this.f240624h);
            }
            if (zArr[6]) {
                aVar.e(6, this.f240625i);
            }
            if (zArr[7]) {
                aVar.e(7, this.f240626m);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f240620d;
            if (str4 != null && zArr[1]) {
                iE = 0 + gl5.a.j(1, str4);
            }
            String str5 = this.f240621e;
            if (str5 != null && zArr[2]) {
                iE += gl5.a.j(2, str5);
            }
            String str6 = this.f240622f;
            if (str6 != null && zArr[3]) {
                iE += gl5.a.j(3, str6);
            }
            if (zArr[4]) {
                iE += gl5.a.e(4, this.f240623g);
            }
            if (zArr[5]) {
                iE += gl5.a.e(5, this.f240624h);
            }
            if (zArr[6]) {
                iE += gl5.a.e(6, this.f240625i);
            }
            return zArr[7] ? iE + gl5.a.e(7, this.f240626m) : iE;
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
                this.f240620d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f240621e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f240622f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f240623g = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f240624h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f240625i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f240626m = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            default:
                return -1;
        }
    }
}
