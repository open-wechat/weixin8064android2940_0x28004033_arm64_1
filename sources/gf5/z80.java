package gf5;

/* loaded from: classes2.dex */
public class z80 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f246596d;

    /* renamed from: e, reason: collision with root package name */
    public String f246597e;

    /* renamed from: f, reason: collision with root package name */
    public String f246598f;

    /* renamed from: g, reason: collision with root package name */
    public int f246599g;

    /* renamed from: h, reason: collision with root package name */
    public int f246600h;

    /* renamed from: i, reason: collision with root package name */
    public int f246601i;

    /* renamed from: m, reason: collision with root package name */
    public long f246602m;

    /* renamed from: n, reason: collision with root package name */
    public int f246603n;

    /* renamed from: o, reason: collision with root package name */
    public String f246604o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean[] f246605p = new boolean[10];

    static {
        new z80();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public z80 parseFrom(byte[] bArr) {
        return (z80) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof z80)) {
            return false;
        }
        z80 z80Var = (z80) fVar;
        return oy0.f.a(this.f246596d, z80Var.f246596d) && oy0.f.a(this.f246597e, z80Var.f246597e) && oy0.f.a(this.f246598f, z80Var.f246598f) && oy0.f.a(Integer.valueOf(this.f246599g), Integer.valueOf(z80Var.f246599g)) && oy0.f.a(Integer.valueOf(this.f246600h), Integer.valueOf(z80Var.f246600h)) && oy0.f.a(Integer.valueOf(this.f246601i), Integer.valueOf(z80Var.f246601i)) && oy0.f.a(Long.valueOf(this.f246602m), Long.valueOf(z80Var.f246602m)) && oy0.f.a(Integer.valueOf(this.f246603n), Integer.valueOf(z80Var.f246603n)) && oy0.f.a(this.f246604o, z80Var.f246604o);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new z80();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        boolean[] zArr = this.f246605p;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f246596d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f246597e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f246598f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            if (zArr[4]) {
                aVar.e(4, this.f246599g);
            }
            if (zArr[5]) {
                aVar.e(5, this.f246600h);
            }
            if (zArr[6]) {
                aVar.e(6, this.f246601i);
            }
            if (zArr[7]) {
                aVar.h(7, this.f246602m);
            }
            if (zArr[8]) {
                aVar.e(8, this.f246603n);
            }
            String str4 = this.f246604o;
            if (str4 != null && zArr[9]) {
                aVar.j(9, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f246596d;
            if (str5 != null && zArr[1]) {
                iE = 0 + gl5.a.j(1, str5);
            }
            String str6 = this.f246597e;
            if (str6 != null && zArr[2]) {
                iE += gl5.a.j(2, str6);
            }
            String str7 = this.f246598f;
            if (str7 != null && zArr[3]) {
                iE += gl5.a.j(3, str7);
            }
            if (zArr[4]) {
                iE += gl5.a.e(4, this.f246599g);
            }
            if (zArr[5]) {
                iE += gl5.a.e(5, this.f246600h);
            }
            if (zArr[6]) {
                iE += gl5.a.e(6, this.f246601i);
            }
            if (zArr[7]) {
                iE += gl5.a.h(7, this.f246602m);
            }
            if (zArr[8]) {
                iE += gl5.a.e(8, this.f246603n);
            }
            String str8 = this.f246604o;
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
                this.f246596d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f246597e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f246598f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f246599g = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f246600h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f246601i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f246602m = aVar3.i(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f246603n = aVar3.g(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f246604o = aVar3.k(iIntValue);
                zArr[9] = true;
                return 0;
            default:
                return -1;
        }
    }
}
