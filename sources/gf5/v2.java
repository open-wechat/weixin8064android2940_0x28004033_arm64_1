package gf5;

/* loaded from: classes2.dex */
public class v2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f245198d;

    /* renamed from: e, reason: collision with root package name */
    public String f245199e;

    /* renamed from: f, reason: collision with root package name */
    public long f245200f;

    /* renamed from: g, reason: collision with root package name */
    public long f245201g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f245202h;

    /* renamed from: i, reason: collision with root package name */
    public long f245203i;

    /* renamed from: m, reason: collision with root package name */
    public long f245204m;

    /* renamed from: n, reason: collision with root package name */
    public long f245205n;

    /* renamed from: o, reason: collision with root package name */
    public long f245206o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean[] f245207p = new boolean[10];

    static {
        new v2();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public v2 parseFrom(byte[] bArr) {
        return (v2) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof v2)) {
            return false;
        }
        v2 v2Var = (v2) fVar;
        return oy0.f.a(Integer.valueOf(this.f245198d), Integer.valueOf(v2Var.f245198d)) && oy0.f.a(this.f245199e, v2Var.f245199e) && oy0.f.a(Long.valueOf(this.f245200f), Long.valueOf(v2Var.f245200f)) && oy0.f.a(Long.valueOf(this.f245201g), Long.valueOf(v2Var.f245201g)) && oy0.f.a(Boolean.valueOf(this.f245202h), Boolean.valueOf(v2Var.f245202h)) && oy0.f.a(Long.valueOf(this.f245203i), Long.valueOf(v2Var.f245203i)) && oy0.f.a(Long.valueOf(this.f245204m), Long.valueOf(v2Var.f245204m)) && oy0.f.a(Long.valueOf(this.f245205n), Long.valueOf(v2Var.f245205n)) && oy0.f.a(Long.valueOf(this.f245206o), Long.valueOf(v2Var.f245206o));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new v2();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f245207p;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f245198d);
            }
            String str = this.f245199e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            if (zArr[3]) {
                aVar.h(3, this.f245200f);
            }
            if (zArr[4]) {
                aVar.h(4, this.f245201g);
            }
            if (zArr[5]) {
                aVar.a(5, this.f245202h);
            }
            if (zArr[6]) {
                aVar.h(6, this.f245203i);
            }
            if (zArr[7]) {
                aVar.h(7, this.f245204m);
            }
            if (zArr[8]) {
                aVar.h(8, this.f245205n);
            }
            if (zArr[9]) {
                aVar.h(9, this.f245206o);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f245198d) : 0;
            String str2 = this.f245199e;
            if (str2 != null && zArr[2]) {
                iE += gl5.a.j(2, str2);
            }
            if (zArr[3]) {
                iE += gl5.a.h(3, this.f245200f);
            }
            if (zArr[4]) {
                iE += gl5.a.h(4, this.f245201g);
            }
            if (zArr[5]) {
                iE += gl5.a.a(5, this.f245202h);
            }
            if (zArr[6]) {
                iE += gl5.a.h(6, this.f245203i);
            }
            if (zArr[7]) {
                iE += gl5.a.h(7, this.f245204m);
            }
            if (zArr[8]) {
                iE += gl5.a.h(8, this.f245205n);
            }
            return zArr[9] ? iE + gl5.a.h(9, this.f245206o) : iE;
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
                this.f245198d = aVar3.g(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f245199e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f245200f = aVar3.i(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f245201g = aVar3.i(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f245202h = aVar3.c(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f245203i = aVar3.i(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f245204m = aVar3.i(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f245205n = aVar3.i(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f245206o = aVar3.i(iIntValue);
                zArr[9] = true;
                return 0;
            default:
                return -1;
        }
    }
}
