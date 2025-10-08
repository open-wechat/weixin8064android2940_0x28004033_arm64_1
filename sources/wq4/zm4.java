package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class zm4 extends yf5 {
    public e34 B;
    public String C;

    /* renamed from: d, reason: collision with root package name */
    public int f416203d;

    /* renamed from: e, reason: collision with root package name */
    public String f416204e;

    /* renamed from: f, reason: collision with root package name */
    public int f416205f;

    /* renamed from: g, reason: collision with root package name */
    public int f416206g;

    /* renamed from: h, reason: collision with root package name */
    public int f416207h;

    /* renamed from: m, reason: collision with root package name */
    public d34 f416209m;

    /* renamed from: p, reason: collision with root package name */
    public boolean f416212p;

    /* renamed from: q, reason: collision with root package name */
    public hy4 f416213q;

    /* renamed from: r, reason: collision with root package name */
    public String f416214r;

    /* renamed from: s, reason: collision with root package name */
    public uk0 f416215s;

    /* renamed from: t, reason: collision with root package name */
    public int f416216t;

    /* renamed from: u, reason: collision with root package name */
    public String f416217u;

    /* renamed from: v, reason: collision with root package name */
    public gy4 f416218v;

    /* renamed from: w, reason: collision with root package name */
    public gy4 f416219w;

    /* renamed from: x, reason: collision with root package name */
    public String f416220x;

    /* renamed from: y, reason: collision with root package name */
    public x30 f416221y;

    /* renamed from: z, reason: collision with root package name */
    public gy4 f416222z;

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f416208i = new LinkedList();

    /* renamed from: n, reason: collision with root package name */
    public final LinkedList f416210n = new LinkedList();

    /* renamed from: o, reason: collision with root package name */
    public final LinkedList f416211o = new LinkedList();
    public final LinkedList A = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zm4)) {
            return false;
        }
        zm4 zm4Var = (zm4) fVar;
        return oy0.f.a(this.BaseResponse, zm4Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f416203d), Integer.valueOf(zm4Var.f416203d)) && oy0.f.a(this.f416204e, zm4Var.f416204e) && oy0.f.a(Integer.valueOf(this.f416205f), Integer.valueOf(zm4Var.f416205f)) && oy0.f.a(Integer.valueOf(this.f416206g), Integer.valueOf(zm4Var.f416206g)) && oy0.f.a(Integer.valueOf(this.f416207h), Integer.valueOf(zm4Var.f416207h)) && oy0.f.a(this.f416208i, zm4Var.f416208i) && oy0.f.a(this.f416209m, zm4Var.f416209m) && oy0.f.a(this.f416210n, zm4Var.f416210n) && oy0.f.a(this.f416211o, zm4Var.f416211o) && oy0.f.a(Boolean.valueOf(this.f416212p), Boolean.valueOf(zm4Var.f416212p)) && oy0.f.a(this.f416213q, zm4Var.f416213q) && oy0.f.a(this.f416214r, zm4Var.f416214r) && oy0.f.a(this.f416215s, zm4Var.f416215s) && oy0.f.a(Integer.valueOf(this.f416216t), Integer.valueOf(zm4Var.f416216t)) && oy0.f.a(this.f416217u, zm4Var.f416217u) && oy0.f.a(this.f416218v, zm4Var.f416218v) && oy0.f.a(this.f416219w, zm4Var.f416219w) && oy0.f.a(this.f416220x, zm4Var.f416220x) && oy0.f.a(this.f416221y, zm4Var.f416221y) && oy0.f.a(this.f416222z, zm4Var.f416222z) && oy0.f.a(this.A, zm4Var.A) && oy0.f.a(this.B, zm4Var.B) && oy0.f.a(this.C, zm4Var.C);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.A;
        LinkedList linkedList2 = this.f416211o;
        LinkedList linkedList3 = this.f416210n;
        LinkedList linkedList4 = this.f416208i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f416203d);
            String str = this.f416204e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.e(4, this.f416205f);
            aVar.e(5, this.f416206g);
            aVar.e(6, this.f416207h);
            aVar.g(8, 8, linkedList4);
            d34 d34Var = this.f416209m;
            if (d34Var != null) {
                aVar.i(9, d34Var.computeSize());
                this.f416209m.writeFields(aVar);
            }
            aVar.g(10, 8, linkedList3);
            aVar.g(11, 8, linkedList2);
            aVar.a(12, this.f416212p);
            hy4 hy4Var = this.f416213q;
            if (hy4Var != null) {
                aVar.i(13, hy4Var.computeSize());
                this.f416213q.writeFields(aVar);
            }
            String str2 = this.f416214r;
            if (str2 != null) {
                aVar.j(14, str2);
            }
            uk0 uk0Var = this.f416215s;
            if (uk0Var != null) {
                aVar.i(15, uk0Var.computeSize());
                this.f416215s.writeFields(aVar);
            }
            aVar.e(16, this.f416216t);
            String str3 = this.f416217u;
            if (str3 != null) {
                aVar.j(17, str3);
            }
            gy4 gy4Var = this.f416218v;
            if (gy4Var != null) {
                aVar.i(18, gy4Var.computeSize());
                this.f416218v.writeFields(aVar);
            }
            gy4 gy4Var2 = this.f416219w;
            if (gy4Var2 != null) {
                aVar.i(19, gy4Var2.computeSize());
                this.f416219w.writeFields(aVar);
            }
            String str4 = this.f416220x;
            if (str4 != null) {
                aVar.j(20, str4);
            }
            x30 x30Var = this.f416221y;
            if (x30Var != null) {
                aVar.i(21, x30Var.computeSize());
                this.f416221y.writeFields(aVar);
            }
            gy4 gy4Var3 = this.f416222z;
            if (gy4Var3 != null) {
                aVar.i(22, gy4Var3.computeSize());
                this.f416222z.writeFields(aVar);
            }
            aVar.g(23, 8, linkedList);
            e34 e34Var = this.B;
            if (e34Var != null) {
                aVar.i(99, e34Var.computeSize());
                this.B.writeFields(aVar);
            }
            String str5 = this.C;
            if (str5 != null) {
                aVar.j(100, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0) + gl5.a.e(2, this.f416203d);
            String str6 = this.f416204e;
            if (str6 != null) {
                i17 += gl5.a.j(3, str6);
            }
            int iE = i17 + gl5.a.e(4, this.f416205f) + gl5.a.e(5, this.f416206g) + gl5.a.e(6, this.f416207h) + gl5.a.g(8, 8, linkedList4);
            d34 d34Var2 = this.f416209m;
            if (d34Var2 != null) {
                iE += gl5.a.i(9, d34Var2.computeSize());
            }
            int iG = iE + gl5.a.g(10, 8, linkedList3) + gl5.a.g(11, 8, linkedList2) + gl5.a.a(12, this.f416212p);
            hy4 hy4Var2 = this.f416213q;
            if (hy4Var2 != null) {
                iG += gl5.a.i(13, hy4Var2.computeSize());
            }
            String str7 = this.f416214r;
            if (str7 != null) {
                iG += gl5.a.j(14, str7);
            }
            uk0 uk0Var2 = this.f416215s;
            if (uk0Var2 != null) {
                iG += gl5.a.i(15, uk0Var2.computeSize());
            }
            int iE2 = iG + gl5.a.e(16, this.f416216t);
            String str8 = this.f416217u;
            if (str8 != null) {
                iE2 += gl5.a.j(17, str8);
            }
            gy4 gy4Var4 = this.f416218v;
            if (gy4Var4 != null) {
                iE2 += gl5.a.i(18, gy4Var4.computeSize());
            }
            gy4 gy4Var5 = this.f416219w;
            if (gy4Var5 != null) {
                iE2 += gl5.a.i(19, gy4Var5.computeSize());
            }
            String str9 = this.f416220x;
            if (str9 != null) {
                iE2 += gl5.a.j(20, str9);
            }
            x30 x30Var2 = this.f416221y;
            if (x30Var2 != null) {
                iE2 += gl5.a.i(21, x30Var2.computeSize());
            }
            gy4 gy4Var6 = this.f416222z;
            if (gy4Var6 != null) {
                iE2 += gl5.a.i(22, gy4Var6.computeSize());
            }
            int iG2 = iE2 + gl5.a.g(23, 8, linkedList);
            e34 e34Var2 = this.B;
            if (e34Var2 != null) {
                iG2 += gl5.a.i(99, e34Var2.computeSize());
            }
            String str10 = this.C;
            return str10 != null ? iG2 + gl5.a.j(100, str10) : iG2;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList4.clear();
            linkedList3.clear();
            linkedList2.clear();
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
        zm4 zm4Var = (zm4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 99) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                e34 e34Var3 = new e34();
                if (bArr2 != null && bArr2.length > 0) {
                    e34Var3.parseFrom(bArr2);
                }
                zm4Var.B = e34Var3;
            }
            return 0;
        }
        if (iIntValue == 100) {
            zm4Var.C = aVar3.k(iIntValue);
            return 0;
        }
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    kd kdVar3 = new kd();
                    if (bArr3 != null && bArr3.length > 0) {
                        kdVar3.parseFrom(bArr3);
                    }
                    zm4Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                zm4Var.f416203d = aVar3.g(iIntValue);
                return 0;
            case 3:
                zm4Var.f416204e = aVar3.k(iIntValue);
                return 0;
            case 4:
                zm4Var.f416205f = aVar3.g(iIntValue);
                return 0;
            case 5:
                zm4Var.f416206g = aVar3.g(iIntValue);
                return 0;
            case 6:
                zm4Var.f416207h = aVar3.g(iIntValue);
                return 0;
            default:
                switch (iIntValue) {
                    case 8:
                        LinkedList linkedListJ3 = aVar3.j(iIntValue);
                        int size3 = linkedListJ3.size();
                        for (int i26 = 0; i26 < size3; i26++) {
                            byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                            pb0 pb0Var = new pb0();
                            if (bArr4 != null && bArr4.length > 0) {
                                pb0Var.parseFrom(bArr4);
                            }
                            zm4Var.f416208i.add(pb0Var);
                        }
                        return 0;
                    case 9:
                        LinkedList linkedListJ4 = aVar3.j(iIntValue);
                        int size4 = linkedListJ4.size();
                        for (int i27 = 0; i27 < size4; i27++) {
                            byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                            d34 d34Var3 = new d34();
                            if (bArr5 != null && bArr5.length > 0) {
                                d34Var3.parseFrom(bArr5);
                            }
                            zm4Var.f416209m = d34Var3;
                        }
                        return 0;
                    case 10:
                        LinkedList linkedListJ5 = aVar3.j(iIntValue);
                        int size5 = linkedListJ5.size();
                        for (int i28 = 0; i28 < size5; i28++) {
                            byte[] bArr6 = (byte[]) linkedListJ5.get(i28);
                            za5 za5Var = new za5();
                            if (bArr6 != null && bArr6.length > 0) {
                                za5Var.parseFrom(bArr6);
                            }
                            zm4Var.f416210n.add(za5Var);
                        }
                        return 0;
                    case 11:
                        LinkedList linkedListJ6 = aVar3.j(iIntValue);
                        int size6 = linkedListJ6.size();
                        for (int i29 = 0; i29 < size6; i29++) {
                            byte[] bArr7 = (byte[]) linkedListJ6.get(i29);
                            rc rcVar = new rc();
                            if (bArr7 != null && bArr7.length > 0) {
                                rcVar.parseFrom(bArr7);
                            }
                            zm4Var.f416211o.add(rcVar);
                        }
                        return 0;
                    case 12:
                        zm4Var.f416212p = aVar3.c(iIntValue);
                        return 0;
                    case 13:
                        LinkedList linkedListJ7 = aVar3.j(iIntValue);
                        int size7 = linkedListJ7.size();
                        for (int i36 = 0; i36 < size7; i36++) {
                            byte[] bArr8 = (byte[]) linkedListJ7.get(i36);
                            hy4 hy4Var3 = new hy4();
                            if (bArr8 != null && bArr8.length > 0) {
                                hy4Var3.parseFrom(bArr8);
                            }
                            zm4Var.f416213q = hy4Var3;
                        }
                        return 0;
                    case 14:
                        zm4Var.f416214r = aVar3.k(iIntValue);
                        return 0;
                    case 15:
                        LinkedList linkedListJ8 = aVar3.j(iIntValue);
                        int size8 = linkedListJ8.size();
                        for (int i37 = 0; i37 < size8; i37++) {
                            byte[] bArr9 = (byte[]) linkedListJ8.get(i37);
                            uk0 uk0Var3 = new uk0();
                            if (bArr9 != null && bArr9.length > 0) {
                                uk0Var3.parseFrom(bArr9);
                            }
                            zm4Var.f416215s = uk0Var3;
                        }
                        return 0;
                    case 16:
                        zm4Var.f416216t = aVar3.g(iIntValue);
                        return 0;
                    case 17:
                        zm4Var.f416217u = aVar3.k(iIntValue);
                        return 0;
                    case 18:
                        LinkedList linkedListJ9 = aVar3.j(iIntValue);
                        int size9 = linkedListJ9.size();
                        for (int i38 = 0; i38 < size9; i38++) {
                            byte[] bArr10 = (byte[]) linkedListJ9.get(i38);
                            gy4 gy4Var7 = new gy4();
                            if (bArr10 != null && bArr10.length > 0) {
                                gy4Var7.parseFrom(bArr10);
                            }
                            zm4Var.f416218v = gy4Var7;
                        }
                        return 0;
                    case 19:
                        LinkedList linkedListJ10 = aVar3.j(iIntValue);
                        int size10 = linkedListJ10.size();
                        for (int i39 = 0; i39 < size10; i39++) {
                            byte[] bArr11 = (byte[]) linkedListJ10.get(i39);
                            gy4 gy4Var8 = new gy4();
                            if (bArr11 != null && bArr11.length > 0) {
                                gy4Var8.parseFrom(bArr11);
                            }
                            zm4Var.f416219w = gy4Var8;
                        }
                        return 0;
                    case 20:
                        zm4Var.f416220x = aVar3.k(iIntValue);
                        return 0;
                    case 21:
                        LinkedList linkedListJ11 = aVar3.j(iIntValue);
                        int size11 = linkedListJ11.size();
                        for (int i46 = 0; i46 < size11; i46++) {
                            byte[] bArr12 = (byte[]) linkedListJ11.get(i46);
                            x30 x30Var3 = new x30();
                            if (bArr12 != null && bArr12.length > 0) {
                                x30Var3.parseFrom(bArr12);
                            }
                            zm4Var.f416221y = x30Var3;
                        }
                        return 0;
                    case 22:
                        LinkedList linkedListJ12 = aVar3.j(iIntValue);
                        int size12 = linkedListJ12.size();
                        for (int i47 = 0; i47 < size12; i47++) {
                            byte[] bArr13 = (byte[]) linkedListJ12.get(i47);
                            gy4 gy4Var9 = new gy4();
                            if (bArr13 != null && bArr13.length > 0) {
                                gy4Var9.parseFrom(bArr13);
                            }
                            zm4Var.f416222z = gy4Var9;
                        }
                        return 0;
                    case 23:
                        LinkedList linkedListJ13 = aVar3.j(iIntValue);
                        int size13 = linkedListJ13.size();
                        for (int i48 = 0; i48 < size13; i48++) {
                            byte[] bArr14 = (byte[]) linkedListJ13.get(i48);
                            x30 x30Var4 = new x30();
                            if (bArr14 != null && bArr14.length > 0) {
                                x30Var4.parseFrom(bArr14);
                            }
                            zm4Var.A.add(x30Var4);
                        }
                        return 0;
                    default:
                        return -1;
                }
        }
    }
}
