package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class dv4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f397679d;

    /* renamed from: e, reason: collision with root package name */
    public int f397680e;

    /* renamed from: f, reason: collision with root package name */
    public String f397681f;

    /* renamed from: g, reason: collision with root package name */
    public int f397682g;

    /* renamed from: h, reason: collision with root package name */
    public String f397683h;

    /* renamed from: i, reason: collision with root package name */
    public int f397684i;

    /* renamed from: m, reason: collision with root package name */
    public String f397685m;

    /* renamed from: n, reason: collision with root package name */
    public int f397686n;

    /* renamed from: o, reason: collision with root package name */
    public int f397687o;

    /* renamed from: p, reason: collision with root package name */
    public String f397688p;

    /* renamed from: q, reason: collision with root package name */
    public String f397689q;

    /* renamed from: r, reason: collision with root package name */
    public String f397690r;

    /* renamed from: s, reason: collision with root package name */
    public String f397691s;

    /* renamed from: t, reason: collision with root package name */
    public String f397692t;

    /* renamed from: u, reason: collision with root package name */
    public String f397693u;

    /* renamed from: v, reason: collision with root package name */
    public int f397694v;

    /* renamed from: w, reason: collision with root package name */
    public final LinkedList f397695w = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof dv4)) {
            return false;
        }
        dv4 dv4Var = (dv4) fVar;
        return oy0.f.a(this.f397679d, dv4Var.f397679d) && oy0.f.a(Integer.valueOf(this.f397680e), Integer.valueOf(dv4Var.f397680e)) && oy0.f.a(this.f397681f, dv4Var.f397681f) && oy0.f.a(Integer.valueOf(this.f397682g), Integer.valueOf(dv4Var.f397682g)) && oy0.f.a(this.f397683h, dv4Var.f397683h) && oy0.f.a(Integer.valueOf(this.f397684i), Integer.valueOf(dv4Var.f397684i)) && oy0.f.a(this.f397685m, dv4Var.f397685m) && oy0.f.a(Integer.valueOf(this.f397686n), Integer.valueOf(dv4Var.f397686n)) && oy0.f.a(Integer.valueOf(this.f397687o), Integer.valueOf(dv4Var.f397687o)) && oy0.f.a(this.f397688p, dv4Var.f397688p) && oy0.f.a(this.f397689q, dv4Var.f397689q) && oy0.f.a(this.f397690r, dv4Var.f397690r) && oy0.f.a(this.f397691s, dv4Var.f397691s) && oy0.f.a(this.f397692t, dv4Var.f397692t) && oy0.f.a(this.f397693u, dv4Var.f397693u) && oy0.f.a(Integer.valueOf(this.f397694v), Integer.valueOf(dv4Var.f397694v)) && oy0.f.a(this.f397695w, dv4Var.f397695w);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f397695w;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f397679d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f397680e);
            String str2 = this.f397681f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f397682g);
            String str3 = this.f397683h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.e(6, this.f397684i);
            String str4 = this.f397685m;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            aVar.e(8, this.f397686n);
            aVar.e(9, this.f397687o);
            String str5 = this.f397688p;
            if (str5 != null) {
                aVar.j(10, str5);
            }
            String str6 = this.f397689q;
            if (str6 != null) {
                aVar.j(11, str6);
            }
            String str7 = this.f397690r;
            if (str7 != null) {
                aVar.j(12, str7);
            }
            String str8 = this.f397691s;
            if (str8 != null) {
                aVar.j(13, str8);
            }
            String str9 = this.f397692t;
            if (str9 != null) {
                aVar.j(14, str9);
            }
            String str10 = this.f397693u;
            if (str10 != null) {
                aVar.j(15, str10);
            }
            aVar.e(16, this.f397694v);
            aVar.g(17, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            String str11 = this.f397679d;
            int iJ = (str11 != null ? gl5.a.j(1, str11) + 0 : 0) + gl5.a.e(2, this.f397680e);
            String str12 = this.f397681f;
            if (str12 != null) {
                iJ += gl5.a.j(3, str12);
            }
            int iE = iJ + gl5.a.e(4, this.f397682g);
            String str13 = this.f397683h;
            if (str13 != null) {
                iE += gl5.a.j(5, str13);
            }
            int iE2 = iE + gl5.a.e(6, this.f397684i);
            String str14 = this.f397685m;
            if (str14 != null) {
                iE2 += gl5.a.j(7, str14);
            }
            int iE3 = iE2 + gl5.a.e(8, this.f397686n) + gl5.a.e(9, this.f397687o);
            String str15 = this.f397688p;
            if (str15 != null) {
                iE3 += gl5.a.j(10, str15);
            }
            String str16 = this.f397689q;
            if (str16 != null) {
                iE3 += gl5.a.j(11, str16);
            }
            String str17 = this.f397690r;
            if (str17 != null) {
                iE3 += gl5.a.j(12, str17);
            }
            String str18 = this.f397691s;
            if (str18 != null) {
                iE3 += gl5.a.j(13, str18);
            }
            String str19 = this.f397692t;
            if (str19 != null) {
                iE3 += gl5.a.j(14, str19);
            }
            String str20 = this.f397693u;
            if (str20 != null) {
                iE3 += gl5.a.j(15, str20);
            }
            return iE3 + gl5.a.e(16, this.f397694v) + gl5.a.g(17, 8, linkedList);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        dv4 dv4Var = (dv4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                dv4Var.f397679d = aVar3.k(iIntValue);
                return 0;
            case 2:
                dv4Var.f397680e = aVar3.g(iIntValue);
                return 0;
            case 3:
                dv4Var.f397681f = aVar3.k(iIntValue);
                return 0;
            case 4:
                dv4Var.f397682g = aVar3.g(iIntValue);
                return 0;
            case 5:
                dv4Var.f397683h = aVar3.k(iIntValue);
                return 0;
            case 6:
                dv4Var.f397684i = aVar3.g(iIntValue);
                return 0;
            case 7:
                dv4Var.f397685m = aVar3.k(iIntValue);
                return 0;
            case 8:
                dv4Var.f397686n = aVar3.g(iIntValue);
                return 0;
            case 9:
                dv4Var.f397687o = aVar3.g(iIntValue);
                return 0;
            case 10:
                dv4Var.f397688p = aVar3.k(iIntValue);
                return 0;
            case 11:
                dv4Var.f397689q = aVar3.k(iIntValue);
                return 0;
            case 12:
                dv4Var.f397690r = aVar3.k(iIntValue);
                return 0;
            case 13:
                dv4Var.f397691s = aVar3.k(iIntValue);
                return 0;
            case 14:
                dv4Var.f397692t = aVar3.k(iIntValue);
                return 0;
            case 15:
                dv4Var.f397693u = aVar3.k(iIntValue);
                return 0;
            case 16:
                dv4Var.f397694v = aVar3.g(iIntValue);
                return 0;
            case 17:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    ut5 ut5Var = new ut5();
                    if (bArr2 != null && bArr2.length > 0) {
                        ut5Var.parseFrom(bArr2);
                    }
                    dv4Var.f397695w.add(ut5Var);
                }
                return 0;
            default:
                return -1;
        }
    }
}
