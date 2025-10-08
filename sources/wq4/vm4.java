package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class vm4 extends yf5 {
    public e34 A;
    public String B;

    /* renamed from: d, reason: collision with root package name */
    public int f412634d;

    /* renamed from: e, reason: collision with root package name */
    public String f412635e;

    /* renamed from: f, reason: collision with root package name */
    public d34 f412636f;

    /* renamed from: g, reason: collision with root package name */
    public String f412637g;

    /* renamed from: h, reason: collision with root package name */
    public String f412638h;

    /* renamed from: i, reason: collision with root package name */
    public String f412639i;

    /* renamed from: m, reason: collision with root package name */
    public int f412640m;

    /* renamed from: n, reason: collision with root package name */
    public String f412641n;

    /* renamed from: o, reason: collision with root package name */
    public String f412642o;

    /* renamed from: p, reason: collision with root package name */
    public uk0 f412643p;

    /* renamed from: q, reason: collision with root package name */
    public String f412644q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f412645r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f412646s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f412647t;

    /* renamed from: v, reason: collision with root package name */
    public String f412649v;

    /* renamed from: x, reason: collision with root package name */
    public String f412651x;

    /* renamed from: u, reason: collision with root package name */
    public LinkedList f412648u = new LinkedList();

    /* renamed from: w, reason: collision with root package name */
    public LinkedList f412650w = new LinkedList();

    /* renamed from: y, reason: collision with root package name */
    public LinkedList f412652y = new LinkedList();

    /* renamed from: z, reason: collision with root package name */
    public final LinkedList f412653z = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vm4)) {
            return false;
        }
        vm4 vm4Var = (vm4) fVar;
        return oy0.f.a(this.BaseResponse, vm4Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f412634d), Integer.valueOf(vm4Var.f412634d)) && oy0.f.a(this.f412635e, vm4Var.f412635e) && oy0.f.a(this.f412636f, vm4Var.f412636f) && oy0.f.a(this.f412637g, vm4Var.f412637g) && oy0.f.a(this.f412638h, vm4Var.f412638h) && oy0.f.a(this.f412639i, vm4Var.f412639i) && oy0.f.a(Integer.valueOf(this.f412640m), Integer.valueOf(vm4Var.f412640m)) && oy0.f.a(this.f412641n, vm4Var.f412641n) && oy0.f.a(this.f412642o, vm4Var.f412642o) && oy0.f.a(this.f412643p, vm4Var.f412643p) && oy0.f.a(this.f412644q, vm4Var.f412644q) && oy0.f.a(Boolean.valueOf(this.f412645r), Boolean.valueOf(vm4Var.f412645r)) && oy0.f.a(Boolean.valueOf(this.f412646s), Boolean.valueOf(vm4Var.f412646s)) && oy0.f.a(Boolean.valueOf(this.f412647t), Boolean.valueOf(vm4Var.f412647t)) && oy0.f.a(this.f412648u, vm4Var.f412648u) && oy0.f.a(this.f412649v, vm4Var.f412649v) && oy0.f.a(this.f412650w, vm4Var.f412650w) && oy0.f.a(this.f412651x, vm4Var.f412651x) && oy0.f.a(this.f412652y, vm4Var.f412652y) && oy0.f.a(this.f412653z, vm4Var.f412653z) && oy0.f.a(this.A, vm4Var.A) && oy0.f.a(this.B, vm4Var.B);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f412653z;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f412634d);
            String str = this.f412635e;
            if (str != null) {
                aVar.j(3, str);
            }
            d34 d34Var = this.f412636f;
            if (d34Var != null) {
                aVar.i(4, d34Var.computeSize());
                this.f412636f.writeFields(aVar);
            }
            String str2 = this.f412637g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f412638h;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            String str4 = this.f412639i;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            aVar.e(8, this.f412640m);
            String str5 = this.f412641n;
            if (str5 != null) {
                aVar.j(9, str5);
            }
            String str6 = this.f412642o;
            if (str6 != null) {
                aVar.j(10, str6);
            }
            uk0 uk0Var = this.f412643p;
            if (uk0Var != null) {
                aVar.i(11, uk0Var.computeSize());
                this.f412643p.writeFields(aVar);
            }
            String str7 = this.f412644q;
            if (str7 != null) {
                aVar.j(12, str7);
            }
            aVar.a(13, this.f412645r);
            aVar.a(14, this.f412646s);
            aVar.a(15, this.f412647t);
            aVar.g(16, 8, this.f412648u);
            String str8 = this.f412649v;
            if (str8 != null) {
                aVar.j(17, str8);
            }
            aVar.g(18, 8, this.f412650w);
            String str9 = this.f412651x;
            if (str9 != null) {
                aVar.j(19, str9);
            }
            aVar.g(20, 8, this.f412652y);
            aVar.g(98, 8, linkedList);
            e34 e34Var = this.A;
            if (e34Var != null) {
                aVar.i(99, e34Var.computeSize());
                this.A.writeFields(aVar);
            }
            String str10 = this.B;
            if (str10 != null) {
                aVar.j(100, str10);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0) + gl5.a.e(2, this.f412634d);
            String str11 = this.f412635e;
            if (str11 != null) {
                i17 += gl5.a.j(3, str11);
            }
            d34 d34Var2 = this.f412636f;
            if (d34Var2 != null) {
                i17 += gl5.a.i(4, d34Var2.computeSize());
            }
            String str12 = this.f412637g;
            if (str12 != null) {
                i17 += gl5.a.j(5, str12);
            }
            String str13 = this.f412638h;
            if (str13 != null) {
                i17 += gl5.a.j(6, str13);
            }
            String str14 = this.f412639i;
            if (str14 != null) {
                i17 += gl5.a.j(7, str14);
            }
            int iE = i17 + gl5.a.e(8, this.f412640m);
            String str15 = this.f412641n;
            if (str15 != null) {
                iE += gl5.a.j(9, str15);
            }
            String str16 = this.f412642o;
            if (str16 != null) {
                iE += gl5.a.j(10, str16);
            }
            uk0 uk0Var2 = this.f412643p;
            if (uk0Var2 != null) {
                iE += gl5.a.i(11, uk0Var2.computeSize());
            }
            String str17 = this.f412644q;
            if (str17 != null) {
                iE += gl5.a.j(12, str17);
            }
            int iA = iE + gl5.a.a(13, this.f412645r) + gl5.a.a(14, this.f412646s) + gl5.a.a(15, this.f412647t) + gl5.a.g(16, 8, this.f412648u);
            String str18 = this.f412649v;
            if (str18 != null) {
                iA += gl5.a.j(17, str18);
            }
            int iG = iA + gl5.a.g(18, 8, this.f412650w);
            String str19 = this.f412651x;
            if (str19 != null) {
                iG += gl5.a.j(19, str19);
            }
            int iG2 = iG + gl5.a.g(20, 8, this.f412652y) + gl5.a.g(98, 8, linkedList);
            e34 e34Var2 = this.A;
            if (e34Var2 != null) {
                iG2 += gl5.a.i(99, e34Var2.computeSize());
            }
            String str20 = this.B;
            return str20 != null ? iG2 + gl5.a.j(100, str20) : iG2;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f412648u.clear();
            this.f412650w.clear();
            this.f412652y.clear();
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
        vm4 vm4Var = (vm4) objArr[1];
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
                    vm4Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                vm4Var.f412634d = aVar3.g(iIntValue);
                return 0;
            case 3:
                vm4Var.f412635e = aVar3.k(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    d34 d34Var3 = new d34();
                    if (bArr3 != null && bArr3.length > 0) {
                        d34Var3.parseFrom(bArr3);
                    }
                    vm4Var.f412636f = d34Var3;
                }
                return 0;
            case 5:
                vm4Var.f412637g = aVar3.k(iIntValue);
                return 0;
            case 6:
                vm4Var.f412638h = aVar3.k(iIntValue);
                return 0;
            case 7:
                vm4Var.f412639i = aVar3.k(iIntValue);
                return 0;
            case 8:
                vm4Var.f412640m = aVar3.g(iIntValue);
                return 0;
            case 9:
                vm4Var.f412641n = aVar3.k(iIntValue);
                return 0;
            case 10:
                vm4Var.f412642o = aVar3.k(iIntValue);
                return 0;
            case 11:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    uk0 uk0Var3 = new uk0();
                    if (bArr4 != null && bArr4.length > 0) {
                        uk0Var3.parseFrom(bArr4);
                    }
                    vm4Var.f412643p = uk0Var3;
                }
                return 0;
            case 12:
                vm4Var.f412644q = aVar3.k(iIntValue);
                return 0;
            case 13:
                vm4Var.f412645r = aVar3.c(iIntValue);
                return 0;
            case 14:
                vm4Var.f412646s = aVar3.c(iIntValue);
                return 0;
            case 15:
                vm4Var.f412647t = aVar3.c(iIntValue);
                return 0;
            case 16:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    pb0 pb0Var = new pb0();
                    if (bArr5 != null && bArr5.length > 0) {
                        pb0Var.parseFrom(bArr5);
                    }
                    vm4Var.f412648u.add(pb0Var);
                }
                return 0;
            case 17:
                vm4Var.f412649v = aVar3.k(iIntValue);
                return 0;
            case 18:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i28);
                    x30 x30Var = new x30();
                    if (bArr6 != null && bArr6.length > 0) {
                        x30Var.parseFrom(bArr6);
                    }
                    vm4Var.f412650w.add(x30Var);
                }
                return 0;
            case 19:
                vm4Var.f412651x = aVar3.k(iIntValue);
                return 0;
            case 20:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i29);
                    wm3 wm3Var = new wm3();
                    if (bArr7 != null && bArr7.length > 0) {
                        wm3Var.parseFrom(bArr7);
                    }
                    vm4Var.f412652y.add(wm3Var);
                }
                return 0;
            default:
                switch (iIntValue) {
                    case 98:
                        LinkedList linkedListJ7 = aVar3.j(iIntValue);
                        int size7 = linkedListJ7.size();
                        for (int i36 = 0; i36 < size7; i36++) {
                            byte[] bArr8 = (byte[]) linkedListJ7.get(i36);
                            h35 h35Var = new h35();
                            if (bArr8 != null && bArr8.length > 0) {
                                h35Var.parseFrom(bArr8);
                            }
                            vm4Var.f412653z.add(h35Var);
                        }
                        return 0;
                    case 99:
                        LinkedList linkedListJ8 = aVar3.j(iIntValue);
                        int size8 = linkedListJ8.size();
                        for (int i37 = 0; i37 < size8; i37++) {
                            byte[] bArr9 = (byte[]) linkedListJ8.get(i37);
                            e34 e34Var3 = new e34();
                            if (bArr9 != null && bArr9.length > 0) {
                                e34Var3.parseFrom(bArr9);
                            }
                            vm4Var.A = e34Var3;
                        }
                        return 0;
                    case 100:
                        vm4Var.B = aVar3.k(iIntValue);
                        return 0;
                    default:
                        return -1;
                }
        }
    }
}
