package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class wj0 extends yf5 {

    /* renamed from: d */
    public int f413472d;

    /* renamed from: e */
    public String f413473e;

    /* renamed from: f */
    public int f413474f;

    /* renamed from: g */
    public String f413475g;

    /* renamed from: h */
    public int f413476h;

    /* renamed from: i */
    public int f413477i;

    /* renamed from: m */
    public String f413478m;

    /* renamed from: n */
    public int f413479n;

    /* renamed from: o */
    public k75 f413480o;

    /* renamed from: p */
    public int f413481p;

    /* renamed from: q */
    public String f413482q;

    /* renamed from: r */
    public String f413483r;

    /* renamed from: s */
    public String f413484s;

    /* renamed from: t */
    public int f413485t;

    /* renamed from: u */
    public String f413486u;

    /* renamed from: v */
    public String f413487v;

    /* renamed from: w */
    public cq3 f413488w;

    /* renamed from: x */
    public com.tencent.mm.protobuf.g f413489x;

    /* renamed from: y */
    public com.tencent.mm.protobuf.g f413490y;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wj0)) {
            return false;
        }
        wj0 wj0Var = (wj0) fVar;
        return oy0.f.a(this.BaseResponse, wj0Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f413472d), Integer.valueOf(wj0Var.f413472d)) && oy0.f.a(this.f413473e, wj0Var.f413473e) && oy0.f.a(Integer.valueOf(this.f413474f), Integer.valueOf(wj0Var.f413474f)) && oy0.f.a(this.f413475g, wj0Var.f413475g) && oy0.f.a(Integer.valueOf(this.f413476h), Integer.valueOf(wj0Var.f413476h)) && oy0.f.a(Integer.valueOf(this.f413477i), Integer.valueOf(wj0Var.f413477i)) && oy0.f.a(this.f413478m, wj0Var.f413478m) && oy0.f.a(Integer.valueOf(this.f413479n), Integer.valueOf(wj0Var.f413479n)) && oy0.f.a(this.f413480o, wj0Var.f413480o) && oy0.f.a(Integer.valueOf(this.f413481p), Integer.valueOf(wj0Var.f413481p)) && oy0.f.a(this.f413482q, wj0Var.f413482q) && oy0.f.a(this.f413483r, wj0Var.f413483r) && oy0.f.a(this.f413484s, wj0Var.f413484s) && oy0.f.a(Integer.valueOf(this.f413485t), Integer.valueOf(wj0Var.f413485t)) && oy0.f.a(this.f413486u, wj0Var.f413486u) && oy0.f.a(this.f413487v, wj0Var.f413487v) && oy0.f.a(this.f413488w, wj0Var.f413488w) && oy0.f.a(this.f413489x, wj0Var.f413489x) && oy0.f.a(this.f413490y, wj0Var.f413490y);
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
            aVar.e(2, this.f413472d);
            String str = this.f413473e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.e(4, this.f413474f);
            String str2 = this.f413475g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            aVar.e(6, this.f413476h);
            aVar.e(7, this.f413477i);
            String str3 = this.f413478m;
            if (str3 != null) {
                aVar.j(8, str3);
            }
            aVar.e(9, this.f413479n);
            k75 k75Var = this.f413480o;
            if (k75Var != null) {
                aVar.i(10, k75Var.computeSize());
                this.f413480o.writeFields(aVar);
            }
            aVar.e(11, this.f413481p);
            String str4 = this.f413482q;
            if (str4 != null) {
                aVar.j(12, str4);
            }
            String str5 = this.f413483r;
            if (str5 != null) {
                aVar.j(13, str5);
            }
            String str6 = this.f413484s;
            if (str6 != null) {
                aVar.j(14, str6);
            }
            aVar.e(15, this.f413485t);
            String str7 = this.f413486u;
            if (str7 != null) {
                aVar.j(16, str7);
            }
            String str8 = this.f413487v;
            if (str8 != null) {
                aVar.j(17, str8);
            }
            cq3 cq3Var = this.f413488w;
            if (cq3Var != null) {
                aVar.i(18, cq3Var.computeSize());
                this.f413488w.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar = this.f413489x;
            if (gVar != null) {
                aVar.b(19, gVar);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f413490y;
            if (gVar2 != null) {
                aVar.b(20, gVar2);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0) + gl5.a.e(2, this.f413472d);
            String str9 = this.f413473e;
            if (str9 != null) {
                i17 += gl5.a.j(3, str9);
            }
            int iE = i17 + gl5.a.e(4, this.f413474f);
            String str10 = this.f413475g;
            if (str10 != null) {
                iE += gl5.a.j(5, str10);
            }
            int iE2 = iE + gl5.a.e(6, this.f413476h) + gl5.a.e(7, this.f413477i);
            String str11 = this.f413478m;
            if (str11 != null) {
                iE2 += gl5.a.j(8, str11);
            }
            int iE3 = iE2 + gl5.a.e(9, this.f413479n);
            k75 k75Var2 = this.f413480o;
            if (k75Var2 != null) {
                iE3 += gl5.a.i(10, k75Var2.computeSize());
            }
            int iE4 = iE3 + gl5.a.e(11, this.f413481p);
            String str12 = this.f413482q;
            if (str12 != null) {
                iE4 += gl5.a.j(12, str12);
            }
            String str13 = this.f413483r;
            if (str13 != null) {
                iE4 += gl5.a.j(13, str13);
            }
            String str14 = this.f413484s;
            if (str14 != null) {
                iE4 += gl5.a.j(14, str14);
            }
            int iE5 = iE4 + gl5.a.e(15, this.f413485t);
            String str15 = this.f413486u;
            if (str15 != null) {
                iE5 += gl5.a.j(16, str15);
            }
            String str16 = this.f413487v;
            if (str16 != null) {
                iE5 += gl5.a.j(17, str16);
            }
            cq3 cq3Var2 = this.f413488w;
            if (cq3Var2 != null) {
                iE5 += gl5.a.i(18, cq3Var2.computeSize());
            }
            com.tencent.mm.protobuf.g gVar3 = this.f413489x;
            if (gVar3 != null) {
                iE5 += gl5.a.b(19, gVar3);
            }
            com.tencent.mm.protobuf.g gVar4 = this.f413490y;
            return gVar4 != null ? iE5 + gl5.a.b(20, gVar4) : iE5;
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
        wj0 wj0Var = (wj0) objArr[1];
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
                    wj0Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                wj0Var.f413472d = aVar3.g(iIntValue);
                return 0;
            case 3:
                wj0Var.f413473e = aVar3.k(iIntValue);
                return 0;
            case 4:
                wj0Var.f413474f = aVar3.g(iIntValue);
                return 0;
            case 5:
                wj0Var.f413475g = aVar3.k(iIntValue);
                return 0;
            case 6:
                wj0Var.f413476h = aVar3.g(iIntValue);
                return 0;
            case 7:
                wj0Var.f413477i = aVar3.g(iIntValue);
                return 0;
            case 8:
                wj0Var.f413478m = aVar3.k(iIntValue);
                return 0;
            case 9:
                wj0Var.f413479n = aVar3.g(iIntValue);
                return 0;
            case 10:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    k75 k75Var3 = new k75();
                    if (bArr2 != null && bArr2.length > 0) {
                        k75Var3.parseFrom(bArr2);
                    }
                    wj0Var.f413480o = k75Var3;
                }
                return 0;
            case 11:
                wj0Var.f413481p = aVar3.g(iIntValue);
                return 0;
            case 12:
                wj0Var.f413482q = aVar3.k(iIntValue);
                return 0;
            case 13:
                wj0Var.f413483r = aVar3.k(iIntValue);
                return 0;
            case 14:
                wj0Var.f413484s = aVar3.k(iIntValue);
                return 0;
            case 15:
                wj0Var.f413485t = aVar3.g(iIntValue);
                return 0;
            case 16:
                wj0Var.f413486u = aVar3.k(iIntValue);
                return 0;
            case 17:
                wj0Var.f413487v = aVar3.k(iIntValue);
                return 0;
            case 18:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    cq3 cq3Var3 = new cq3();
                    if (bArr3 != null && bArr3.length > 0) {
                        cq3Var3.parseFrom(bArr3);
                    }
                    wj0Var.f413488w = cq3Var3;
                }
                return 0;
            case 19:
                wj0Var.f413489x = aVar3.d(iIntValue);
                return 0;
            case 20:
                wj0Var.f413490y = aVar3.d(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
