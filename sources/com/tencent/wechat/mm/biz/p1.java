package com.tencent.wechat.mm.biz;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class p1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f203381d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f203382e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f203383f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f203384g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f203385h = "";

    /* renamed from: i, reason: collision with root package name */
    public int f203386i = 0;

    /* renamed from: m, reason: collision with root package name */
    public String f203387m = "";

    /* renamed from: n, reason: collision with root package name */
    public String f203388n = "";

    /* renamed from: o, reason: collision with root package name */
    public final LinkedList f203389o = new LinkedList();

    /* renamed from: p, reason: collision with root package name */
    public final LinkedList f203390p = new LinkedList();

    /* renamed from: q, reason: collision with root package name */
    public int f203391q = 0;

    /* renamed from: r, reason: collision with root package name */
    public String f203392r = "";

    /* renamed from: s, reason: collision with root package name */
    public d3 f203393s = d3.f203113i;

    /* renamed from: t, reason: collision with root package name */
    public boolean f203394t = false;

    static {
        new p1();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public p1 parseFrom(byte[] bArr) {
        return (p1) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof p1)) {
            return false;
        }
        p1 p1Var = (p1) fVar;
        return oy0.f.a(this.f203381d, p1Var.f203381d) && oy0.f.a(this.f203382e, p1Var.f203382e) && oy0.f.a(this.f203383f, p1Var.f203383f) && oy0.f.a(this.f203384g, p1Var.f203384g) && oy0.f.a(this.f203385h, p1Var.f203385h) && oy0.f.a(Integer.valueOf(this.f203386i), Integer.valueOf(p1Var.f203386i)) && oy0.f.a(this.f203387m, p1Var.f203387m) && oy0.f.a(this.f203388n, p1Var.f203388n) && oy0.f.a(this.f203389o, p1Var.f203389o) && oy0.f.a(this.f203390p, p1Var.f203390p) && oy0.f.a(Integer.valueOf(this.f203391q), Integer.valueOf(p1Var.f203391q)) && oy0.f.a(this.f203392r, p1Var.f203392r) && oy0.f.a(this.f203393s, p1Var.f203393s) && oy0.f.a(Boolean.valueOf(this.f203394t), Boolean.valueOf(p1Var.f203394t));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new p1();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f203390p;
        LinkedList linkedList2 = this.f203389o;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f203381d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f203382e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f203383f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f203384g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f203385h;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            aVar.e(7, this.f203386i);
            String str6 = this.f203387m;
            if (str6 != null) {
                aVar.j(8, str6);
            }
            String str7 = this.f203388n;
            if (str7 != null) {
                aVar.j(9, str7);
            }
            aVar.g(10, 8, linkedList2);
            aVar.g(11, 1, linkedList);
            aVar.e(12, this.f203391q);
            String str8 = this.f203392r;
            if (str8 != null) {
                aVar.j(13, str8);
            }
            d3 d3Var = this.f203393s;
            if (d3Var != null) {
                aVar.i(14, d3Var.computeSize());
                this.f203393s.writeFields(aVar);
            }
            aVar.a(15, this.f203394t);
            return 0;
        }
        if (i16 == 1) {
            String str9 = this.f203381d;
            int iJ = str9 != null ? gl5.a.j(1, str9) + 0 : 0;
            String str10 = this.f203382e;
            if (str10 != null) {
                iJ += gl5.a.j(2, str10);
            }
            String str11 = this.f203383f;
            if (str11 != null) {
                iJ += gl5.a.j(3, str11);
            }
            String str12 = this.f203384g;
            if (str12 != null) {
                iJ += gl5.a.j(4, str12);
            }
            String str13 = this.f203385h;
            if (str13 != null) {
                iJ += gl5.a.j(6, str13);
            }
            int iE = iJ + gl5.a.e(7, this.f203386i);
            String str14 = this.f203387m;
            if (str14 != null) {
                iE += gl5.a.j(8, str14);
            }
            String str15 = this.f203388n;
            if (str15 != null) {
                iE += gl5.a.j(9, str15);
            }
            int iG = iE + gl5.a.g(10, 8, linkedList2) + gl5.a.g(11, 1, linkedList) + gl5.a.e(12, this.f203391q);
            String str16 = this.f203392r;
            if (str16 != null) {
                iG += gl5.a.j(13, str16);
            }
            d3 d3Var2 = this.f203393s;
            if (d3Var2 != null) {
                iG += gl5.a.i(14, d3Var2.computeSize());
            }
            return iG + gl5.a.a(15, this.f203394t);
        }
        if (i16 == 2) {
            linkedList2.clear();
            linkedList.clear();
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
                this.f203381d = aVar3.k(iIntValue);
                return 0;
            case 2:
                this.f203382e = aVar3.k(iIntValue);
                return 0;
            case 3:
                this.f203383f = aVar3.k(iIntValue);
                return 0;
            case 4:
                this.f203384g = aVar3.k(iIntValue);
                return 0;
            case 5:
            default:
                return -1;
            case 6:
                this.f203385h = aVar3.k(iIntValue);
                return 0;
            case 7:
                this.f203386i = aVar3.g(iIntValue);
                return 0;
            case 8:
                this.f203387m = aVar3.k(iIntValue);
                return 0;
            case 9:
                this.f203388n = aVar3.k(iIntValue);
                return 0;
            case 10:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    q1 q1Var = new q1();
                    if (bArr != null && bArr.length > 0) {
                        q1Var.parseFrom(bArr);
                    }
                    linkedList2.add(q1Var);
                }
                return 0;
            case 11:
                linkedList.add(aVar3.k(iIntValue));
                return 0;
            case 12:
                this.f203391q = aVar3.g(iIntValue);
                return 0;
            case 13:
                this.f203392r = aVar3.k(iIntValue);
                return 0;
            case 14:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    d3 d3Var3 = new d3();
                    if (bArr2 != null && bArr2.length > 0) {
                        d3Var3.parseFrom(bArr2);
                    }
                    this.f203393s = d3Var3;
                }
                return 0;
            case 15:
                this.f203394t = aVar3.c(iIntValue);
                return 0;
        }
    }
}
