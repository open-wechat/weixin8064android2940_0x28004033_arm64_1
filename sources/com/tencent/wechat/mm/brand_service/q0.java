package com.tencent.wechat.mm.brand_service;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class q0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f203995d;

    /* renamed from: e, reason: collision with root package name */
    public String f203996e;

    /* renamed from: f, reason: collision with root package name */
    public int f203997f;

    /* renamed from: g, reason: collision with root package name */
    public String f203998g;

    /* renamed from: h, reason: collision with root package name */
    public String f203999h;

    /* renamed from: i, reason: collision with root package name */
    public String f204000i;

    /* renamed from: m, reason: collision with root package name */
    public String f204001m;

    /* renamed from: n, reason: collision with root package name */
    public int f204002n;

    /* renamed from: o, reason: collision with root package name */
    public int f204003o;

    /* renamed from: p, reason: collision with root package name */
    public o0 f204004p;

    /* renamed from: q, reason: collision with root package name */
    public p0 f204005q;

    /* renamed from: r, reason: collision with root package name */
    public String f204006r;

    static {
        new q0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public q0 parseFrom(byte[] bArr) {
        return (q0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof q0)) {
            return false;
        }
        q0 q0Var = (q0) fVar;
        return oy0.f.a(this.f203995d, q0Var.f203995d) && oy0.f.a(this.f203996e, q0Var.f203996e) && oy0.f.a(Integer.valueOf(this.f203997f), Integer.valueOf(q0Var.f203997f)) && oy0.f.a(this.f203998g, q0Var.f203998g) && oy0.f.a(this.f203999h, q0Var.f203999h) && oy0.f.a(this.f204000i, q0Var.f204000i) && oy0.f.a(this.f204001m, q0Var.f204001m) && oy0.f.a(Integer.valueOf(this.f204002n), Integer.valueOf(q0Var.f204002n)) && oy0.f.a(Integer.valueOf(this.f204003o), Integer.valueOf(q0Var.f204003o)) && oy0.f.a(this.f204004p, q0Var.f204004p) && oy0.f.a(this.f204005q, q0Var.f204005q) && oy0.f.a(this.f204006r, q0Var.f204006r);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new q0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f203995d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f203996e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f203997f);
            String str3 = this.f203998g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f203999h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f204000i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            String str6 = this.f204001m;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            aVar.e(8, this.f204002n);
            aVar.e(9, this.f204003o);
            o0 o0Var = this.f204004p;
            if (o0Var != null) {
                aVar.i(10, o0Var.computeSize());
                this.f204004p.writeFields(aVar);
            }
            p0 p0Var = this.f204005q;
            if (p0Var != null) {
                aVar.i(11, p0Var.computeSize());
                this.f204005q.writeFields(aVar);
            }
            String str7 = this.f204006r;
            if (str7 != null) {
                aVar.j(12, str7);
            }
            return 0;
        }
        if (i16 == 1) {
            String str8 = this.f203995d;
            int iJ = str8 != null ? 0 + gl5.a.j(1, str8) : 0;
            String str9 = this.f203996e;
            if (str9 != null) {
                iJ += gl5.a.j(2, str9);
            }
            int iE = iJ + gl5.a.e(3, this.f203997f);
            String str10 = this.f203998g;
            if (str10 != null) {
                iE += gl5.a.j(4, str10);
            }
            String str11 = this.f203999h;
            if (str11 != null) {
                iE += gl5.a.j(5, str11);
            }
            String str12 = this.f204000i;
            if (str12 != null) {
                iE += gl5.a.j(6, str12);
            }
            String str13 = this.f204001m;
            if (str13 != null) {
                iE += gl5.a.j(7, str13);
            }
            int iE2 = iE + gl5.a.e(8, this.f204002n) + gl5.a.e(9, this.f204003o);
            o0 o0Var2 = this.f204004p;
            if (o0Var2 != null) {
                iE2 += gl5.a.i(10, o0Var2.computeSize());
            }
            p0 p0Var2 = this.f204005q;
            if (p0Var2 != null) {
                iE2 += gl5.a.i(11, p0Var2.computeSize());
            }
            String str14 = this.f204006r;
            return str14 != null ? iE2 + gl5.a.j(12, str14) : iE2;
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
                this.f203995d = aVar3.k(iIntValue);
                return 0;
            case 2:
                this.f203996e = aVar3.k(iIntValue);
                return 0;
            case 3:
                this.f203997f = aVar3.g(iIntValue);
                return 0;
            case 4:
                this.f203998g = aVar3.k(iIntValue);
                return 0;
            case 5:
                this.f203999h = aVar3.k(iIntValue);
                return 0;
            case 6:
                this.f204000i = aVar3.k(iIntValue);
                return 0;
            case 7:
                this.f204001m = aVar3.k(iIntValue);
                return 0;
            case 8:
                this.f204002n = aVar3.g(iIntValue);
                return 0;
            case 9:
                this.f204003o = aVar3.g(iIntValue);
                return 0;
            case 10:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    o0 o0Var3 = new o0();
                    if (bArr != null && bArr.length > 0) {
                        o0Var3.parseFrom(bArr);
                    }
                    this.f204004p = o0Var3;
                }
                return 0;
            case 11:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    p0 p0Var3 = new p0();
                    if (bArr2 != null && bArr2.length > 0) {
                        p0Var3.parseFrom(bArr2);
                    }
                    this.f204005q = p0Var3;
                }
                return 0;
            case 12:
                this.f204006r = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
