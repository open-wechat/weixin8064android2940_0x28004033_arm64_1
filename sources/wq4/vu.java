package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class vu extends yf5 {

    /* renamed from: d */
    public int f412844d;

    /* renamed from: e */
    public String f412845e;

    /* renamed from: f */
    public String f412846f;

    /* renamed from: g */
    public final LinkedList f412847g = new LinkedList();

    /* renamed from: h */
    public String f412848h;

    /* renamed from: i */
    public String f412849i;

    /* renamed from: m */
    public String f412850m;

    /* renamed from: n */
    public String f412851n;

    /* renamed from: o */
    public String f412852o;

    /* renamed from: p */
    public String f412853p;

    /* renamed from: q */
    public int f412854q;

    /* renamed from: r */
    public String f412855r;

    /* renamed from: s */
    public String f412856s;

    /* renamed from: t */
    public String f412857t;

    /* renamed from: u */
    public fl4 f412858u;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vu)) {
            return false;
        }
        vu vuVar = (vu) fVar;
        return oy0.f.a(this.BaseResponse, vuVar.BaseResponse) && oy0.f.a(Integer.valueOf(this.f412844d), Integer.valueOf(vuVar.f412844d)) && oy0.f.a(this.f412845e, vuVar.f412845e) && oy0.f.a(this.f412846f, vuVar.f412846f) && oy0.f.a(this.f412847g, vuVar.f412847g) && oy0.f.a(this.f412848h, vuVar.f412848h) && oy0.f.a(this.f412849i, vuVar.f412849i) && oy0.f.a(this.f412850m, vuVar.f412850m) && oy0.f.a(this.f412851n, vuVar.f412851n) && oy0.f.a(this.f412852o, vuVar.f412852o) && oy0.f.a(this.f412853p, vuVar.f412853p) && oy0.f.a(Integer.valueOf(this.f412854q), Integer.valueOf(vuVar.f412854q)) && oy0.f.a(this.f412855r, vuVar.f412855r) && oy0.f.a(this.f412856s, vuVar.f412856s) && oy0.f.a(this.f412857t, vuVar.f412857t) && oy0.f.a(this.f412858u, vuVar.f412858u);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f412847g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f412844d);
            String str = this.f412845e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f412846f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.g(5, 2, linkedList);
            String str3 = this.f412848h;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            String str4 = this.f412849i;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            String str5 = this.f412850m;
            if (str5 != null) {
                aVar.j(8, str5);
            }
            String str6 = this.f412851n;
            if (str6 != null) {
                aVar.j(9, str6);
            }
            String str7 = this.f412852o;
            if (str7 != null) {
                aVar.j(10, str7);
            }
            String str8 = this.f412853p;
            if (str8 != null) {
                aVar.j(11, str8);
            }
            aVar.e(12, this.f412854q);
            String str9 = this.f412855r;
            if (str9 != null) {
                aVar.j(13, str9);
            }
            String str10 = this.f412856s;
            if (str10 != null) {
                aVar.j(14, str10);
            }
            String str11 = this.f412857t;
            if (str11 != null) {
                aVar.j(15, str11);
            }
            fl4 fl4Var = this.f412858u;
            if (fl4Var != null) {
                aVar.i(16, fl4Var.computeSize());
                this.f412858u.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0) + gl5.a.e(2, this.f412844d);
            String str12 = this.f412845e;
            if (str12 != null) {
                i17 += gl5.a.j(3, str12);
            }
            String str13 = this.f412846f;
            if (str13 != null) {
                i17 += gl5.a.j(4, str13);
            }
            int iG = i17 + gl5.a.g(5, 2, linkedList);
            String str14 = this.f412848h;
            if (str14 != null) {
                iG += gl5.a.j(6, str14);
            }
            String str15 = this.f412849i;
            if (str15 != null) {
                iG += gl5.a.j(7, str15);
            }
            String str16 = this.f412850m;
            if (str16 != null) {
                iG += gl5.a.j(8, str16);
            }
            String str17 = this.f412851n;
            if (str17 != null) {
                iG += gl5.a.j(9, str17);
            }
            String str18 = this.f412852o;
            if (str18 != null) {
                iG += gl5.a.j(10, str18);
            }
            String str19 = this.f412853p;
            if (str19 != null) {
                iG += gl5.a.j(11, str19);
            }
            int iE = iG + gl5.a.e(12, this.f412854q);
            String str20 = this.f412855r;
            if (str20 != null) {
                iE += gl5.a.j(13, str20);
            }
            String str21 = this.f412856s;
            if (str21 != null) {
                iE += gl5.a.j(14, str21);
            }
            String str22 = this.f412857t;
            if (str22 != null) {
                iE += gl5.a.j(15, str22);
            }
            fl4 fl4Var2 = this.f412858u;
            return fl4Var2 != null ? iE + gl5.a.i(16, fl4Var2.computeSize()) : iE;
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
        vu vuVar = (vu) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr2 != null && bArr2.length > 0) {
                        kdVar3.parseFrom(bArr2);
                    }
                    vuVar.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                vuVar.f412844d = aVar3.g(iIntValue);
                return 0;
            case 3:
                vuVar.f412845e = aVar3.k(iIntValue);
                return 0;
            case 4:
                vuVar.f412846f = aVar3.k(iIntValue);
                return 0;
            case 5:
                vuVar.f412847g.add(Integer.valueOf(aVar3.g(iIntValue)));
                return 0;
            case 6:
                vuVar.f412848h = aVar3.k(iIntValue);
                return 0;
            case 7:
                vuVar.f412849i = aVar3.k(iIntValue);
                return 0;
            case 8:
                vuVar.f412850m = aVar3.k(iIntValue);
                return 0;
            case 9:
                vuVar.f412851n = aVar3.k(iIntValue);
                return 0;
            case 10:
                vuVar.f412852o = aVar3.k(iIntValue);
                return 0;
            case 11:
                vuVar.f412853p = aVar3.k(iIntValue);
                return 0;
            case 12:
                vuVar.f412854q = aVar3.g(iIntValue);
                return 0;
            case 13:
                vuVar.f412855r = aVar3.k(iIntValue);
                return 0;
            case 14:
                vuVar.f412856s = aVar3.k(iIntValue);
                return 0;
            case 15:
                vuVar.f412857t = aVar3.k(iIntValue);
                return 0;
            case 16:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    fl4 fl4Var3 = new fl4();
                    if (bArr3 != null && bArr3.length > 0) {
                        fl4Var3.parseFrom(bArr3);
                    }
                    vuVar.f412858u = fl4Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
