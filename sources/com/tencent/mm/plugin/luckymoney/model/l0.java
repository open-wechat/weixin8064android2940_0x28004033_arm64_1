package com.tencent.mm.plugin.luckymoney.model;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class l0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f136758d;

    /* renamed from: e, reason: collision with root package name */
    public int f136759e;

    /* renamed from: f, reason: collision with root package name */
    public String f136760f;

    /* renamed from: g, reason: collision with root package name */
    public k0 f136761g;

    /* renamed from: h, reason: collision with root package name */
    public int f136762h;

    /* renamed from: i, reason: collision with root package name */
    public int f136763i;

    /* renamed from: m, reason: collision with root package name */
    public String f136764m;

    /* renamed from: n, reason: collision with root package name */
    public String f136765n;

    /* renamed from: o, reason: collision with root package name */
    public int f136766o;

    /* renamed from: p, reason: collision with root package name */
    public long f136767p;

    /* renamed from: q, reason: collision with root package name */
    public int f136768q;

    /* renamed from: r, reason: collision with root package name */
    public String f136769r;

    /* renamed from: s, reason: collision with root package name */
    public int f136770s;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l0)) {
            return false;
        }
        l0 l0Var = (l0) fVar;
        return oy0.f.a(this.f136758d, l0Var.f136758d) && oy0.f.a(Integer.valueOf(this.f136759e), Integer.valueOf(l0Var.f136759e)) && oy0.f.a(this.f136760f, l0Var.f136760f) && oy0.f.a(this.f136761g, l0Var.f136761g) && oy0.f.a(Integer.valueOf(this.f136762h), Integer.valueOf(l0Var.f136762h)) && oy0.f.a(Integer.valueOf(this.f136763i), Integer.valueOf(l0Var.f136763i)) && oy0.f.a(this.f136764m, l0Var.f136764m) && oy0.f.a(this.f136765n, l0Var.f136765n) && oy0.f.a(Integer.valueOf(this.f136766o), Integer.valueOf(l0Var.f136766o)) && oy0.f.a(Long.valueOf(this.f136767p), Long.valueOf(l0Var.f136767p)) && oy0.f.a(Integer.valueOf(this.f136768q), Integer.valueOf(l0Var.f136768q)) && oy0.f.a(this.f136769r, l0Var.f136769r) && oy0.f.a(Integer.valueOf(this.f136770s), Integer.valueOf(l0Var.f136770s));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f136758d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f136759e);
            String str2 = this.f136760f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            k0 k0Var = this.f136761g;
            if (k0Var != null) {
                aVar.i(4, k0Var.computeSize());
                this.f136761g.writeFields(aVar);
            }
            aVar.e(5, this.f136762h);
            aVar.e(6, this.f136763i);
            String str3 = this.f136764m;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            String str4 = this.f136765n;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            aVar.e(9, this.f136766o);
            aVar.h(10, this.f136767p);
            aVar.e(11, this.f136768q);
            String str5 = this.f136769r;
            if (str5 != null) {
                aVar.j(12, str5);
            }
            aVar.e(13, this.f136770s);
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f136758d;
            int iJ = (str6 != null ? 0 + gl5.a.j(1, str6) : 0) + gl5.a.e(2, this.f136759e);
            String str7 = this.f136760f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            k0 k0Var2 = this.f136761g;
            if (k0Var2 != null) {
                iJ += gl5.a.i(4, k0Var2.computeSize());
            }
            int iE = iJ + gl5.a.e(5, this.f136762h) + gl5.a.e(6, this.f136763i);
            String str8 = this.f136764m;
            if (str8 != null) {
                iE += gl5.a.j(7, str8);
            }
            String str9 = this.f136765n;
            if (str9 != null) {
                iE += gl5.a.j(8, str9);
            }
            int iE2 = iE + gl5.a.e(9, this.f136766o) + gl5.a.h(10, this.f136767p) + gl5.a.e(11, this.f136768q);
            String str10 = this.f136769r;
            if (str10 != null) {
                iE2 += gl5.a.j(12, str10);
            }
            return iE2 + gl5.a.e(13, this.f136770s);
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
        l0 l0Var = (l0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                l0Var.f136758d = aVar3.k(iIntValue);
                return 0;
            case 2:
                l0Var.f136759e = aVar3.g(iIntValue);
                return 0;
            case 3:
                l0Var.f136760f = aVar3.k(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    k0 k0Var3 = new k0();
                    if (bArr != null && bArr.length > 0) {
                        k0Var3.parseFrom(bArr);
                    }
                    l0Var.f136761g = k0Var3;
                }
                return 0;
            case 5:
                l0Var.f136762h = aVar3.g(iIntValue);
                return 0;
            case 6:
                l0Var.f136763i = aVar3.g(iIntValue);
                return 0;
            case 7:
                l0Var.f136764m = aVar3.k(iIntValue);
                return 0;
            case 8:
                l0Var.f136765n = aVar3.k(iIntValue);
                return 0;
            case 9:
                l0Var.f136766o = aVar3.g(iIntValue);
                return 0;
            case 10:
                l0Var.f136767p = aVar3.i(iIntValue);
                return 0;
            case 11:
                l0Var.f136768q = aVar3.g(iIntValue);
                return 0;
            case 12:
                l0Var.f136769r = aVar3.k(iIntValue);
                return 0;
            case 13:
                l0Var.f136770s = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
