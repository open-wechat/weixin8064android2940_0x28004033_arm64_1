package com.tencent.wechat.aff.affroam;

/* loaded from: classes7.dex */
public class k0 extends com.tencent.mm.protobuf.f {

    /* renamed from: y, reason: collision with root package name */
    public static final k0 f202470y = new k0();

    /* renamed from: d, reason: collision with root package name */
    public long f202471d = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f202472e = "";

    /* renamed from: f, reason: collision with root package name */
    public r0 f202473f = r0.AFFROAM_TASK_TYPE_UNKNOWN;

    /* renamed from: g, reason: collision with root package name */
    public long f202474g = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f202475h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f202476i = 0;

    /* renamed from: m, reason: collision with root package name */
    public long f202477m = 0;

    /* renamed from: n, reason: collision with root package name */
    public long f202478n = 0;

    /* renamed from: o, reason: collision with root package name */
    public long f202479o = 0;

    /* renamed from: p, reason: collision with root package name */
    public long f202480p = 0;

    /* renamed from: q, reason: collision with root package name */
    public long f202481q = 0;

    /* renamed from: r, reason: collision with root package name */
    public long f202482r = 0;

    /* renamed from: s, reason: collision with root package name */
    public long f202483s = 0;

    /* renamed from: t, reason: collision with root package name */
    public long f202484t = 0;

    /* renamed from: u, reason: collision with root package name */
    public long f202485u = 0;

    /* renamed from: v, reason: collision with root package name */
    public long f202486v = 0;

    /* renamed from: w, reason: collision with root package name */
    public long f202487w = 0;

    /* renamed from: x, reason: collision with root package name */
    public long f202488x = 0;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof k0)) {
            return false;
        }
        k0 k0Var = (k0) fVar;
        return oy0.f.a(Long.valueOf(this.f202471d), Long.valueOf(k0Var.f202471d)) && oy0.f.a(this.f202472e, k0Var.f202472e) && oy0.f.a(this.f202473f, k0Var.f202473f) && oy0.f.a(Long.valueOf(this.f202474g), Long.valueOf(k0Var.f202474g)) && oy0.f.a(Long.valueOf(this.f202475h), Long.valueOf(k0Var.f202475h)) && oy0.f.a(Long.valueOf(this.f202476i), Long.valueOf(k0Var.f202476i)) && oy0.f.a(Long.valueOf(this.f202477m), Long.valueOf(k0Var.f202477m)) && oy0.f.a(Long.valueOf(this.f202478n), Long.valueOf(k0Var.f202478n)) && oy0.f.a(Long.valueOf(this.f202479o), Long.valueOf(k0Var.f202479o)) && oy0.f.a(Long.valueOf(this.f202480p), Long.valueOf(k0Var.f202480p)) && oy0.f.a(Long.valueOf(this.f202481q), Long.valueOf(k0Var.f202481q)) && oy0.f.a(Long.valueOf(this.f202482r), Long.valueOf(k0Var.f202482r)) && oy0.f.a(Long.valueOf(this.f202483s), Long.valueOf(k0Var.f202483s)) && oy0.f.a(Long.valueOf(this.f202484t), Long.valueOf(k0Var.f202484t)) && oy0.f.a(Long.valueOf(this.f202485u), Long.valueOf(k0Var.f202485u)) && oy0.f.a(Long.valueOf(this.f202486v), Long.valueOf(k0Var.f202486v)) && oy0.f.a(Long.valueOf(this.f202487w), Long.valueOf(k0Var.f202487w)) && oy0.f.a(Long.valueOf(this.f202488x), Long.valueOf(k0Var.f202488x));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new k0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f202471d);
            String str = this.f202472e;
            if (str != null) {
                aVar.j(2, str);
            }
            r0 r0Var = this.f202473f;
            if (r0Var != null) {
                aVar.e(3, r0Var.f202573d);
            }
            aVar.h(4, this.f202474g);
            aVar.h(5, this.f202475h);
            aVar.h(6, this.f202476i);
            aVar.h(7, this.f202477m);
            aVar.h(8, this.f202478n);
            aVar.h(9, this.f202479o);
            aVar.h(10, this.f202480p);
            aVar.h(11, this.f202481q);
            aVar.h(12, this.f202482r);
            aVar.h(13, this.f202483s);
            aVar.h(14, this.f202484t);
            aVar.h(15, this.f202485u);
            aVar.h(16, this.f202486v);
            aVar.h(17, this.f202487w);
            aVar.h(18, this.f202488x);
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f202471d) + 0;
            String str2 = this.f202472e;
            if (str2 != null) {
                iH += gl5.a.j(2, str2);
            }
            r0 r0Var2 = this.f202473f;
            if (r0Var2 != null) {
                iH += gl5.a.e(3, r0Var2.f202573d);
            }
            return iH + gl5.a.h(4, this.f202474g) + gl5.a.h(5, this.f202475h) + gl5.a.h(6, this.f202476i) + gl5.a.h(7, this.f202477m) + gl5.a.h(8, this.f202478n) + gl5.a.h(9, this.f202479o) + gl5.a.h(10, this.f202480p) + gl5.a.h(11, this.f202481q) + gl5.a.h(12, this.f202482r) + gl5.a.h(13, this.f202483s) + gl5.a.h(14, this.f202484t) + gl5.a.h(15, this.f202485u) + gl5.a.h(16, this.f202486v) + gl5.a.h(17, this.f202487w) + gl5.a.h(18, this.f202488x);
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
                this.f202471d = aVar3.i(iIntValue);
                return 0;
            case 2:
                this.f202472e = aVar3.k(iIntValue);
                return 0;
            case 3:
                this.f202473f = r0.a(aVar3.g(iIntValue));
                return 0;
            case 4:
                this.f202474g = aVar3.i(iIntValue);
                return 0;
            case 5:
                this.f202475h = aVar3.i(iIntValue);
                return 0;
            case 6:
                this.f202476i = aVar3.i(iIntValue);
                return 0;
            case 7:
                this.f202477m = aVar3.i(iIntValue);
                return 0;
            case 8:
                this.f202478n = aVar3.i(iIntValue);
                return 0;
            case 9:
                this.f202479o = aVar3.i(iIntValue);
                return 0;
            case 10:
                this.f202480p = aVar3.i(iIntValue);
                return 0;
            case 11:
                this.f202481q = aVar3.i(iIntValue);
                return 0;
            case 12:
                this.f202482r = aVar3.i(iIntValue);
                return 0;
            case 13:
                this.f202483s = aVar3.i(iIntValue);
                return 0;
            case 14:
                this.f202484t = aVar3.i(iIntValue);
                return 0;
            case 15:
                this.f202485u = aVar3.i(iIntValue);
                return 0;
            case 16:
                this.f202486v = aVar3.i(iIntValue);
                return 0;
            case 17:
                this.f202487w = aVar3.i(iIntValue);
                return 0;
            case 18:
                this.f202488x = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (k0) super.parseFrom(bArr);
    }
}
