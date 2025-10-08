package mv0;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class d0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f307182d;

    /* renamed from: e, reason: collision with root package name */
    public String f307183e;

    /* renamed from: f, reason: collision with root package name */
    public String f307184f;

    /* renamed from: g, reason: collision with root package name */
    public String f307185g;

    /* renamed from: h, reason: collision with root package name */
    public String f307186h;

    /* renamed from: i, reason: collision with root package name */
    public String f307187i;

    /* renamed from: m, reason: collision with root package name */
    public String f307188m;

    /* renamed from: n, reason: collision with root package name */
    public String f307189n;

    /* renamed from: o, reason: collision with root package name */
    public String f307190o;

    /* renamed from: p, reason: collision with root package name */
    public String f307191p;

    /* renamed from: q, reason: collision with root package name */
    public String f307192q;

    /* renamed from: r, reason: collision with root package name */
    public String f307193r;

    /* renamed from: s, reason: collision with root package name */
    public String f307194s;

    /* renamed from: t, reason: collision with root package name */
    public String f307195t;

    /* renamed from: u, reason: collision with root package name */
    public String f307196u;

    /* renamed from: v, reason: collision with root package name */
    public String f307197v;

    /* renamed from: w, reason: collision with root package name */
    public String f307198w;

    /* renamed from: x, reason: collision with root package name */
    public e0 f307199x;

    /* renamed from: y, reason: collision with root package name */
    public int f307200y;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) fVar;
        return oy0.f.a(this.f307182d, d0Var.f307182d) && oy0.f.a(this.f307183e, d0Var.f307183e) && oy0.f.a(this.f307184f, d0Var.f307184f) && oy0.f.a(this.f307185g, d0Var.f307185g) && oy0.f.a(this.f307186h, d0Var.f307186h) && oy0.f.a(this.f307187i, d0Var.f307187i) && oy0.f.a(this.f307188m, d0Var.f307188m) && oy0.f.a(this.f307189n, d0Var.f307189n) && oy0.f.a(this.f307190o, d0Var.f307190o) && oy0.f.a(this.f307191p, d0Var.f307191p) && oy0.f.a(this.f307192q, d0Var.f307192q) && oy0.f.a(this.f307193r, d0Var.f307193r) && oy0.f.a(this.f307194s, d0Var.f307194s) && oy0.f.a(this.f307195t, d0Var.f307195t) && oy0.f.a(this.f307196u, d0Var.f307196u) && oy0.f.a(this.f307197v, d0Var.f307197v) && oy0.f.a(this.f307198w, d0Var.f307198w) && oy0.f.a(this.f307199x, d0Var.f307199x) && oy0.f.a(Integer.valueOf(this.f307200y), Integer.valueOf(d0Var.f307200y));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f307182d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f307183e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f307184f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f307185g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f307186h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            String str6 = this.f307187i;
            if (str6 != null) {
                aVar.j(6, str6);
            }
            String str7 = this.f307188m;
            if (str7 != null) {
                aVar.j(7, str7);
            }
            String str8 = this.f307189n;
            if (str8 != null) {
                aVar.j(8, str8);
            }
            String str9 = this.f307190o;
            if (str9 != null) {
                aVar.j(9, str9);
            }
            String str10 = this.f307191p;
            if (str10 != null) {
                aVar.j(10, str10);
            }
            String str11 = this.f307192q;
            if (str11 != null) {
                aVar.j(11, str11);
            }
            String str12 = this.f307193r;
            if (str12 != null) {
                aVar.j(12, str12);
            }
            String str13 = this.f307194s;
            if (str13 != null) {
                aVar.j(13, str13);
            }
            String str14 = this.f307195t;
            if (str14 != null) {
                aVar.j(14, str14);
            }
            String str15 = this.f307196u;
            if (str15 != null) {
                aVar.j(16, str15);
            }
            String str16 = this.f307197v;
            if (str16 != null) {
                aVar.j(17, str16);
            }
            String str17 = this.f307198w;
            if (str17 != null) {
                aVar.j(18, str17);
            }
            e0 e0Var = this.f307199x;
            if (e0Var != null) {
                aVar.i(19, e0Var.computeSize());
                this.f307199x.writeFields(aVar);
            }
            aVar.e(20, this.f307200y);
            return 0;
        }
        if (i16 == 1) {
            String str18 = this.f307182d;
            int iJ = str18 != null ? gl5.a.j(1, str18) + 0 : 0;
            String str19 = this.f307183e;
            if (str19 != null) {
                iJ += gl5.a.j(2, str19);
            }
            String str20 = this.f307184f;
            if (str20 != null) {
                iJ += gl5.a.j(3, str20);
            }
            String str21 = this.f307185g;
            if (str21 != null) {
                iJ += gl5.a.j(4, str21);
            }
            String str22 = this.f307186h;
            if (str22 != null) {
                iJ += gl5.a.j(5, str22);
            }
            String str23 = this.f307187i;
            if (str23 != null) {
                iJ += gl5.a.j(6, str23);
            }
            String str24 = this.f307188m;
            if (str24 != null) {
                iJ += gl5.a.j(7, str24);
            }
            String str25 = this.f307189n;
            if (str25 != null) {
                iJ += gl5.a.j(8, str25);
            }
            String str26 = this.f307190o;
            if (str26 != null) {
                iJ += gl5.a.j(9, str26);
            }
            String str27 = this.f307191p;
            if (str27 != null) {
                iJ += gl5.a.j(10, str27);
            }
            String str28 = this.f307192q;
            if (str28 != null) {
                iJ += gl5.a.j(11, str28);
            }
            String str29 = this.f307193r;
            if (str29 != null) {
                iJ += gl5.a.j(12, str29);
            }
            String str30 = this.f307194s;
            if (str30 != null) {
                iJ += gl5.a.j(13, str30);
            }
            String str31 = this.f307195t;
            if (str31 != null) {
                iJ += gl5.a.j(14, str31);
            }
            String str32 = this.f307196u;
            if (str32 != null) {
                iJ += gl5.a.j(16, str32);
            }
            String str33 = this.f307197v;
            if (str33 != null) {
                iJ += gl5.a.j(17, str33);
            }
            String str34 = this.f307198w;
            if (str34 != null) {
                iJ += gl5.a.j(18, str34);
            }
            e0 e0Var2 = this.f307199x;
            if (e0Var2 != null) {
                iJ += gl5.a.i(19, e0Var2.computeSize());
            }
            return iJ + gl5.a.e(20, this.f307200y);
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
        d0 d0Var = (d0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                d0Var.f307182d = aVar3.k(iIntValue);
                return 0;
            case 2:
                d0Var.f307183e = aVar3.k(iIntValue);
                return 0;
            case 3:
                d0Var.f307184f = aVar3.k(iIntValue);
                return 0;
            case 4:
                d0Var.f307185g = aVar3.k(iIntValue);
                return 0;
            case 5:
                d0Var.f307186h = aVar3.k(iIntValue);
                return 0;
            case 6:
                d0Var.f307187i = aVar3.k(iIntValue);
                return 0;
            case 7:
                d0Var.f307188m = aVar3.k(iIntValue);
                return 0;
            case 8:
                d0Var.f307189n = aVar3.k(iIntValue);
                return 0;
            case 9:
                d0Var.f307190o = aVar3.k(iIntValue);
                return 0;
            case 10:
                d0Var.f307191p = aVar3.k(iIntValue);
                return 0;
            case 11:
                d0Var.f307192q = aVar3.k(iIntValue);
                return 0;
            case 12:
                d0Var.f307193r = aVar3.k(iIntValue);
                return 0;
            case 13:
                d0Var.f307194s = aVar3.k(iIntValue);
                return 0;
            case 14:
                d0Var.f307195t = aVar3.k(iIntValue);
                return 0;
            case 15:
            default:
                return -1;
            case 16:
                d0Var.f307196u = aVar3.k(iIntValue);
                return 0;
            case 17:
                d0Var.f307197v = aVar3.k(iIntValue);
                return 0;
            case 18:
                d0Var.f307198w = aVar3.k(iIntValue);
                return 0;
            case 19:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    e0 e0Var3 = new e0();
                    if (bArr != null && bArr.length > 0) {
                        e0Var3.parseFrom(bArr);
                    }
                    d0Var.f307199x = e0Var3;
                }
                return 0;
            case 20:
                d0Var.f307200y = aVar3.g(iIntValue);
                return 0;
        }
    }
}
