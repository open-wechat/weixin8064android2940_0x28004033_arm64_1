package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class oc6 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f406471d;

    /* renamed from: e, reason: collision with root package name */
    public String f406472e;

    /* renamed from: f, reason: collision with root package name */
    public String f406473f;

    /* renamed from: g, reason: collision with root package name */
    public String f406474g;

    /* renamed from: h, reason: collision with root package name */
    public ur5 f406475h;

    /* renamed from: i, reason: collision with root package name */
    public int f406476i;

    /* renamed from: m, reason: collision with root package name */
    public String f406477m;

    /* renamed from: n, reason: collision with root package name */
    public int f406478n;

    /* renamed from: o, reason: collision with root package name */
    public String f406479o;

    /* renamed from: p, reason: collision with root package name */
    public String f406480p;

    /* renamed from: q, reason: collision with root package name */
    public String f406481q;

    /* renamed from: r, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f406482r;

    /* renamed from: s, reason: collision with root package name */
    public int f406483s;

    /* renamed from: t, reason: collision with root package name */
    public String f406484t;

    /* renamed from: u, reason: collision with root package name */
    public fj5 f406485u;

    /* renamed from: v, reason: collision with root package name */
    public String f406486v;

    /* renamed from: w, reason: collision with root package name */
    public String f406487w;

    /* renamed from: x, reason: collision with root package name */
    public int f406488x;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof oc6)) {
            return false;
        }
        oc6 oc6Var = (oc6) fVar;
        return oy0.f.a(this.BaseResponse, oc6Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f406471d), Integer.valueOf(oc6Var.f406471d)) && oy0.f.a(this.f406472e, oc6Var.f406472e) && oy0.f.a(this.f406473f, oc6Var.f406473f) && oy0.f.a(this.f406474g, oc6Var.f406474g) && oy0.f.a(this.f406475h, oc6Var.f406475h) && oy0.f.a(Integer.valueOf(this.f406476i), Integer.valueOf(oc6Var.f406476i)) && oy0.f.a(this.f406477m, oc6Var.f406477m) && oy0.f.a(Integer.valueOf(this.f406478n), Integer.valueOf(oc6Var.f406478n)) && oy0.f.a(this.f406479o, oc6Var.f406479o) && oy0.f.a(this.f406480p, oc6Var.f406480p) && oy0.f.a(this.f406481q, oc6Var.f406481q) && oy0.f.a(this.f406482r, oc6Var.f406482r) && oy0.f.a(Integer.valueOf(this.f406483s), Integer.valueOf(oc6Var.f406483s)) && oy0.f.a(this.f406484t, oc6Var.f406484t) && oy0.f.a(this.f406485u, oc6Var.f406485u) && oy0.f.a(this.f406486v, oc6Var.f406486v) && oy0.f.a(this.f406487w, oc6Var.f406487w) && oy0.f.a(Integer.valueOf(this.f406488x), Integer.valueOf(oc6Var.f406488x));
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
            aVar.e(2, this.f406471d);
            String str = this.f406472e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f406473f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f406474g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            ur5 ur5Var = this.f406475h;
            if (ur5Var != null) {
                aVar.i(6, ur5Var.computeSize());
                this.f406475h.writeFields(aVar);
            }
            aVar.e(7, this.f406476i);
            String str4 = this.f406477m;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            aVar.e(9, this.f406478n);
            String str5 = this.f406479o;
            if (str5 != null) {
                aVar.j(10, str5);
            }
            String str6 = this.f406480p;
            if (str6 != null) {
                aVar.j(11, str6);
            }
            String str7 = this.f406481q;
            if (str7 != null) {
                aVar.j(12, str7);
            }
            com.tencent.mm.protobuf.g gVar = this.f406482r;
            if (gVar != null) {
                aVar.b(13, gVar);
            }
            aVar.e(14, this.f406483s);
            String str8 = this.f406484t;
            if (str8 != null) {
                aVar.j(15, str8);
            }
            fj5 fj5Var = this.f406485u;
            if (fj5Var != null) {
                aVar.i(16, fj5Var.computeSize());
                this.f406485u.writeFields(aVar);
            }
            String str9 = this.f406486v;
            if (str9 != null) {
                aVar.j(17, str9);
            }
            String str10 = this.f406487w;
            if (str10 != null) {
                aVar.j(18, str10);
            }
            aVar.e(19, this.f406488x);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0) + gl5.a.e(2, this.f406471d);
            String str11 = this.f406472e;
            if (str11 != null) {
                i17 += gl5.a.j(3, str11);
            }
            String str12 = this.f406473f;
            if (str12 != null) {
                i17 += gl5.a.j(4, str12);
            }
            String str13 = this.f406474g;
            if (str13 != null) {
                i17 += gl5.a.j(5, str13);
            }
            ur5 ur5Var2 = this.f406475h;
            if (ur5Var2 != null) {
                i17 += gl5.a.i(6, ur5Var2.computeSize());
            }
            int iE = i17 + gl5.a.e(7, this.f406476i);
            String str14 = this.f406477m;
            if (str14 != null) {
                iE += gl5.a.j(8, str14);
            }
            int iE2 = iE + gl5.a.e(9, this.f406478n);
            String str15 = this.f406479o;
            if (str15 != null) {
                iE2 += gl5.a.j(10, str15);
            }
            String str16 = this.f406480p;
            if (str16 != null) {
                iE2 += gl5.a.j(11, str16);
            }
            String str17 = this.f406481q;
            if (str17 != null) {
                iE2 += gl5.a.j(12, str17);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f406482r;
            if (gVar2 != null) {
                iE2 += gl5.a.b(13, gVar2);
            }
            int iE3 = iE2 + gl5.a.e(14, this.f406483s);
            String str18 = this.f406484t;
            if (str18 != null) {
                iE3 += gl5.a.j(15, str18);
            }
            fj5 fj5Var2 = this.f406485u;
            if (fj5Var2 != null) {
                iE3 += gl5.a.i(16, fj5Var2.computeSize());
            }
            String str19 = this.f406486v;
            if (str19 != null) {
                iE3 += gl5.a.j(17, str19);
            }
            String str20 = this.f406487w;
            if (str20 != null) {
                iE3 += gl5.a.j(18, str20);
            }
            return iE3 + gl5.a.e(19, this.f406488x);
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
        oc6 oc6Var = (oc6) objArr[1];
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
                    oc6Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                oc6Var.f406471d = aVar3.g(iIntValue);
                return 0;
            case 3:
                oc6Var.f406472e = aVar3.k(iIntValue);
                return 0;
            case 4:
                oc6Var.f406473f = aVar3.k(iIntValue);
                return 0;
            case 5:
                oc6Var.f406474g = aVar3.k(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    ur5 ur5Var3 = new ur5();
                    if (bArr2 != null && bArr2.length > 0) {
                        ur5Var3.parseFrom(bArr2);
                    }
                    oc6Var.f406475h = ur5Var3;
                }
                return 0;
            case 7:
                oc6Var.f406476i = aVar3.g(iIntValue);
                return 0;
            case 8:
                oc6Var.f406477m = aVar3.k(iIntValue);
                return 0;
            case 9:
                oc6Var.f406478n = aVar3.g(iIntValue);
                return 0;
            case 10:
                oc6Var.f406479o = aVar3.k(iIntValue);
                return 0;
            case 11:
                oc6Var.f406480p = aVar3.k(iIntValue);
                return 0;
            case 12:
                oc6Var.f406481q = aVar3.k(iIntValue);
                return 0;
            case 13:
                oc6Var.f406482r = aVar3.d(iIntValue);
                return 0;
            case 14:
                oc6Var.f406483s = aVar3.g(iIntValue);
                return 0;
            case 15:
                oc6Var.f406484t = aVar3.k(iIntValue);
                return 0;
            case 16:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    fj5 fj5Var3 = new fj5();
                    if (bArr3 != null && bArr3.length > 0) {
                        fj5Var3.parseFrom(bArr3);
                    }
                    oc6Var.f406485u = fj5Var3;
                }
                return 0;
            case 17:
                oc6Var.f406486v = aVar3.k(iIntValue);
                return 0;
            case 18:
                oc6Var.f406487w = aVar3.k(iIntValue);
                return 0;
            case 19:
                oc6Var.f406488x = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
