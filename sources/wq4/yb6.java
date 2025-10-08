package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class yb6 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f415086d;

    /* renamed from: e, reason: collision with root package name */
    public String f415087e;

    /* renamed from: f, reason: collision with root package name */
    public int f415088f;

    /* renamed from: g, reason: collision with root package name */
    public mc5 f415089g;

    /* renamed from: h, reason: collision with root package name */
    public String f415090h;

    /* renamed from: i, reason: collision with root package name */
    public String f415091i;

    /* renamed from: m, reason: collision with root package name */
    public String f415092m;

    /* renamed from: n, reason: collision with root package name */
    public String f415093n;

    /* renamed from: o, reason: collision with root package name */
    public String f415094o;

    /* renamed from: p, reason: collision with root package name */
    public String f415095p;

    /* renamed from: q, reason: collision with root package name */
    public int f415096q;

    /* renamed from: r, reason: collision with root package name */
    public final LinkedList f415097r = new LinkedList();

    /* renamed from: s, reason: collision with root package name */
    public String f415098s;

    /* renamed from: t, reason: collision with root package name */
    public String f415099t;

    /* renamed from: u, reason: collision with root package name */
    public String f415100u;

    /* renamed from: v, reason: collision with root package name */
    public String f415101v;

    /* renamed from: w, reason: collision with root package name */
    public mc5 f415102w;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof yb6)) {
            return false;
        }
        yb6 yb6Var = (yb6) fVar;
        return oy0.f.a(this.BaseResponse, yb6Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f415086d), Integer.valueOf(yb6Var.f415086d)) && oy0.f.a(this.f415087e, yb6Var.f415087e) && oy0.f.a(Integer.valueOf(this.f415088f), Integer.valueOf(yb6Var.f415088f)) && oy0.f.a(this.f415089g, yb6Var.f415089g) && oy0.f.a(this.f415090h, yb6Var.f415090h) && oy0.f.a(this.f415091i, yb6Var.f415091i) && oy0.f.a(this.f415092m, yb6Var.f415092m) && oy0.f.a(this.f415093n, yb6Var.f415093n) && oy0.f.a(this.f415094o, yb6Var.f415094o) && oy0.f.a(this.f415095p, yb6Var.f415095p) && oy0.f.a(Integer.valueOf(this.f415096q), Integer.valueOf(yb6Var.f415096q)) && oy0.f.a(this.f415097r, yb6Var.f415097r) && oy0.f.a(this.f415098s, yb6Var.f415098s) && oy0.f.a(this.f415099t, yb6Var.f415099t) && oy0.f.a(this.f415100u, yb6Var.f415100u) && oy0.f.a(this.f415101v, yb6Var.f415101v) && oy0.f.a(this.f415102w, yb6Var.f415102w);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f415097r;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f415086d);
            String str = this.f415087e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.e(4, this.f415088f);
            mc5 mc5Var = this.f415089g;
            if (mc5Var != null) {
                aVar.i(5, mc5Var.computeSize());
                this.f415089g.writeFields(aVar);
            }
            String str2 = this.f415090h;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            String str3 = this.f415091i;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            String str4 = this.f415092m;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            String str5 = this.f415093n;
            if (str5 != null) {
                aVar.j(9, str5);
            }
            String str6 = this.f415094o;
            if (str6 != null) {
                aVar.j(10, str6);
            }
            String str7 = this.f415095p;
            if (str7 != null) {
                aVar.j(11, str7);
            }
            aVar.e(12, this.f415096q);
            aVar.g(13, 8, linkedList);
            String str8 = this.f415098s;
            if (str8 != null) {
                aVar.j(14, str8);
            }
            String str9 = this.f415099t;
            if (str9 != null) {
                aVar.j(15, str9);
            }
            String str10 = this.f415100u;
            if (str10 != null) {
                aVar.j(16, str10);
            }
            String str11 = this.f415101v;
            if (str11 != null) {
                aVar.j(17, str11);
            }
            mc5 mc5Var2 = this.f415102w;
            if (mc5Var2 != null) {
                aVar.i(18, mc5Var2.computeSize());
                this.f415102w.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0) + gl5.a.e(2, this.f415086d);
            String str12 = this.f415087e;
            if (str12 != null) {
                i17 += gl5.a.j(3, str12);
            }
            int iE = i17 + gl5.a.e(4, this.f415088f);
            mc5 mc5Var3 = this.f415089g;
            if (mc5Var3 != null) {
                iE += gl5.a.i(5, mc5Var3.computeSize());
            }
            String str13 = this.f415090h;
            if (str13 != null) {
                iE += gl5.a.j(6, str13);
            }
            String str14 = this.f415091i;
            if (str14 != null) {
                iE += gl5.a.j(7, str14);
            }
            String str15 = this.f415092m;
            if (str15 != null) {
                iE += gl5.a.j(8, str15);
            }
            String str16 = this.f415093n;
            if (str16 != null) {
                iE += gl5.a.j(9, str16);
            }
            String str17 = this.f415094o;
            if (str17 != null) {
                iE += gl5.a.j(10, str17);
            }
            String str18 = this.f415095p;
            if (str18 != null) {
                iE += gl5.a.j(11, str18);
            }
            int iE2 = iE + gl5.a.e(12, this.f415096q) + gl5.a.g(13, 8, linkedList);
            String str19 = this.f415098s;
            if (str19 != null) {
                iE2 += gl5.a.j(14, str19);
            }
            String str20 = this.f415099t;
            if (str20 != null) {
                iE2 += gl5.a.j(15, str20);
            }
            String str21 = this.f415100u;
            if (str21 != null) {
                iE2 += gl5.a.j(16, str21);
            }
            String str22 = this.f415101v;
            if (str22 != null) {
                iE2 += gl5.a.j(17, str22);
            }
            mc5 mc5Var4 = this.f415102w;
            return mc5Var4 != null ? iE2 + gl5.a.i(18, mc5Var4.computeSize()) : iE2;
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
        yb6 yb6Var = (yb6) objArr[1];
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
                    yb6Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                yb6Var.f415086d = aVar3.g(iIntValue);
                return 0;
            case 3:
                yb6Var.f415087e = aVar3.k(iIntValue);
                return 0;
            case 4:
                yb6Var.f415088f = aVar3.g(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    mc5 mc5Var5 = new mc5();
                    if (bArr3 != null && bArr3.length > 0) {
                        mc5Var5.parseFrom(bArr3);
                    }
                    yb6Var.f415089g = mc5Var5;
                }
                return 0;
            case 6:
                yb6Var.f415090h = aVar3.k(iIntValue);
                return 0;
            case 7:
                yb6Var.f415091i = aVar3.k(iIntValue);
                return 0;
            case 8:
                yb6Var.f415092m = aVar3.k(iIntValue);
                return 0;
            case 9:
                yb6Var.f415093n = aVar3.k(iIntValue);
                return 0;
            case 10:
                yb6Var.f415094o = aVar3.k(iIntValue);
                return 0;
            case 11:
                yb6Var.f415095p = aVar3.k(iIntValue);
                return 0;
            case 12:
                yb6Var.f415096q = aVar3.g(iIntValue);
                return 0;
            case 13:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    l90 l90Var = new l90();
                    if (bArr4 != null && bArr4.length > 0) {
                        l90Var.parseFrom(bArr4);
                    }
                    yb6Var.f415097r.add(l90Var);
                }
                return 0;
            case 14:
                yb6Var.f415098s = aVar3.k(iIntValue);
                return 0;
            case 15:
                yb6Var.f415099t = aVar3.k(iIntValue);
                return 0;
            case 16:
                yb6Var.f415100u = aVar3.k(iIntValue);
                return 0;
            case 17:
                yb6Var.f415101v = aVar3.k(iIntValue);
                return 0;
            case 18:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    mc5 mc5Var6 = new mc5();
                    if (bArr5 != null && bArr5.length > 0) {
                        mc5Var6.parseFrom(bArr5);
                    }
                    yb6Var.f415102w = mc5Var6;
                }
                return 0;
            default:
                return -1;
        }
    }
}
