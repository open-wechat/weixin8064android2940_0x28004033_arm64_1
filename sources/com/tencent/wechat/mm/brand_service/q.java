package com.tencent.wechat.mm.brand_service;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class q extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f203976d;

    /* renamed from: e, reason: collision with root package name */
    public int f203977e;

    /* renamed from: f, reason: collision with root package name */
    public int f203978f;

    /* renamed from: g, reason: collision with root package name */
    public long f203979g;

    /* renamed from: h, reason: collision with root package name */
    public int f203980h;

    /* renamed from: i, reason: collision with root package name */
    public int f203981i;

    /* renamed from: m, reason: collision with root package name */
    public String f203982m;

    /* renamed from: n, reason: collision with root package name */
    public String f203983n;

    /* renamed from: o, reason: collision with root package name */
    public String f203984o;

    /* renamed from: p, reason: collision with root package name */
    public String f203985p;

    /* renamed from: q, reason: collision with root package name */
    public String f203986q;

    /* renamed from: r, reason: collision with root package name */
    public int f203987r;

    /* renamed from: s, reason: collision with root package name */
    public String f203988s;

    /* renamed from: t, reason: collision with root package name */
    public String f203989t;

    /* renamed from: u, reason: collision with root package name */
    public int f203990u;

    /* renamed from: v, reason: collision with root package name */
    public int f203991v;

    /* renamed from: w, reason: collision with root package name */
    public o f203992w;

    /* renamed from: x, reason: collision with root package name */
    public String f203993x;

    /* renamed from: y, reason: collision with root package name */
    public int f203994y;

    static {
        new q();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public q parseFrom(byte[] bArr) {
        return (q) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof q)) {
            return false;
        }
        q qVar = (q) fVar;
        return oy0.f.a(this.f203976d, qVar.f203976d) && oy0.f.a(Integer.valueOf(this.f203977e), Integer.valueOf(qVar.f203977e)) && oy0.f.a(Integer.valueOf(this.f203978f), Integer.valueOf(qVar.f203978f)) && oy0.f.a(Long.valueOf(this.f203979g), Long.valueOf(qVar.f203979g)) && oy0.f.a(Integer.valueOf(this.f203980h), Integer.valueOf(qVar.f203980h)) && oy0.f.a(Integer.valueOf(this.f203981i), Integer.valueOf(qVar.f203981i)) && oy0.f.a(this.f203982m, qVar.f203982m) && oy0.f.a(this.f203983n, qVar.f203983n) && oy0.f.a(this.f203984o, qVar.f203984o) && oy0.f.a(this.f203985p, qVar.f203985p) && oy0.f.a(this.f203986q, qVar.f203986q) && oy0.f.a(Integer.valueOf(this.f203987r), Integer.valueOf(qVar.f203987r)) && oy0.f.a(this.f203988s, qVar.f203988s) && oy0.f.a(this.f203989t, qVar.f203989t) && oy0.f.a(Integer.valueOf(this.f203990u), Integer.valueOf(qVar.f203990u)) && oy0.f.a(Integer.valueOf(this.f203991v), Integer.valueOf(qVar.f203991v)) && oy0.f.a(this.f203992w, qVar.f203992w) && oy0.f.a(this.f203993x, qVar.f203993x) && oy0.f.a(Integer.valueOf(this.f203994y), Integer.valueOf(qVar.f203994y));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new q();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f203976d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f203977e);
            aVar.e(3, this.f203978f);
            aVar.h(4, this.f203979g);
            aVar.e(5, this.f203980h);
            aVar.e(6, this.f203981i);
            String str2 = this.f203982m;
            if (str2 != null) {
                aVar.j(7, str2);
            }
            String str3 = this.f203983n;
            if (str3 != null) {
                aVar.j(8, str3);
            }
            String str4 = this.f203984o;
            if (str4 != null) {
                aVar.j(9, str4);
            }
            String str5 = this.f203985p;
            if (str5 != null) {
                aVar.j(10, str5);
            }
            String str6 = this.f203986q;
            if (str6 != null) {
                aVar.j(11, str6);
            }
            aVar.e(12, this.f203987r);
            String str7 = this.f203988s;
            if (str7 != null) {
                aVar.j(13, str7);
            }
            String str8 = this.f203989t;
            if (str8 != null) {
                aVar.j(14, str8);
            }
            aVar.e(15, this.f203990u);
            aVar.e(16, this.f203991v);
            o oVar = this.f203992w;
            if (oVar != null) {
                aVar.i(17, oVar.computeSize());
                this.f203992w.writeFields(aVar);
            }
            String str9 = this.f203993x;
            if (str9 != null) {
                aVar.j(18, str9);
            }
            aVar.e(19, this.f203994y);
            return 0;
        }
        if (i16 == 1) {
            String str10 = this.f203976d;
            int iJ = (str10 != null ? gl5.a.j(1, str10) + 0 : 0) + gl5.a.e(2, this.f203977e) + gl5.a.e(3, this.f203978f) + gl5.a.h(4, this.f203979g) + gl5.a.e(5, this.f203980h) + gl5.a.e(6, this.f203981i);
            String str11 = this.f203982m;
            if (str11 != null) {
                iJ += gl5.a.j(7, str11);
            }
            String str12 = this.f203983n;
            if (str12 != null) {
                iJ += gl5.a.j(8, str12);
            }
            String str13 = this.f203984o;
            if (str13 != null) {
                iJ += gl5.a.j(9, str13);
            }
            String str14 = this.f203985p;
            if (str14 != null) {
                iJ += gl5.a.j(10, str14);
            }
            String str15 = this.f203986q;
            if (str15 != null) {
                iJ += gl5.a.j(11, str15);
            }
            int iE = iJ + gl5.a.e(12, this.f203987r);
            String str16 = this.f203988s;
            if (str16 != null) {
                iE += gl5.a.j(13, str16);
            }
            String str17 = this.f203989t;
            if (str17 != null) {
                iE += gl5.a.j(14, str17);
            }
            int iE2 = iE + gl5.a.e(15, this.f203990u) + gl5.a.e(16, this.f203991v);
            o oVar2 = this.f203992w;
            if (oVar2 != null) {
                iE2 += gl5.a.i(17, oVar2.computeSize());
            }
            String str18 = this.f203993x;
            if (str18 != null) {
                iE2 += gl5.a.j(18, str18);
            }
            return iE2 + gl5.a.e(19, this.f203994y);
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
                this.f203976d = aVar3.k(iIntValue);
                return 0;
            case 2:
                this.f203977e = aVar3.g(iIntValue);
                return 0;
            case 3:
                this.f203978f = aVar3.g(iIntValue);
                return 0;
            case 4:
                this.f203979g = aVar3.i(iIntValue);
                return 0;
            case 5:
                this.f203980h = aVar3.g(iIntValue);
                return 0;
            case 6:
                this.f203981i = aVar3.g(iIntValue);
                return 0;
            case 7:
                this.f203982m = aVar3.k(iIntValue);
                return 0;
            case 8:
                this.f203983n = aVar3.k(iIntValue);
                return 0;
            case 9:
                this.f203984o = aVar3.k(iIntValue);
                return 0;
            case 10:
                this.f203985p = aVar3.k(iIntValue);
                return 0;
            case 11:
                this.f203986q = aVar3.k(iIntValue);
                return 0;
            case 12:
                this.f203987r = aVar3.g(iIntValue);
                return 0;
            case 13:
                this.f203988s = aVar3.k(iIntValue);
                return 0;
            case 14:
                this.f203989t = aVar3.k(iIntValue);
                return 0;
            case 15:
                this.f203990u = aVar3.g(iIntValue);
                return 0;
            case 16:
                this.f203991v = aVar3.g(iIntValue);
                return 0;
            case 17:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    o oVar3 = new o();
                    if (bArr != null && bArr.length > 0) {
                        oVar3.parseFrom(bArr);
                    }
                    this.f203992w = oVar3;
                }
                return 0;
            case 18:
                this.f203993x = aVar3.k(iIntValue);
                return 0;
            case 19:
                this.f203994y = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
