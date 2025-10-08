package com.tencent.mm.flutter.plugin.proto;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class p0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f64067d;

    /* renamed from: e, reason: collision with root package name */
    public long f64068e;

    /* renamed from: f, reason: collision with root package name */
    public int f64069f;

    /* renamed from: g, reason: collision with root package name */
    public String f64070g;

    /* renamed from: h, reason: collision with root package name */
    public String f64071h;

    /* renamed from: i, reason: collision with root package name */
    public String f64072i;

    /* renamed from: m, reason: collision with root package name */
    public String f64073m;

    /* renamed from: n, reason: collision with root package name */
    public String f64074n;

    /* renamed from: o, reason: collision with root package name */
    public String f64075o;

    /* renamed from: p, reason: collision with root package name */
    public String f64076p;

    /* renamed from: q, reason: collision with root package name */
    public String f64077q;

    /* renamed from: r, reason: collision with root package name */
    public b f64078r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f64079s;

    /* renamed from: t, reason: collision with root package name */
    public String f64080t;

    /* renamed from: u, reason: collision with root package name */
    public String f64081u;

    /* renamed from: v, reason: collision with root package name */
    public String f64082v;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof p0)) {
            return false;
        }
        p0 p0Var = (p0) fVar;
        return oy0.f.a(this.f64067d, p0Var.f64067d) && oy0.f.a(Long.valueOf(this.f64068e), Long.valueOf(p0Var.f64068e)) && oy0.f.a(Integer.valueOf(this.f64069f), Integer.valueOf(p0Var.f64069f)) && oy0.f.a(this.f64070g, p0Var.f64070g) && oy0.f.a(this.f64071h, p0Var.f64071h) && oy0.f.a(this.f64072i, p0Var.f64072i) && oy0.f.a(this.f64073m, p0Var.f64073m) && oy0.f.a(this.f64074n, p0Var.f64074n) && oy0.f.a(this.f64075o, p0Var.f64075o) && oy0.f.a(this.f64076p, p0Var.f64076p) && oy0.f.a(this.f64077q, p0Var.f64077q) && oy0.f.a(this.f64078r, p0Var.f64078r) && oy0.f.a(Boolean.valueOf(this.f64079s), Boolean.valueOf(p0Var.f64079s)) && oy0.f.a(this.f64080t, p0Var.f64080t) && oy0.f.a(this.f64081u, p0Var.f64081u) && oy0.f.a(this.f64082v, p0Var.f64082v);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f64067d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.h(2, this.f64068e);
            aVar.e(3, this.f64069f);
            String str2 = this.f64070g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f64071h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f64072i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            String str5 = this.f64073m;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            String str6 = this.f64074n;
            if (str6 != null) {
                aVar.j(8, str6);
            }
            String str7 = this.f64075o;
            if (str7 != null) {
                aVar.j(9, str7);
            }
            String str8 = this.f64076p;
            if (str8 != null) {
                aVar.j(10, str8);
            }
            String str9 = this.f64077q;
            if (str9 != null) {
                aVar.j(11, str9);
            }
            b bVar = this.f64078r;
            if (bVar != null) {
                aVar.i(12, bVar.computeSize());
                this.f64078r.writeFields(aVar);
            }
            aVar.a(13, this.f64079s);
            String str10 = this.f64080t;
            if (str10 != null) {
                aVar.j(14, str10);
            }
            String str11 = this.f64081u;
            if (str11 != null) {
                aVar.j(15, str11);
            }
            String str12 = this.f64082v;
            if (str12 != null) {
                aVar.j(16, str12);
            }
            return 0;
        }
        if (i16 == 1) {
            String str13 = this.f64067d;
            int iJ = (str13 != null ? gl5.a.j(1, str13) + 0 : 0) + gl5.a.h(2, this.f64068e) + gl5.a.e(3, this.f64069f);
            String str14 = this.f64070g;
            if (str14 != null) {
                iJ += gl5.a.j(4, str14);
            }
            String str15 = this.f64071h;
            if (str15 != null) {
                iJ += gl5.a.j(5, str15);
            }
            String str16 = this.f64072i;
            if (str16 != null) {
                iJ += gl5.a.j(6, str16);
            }
            String str17 = this.f64073m;
            if (str17 != null) {
                iJ += gl5.a.j(7, str17);
            }
            String str18 = this.f64074n;
            if (str18 != null) {
                iJ += gl5.a.j(8, str18);
            }
            String str19 = this.f64075o;
            if (str19 != null) {
                iJ += gl5.a.j(9, str19);
            }
            String str20 = this.f64076p;
            if (str20 != null) {
                iJ += gl5.a.j(10, str20);
            }
            String str21 = this.f64077q;
            if (str21 != null) {
                iJ += gl5.a.j(11, str21);
            }
            b bVar2 = this.f64078r;
            if (bVar2 != null) {
                iJ += gl5.a.i(12, bVar2.computeSize());
            }
            int iA = iJ + gl5.a.a(13, this.f64079s);
            String str22 = this.f64080t;
            if (str22 != null) {
                iA += gl5.a.j(14, str22);
            }
            String str23 = this.f64081u;
            if (str23 != null) {
                iA += gl5.a.j(15, str23);
            }
            String str24 = this.f64082v;
            return str24 != null ? iA + gl5.a.j(16, str24) : iA;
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
        p0 p0Var = (p0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                p0Var.f64067d = aVar3.k(iIntValue);
                return 0;
            case 2:
                p0Var.f64068e = aVar3.i(iIntValue);
                return 0;
            case 3:
                p0Var.f64069f = aVar3.g(iIntValue);
                return 0;
            case 4:
                p0Var.f64070g = aVar3.k(iIntValue);
                return 0;
            case 5:
                p0Var.f64071h = aVar3.k(iIntValue);
                return 0;
            case 6:
                p0Var.f64072i = aVar3.k(iIntValue);
                return 0;
            case 7:
                p0Var.f64073m = aVar3.k(iIntValue);
                return 0;
            case 8:
                p0Var.f64074n = aVar3.k(iIntValue);
                return 0;
            case 9:
                p0Var.f64075o = aVar3.k(iIntValue);
                return 0;
            case 10:
                p0Var.f64076p = aVar3.k(iIntValue);
                return 0;
            case 11:
                p0Var.f64077q = aVar3.k(iIntValue);
                return 0;
            case 12:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    b bVar3 = new b();
                    if (bArr != null && bArr.length > 0) {
                        bVar3.parseFrom(bArr);
                    }
                    p0Var.f64078r = bVar3;
                }
                return 0;
            case 13:
                p0Var.f64079s = aVar3.c(iIntValue);
                return 0;
            case 14:
                p0Var.f64080t = aVar3.k(iIntValue);
                return 0;
            case 15:
                p0Var.f64081u = aVar3.k(iIntValue);
                return 0;
            case 16:
                p0Var.f64082v = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
