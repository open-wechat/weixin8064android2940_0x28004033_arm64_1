package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class wq5 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f413635d;

    /* renamed from: e, reason: collision with root package name */
    public String f413636e;

    /* renamed from: f, reason: collision with root package name */
    public String f413637f;

    /* renamed from: g, reason: collision with root package name */
    public String f413638g;

    /* renamed from: h, reason: collision with root package name */
    public String f413639h;

    /* renamed from: i, reason: collision with root package name */
    public String f413640i;

    /* renamed from: m, reason: collision with root package name */
    public String f413641m;

    /* renamed from: n, reason: collision with root package name */
    public String f413642n;

    /* renamed from: o, reason: collision with root package name */
    public String f413643o;

    /* renamed from: p, reason: collision with root package name */
    public int f413644p;

    /* renamed from: q, reason: collision with root package name */
    public int f413645q;

    /* renamed from: r, reason: collision with root package name */
    public String f413646r;

    /* renamed from: s, reason: collision with root package name */
    public String f413647s;

    /* renamed from: t, reason: collision with root package name */
    public String f413648t;

    /* renamed from: u, reason: collision with root package name */
    public String f413649u;

    /* renamed from: v, reason: collision with root package name */
    public int f413650v;

    /* renamed from: w, reason: collision with root package name */
    public String f413651w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f413652x;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wq5)) {
            return false;
        }
        wq5 wq5Var = (wq5) fVar;
        return oy0.f.a(this.BaseResponse, wq5Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f413635d), Integer.valueOf(wq5Var.f413635d)) && oy0.f.a(this.f413636e, wq5Var.f413636e) && oy0.f.a(this.f413637f, wq5Var.f413637f) && oy0.f.a(this.f413638g, wq5Var.f413638g) && oy0.f.a(this.f413639h, wq5Var.f413639h) && oy0.f.a(this.f413640i, wq5Var.f413640i) && oy0.f.a(this.f413641m, wq5Var.f413641m) && oy0.f.a(this.f413642n, wq5Var.f413642n) && oy0.f.a(this.f413643o, wq5Var.f413643o) && oy0.f.a(Integer.valueOf(this.f413644p), Integer.valueOf(wq5Var.f413644p)) && oy0.f.a(Integer.valueOf(this.f413645q), Integer.valueOf(wq5Var.f413645q)) && oy0.f.a(this.f413646r, wq5Var.f413646r) && oy0.f.a(this.f413647s, wq5Var.f413647s) && oy0.f.a(this.f413648t, wq5Var.f413648t) && oy0.f.a(this.f413649u, wq5Var.f413649u) && oy0.f.a(Integer.valueOf(this.f413650v), Integer.valueOf(wq5Var.f413650v)) && oy0.f.a(this.f413651w, wq5Var.f413651w) && oy0.f.a(Boolean.valueOf(this.f413652x), Boolean.valueOf(wq5Var.f413652x));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f413635d);
            String str = this.f413636e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f413637f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f413638g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f413639h;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            String str5 = this.f413640i;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            String str6 = this.f413641m;
            if (str6 != null) {
                aVar.j(8, str6);
            }
            String str7 = this.f413642n;
            if (str7 != null) {
                aVar.j(9, str7);
            }
            String str8 = this.f413643o;
            if (str8 != null) {
                aVar.j(10, str8);
            }
            aVar.e(11, this.f413644p);
            aVar.e(12, this.f413645q);
            String str9 = this.f413646r;
            if (str9 != null) {
                aVar.j(13, str9);
            }
            String str10 = this.f413647s;
            if (str10 != null) {
                aVar.j(14, str10);
            }
            String str11 = this.f413648t;
            if (str11 != null) {
                aVar.j(19, str11);
            }
            String str12 = this.f413649u;
            if (str12 != null) {
                aVar.j(21, str12);
            }
            aVar.e(22, this.f413650v);
            String str13 = this.f413651w;
            if (str13 != null) {
                aVar.j(23, str13);
            }
            aVar.a(24, this.f413652x);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0) + gl5.a.e(2, this.f413635d);
            String str14 = this.f413636e;
            if (str14 != null) {
                i17 += gl5.a.j(3, str14);
            }
            String str15 = this.f413637f;
            if (str15 != null) {
                i17 += gl5.a.j(4, str15);
            }
            String str16 = this.f413638g;
            if (str16 != null) {
                i17 += gl5.a.j(5, str16);
            }
            String str17 = this.f413639h;
            if (str17 != null) {
                i17 += gl5.a.j(6, str17);
            }
            String str18 = this.f413640i;
            if (str18 != null) {
                i17 += gl5.a.j(7, str18);
            }
            String str19 = this.f413641m;
            if (str19 != null) {
                i17 += gl5.a.j(8, str19);
            }
            String str20 = this.f413642n;
            if (str20 != null) {
                i17 += gl5.a.j(9, str20);
            }
            String str21 = this.f413643o;
            if (str21 != null) {
                i17 += gl5.a.j(10, str21);
            }
            int iE = i17 + gl5.a.e(11, this.f413644p) + gl5.a.e(12, this.f413645q);
            String str22 = this.f413646r;
            if (str22 != null) {
                iE += gl5.a.j(13, str22);
            }
            String str23 = this.f413647s;
            if (str23 != null) {
                iE += gl5.a.j(14, str23);
            }
            String str24 = this.f413648t;
            if (str24 != null) {
                iE += gl5.a.j(19, str24);
            }
            String str25 = this.f413649u;
            if (str25 != null) {
                iE += gl5.a.j(21, str25);
            }
            int iE2 = iE + gl5.a.e(22, this.f413650v);
            String str26 = this.f413651w;
            if (str26 != null) {
                iE2 += gl5.a.j(23, str26);
            }
            return iE2 + gl5.a.a(24, this.f413652x);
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
        wq5 wq5Var = (wq5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr != null && bArr.length > 0) {
                        kdVar3.parseFrom(bArr);
                    }
                    wq5Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                wq5Var.f413635d = aVar3.g(iIntValue);
                return 0;
            case 3:
                wq5Var.f413636e = aVar3.k(iIntValue);
                return 0;
            case 4:
                wq5Var.f413637f = aVar3.k(iIntValue);
                return 0;
            case 5:
                wq5Var.f413638g = aVar3.k(iIntValue);
                return 0;
            case 6:
                wq5Var.f413639h = aVar3.k(iIntValue);
                return 0;
            case 7:
                wq5Var.f413640i = aVar3.k(iIntValue);
                return 0;
            case 8:
                wq5Var.f413641m = aVar3.k(iIntValue);
                return 0;
            case 9:
                wq5Var.f413642n = aVar3.k(iIntValue);
                return 0;
            case 10:
                wq5Var.f413643o = aVar3.k(iIntValue);
                return 0;
            case 11:
                wq5Var.f413644p = aVar3.g(iIntValue);
                return 0;
            case 12:
                wq5Var.f413645q = aVar3.g(iIntValue);
                return 0;
            case 13:
                wq5Var.f413646r = aVar3.k(iIntValue);
                return 0;
            case 14:
                wq5Var.f413647s = aVar3.k(iIntValue);
                return 0;
            case 15:
            case 16:
            case 17:
            case 18:
            case 20:
            default:
                return -1;
            case 19:
                wq5Var.f413648t = aVar3.k(iIntValue);
                return 0;
            case 21:
                wq5Var.f413649u = aVar3.k(iIntValue);
                return 0;
            case 22:
                wq5Var.f413650v = aVar3.g(iIntValue);
                return 0;
            case 23:
                wq5Var.f413651w = aVar3.k(iIntValue);
                return 0;
            case 24:
                wq5Var.f413652x = aVar3.c(iIntValue);
                return 0;
        }
    }
}
