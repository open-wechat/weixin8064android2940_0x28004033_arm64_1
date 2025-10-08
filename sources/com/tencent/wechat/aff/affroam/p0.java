package com.tencent.wechat.aff.affroam;

/* loaded from: classes7.dex */
public class p0 extends com.tencent.mm.protobuf.f {

    /* renamed from: r, reason: collision with root package name */
    public static final p0 f202533r = new p0();

    /* renamed from: d, reason: collision with root package name */
    public String f202534d = "";

    /* renamed from: e, reason: collision with root package name */
    public long f202535e = 0;

    /* renamed from: f, reason: collision with root package name */
    public String f202536f = "";

    /* renamed from: g, reason: collision with root package name */
    public q0 f202537g = q0.AFFROAM_TASK_STATE_INITED;

    /* renamed from: h, reason: collision with root package name */
    public long f202538h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f202539i = 0;

    /* renamed from: m, reason: collision with root package name */
    public long f202540m = 0;

    /* renamed from: n, reason: collision with root package name */
    public long f202541n = 0;

    /* renamed from: o, reason: collision with root package name */
    public long f202542o = 0;

    /* renamed from: p, reason: collision with root package name */
    public r0 f202543p = r0.AFFROAM_TASK_TYPE_UNKNOWN;

    /* renamed from: q, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f202544q = com.tencent.mm.protobuf.g.f181695b;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof p0)) {
            return false;
        }
        p0 p0Var = (p0) fVar;
        return oy0.f.a(this.f202534d, p0Var.f202534d) && oy0.f.a(Long.valueOf(this.f202535e), Long.valueOf(p0Var.f202535e)) && oy0.f.a(this.f202536f, p0Var.f202536f) && oy0.f.a(this.f202537g, p0Var.f202537g) && oy0.f.a(Long.valueOf(this.f202538h), Long.valueOf(p0Var.f202538h)) && oy0.f.a(Long.valueOf(this.f202539i), Long.valueOf(p0Var.f202539i)) && oy0.f.a(Long.valueOf(this.f202540m), Long.valueOf(p0Var.f202540m)) && oy0.f.a(Long.valueOf(this.f202541n), Long.valueOf(p0Var.f202541n)) && oy0.f.a(Long.valueOf(this.f202542o), Long.valueOf(p0Var.f202542o)) && oy0.f.a(this.f202543p, p0Var.f202543p) && oy0.f.a(this.f202544q, p0Var.f202544q);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new p0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f202534d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.h(2, this.f202535e);
            String str2 = this.f202536f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            q0 q0Var = this.f202537g;
            if (q0Var != null) {
                aVar.e(4, q0Var.f202562d);
            }
            aVar.h(5, this.f202538h);
            aVar.h(6, this.f202539i);
            aVar.h(7, this.f202540m);
            aVar.h(8, this.f202541n);
            aVar.h(9, this.f202542o);
            r0 r0Var = this.f202543p;
            if (r0Var != null) {
                aVar.e(10, r0Var.f202573d);
            }
            com.tencent.mm.protobuf.g gVar = this.f202544q;
            if (gVar != null) {
                aVar.b(11, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f202534d;
            int iJ = (str3 != null ? 0 + gl5.a.j(1, str3) : 0) + gl5.a.h(2, this.f202535e);
            String str4 = this.f202536f;
            if (str4 != null) {
                iJ += gl5.a.j(3, str4);
            }
            q0 q0Var2 = this.f202537g;
            if (q0Var2 != null) {
                iJ += gl5.a.e(4, q0Var2.f202562d);
            }
            int iH = iJ + gl5.a.h(5, this.f202538h) + gl5.a.h(6, this.f202539i) + gl5.a.h(7, this.f202540m) + gl5.a.h(8, this.f202541n) + gl5.a.h(9, this.f202542o);
            r0 r0Var2 = this.f202543p;
            if (r0Var2 != null) {
                iH += gl5.a.e(10, r0Var2.f202573d);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f202544q;
            return gVar2 != null ? iH + gl5.a.b(11, gVar2) : iH;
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
                this.f202534d = aVar3.k(iIntValue);
                return 0;
            case 2:
                this.f202535e = aVar3.i(iIntValue);
                return 0;
            case 3:
                this.f202536f = aVar3.k(iIntValue);
                return 0;
            case 4:
                this.f202537g = q0.a(aVar3.g(iIntValue));
                return 0;
            case 5:
                this.f202538h = aVar3.i(iIntValue);
                return 0;
            case 6:
                this.f202539i = aVar3.i(iIntValue);
                return 0;
            case 7:
                this.f202540m = aVar3.i(iIntValue);
                return 0;
            case 8:
                this.f202541n = aVar3.i(iIntValue);
                return 0;
            case 9:
                this.f202542o = aVar3.i(iIntValue);
                return 0;
            case 10:
                this.f202543p = r0.a(aVar3.g(iIntValue));
                return 0;
            case 11:
                this.f202544q = aVar3.d(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (p0) super.parseFrom(bArr);
    }
}
