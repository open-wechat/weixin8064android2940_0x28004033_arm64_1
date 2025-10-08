package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class tt extends yf5 {

    /* renamed from: d */
    public int f411017d;

    /* renamed from: e */
    public String f411018e;

    /* renamed from: f */
    public boolean f411019f;

    /* renamed from: g */
    public String f411020g;

    /* renamed from: h */
    public String f411021h;

    /* renamed from: i */
    public String f411022i;

    /* renamed from: m */
    public int f411023m;

    /* renamed from: n */
    public String f411024n;

    /* renamed from: o */
    public String f411025o;

    /* renamed from: p */
    public final LinkedList f411026p = new LinkedList();

    /* renamed from: q */
    public String f411027q;

    /* renamed from: r */
    public String f411028r;

    /* renamed from: s */
    public int f411029s;

    /* renamed from: t */
    public int f411030t;

    /* renamed from: u */
    public k75 f411031u;

    /* renamed from: v */
    public fl4 f411032v;

    /* renamed from: w */
    public String f411033w;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof tt)) {
            return false;
        }
        tt ttVar = (tt) fVar;
        return oy0.f.a(this.BaseResponse, ttVar.BaseResponse) && oy0.f.a(Integer.valueOf(this.f411017d), Integer.valueOf(ttVar.f411017d)) && oy0.f.a(this.f411018e, ttVar.f411018e) && oy0.f.a(Boolean.valueOf(this.f411019f), Boolean.valueOf(ttVar.f411019f)) && oy0.f.a(this.f411020g, ttVar.f411020g) && oy0.f.a(this.f411021h, ttVar.f411021h) && oy0.f.a(this.f411022i, ttVar.f411022i) && oy0.f.a(Integer.valueOf(this.f411023m), Integer.valueOf(ttVar.f411023m)) && oy0.f.a(this.f411024n, ttVar.f411024n) && oy0.f.a(this.f411025o, ttVar.f411025o) && oy0.f.a(this.f411026p, ttVar.f411026p) && oy0.f.a(this.f411027q, ttVar.f411027q) && oy0.f.a(this.f411028r, ttVar.f411028r) && oy0.f.a(Integer.valueOf(this.f411029s), Integer.valueOf(ttVar.f411029s)) && oy0.f.a(Integer.valueOf(this.f411030t), Integer.valueOf(ttVar.f411030t)) && oy0.f.a(this.f411031u, ttVar.f411031u) && oy0.f.a(this.f411032v, ttVar.f411032v) && oy0.f.a(this.f411033w, ttVar.f411033w);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f411026p;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f411017d);
            String str = this.f411018e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.a(4, this.f411019f);
            String str2 = this.f411020g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f411021h;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            String str4 = this.f411022i;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            aVar.e(8, this.f411023m);
            String str5 = this.f411024n;
            if (str5 != null) {
                aVar.j(9, str5);
            }
            String str6 = this.f411025o;
            if (str6 != null) {
                aVar.j(10, str6);
            }
            aVar.g(11, 2, linkedList);
            String str7 = this.f411027q;
            if (str7 != null) {
                aVar.j(12, str7);
            }
            String str8 = this.f411028r;
            if (str8 != null) {
                aVar.j(13, str8);
            }
            aVar.e(14, this.f411029s);
            aVar.e(15, this.f411030t);
            k75 k75Var = this.f411031u;
            if (k75Var != null) {
                aVar.i(16, k75Var.computeSize());
                this.f411031u.writeFields(aVar);
            }
            fl4 fl4Var = this.f411032v;
            if (fl4Var != null) {
                aVar.i(17, fl4Var.computeSize());
                this.f411032v.writeFields(aVar);
            }
            String str9 = this.f411033w;
            if (str9 != null) {
                aVar.j(18, str9);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0) + gl5.a.e(2, this.f411017d);
            String str10 = this.f411018e;
            if (str10 != null) {
                i17 += gl5.a.j(3, str10);
            }
            int iA = i17 + gl5.a.a(4, this.f411019f);
            String str11 = this.f411020g;
            if (str11 != null) {
                iA += gl5.a.j(5, str11);
            }
            String str12 = this.f411021h;
            if (str12 != null) {
                iA += gl5.a.j(6, str12);
            }
            String str13 = this.f411022i;
            if (str13 != null) {
                iA += gl5.a.j(7, str13);
            }
            int iE = iA + gl5.a.e(8, this.f411023m);
            String str14 = this.f411024n;
            if (str14 != null) {
                iE += gl5.a.j(9, str14);
            }
            String str15 = this.f411025o;
            if (str15 != null) {
                iE += gl5.a.j(10, str15);
            }
            int iG = iE + gl5.a.g(11, 2, linkedList);
            String str16 = this.f411027q;
            if (str16 != null) {
                iG += gl5.a.j(12, str16);
            }
            String str17 = this.f411028r;
            if (str17 != null) {
                iG += gl5.a.j(13, str17);
            }
            int iE2 = iG + gl5.a.e(14, this.f411029s) + gl5.a.e(15, this.f411030t);
            k75 k75Var2 = this.f411031u;
            if (k75Var2 != null) {
                iE2 += gl5.a.i(16, k75Var2.computeSize());
            }
            fl4 fl4Var2 = this.f411032v;
            if (fl4Var2 != null) {
                iE2 += gl5.a.i(17, fl4Var2.computeSize());
            }
            String str18 = this.f411033w;
            return str18 != null ? iE2 + gl5.a.j(18, str18) : iE2;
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
        tt ttVar = (tt) objArr[1];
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
                    ttVar.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                ttVar.f411017d = aVar3.g(iIntValue);
                return 0;
            case 3:
                ttVar.f411018e = aVar3.k(iIntValue);
                return 0;
            case 4:
                ttVar.f411019f = aVar3.c(iIntValue);
                return 0;
            case 5:
                ttVar.f411020g = aVar3.k(iIntValue);
                return 0;
            case 6:
                ttVar.f411021h = aVar3.k(iIntValue);
                return 0;
            case 7:
                ttVar.f411022i = aVar3.k(iIntValue);
                return 0;
            case 8:
                ttVar.f411023m = aVar3.g(iIntValue);
                return 0;
            case 9:
                ttVar.f411024n = aVar3.k(iIntValue);
                return 0;
            case 10:
                ttVar.f411025o = aVar3.k(iIntValue);
                return 0;
            case 11:
                ttVar.f411026p.add(Integer.valueOf(aVar3.g(iIntValue)));
                return 0;
            case 12:
                ttVar.f411027q = aVar3.k(iIntValue);
                return 0;
            case 13:
                ttVar.f411028r = aVar3.k(iIntValue);
                return 0;
            case 14:
                ttVar.f411029s = aVar3.g(iIntValue);
                return 0;
            case 15:
                ttVar.f411030t = aVar3.g(iIntValue);
                return 0;
            case 16:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    k75 k75Var3 = new k75();
                    if (bArr3 != null && bArr3.length > 0) {
                        k75Var3.parseFrom(bArr3);
                    }
                    ttVar.f411031u = k75Var3;
                }
                return 0;
            case 17:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    fl4 fl4Var3 = new fl4();
                    if (bArr4 != null && bArr4.length > 0) {
                        fl4Var3.parseFrom(bArr4);
                    }
                    ttVar.f411032v = fl4Var3;
                }
                return 0;
            case 18:
                ttVar.f411033w = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
