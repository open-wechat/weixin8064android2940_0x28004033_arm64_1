package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class rt extends yf5 {
    public boolean A;
    public sj3 B;
    public g85 C;

    /* renamed from: d */
    public int f409253d;

    /* renamed from: e */
    public k75 f409254e;

    /* renamed from: f */
    public String f409255f;

    /* renamed from: g */
    public int f409256g;

    /* renamed from: h */
    public String f409257h;

    /* renamed from: i */
    public final LinkedList f409258i = new LinkedList();

    /* renamed from: m */
    public ba4 f409259m;

    /* renamed from: n */
    public String f409260n;

    /* renamed from: o */
    public boolean f409261o;

    /* renamed from: p */
    public String f409262p;

    /* renamed from: q */
    public String f409263q;

    /* renamed from: r */
    public v35 f409264r;

    /* renamed from: s */
    public v35 f409265s;

    /* renamed from: t */
    public int f409266t;

    /* renamed from: u */
    public com.tencent.mm.protobuf.g f409267u;

    /* renamed from: v */
    public int f409268v;

    /* renamed from: w */
    public wl f409269w;

    /* renamed from: x */
    public boolean f409270x;

    /* renamed from: y */
    public f85 f409271y;

    /* renamed from: z */
    public boolean f409272z;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof rt)) {
            return false;
        }
        rt rtVar = (rt) fVar;
        return oy0.f.a(this.BaseResponse, rtVar.BaseResponse) && oy0.f.a(Integer.valueOf(this.f409253d), Integer.valueOf(rtVar.f409253d)) && oy0.f.a(this.f409254e, rtVar.f409254e) && oy0.f.a(this.f409255f, rtVar.f409255f) && oy0.f.a(Integer.valueOf(this.f409256g), Integer.valueOf(rtVar.f409256g)) && oy0.f.a(this.f409257h, rtVar.f409257h) && oy0.f.a(this.f409258i, rtVar.f409258i) && oy0.f.a(this.f409259m, rtVar.f409259m) && oy0.f.a(this.f409260n, rtVar.f409260n) && oy0.f.a(Boolean.valueOf(this.f409261o), Boolean.valueOf(rtVar.f409261o)) && oy0.f.a(this.f409262p, rtVar.f409262p) && oy0.f.a(this.f409263q, rtVar.f409263q) && oy0.f.a(this.f409264r, rtVar.f409264r) && oy0.f.a(this.f409265s, rtVar.f409265s) && oy0.f.a(Integer.valueOf(this.f409266t), Integer.valueOf(rtVar.f409266t)) && oy0.f.a(this.f409267u, rtVar.f409267u) && oy0.f.a(Integer.valueOf(this.f409268v), Integer.valueOf(rtVar.f409268v)) && oy0.f.a(this.f409269w, rtVar.f409269w) && oy0.f.a(Boolean.valueOf(this.f409270x), Boolean.valueOf(rtVar.f409270x)) && oy0.f.a(this.f409271y, rtVar.f409271y) && oy0.f.a(Boolean.valueOf(this.f409272z), Boolean.valueOf(rtVar.f409272z)) && oy0.f.a(Boolean.valueOf(this.A), Boolean.valueOf(rtVar.A)) && oy0.f.a(this.B, rtVar.B) && oy0.f.a(this.C, rtVar.C);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f409258i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f409253d);
            k75 k75Var = this.f409254e;
            if (k75Var != null) {
                aVar.i(3, k75Var.computeSize());
                this.f409254e.writeFields(aVar);
            }
            String str = this.f409255f;
            if (str != null) {
                aVar.j(4, str);
            }
            aVar.e(5, this.f409256g);
            String str2 = this.f409257h;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            aVar.g(7, 8, linkedList);
            ba4 ba4Var = this.f409259m;
            if (ba4Var != null) {
                aVar.i(8, ba4Var.computeSize());
                this.f409259m.writeFields(aVar);
            }
            String str3 = this.f409260n;
            if (str3 != null) {
                aVar.j(9, str3);
            }
            aVar.a(10, this.f409261o);
            String str4 = this.f409262p;
            if (str4 != null) {
                aVar.j(11, str4);
            }
            String str5 = this.f409263q;
            if (str5 != null) {
                aVar.j(12, str5);
            }
            v35 v35Var = this.f409264r;
            if (v35Var != null) {
                aVar.i(13, v35Var.computeSize());
                this.f409264r.writeFields(aVar);
            }
            v35 v35Var2 = this.f409265s;
            if (v35Var2 != null) {
                aVar.i(14, v35Var2.computeSize());
                this.f409265s.writeFields(aVar);
            }
            aVar.e(15, this.f409266t);
            com.tencent.mm.protobuf.g gVar = this.f409267u;
            if (gVar != null) {
                aVar.b(16, gVar);
            }
            aVar.e(17, this.f409268v);
            wl wlVar = this.f409269w;
            if (wlVar != null) {
                aVar.i(18, wlVar.computeSize());
                this.f409269w.writeFields(aVar);
            }
            aVar.a(19, this.f409270x);
            f85 f85Var = this.f409271y;
            if (f85Var != null) {
                aVar.i(20, f85Var.computeSize());
                this.f409271y.writeFields(aVar);
            }
            aVar.a(21, this.f409272z);
            aVar.a(22, this.A);
            sj3 sj3Var = this.B;
            if (sj3Var != null) {
                aVar.i(23, sj3Var.computeSize());
                this.B.writeFields(aVar);
            }
            g85 g85Var = this.C;
            if (g85Var != null) {
                aVar.i(24, g85Var.computeSize());
                this.C.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0) + gl5.a.e(2, this.f409253d);
            k75 k75Var2 = this.f409254e;
            if (k75Var2 != null) {
                i17 += gl5.a.i(3, k75Var2.computeSize());
            }
            String str6 = this.f409255f;
            if (str6 != null) {
                i17 += gl5.a.j(4, str6);
            }
            int iE = i17 + gl5.a.e(5, this.f409256g);
            String str7 = this.f409257h;
            if (str7 != null) {
                iE += gl5.a.j(6, str7);
            }
            int iG = iE + gl5.a.g(7, 8, linkedList);
            ba4 ba4Var2 = this.f409259m;
            if (ba4Var2 != null) {
                iG += gl5.a.i(8, ba4Var2.computeSize());
            }
            String str8 = this.f409260n;
            if (str8 != null) {
                iG += gl5.a.j(9, str8);
            }
            int iA = iG + gl5.a.a(10, this.f409261o);
            String str9 = this.f409262p;
            if (str9 != null) {
                iA += gl5.a.j(11, str9);
            }
            String str10 = this.f409263q;
            if (str10 != null) {
                iA += gl5.a.j(12, str10);
            }
            v35 v35Var3 = this.f409264r;
            if (v35Var3 != null) {
                iA += gl5.a.i(13, v35Var3.computeSize());
            }
            v35 v35Var4 = this.f409265s;
            if (v35Var4 != null) {
                iA += gl5.a.i(14, v35Var4.computeSize());
            }
            int iE2 = iA + gl5.a.e(15, this.f409266t);
            com.tencent.mm.protobuf.g gVar2 = this.f409267u;
            if (gVar2 != null) {
                iE2 += gl5.a.b(16, gVar2);
            }
            int iE3 = iE2 + gl5.a.e(17, this.f409268v);
            wl wlVar2 = this.f409269w;
            if (wlVar2 != null) {
                iE3 += gl5.a.i(18, wlVar2.computeSize());
            }
            int iA2 = iE3 + gl5.a.a(19, this.f409270x);
            f85 f85Var2 = this.f409271y;
            if (f85Var2 != null) {
                iA2 += gl5.a.i(20, f85Var2.computeSize());
            }
            int iA3 = iA2 + gl5.a.a(21, this.f409272z) + gl5.a.a(22, this.A);
            sj3 sj3Var2 = this.B;
            if (sj3Var2 != null) {
                iA3 += gl5.a.i(23, sj3Var2.computeSize());
            }
            g85 g85Var2 = this.C;
            return g85Var2 != null ? iA3 + gl5.a.i(24, g85Var2.computeSize()) : iA3;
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
        rt rtVar = (rt) objArr[1];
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
                    rtVar.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                rtVar.f409253d = aVar3.g(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    k75 k75Var3 = new k75();
                    if (bArr3 != null && bArr3.length > 0) {
                        k75Var3.parseFrom(bArr3);
                    }
                    rtVar.f409254e = k75Var3;
                }
                return 0;
            case 4:
                rtVar.f409255f = aVar3.k(iIntValue);
                return 0;
            case 5:
                rtVar.f409256g = aVar3.g(iIntValue);
                return 0;
            case 6:
                rtVar.f409257h = aVar3.k(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    ba4 ba4Var3 = new ba4();
                    if (bArr4 != null && bArr4.length > 0) {
                        ba4Var3.parseFrom(bArr4);
                    }
                    rtVar.f409258i.add(ba4Var3);
                }
                return 0;
            case 8:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    ba4 ba4Var4 = new ba4();
                    if (bArr5 != null && bArr5.length > 0) {
                        ba4Var4.parseFrom(bArr5);
                    }
                    rtVar.f409259m = ba4Var4;
                }
                return 0;
            case 9:
                rtVar.f409260n = aVar3.k(iIntValue);
                return 0;
            case 10:
                rtVar.f409261o = aVar3.c(iIntValue);
                return 0;
            case 11:
                rtVar.f409262p = aVar3.k(iIntValue);
                return 0;
            case 12:
                rtVar.f409263q = aVar3.k(iIntValue);
                return 0;
            case 13:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i28);
                    v35 v35Var5 = new v35();
                    if (bArr6 != null && bArr6.length > 0) {
                        v35Var5.parseFrom(bArr6);
                    }
                    rtVar.f409264r = v35Var5;
                }
                return 0;
            case 14:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i29);
                    v35 v35Var6 = new v35();
                    if (bArr7 != null && bArr7.length > 0) {
                        v35Var6.parseFrom(bArr7);
                    }
                    rtVar.f409265s = v35Var6;
                }
                return 0;
            case 15:
                rtVar.f409266t = aVar3.g(iIntValue);
                return 0;
            case 16:
                rtVar.f409267u = aVar3.d(iIntValue);
                return 0;
            case 17:
                rtVar.f409268v = aVar3.g(iIntValue);
                return 0;
            case 18:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr8 = (byte[]) linkedListJ7.get(i36);
                    wl wlVar3 = new wl();
                    if (bArr8 != null && bArr8.length > 0) {
                        wlVar3.parseFrom(bArr8);
                    }
                    rtVar.f409269w = wlVar3;
                }
                return 0;
            case 19:
                rtVar.f409270x = aVar3.c(iIntValue);
                return 0;
            case 20:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i37 = 0; i37 < size8; i37++) {
                    byte[] bArr9 = (byte[]) linkedListJ8.get(i37);
                    f85 f85Var3 = new f85();
                    if (bArr9 != null && bArr9.length > 0) {
                        f85Var3.parseFrom(bArr9);
                    }
                    rtVar.f409271y = f85Var3;
                }
                return 0;
            case 21:
                rtVar.f409272z = aVar3.c(iIntValue);
                return 0;
            case 22:
                rtVar.A = aVar3.c(iIntValue);
                return 0;
            case 23:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i38 = 0; i38 < size9; i38++) {
                    byte[] bArr10 = (byte[]) linkedListJ9.get(i38);
                    sj3 sj3Var3 = new sj3();
                    if (bArr10 != null && bArr10.length > 0) {
                        sj3Var3.parseFrom(bArr10);
                    }
                    rtVar.B = sj3Var3;
                }
                return 0;
            case 24:
                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i39 = 0; i39 < size10; i39++) {
                    byte[] bArr11 = (byte[]) linkedListJ10.get(i39);
                    g85 g85Var3 = new g85();
                    if (bArr11 != null && bArr11.length > 0) {
                        g85Var3.parseFrom(bArr11);
                    }
                    rtVar.C = g85Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
