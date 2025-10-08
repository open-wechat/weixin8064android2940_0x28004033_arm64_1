package com.tencent.wechat.aff.iam_scan;

/* loaded from: classes13.dex */
public class i0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f202851d = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f202852e = "";

    /* renamed from: f, reason: collision with root package name */
    public int f202853f = 0;

    /* renamed from: g, reason: collision with root package name */
    public int f202854g = 0;

    /* renamed from: h, reason: collision with root package name */
    public int f202855h = 0;

    /* renamed from: i, reason: collision with root package name */
    public int f202856i = 0;

    /* renamed from: m, reason: collision with root package name */
    public boolean f202857m = false;

    /* renamed from: n, reason: collision with root package name */
    public int f202858n = 0;

    /* renamed from: o, reason: collision with root package name */
    public boolean f202859o = false;

    /* renamed from: p, reason: collision with root package name */
    public boolean f202860p = false;

    /* renamed from: q, reason: collision with root package name */
    public boolean f202861q = false;

    /* renamed from: r, reason: collision with root package name */
    public boolean f202862r = false;

    /* renamed from: s, reason: collision with root package name */
    public boolean f202863s = false;

    /* renamed from: t, reason: collision with root package name */
    public int f202864t = 0;

    /* renamed from: u, reason: collision with root package name */
    public int f202865u = 0;

    /* renamed from: v, reason: collision with root package name */
    public int f202866v = 0;

    /* renamed from: w, reason: collision with root package name */
    public boolean f202867w = false;

    /* renamed from: x, reason: collision with root package name */
    public int f202868x = 0;

    /* renamed from: y, reason: collision with root package name */
    public int f202869y = 0;

    /* renamed from: z, reason: collision with root package name */
    public int f202870z = 0;
    public int A = 0;
    public int B = 0;
    public int C = 0;

    static {
        new i0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public i0 parseFrom(byte[] bArr) {
        return (i0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i0)) {
            return false;
        }
        i0 i0Var = (i0) fVar;
        return oy0.f.a(Integer.valueOf(this.f202851d), Integer.valueOf(i0Var.f202851d)) && oy0.f.a(this.f202852e, i0Var.f202852e) && oy0.f.a(Integer.valueOf(this.f202853f), Integer.valueOf(i0Var.f202853f)) && oy0.f.a(Integer.valueOf(this.f202854g), Integer.valueOf(i0Var.f202854g)) && oy0.f.a(Integer.valueOf(this.f202855h), Integer.valueOf(i0Var.f202855h)) && oy0.f.a(Integer.valueOf(this.f202856i), Integer.valueOf(i0Var.f202856i)) && oy0.f.a(Boolean.valueOf(this.f202857m), Boolean.valueOf(i0Var.f202857m)) && oy0.f.a(Integer.valueOf(this.f202858n), Integer.valueOf(i0Var.f202858n)) && oy0.f.a(Boolean.valueOf(this.f202859o), Boolean.valueOf(i0Var.f202859o)) && oy0.f.a(Boolean.valueOf(this.f202860p), Boolean.valueOf(i0Var.f202860p)) && oy0.f.a(Boolean.valueOf(this.f202861q), Boolean.valueOf(i0Var.f202861q)) && oy0.f.a(Boolean.valueOf(this.f202862r), Boolean.valueOf(i0Var.f202862r)) && oy0.f.a(Boolean.valueOf(this.f202863s), Boolean.valueOf(i0Var.f202863s)) && oy0.f.a(Integer.valueOf(this.f202864t), Integer.valueOf(i0Var.f202864t)) && oy0.f.a(Integer.valueOf(this.f202865u), Integer.valueOf(i0Var.f202865u)) && oy0.f.a(Integer.valueOf(this.f202866v), Integer.valueOf(i0Var.f202866v)) && oy0.f.a(Boolean.valueOf(this.f202867w), Boolean.valueOf(i0Var.f202867w)) && oy0.f.a(Integer.valueOf(this.f202868x), Integer.valueOf(i0Var.f202868x)) && oy0.f.a(Integer.valueOf(this.f202869y), Integer.valueOf(i0Var.f202869y)) && oy0.f.a(Integer.valueOf(this.f202870z), Integer.valueOf(i0Var.f202870z)) && oy0.f.a(Integer.valueOf(this.A), Integer.valueOf(i0Var.A)) && oy0.f.a(Integer.valueOf(this.B), Integer.valueOf(i0Var.B)) && oy0.f.a(Integer.valueOf(this.C), Integer.valueOf(i0Var.C));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new i0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f202851d);
            String str = this.f202852e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f202853f);
            aVar.e(4, this.f202854g);
            aVar.e(5, this.f202855h);
            aVar.e(6, this.f202856i);
            aVar.a(7, this.f202857m);
            aVar.e(8, this.f202858n);
            aVar.a(9, this.f202859o);
            aVar.a(10, this.f202860p);
            aVar.a(11, this.f202861q);
            aVar.a(12, this.f202862r);
            aVar.a(13, this.f202863s);
            aVar.e(14, this.f202864t);
            aVar.e(15, this.f202865u);
            aVar.e(16, this.f202866v);
            aVar.a(17, this.f202867w);
            aVar.e(18, this.f202868x);
            aVar.e(19, this.f202869y);
            aVar.e(20, this.f202870z);
            aVar.e(21, this.A);
            aVar.e(22, this.B);
            aVar.e(23, this.C);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f202851d) + 0;
            String str2 = this.f202852e;
            if (str2 != null) {
                iE += gl5.a.j(2, str2);
            }
            return iE + gl5.a.e(3, this.f202853f) + gl5.a.e(4, this.f202854g) + gl5.a.e(5, this.f202855h) + gl5.a.e(6, this.f202856i) + gl5.a.a(7, this.f202857m) + gl5.a.e(8, this.f202858n) + gl5.a.a(9, this.f202859o) + gl5.a.a(10, this.f202860p) + gl5.a.a(11, this.f202861q) + gl5.a.a(12, this.f202862r) + gl5.a.a(13, this.f202863s) + gl5.a.e(14, this.f202864t) + gl5.a.e(15, this.f202865u) + gl5.a.e(16, this.f202866v) + gl5.a.a(17, this.f202867w) + gl5.a.e(18, this.f202868x) + gl5.a.e(19, this.f202869y) + gl5.a.e(20, this.f202870z) + gl5.a.e(21, this.A) + gl5.a.e(22, this.B) + gl5.a.e(23, this.C);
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
                this.f202851d = aVar3.g(iIntValue);
                return 0;
            case 2:
                this.f202852e = aVar3.k(iIntValue);
                return 0;
            case 3:
                this.f202853f = aVar3.g(iIntValue);
                return 0;
            case 4:
                this.f202854g = aVar3.g(iIntValue);
                return 0;
            case 5:
                this.f202855h = aVar3.g(iIntValue);
                return 0;
            case 6:
                this.f202856i = aVar3.g(iIntValue);
                return 0;
            case 7:
                this.f202857m = aVar3.c(iIntValue);
                return 0;
            case 8:
                this.f202858n = aVar3.g(iIntValue);
                return 0;
            case 9:
                this.f202859o = aVar3.c(iIntValue);
                return 0;
            case 10:
                this.f202860p = aVar3.c(iIntValue);
                return 0;
            case 11:
                this.f202861q = aVar3.c(iIntValue);
                return 0;
            case 12:
                this.f202862r = aVar3.c(iIntValue);
                return 0;
            case 13:
                this.f202863s = aVar3.c(iIntValue);
                return 0;
            case 14:
                this.f202864t = aVar3.g(iIntValue);
                return 0;
            case 15:
                this.f202865u = aVar3.g(iIntValue);
                return 0;
            case 16:
                this.f202866v = aVar3.g(iIntValue);
                return 0;
            case 17:
                this.f202867w = aVar3.c(iIntValue);
                return 0;
            case 18:
                this.f202868x = aVar3.g(iIntValue);
                return 0;
            case 19:
                this.f202869y = aVar3.g(iIntValue);
                return 0;
            case 20:
                this.f202870z = aVar3.g(iIntValue);
                return 0;
            case 21:
                this.A = aVar3.g(iIntValue);
                return 0;
            case 22:
                this.B = aVar3.g(iIntValue);
                return 0;
            case 23:
                this.C = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
