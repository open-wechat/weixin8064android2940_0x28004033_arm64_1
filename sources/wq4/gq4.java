package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class gq4 extends yf5 {

    /* renamed from: d */
    public int f400156d;

    /* renamed from: e */
    public int f400157e;

    /* renamed from: f */
    public int f400158f;

    /* renamed from: g */
    public long f400159g;

    /* renamed from: h */
    public int f400160h;

    /* renamed from: i */
    public long f400161i;

    /* renamed from: m */
    public int f400162m;

    /* renamed from: n */
    public long f400163n;

    /* renamed from: o */
    public int f400164o;

    /* renamed from: p */
    public final LinkedList f400165p = new LinkedList();

    /* renamed from: q */
    public String f400166q;

    /* renamed from: r */
    public String f400167r;

    /* renamed from: s */
    public String f400168s;

    /* renamed from: t */
    public String f400169t;

    /* renamed from: u */
    public int f400170u;

    /* renamed from: v */
    public String f400171v;

    /* renamed from: w */
    public int f400172w;

    /* renamed from: x */
    public String f400173x;

    /* renamed from: y */
    public k75 f400174y;

    /* renamed from: z */
    public String f400175z;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gq4)) {
            return false;
        }
        gq4 gq4Var = (gq4) fVar;
        return oy0.f.a(this.BaseResponse, gq4Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f400156d), Integer.valueOf(gq4Var.f400156d)) && oy0.f.a(Integer.valueOf(this.f400157e), Integer.valueOf(gq4Var.f400157e)) && oy0.f.a(Integer.valueOf(this.f400158f), Integer.valueOf(gq4Var.f400158f)) && oy0.f.a(Long.valueOf(this.f400159g), Long.valueOf(gq4Var.f400159g)) && oy0.f.a(Integer.valueOf(this.f400160h), Integer.valueOf(gq4Var.f400160h)) && oy0.f.a(Long.valueOf(this.f400161i), Long.valueOf(gq4Var.f400161i)) && oy0.f.a(Integer.valueOf(this.f400162m), Integer.valueOf(gq4Var.f400162m)) && oy0.f.a(Long.valueOf(this.f400163n), Long.valueOf(gq4Var.f400163n)) && oy0.f.a(Integer.valueOf(this.f400164o), Integer.valueOf(gq4Var.f400164o)) && oy0.f.a(this.f400165p, gq4Var.f400165p) && oy0.f.a(this.f400166q, gq4Var.f400166q) && oy0.f.a(this.f400167r, gq4Var.f400167r) && oy0.f.a(this.f400168s, gq4Var.f400168s) && oy0.f.a(this.f400169t, gq4Var.f400169t) && oy0.f.a(Integer.valueOf(this.f400170u), Integer.valueOf(gq4Var.f400170u)) && oy0.f.a(this.f400171v, gq4Var.f400171v) && oy0.f.a(Integer.valueOf(this.f400172w), Integer.valueOf(gq4Var.f400172w)) && oy0.f.a(this.f400173x, gq4Var.f400173x) && oy0.f.a(this.f400174y, gq4Var.f400174y) && oy0.f.a(this.f400175z, gq4Var.f400175z);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f400165p;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f400156d);
            aVar.e(3, this.f400157e);
            aVar.e(4, this.f400158f);
            aVar.h(5, this.f400159g);
            aVar.e(6, this.f400160h);
            aVar.h(7, this.f400161i);
            aVar.e(8, this.f400162m);
            aVar.h(9, this.f400163n);
            aVar.e(10, this.f400164o);
            aVar.g(11, 8, linkedList);
            String str = this.f400166q;
            if (str != null) {
                aVar.j(12, str);
            }
            String str2 = this.f400167r;
            if (str2 != null) {
                aVar.j(13, str2);
            }
            String str3 = this.f400168s;
            if (str3 != null) {
                aVar.j(14, str3);
            }
            String str4 = this.f400169t;
            if (str4 != null) {
                aVar.j(15, str4);
            }
            aVar.e(16, this.f400170u);
            String str5 = this.f400171v;
            if (str5 != null) {
                aVar.j(17, str5);
            }
            aVar.e(18, this.f400172w);
            String str6 = this.f400173x;
            if (str6 != null) {
                aVar.j(19, str6);
            }
            k75 k75Var = this.f400174y;
            if (k75Var != null) {
                aVar.i(20, k75Var.computeSize());
                this.f400174y.writeFields(aVar);
            }
            String str7 = this.f400175z;
            if (str7 != null) {
                aVar.j(21, str7);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0) + gl5.a.e(2, this.f400156d) + gl5.a.e(3, this.f400157e) + gl5.a.e(4, this.f400158f) + gl5.a.h(5, this.f400159g) + gl5.a.e(6, this.f400160h) + gl5.a.h(7, this.f400161i) + gl5.a.e(8, this.f400162m) + gl5.a.h(9, this.f400163n) + gl5.a.e(10, this.f400164o) + gl5.a.g(11, 8, linkedList);
            String str8 = this.f400166q;
            if (str8 != null) {
                i17 += gl5.a.j(12, str8);
            }
            String str9 = this.f400167r;
            if (str9 != null) {
                i17 += gl5.a.j(13, str9);
            }
            String str10 = this.f400168s;
            if (str10 != null) {
                i17 += gl5.a.j(14, str10);
            }
            String str11 = this.f400169t;
            if (str11 != null) {
                i17 += gl5.a.j(15, str11);
            }
            int iE = i17 + gl5.a.e(16, this.f400170u);
            String str12 = this.f400171v;
            if (str12 != null) {
                iE += gl5.a.j(17, str12);
            }
            int iE2 = iE + gl5.a.e(18, this.f400172w);
            String str13 = this.f400173x;
            if (str13 != null) {
                iE2 += gl5.a.j(19, str13);
            }
            k75 k75Var2 = this.f400174y;
            if (k75Var2 != null) {
                iE2 += gl5.a.i(20, k75Var2.computeSize());
            }
            String str14 = this.f400175z;
            return str14 != null ? iE2 + gl5.a.j(21, str14) : iE2;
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
        gq4 gq4Var = (gq4) objArr[1];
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
                    gq4Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                gq4Var.f400156d = aVar3.g(iIntValue);
                return 0;
            case 3:
                gq4Var.f400157e = aVar3.g(iIntValue);
                return 0;
            case 4:
                gq4Var.f400158f = aVar3.g(iIntValue);
                return 0;
            case 5:
                gq4Var.f400159g = aVar3.i(iIntValue);
                return 0;
            case 6:
                gq4Var.f400160h = aVar3.g(iIntValue);
                return 0;
            case 7:
                gq4Var.f400161i = aVar3.i(iIntValue);
                return 0;
            case 8:
                gq4Var.f400162m = aVar3.g(iIntValue);
                return 0;
            case 9:
                gq4Var.f400163n = aVar3.i(iIntValue);
                return 0;
            case 10:
                gq4Var.f400164o = aVar3.g(iIntValue);
                return 0;
            case 11:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    bl3 bl3Var = new bl3();
                    if (bArr3 != null && bArr3.length > 0) {
                        bl3Var.parseFrom(bArr3);
                    }
                    gq4Var.f400165p.add(bl3Var);
                }
                return 0;
            case 12:
                gq4Var.f400166q = aVar3.k(iIntValue);
                return 0;
            case 13:
                gq4Var.f400167r = aVar3.k(iIntValue);
                return 0;
            case 14:
                gq4Var.f400168s = aVar3.k(iIntValue);
                return 0;
            case 15:
                gq4Var.f400169t = aVar3.k(iIntValue);
                return 0;
            case 16:
                gq4Var.f400170u = aVar3.g(iIntValue);
                return 0;
            case 17:
                gq4Var.f400171v = aVar3.k(iIntValue);
                return 0;
            case 18:
                gq4Var.f400172w = aVar3.g(iIntValue);
                return 0;
            case 19:
                gq4Var.f400173x = aVar3.k(iIntValue);
                return 0;
            case 20:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    k75 k75Var3 = new k75();
                    if (bArr4 != null && bArr4.length > 0) {
                        k75Var3.parseFrom(bArr4);
                    }
                    gq4Var.f400174y = k75Var3;
                }
                return 0;
            case 21:
                gq4Var.f400175z = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
