package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class zz extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f416482d;

    /* renamed from: e, reason: collision with root package name */
    public String f416483e;

    /* renamed from: f, reason: collision with root package name */
    public String f416484f;

    /* renamed from: g, reason: collision with root package name */
    public String f416485g;

    /* renamed from: h, reason: collision with root package name */
    public String f416486h;

    /* renamed from: i, reason: collision with root package name */
    public String f416487i;

    /* renamed from: m, reason: collision with root package name */
    public String f416488m;

    /* renamed from: n, reason: collision with root package name */
    public int f416489n;

    /* renamed from: o, reason: collision with root package name */
    public r1 f416490o;

    /* renamed from: p, reason: collision with root package name */
    public String f416491p;

    /* renamed from: q, reason: collision with root package name */
    public String f416492q;

    /* renamed from: r, reason: collision with root package name */
    public int f416493r;

    /* renamed from: s, reason: collision with root package name */
    public int f416494s;

    /* renamed from: t, reason: collision with root package name */
    public String f416495t;

    /* renamed from: u, reason: collision with root package name */
    public String f416496u;

    /* renamed from: v, reason: collision with root package name */
    public int f416497v;

    /* renamed from: w, reason: collision with root package name */
    public int f416498w;

    /* renamed from: x, reason: collision with root package name */
    public String f416499x;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zz)) {
            return false;
        }
        zz zzVar = (zz) fVar;
        return oy0.f.a(this.BaseRequest, zzVar.BaseRequest) && oy0.f.a(this.f416482d, zzVar.f416482d) && oy0.f.a(this.f416483e, zzVar.f416483e) && oy0.f.a(this.f416484f, zzVar.f416484f) && oy0.f.a(this.f416485g, zzVar.f416485g) && oy0.f.a(this.f416486h, zzVar.f416486h) && oy0.f.a(this.f416487i, zzVar.f416487i) && oy0.f.a(this.f416488m, zzVar.f416488m) && oy0.f.a(Integer.valueOf(this.f416489n), Integer.valueOf(zzVar.f416489n)) && oy0.f.a(this.f416490o, zzVar.f416490o) && oy0.f.a(this.f416491p, zzVar.f416491p) && oy0.f.a(this.f416492q, zzVar.f416492q) && oy0.f.a(Integer.valueOf(this.f416493r), Integer.valueOf(zzVar.f416493r)) && oy0.f.a(Integer.valueOf(this.f416494s), Integer.valueOf(zzVar.f416494s)) && oy0.f.a(this.f416495t, zzVar.f416495t) && oy0.f.a(this.f416496u, zzVar.f416496u) && oy0.f.a(Integer.valueOf(this.f416497v), Integer.valueOf(zzVar.f416497v)) && oy0.f.a(Integer.valueOf(this.f416498w), Integer.valueOf(zzVar.f416498w)) && oy0.f.a(this.f416499x, zzVar.f416499x);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            String str = this.f416482d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f416483e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f416484f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f416485g;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f416486h;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            String str6 = this.f416487i;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            String str7 = this.f416488m;
            if (str7 != null) {
                aVar.j(8, str7);
            }
            aVar.e(9, this.f416489n);
            r1 r1Var = this.f416490o;
            if (r1Var != null) {
                aVar.i(10, r1Var.computeSize());
                this.f416490o.writeFields(aVar);
            }
            String str8 = this.f416491p;
            if (str8 != null) {
                aVar.j(11, str8);
            }
            String str9 = this.f416492q;
            if (str9 != null) {
                aVar.j(12, str9);
            }
            aVar.e(13, this.f416493r);
            aVar.e(14, this.f416494s);
            String str10 = this.f416495t;
            if (str10 != null) {
                aVar.j(15, str10);
            }
            String str11 = this.f416496u;
            if (str11 != null) {
                aVar.j(16, str11);
            }
            aVar.e(17, this.f416497v);
            aVar.e(18, this.f416498w);
            String str12 = this.f416499x;
            if (str12 != null) {
                aVar.j(19, str12);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? gl5.a.i(1, jdVar2.computeSize()) + 0 : 0;
            String str13 = this.f416482d;
            if (str13 != null) {
                i17 += gl5.a.j(2, str13);
            }
            String str14 = this.f416483e;
            if (str14 != null) {
                i17 += gl5.a.j(3, str14);
            }
            String str15 = this.f416484f;
            if (str15 != null) {
                i17 += gl5.a.j(4, str15);
            }
            String str16 = this.f416485g;
            if (str16 != null) {
                i17 += gl5.a.j(5, str16);
            }
            String str17 = this.f416486h;
            if (str17 != null) {
                i17 += gl5.a.j(6, str17);
            }
            String str18 = this.f416487i;
            if (str18 != null) {
                i17 += gl5.a.j(7, str18);
            }
            String str19 = this.f416488m;
            if (str19 != null) {
                i17 += gl5.a.j(8, str19);
            }
            int iE = i17 + gl5.a.e(9, this.f416489n);
            r1 r1Var2 = this.f416490o;
            if (r1Var2 != null) {
                iE += gl5.a.i(10, r1Var2.computeSize());
            }
            String str20 = this.f416491p;
            if (str20 != null) {
                iE += gl5.a.j(11, str20);
            }
            String str21 = this.f416492q;
            if (str21 != null) {
                iE += gl5.a.j(12, str21);
            }
            int iE2 = iE + gl5.a.e(13, this.f416493r) + gl5.a.e(14, this.f416494s);
            String str22 = this.f416495t;
            if (str22 != null) {
                iE2 += gl5.a.j(15, str22);
            }
            String str23 = this.f416496u;
            if (str23 != null) {
                iE2 += gl5.a.j(16, str23);
            }
            int iE3 = iE2 + gl5.a.e(17, this.f416497v) + gl5.a.e(18, this.f416498w);
            String str24 = this.f416499x;
            return str24 != null ? iE3 + gl5.a.j(19, str24) : iE3;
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
        zz zzVar = (zz) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr != null && bArr.length > 0) {
                        jdVar3.parseFrom(bArr);
                    }
                    zzVar.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                zzVar.f416482d = aVar3.k(iIntValue);
                return 0;
            case 3:
                zzVar.f416483e = aVar3.k(iIntValue);
                return 0;
            case 4:
                zzVar.f416484f = aVar3.k(iIntValue);
                return 0;
            case 5:
                zzVar.f416485g = aVar3.k(iIntValue);
                return 0;
            case 6:
                zzVar.f416486h = aVar3.k(iIntValue);
                return 0;
            case 7:
                zzVar.f416487i = aVar3.k(iIntValue);
                return 0;
            case 8:
                zzVar.f416488m = aVar3.k(iIntValue);
                return 0;
            case 9:
                zzVar.f416489n = aVar3.g(iIntValue);
                return 0;
            case 10:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    r1 r1Var3 = new r1();
                    if (bArr2 != null && bArr2.length > 0) {
                        r1Var3.parseFrom(bArr2);
                    }
                    zzVar.f416490o = r1Var3;
                }
                return 0;
            case 11:
                zzVar.f416491p = aVar3.k(iIntValue);
                return 0;
            case 12:
                zzVar.f416492q = aVar3.k(iIntValue);
                return 0;
            case 13:
                zzVar.f416493r = aVar3.g(iIntValue);
                return 0;
            case 14:
                zzVar.f416494s = aVar3.g(iIntValue);
                return 0;
            case 15:
                zzVar.f416495t = aVar3.k(iIntValue);
                return 0;
            case 16:
                zzVar.f416496u = aVar3.k(iIntValue);
                return 0;
            case 17:
                zzVar.f416497v = aVar3.g(iIntValue);
                return 0;
            case 18:
                zzVar.f416498w = aVar3.g(iIntValue);
                return 0;
            case 19:
                zzVar.f416499x = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
