package com.tencent.wechat.mm.biz;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class p2 extends com.tencent.mm.protobuf.f {

    /* renamed from: s, reason: collision with root package name */
    public static final p2 f203395s = new p2();

    /* renamed from: d, reason: collision with root package name */
    public String f203396d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f203397e = "";

    /* renamed from: f, reason: collision with root package name */
    public int f203398f = 0;

    /* renamed from: g, reason: collision with root package name */
    public String f203399g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f203400h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f203401i = "";

    /* renamed from: m, reason: collision with root package name */
    public String f203402m = "";

    /* renamed from: n, reason: collision with root package name */
    public int f203403n = 0;

    /* renamed from: o, reason: collision with root package name */
    public int f203404o = 0;

    /* renamed from: p, reason: collision with root package name */
    public n2 f203405p = n2.f203340e;

    /* renamed from: q, reason: collision with root package name */
    public o2 f203406q = o2.f203368f;

    /* renamed from: r, reason: collision with root package name */
    public String f203407r = "";

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public p2 parseFrom(byte[] bArr) {
        return (p2) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof p2)) {
            return false;
        }
        p2 p2Var = (p2) fVar;
        return oy0.f.a(this.f203396d, p2Var.f203396d) && oy0.f.a(this.f203397e, p2Var.f203397e) && oy0.f.a(Integer.valueOf(this.f203398f), Integer.valueOf(p2Var.f203398f)) && oy0.f.a(this.f203399g, p2Var.f203399g) && oy0.f.a(this.f203400h, p2Var.f203400h) && oy0.f.a(this.f203401i, p2Var.f203401i) && oy0.f.a(this.f203402m, p2Var.f203402m) && oy0.f.a(Integer.valueOf(this.f203403n), Integer.valueOf(p2Var.f203403n)) && oy0.f.a(Integer.valueOf(this.f203404o), Integer.valueOf(p2Var.f203404o)) && oy0.f.a(this.f203405p, p2Var.f203405p) && oy0.f.a(this.f203406q, p2Var.f203406q) && oy0.f.a(this.f203407r, p2Var.f203407r);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new p2();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f203396d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f203397e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f203398f);
            String str3 = this.f203399g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f203400h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f203401i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            String str6 = this.f203402m;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            aVar.e(8, this.f203403n);
            aVar.e(9, this.f203404o);
            n2 n2Var = this.f203405p;
            if (n2Var != null) {
                aVar.i(10, n2Var.computeSize());
                this.f203405p.writeFields(aVar);
            }
            o2 o2Var = this.f203406q;
            if (o2Var != null) {
                aVar.i(11, o2Var.computeSize());
                this.f203406q.writeFields(aVar);
            }
            String str7 = this.f203407r;
            if (str7 != null) {
                aVar.j(12, str7);
            }
            return 0;
        }
        if (i16 == 1) {
            String str8 = this.f203396d;
            int iJ = str8 != null ? 0 + gl5.a.j(1, str8) : 0;
            String str9 = this.f203397e;
            if (str9 != null) {
                iJ += gl5.a.j(2, str9);
            }
            int iE = iJ + gl5.a.e(3, this.f203398f);
            String str10 = this.f203399g;
            if (str10 != null) {
                iE += gl5.a.j(4, str10);
            }
            String str11 = this.f203400h;
            if (str11 != null) {
                iE += gl5.a.j(5, str11);
            }
            String str12 = this.f203401i;
            if (str12 != null) {
                iE += gl5.a.j(6, str12);
            }
            String str13 = this.f203402m;
            if (str13 != null) {
                iE += gl5.a.j(7, str13);
            }
            int iE2 = iE + gl5.a.e(8, this.f203403n) + gl5.a.e(9, this.f203404o);
            n2 n2Var2 = this.f203405p;
            if (n2Var2 != null) {
                iE2 += gl5.a.i(10, n2Var2.computeSize());
            }
            o2 o2Var2 = this.f203406q;
            if (o2Var2 != null) {
                iE2 += gl5.a.i(11, o2Var2.computeSize());
            }
            String str14 = this.f203407r;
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
                this.f203396d = aVar3.k(iIntValue);
                return 0;
            case 2:
                this.f203397e = aVar3.k(iIntValue);
                return 0;
            case 3:
                this.f203398f = aVar3.g(iIntValue);
                return 0;
            case 4:
                this.f203399g = aVar3.k(iIntValue);
                return 0;
            case 5:
                this.f203400h = aVar3.k(iIntValue);
                return 0;
            case 6:
                this.f203401i = aVar3.k(iIntValue);
                return 0;
            case 7:
                this.f203402m = aVar3.k(iIntValue);
                return 0;
            case 8:
                this.f203403n = aVar3.g(iIntValue);
                return 0;
            case 9:
                this.f203404o = aVar3.g(iIntValue);
                return 0;
            case 10:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    n2 n2Var3 = new n2();
                    if (bArr != null && bArr.length > 0) {
                        n2Var3.parseFrom(bArr);
                    }
                    this.f203405p = n2Var3;
                }
                return 0;
            case 11:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    o2 o2Var3 = new o2();
                    if (bArr2 != null && bArr2.length > 0) {
                        o2Var3.parseFrom(bArr2);
                    }
                    this.f203406q = o2Var3;
                }
                return 0;
            case 12:
                this.f203407r = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
