package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class pt extends yf5 {
    public String A;
    public c60 B;
    public boolean C;
    public boolean D;
    public sj3 E;
    public e85 F;

    /* renamed from: d */
    public String f407611d;

    /* renamed from: e */
    public String f407612e;

    /* renamed from: f */
    public String f407613f;

    /* renamed from: g */
    public ba4 f407614g;

    /* renamed from: h */
    public String f407615h;

    /* renamed from: i */
    public boolean f407616i;

    /* renamed from: n */
    public v35 f407618n;

    /* renamed from: o */
    public v35 f407619o;

    /* renamed from: p */
    public int f407620p;

    /* renamed from: q */
    public int f407621q;

    /* renamed from: r */
    public s9 f407622r;

    /* renamed from: s */
    public com.tencent.mm.protobuf.g f407623s;

    /* renamed from: t */
    public int f407624t;

    /* renamed from: u */
    public boolean f407625u;

    /* renamed from: v */
    public f85 f407626v;

    /* renamed from: w */
    public c60 f407627w;

    /* renamed from: x */
    public boolean f407628x;

    /* renamed from: y */
    public long f407629y;

    /* renamed from: m */
    public final LinkedList f407617m = new LinkedList();

    /* renamed from: z */
    public final LinkedList f407630z = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof pt)) {
            return false;
        }
        pt ptVar = (pt) fVar;
        return oy0.f.a(this.BaseResponse, ptVar.BaseResponse) && oy0.f.a(this.f407611d, ptVar.f407611d) && oy0.f.a(this.f407612e, ptVar.f407612e) && oy0.f.a(this.f407613f, ptVar.f407613f) && oy0.f.a(this.f407614g, ptVar.f407614g) && oy0.f.a(this.f407615h, ptVar.f407615h) && oy0.f.a(Boolean.valueOf(this.f407616i), Boolean.valueOf(ptVar.f407616i)) && oy0.f.a(this.f407617m, ptVar.f407617m) && oy0.f.a(this.f407618n, ptVar.f407618n) && oy0.f.a(this.f407619o, ptVar.f407619o) && oy0.f.a(Integer.valueOf(this.f407620p), Integer.valueOf(ptVar.f407620p)) && oy0.f.a(Integer.valueOf(this.f407621q), Integer.valueOf(ptVar.f407621q)) && oy0.f.a(this.f407622r, ptVar.f407622r) && oy0.f.a(this.f407623s, ptVar.f407623s) && oy0.f.a(Integer.valueOf(this.f407624t), Integer.valueOf(ptVar.f407624t)) && oy0.f.a(Boolean.valueOf(this.f407625u), Boolean.valueOf(ptVar.f407625u)) && oy0.f.a(this.f407626v, ptVar.f407626v) && oy0.f.a(this.f407627w, ptVar.f407627w) && oy0.f.a(Boolean.valueOf(this.f407628x), Boolean.valueOf(ptVar.f407628x)) && oy0.f.a(Long.valueOf(this.f407629y), Long.valueOf(ptVar.f407629y)) && oy0.f.a(this.f407630z, ptVar.f407630z) && oy0.f.a(this.A, ptVar.A) && oy0.f.a(this.B, ptVar.B) && oy0.f.a(Boolean.valueOf(this.C), Boolean.valueOf(ptVar.C)) && oy0.f.a(Boolean.valueOf(this.D), Boolean.valueOf(ptVar.D)) && oy0.f.a(this.E, ptVar.E) && oy0.f.a(this.F, ptVar.F);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f407630z;
        LinkedList linkedList2 = this.f407617m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            String str = this.f407611d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f407612e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f407613f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            ba4 ba4Var = this.f407614g;
            if (ba4Var != null) {
                aVar.i(5, ba4Var.computeSize());
                this.f407614g.writeFields(aVar);
            }
            String str4 = this.f407615h;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            aVar.a(7, this.f407616i);
            aVar.g(8, 8, linkedList2);
            v35 v35Var = this.f407618n;
            if (v35Var != null) {
                aVar.i(9, v35Var.computeSize());
                this.f407618n.writeFields(aVar);
            }
            v35 v35Var2 = this.f407619o;
            if (v35Var2 != null) {
                aVar.i(10, v35Var2.computeSize());
                this.f407619o.writeFields(aVar);
            }
            aVar.e(11, this.f407620p);
            aVar.e(12, this.f407621q);
            s9 s9Var = this.f407622r;
            if (s9Var != null) {
                aVar.i(13, s9Var.computeSize());
                this.f407622r.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar = this.f407623s;
            if (gVar != null) {
                aVar.b(14, gVar);
            }
            aVar.e(15, this.f407624t);
            aVar.a(16, this.f407625u);
            f85 f85Var = this.f407626v;
            if (f85Var != null) {
                aVar.i(17, f85Var.computeSize());
                this.f407626v.writeFields(aVar);
            }
            c60 c60Var = this.f407627w;
            if (c60Var != null) {
                aVar.i(18, c60Var.computeSize());
                this.f407627w.writeFields(aVar);
            }
            aVar.a(19, this.f407628x);
            aVar.h(20, this.f407629y);
            aVar.g(21, 8, linkedList);
            String str5 = this.A;
            if (str5 != null) {
                aVar.j(22, str5);
            }
            c60 c60Var2 = this.B;
            if (c60Var2 != null) {
                aVar.i(23, c60Var2.computeSize());
                this.B.writeFields(aVar);
            }
            aVar.a(24, this.C);
            aVar.a(25, this.D);
            sj3 sj3Var = this.E;
            if (sj3Var != null) {
                aVar.i(26, sj3Var.computeSize());
                this.E.writeFields(aVar);
            }
            e85 e85Var = this.F;
            if (e85Var != null) {
                aVar.i(27, e85Var.computeSize());
                this.F.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0;
            String str6 = this.f407611d;
            if (str6 != null) {
                i17 += gl5.a.j(2, str6);
            }
            String str7 = this.f407612e;
            if (str7 != null) {
                i17 += gl5.a.j(3, str7);
            }
            String str8 = this.f407613f;
            if (str8 != null) {
                i17 += gl5.a.j(4, str8);
            }
            ba4 ba4Var2 = this.f407614g;
            if (ba4Var2 != null) {
                i17 += gl5.a.i(5, ba4Var2.computeSize());
            }
            String str9 = this.f407615h;
            if (str9 != null) {
                i17 += gl5.a.j(6, str9);
            }
            int iA = i17 + gl5.a.a(7, this.f407616i) + gl5.a.g(8, 8, linkedList2);
            v35 v35Var3 = this.f407618n;
            if (v35Var3 != null) {
                iA += gl5.a.i(9, v35Var3.computeSize());
            }
            v35 v35Var4 = this.f407619o;
            if (v35Var4 != null) {
                iA += gl5.a.i(10, v35Var4.computeSize());
            }
            int iE = iA + gl5.a.e(11, this.f407620p) + gl5.a.e(12, this.f407621q);
            s9 s9Var2 = this.f407622r;
            if (s9Var2 != null) {
                iE += gl5.a.i(13, s9Var2.computeSize());
            }
            com.tencent.mm.protobuf.g gVar2 = this.f407623s;
            if (gVar2 != null) {
                iE += gl5.a.b(14, gVar2);
            }
            int iE2 = iE + gl5.a.e(15, this.f407624t) + gl5.a.a(16, this.f407625u);
            f85 f85Var2 = this.f407626v;
            if (f85Var2 != null) {
                iE2 += gl5.a.i(17, f85Var2.computeSize());
            }
            c60 c60Var3 = this.f407627w;
            if (c60Var3 != null) {
                iE2 += gl5.a.i(18, c60Var3.computeSize());
            }
            int iA2 = iE2 + gl5.a.a(19, this.f407628x) + gl5.a.h(20, this.f407629y) + gl5.a.g(21, 8, linkedList);
            String str10 = this.A;
            if (str10 != null) {
                iA2 += gl5.a.j(22, str10);
            }
            c60 c60Var4 = this.B;
            if (c60Var4 != null) {
                iA2 += gl5.a.i(23, c60Var4.computeSize());
            }
            int iA3 = iA2 + gl5.a.a(24, this.C) + gl5.a.a(25, this.D);
            sj3 sj3Var2 = this.E;
            if (sj3Var2 != null) {
                iA3 += gl5.a.i(26, sj3Var2.computeSize());
            }
            e85 e85Var2 = this.F;
            return e85Var2 != null ? iA3 + gl5.a.i(27, e85Var2.computeSize()) : iA3;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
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
        pt ptVar = (pt) objArr[1];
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
                    ptVar.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                ptVar.f407611d = aVar3.k(iIntValue);
                return 0;
            case 3:
                ptVar.f407612e = aVar3.k(iIntValue);
                return 0;
            case 4:
                ptVar.f407613f = aVar3.k(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    ba4 ba4Var3 = new ba4();
                    if (bArr3 != null && bArr3.length > 0) {
                        ba4Var3.parseFrom(bArr3);
                    }
                    ptVar.f407614g = ba4Var3;
                }
                return 0;
            case 6:
                ptVar.f407615h = aVar3.k(iIntValue);
                return 0;
            case 7:
                ptVar.f407616i = aVar3.c(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    ba4 ba4Var4 = new ba4();
                    if (bArr4 != null && bArr4.length > 0) {
                        ba4Var4.parseFrom(bArr4);
                    }
                    ptVar.f407617m.add(ba4Var4);
                }
                return 0;
            case 9:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    v35 v35Var5 = new v35();
                    if (bArr5 != null && bArr5.length > 0) {
                        v35Var5.parseFrom(bArr5);
                    }
                    ptVar.f407618n = v35Var5;
                }
                return 0;
            case 10:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i28);
                    v35 v35Var6 = new v35();
                    if (bArr6 != null && bArr6.length > 0) {
                        v35Var6.parseFrom(bArr6);
                    }
                    ptVar.f407619o = v35Var6;
                }
                return 0;
            case 11:
                ptVar.f407620p = aVar3.g(iIntValue);
                return 0;
            case 12:
                ptVar.f407621q = aVar3.g(iIntValue);
                return 0;
            case 13:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i29);
                    s9 s9Var3 = new s9();
                    if (bArr7 != null && bArr7.length > 0) {
                        s9Var3.parseFrom(bArr7);
                    }
                    ptVar.f407622r = s9Var3;
                }
                return 0;
            case 14:
                ptVar.f407623s = aVar3.d(iIntValue);
                return 0;
            case 15:
                ptVar.f407624t = aVar3.g(iIntValue);
                return 0;
            case 16:
                ptVar.f407625u = aVar3.c(iIntValue);
                return 0;
            case 17:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr8 = (byte[]) linkedListJ7.get(i36);
                    f85 f85Var3 = new f85();
                    if (bArr8 != null && bArr8.length > 0) {
                        f85Var3.parseFrom(bArr8);
                    }
                    ptVar.f407626v = f85Var3;
                }
                return 0;
            case 18:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i37 = 0; i37 < size8; i37++) {
                    byte[] bArr9 = (byte[]) linkedListJ8.get(i37);
                    c60 c60Var5 = new c60();
                    if (bArr9 != null && bArr9.length > 0) {
                        c60Var5.parseFrom(bArr9);
                    }
                    ptVar.f407627w = c60Var5;
                }
                return 0;
            case 19:
                ptVar.f407628x = aVar3.c(iIntValue);
                return 0;
            case 20:
                ptVar.f407629y = aVar3.i(iIntValue);
                return 0;
            case 21:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i38 = 0; i38 < size9; i38++) {
                    byte[] bArr10 = (byte[]) linkedListJ9.get(i38);
                    i84 i84Var = new i84();
                    if (bArr10 != null && bArr10.length > 0) {
                        i84Var.parseFrom(bArr10);
                    }
                    ptVar.f407630z.add(i84Var);
                }
                return 0;
            case 22:
                ptVar.A = aVar3.k(iIntValue);
                return 0;
            case 23:
                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i39 = 0; i39 < size10; i39++) {
                    byte[] bArr11 = (byte[]) linkedListJ10.get(i39);
                    c60 c60Var6 = new c60();
                    if (bArr11 != null && bArr11.length > 0) {
                        c60Var6.parseFrom(bArr11);
                    }
                    ptVar.B = c60Var6;
                }
                return 0;
            case 24:
                ptVar.C = aVar3.c(iIntValue);
                return 0;
            case 25:
                ptVar.D = aVar3.c(iIntValue);
                return 0;
            case 26:
                LinkedList linkedListJ11 = aVar3.j(iIntValue);
                int size11 = linkedListJ11.size();
                for (int i46 = 0; i46 < size11; i46++) {
                    byte[] bArr12 = (byte[]) linkedListJ11.get(i46);
                    sj3 sj3Var3 = new sj3();
                    if (bArr12 != null && bArr12.length > 0) {
                        sj3Var3.parseFrom(bArr12);
                    }
                    ptVar.E = sj3Var3;
                }
                return 0;
            case 27:
                LinkedList linkedListJ12 = aVar3.j(iIntValue);
                int size12 = linkedListJ12.size();
                for (int i47 = 0; i47 < size12; i47++) {
                    byte[] bArr13 = (byte[]) linkedListJ12.get(i47);
                    e85 e85Var3 = new e85();
                    if (bArr13 != null && bArr13.length > 0) {
                        e85Var3.parseFrom(bArr13);
                    }
                    ptVar.F = e85Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
