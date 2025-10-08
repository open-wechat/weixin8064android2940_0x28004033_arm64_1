package wq4;

import java.util.LinkedList;

/* loaded from: classes11.dex */
public class xg extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f414285d;

    /* renamed from: e, reason: collision with root package name */
    public String f414286e;

    /* renamed from: f, reason: collision with root package name */
    public String f414287f;

    /* renamed from: g, reason: collision with root package name */
    public String f414288g;

    /* renamed from: h, reason: collision with root package name */
    public String f414289h;

    /* renamed from: i, reason: collision with root package name */
    public int f414290i;

    /* renamed from: m, reason: collision with root package name */
    public oh5 f414291m;

    /* renamed from: n, reason: collision with root package name */
    public nh5 f414292n;

    /* renamed from: o, reason: collision with root package name */
    public int f414293o;

    /* renamed from: p, reason: collision with root package name */
    public String f414294p;

    /* renamed from: q, reason: collision with root package name */
    public String f414295q;

    /* renamed from: r, reason: collision with root package name */
    public nh5 f414296r;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xg)) {
            return false;
        }
        xg xgVar = (xg) fVar;
        return oy0.f.a(this.BaseRequest, xgVar.BaseRequest) && oy0.f.a(Integer.valueOf(this.f414285d), Integer.valueOf(xgVar.f414285d)) && oy0.f.a(this.f414286e, xgVar.f414286e) && oy0.f.a(this.f414287f, xgVar.f414287f) && oy0.f.a(this.f414288g, xgVar.f414288g) && oy0.f.a(this.f414289h, xgVar.f414289h) && oy0.f.a(Integer.valueOf(this.f414290i), Integer.valueOf(xgVar.f414290i)) && oy0.f.a(this.f414291m, xgVar.f414291m) && oy0.f.a(this.f414292n, xgVar.f414292n) && oy0.f.a(Integer.valueOf(this.f414293o), Integer.valueOf(xgVar.f414293o)) && oy0.f.a(this.f414294p, xgVar.f414294p) && oy0.f.a(this.f414295q, xgVar.f414295q) && oy0.f.a(this.f414296r, xgVar.f414296r);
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
            aVar.e(2, this.f414285d);
            String str = this.f414286e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f414287f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f414288g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f414289h;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            aVar.e(7, this.f414290i);
            oh5 oh5Var = this.f414291m;
            if (oh5Var != null) {
                aVar.i(8, oh5Var.computeSize());
                this.f414291m.writeFields(aVar);
            }
            nh5 nh5Var = this.f414292n;
            if (nh5Var != null) {
                aVar.i(9, nh5Var.computeSize());
                this.f414292n.writeFields(aVar);
            }
            aVar.e(10, this.f414293o);
            String str5 = this.f414294p;
            if (str5 != null) {
                aVar.j(11, str5);
            }
            String str6 = this.f414295q;
            if (str6 != null) {
                aVar.j(12, str6);
            }
            nh5 nh5Var2 = this.f414296r;
            if (nh5Var2 == null) {
                return 0;
            }
            aVar.i(13, nh5Var2.computeSize());
            this.f414296r.writeFields(aVar);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f414285d);
            String str7 = this.f414286e;
            if (str7 != null) {
                i17 += gl5.a.j(3, str7);
            }
            String str8 = this.f414287f;
            if (str8 != null) {
                i17 += gl5.a.j(4, str8);
            }
            String str9 = this.f414288g;
            if (str9 != null) {
                i17 += gl5.a.j(5, str9);
            }
            String str10 = this.f414289h;
            if (str10 != null) {
                i17 += gl5.a.j(6, str10);
            }
            int iE = i17 + gl5.a.e(7, this.f414290i);
            oh5 oh5Var2 = this.f414291m;
            if (oh5Var2 != null) {
                iE += gl5.a.i(8, oh5Var2.computeSize());
            }
            nh5 nh5Var3 = this.f414292n;
            if (nh5Var3 != null) {
                iE += gl5.a.i(9, nh5Var3.computeSize());
            }
            int iE2 = iE + gl5.a.e(10, this.f414293o);
            String str11 = this.f414294p;
            if (str11 != null) {
                iE2 += gl5.a.j(11, str11);
            }
            String str12 = this.f414295q;
            if (str12 != null) {
                iE2 += gl5.a.j(12, str12);
            }
            nh5 nh5Var4 = this.f414296r;
            return nh5Var4 != null ? iE2 + gl5.a.i(13, nh5Var4.computeSize()) : iE2;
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
        xg xgVar = (xg) objArr[1];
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
                    xgVar.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                xgVar.f414285d = aVar3.g(iIntValue);
                return 0;
            case 3:
                xgVar.f414286e = aVar3.k(iIntValue);
                return 0;
            case 4:
                xgVar.f414287f = aVar3.k(iIntValue);
                return 0;
            case 5:
                xgVar.f414288g = aVar3.k(iIntValue);
                return 0;
            case 6:
                xgVar.f414289h = aVar3.k(iIntValue);
                return 0;
            case 7:
                xgVar.f414290i = aVar3.g(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    oh5 oh5Var3 = new oh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        oh5Var3.b(bArr2);
                    }
                    xgVar.f414291m = oh5Var3;
                }
                return 0;
            case 9:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    nh5 nh5Var5 = new nh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        nh5Var5.b(bArr3);
                    }
                    xgVar.f414292n = nh5Var5;
                }
                return 0;
            case 10:
                xgVar.f414293o = aVar3.g(iIntValue);
                return 0;
            case 11:
                xgVar.f414294p = aVar3.k(iIntValue);
                return 0;
            case 12:
                xgVar.f414295q = aVar3.k(iIntValue);
                return 0;
            case 13:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    nh5 nh5Var6 = new nh5();
                    if (bArr4 != null && bArr4.length > 0) {
                        nh5Var6.b(bArr4);
                    }
                    xgVar.f414296r = nh5Var6;
                }
                return 0;
            default:
                return -1;
        }
    }
}
