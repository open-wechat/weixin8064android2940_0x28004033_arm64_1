package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class br5 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f395876d;

    /* renamed from: e, reason: collision with root package name */
    public int f395877e;

    /* renamed from: f, reason: collision with root package name */
    public float f395878f;

    /* renamed from: g, reason: collision with root package name */
    public nh5 f395879g;

    /* renamed from: h, reason: collision with root package name */
    public nh5 f395880h;

    /* renamed from: i, reason: collision with root package name */
    public nh5 f395881i;

    /* renamed from: m, reason: collision with root package name */
    public nh5 f395882m;

    /* renamed from: n, reason: collision with root package name */
    public nh5 f395883n;

    /* renamed from: o, reason: collision with root package name */
    public nh5 f395884o;

    /* renamed from: p, reason: collision with root package name */
    public nh5 f395885p;

    /* renamed from: q, reason: collision with root package name */
    public nh5 f395886q;

    /* renamed from: r, reason: collision with root package name */
    public int f395887r;

    /* renamed from: s, reason: collision with root package name */
    public int f395888s;

    /* renamed from: t, reason: collision with root package name */
    public String f395889t;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof br5)) {
            return false;
        }
        br5 br5Var = (br5) fVar;
        return oy0.f.a(this.BaseResponse, br5Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f395876d), Integer.valueOf(br5Var.f395876d)) && oy0.f.a(Integer.valueOf(this.f395877e), Integer.valueOf(br5Var.f395877e)) && oy0.f.a(Float.valueOf(this.f395878f), Float.valueOf(br5Var.f395878f)) && oy0.f.a(this.f395879g, br5Var.f395879g) && oy0.f.a(this.f395880h, br5Var.f395880h) && oy0.f.a(this.f395881i, br5Var.f395881i) && oy0.f.a(this.f395882m, br5Var.f395882m) && oy0.f.a(this.f395883n, br5Var.f395883n) && oy0.f.a(this.f395884o, br5Var.f395884o) && oy0.f.a(this.f395885p, br5Var.f395885p) && oy0.f.a(this.f395886q, br5Var.f395886q) && oy0.f.a(Integer.valueOf(this.f395887r), Integer.valueOf(br5Var.f395887r)) && oy0.f.a(Integer.valueOf(this.f395888s), Integer.valueOf(br5Var.f395888s)) && oy0.f.a(this.f395889t, br5Var.f395889t);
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
            aVar.e(2, this.f395876d);
            aVar.e(3, this.f395877e);
            aVar.d(4, this.f395878f);
            nh5 nh5Var = this.f395879g;
            if (nh5Var != null) {
                aVar.i(5, nh5Var.computeSize());
                this.f395879g.writeFields(aVar);
            }
            nh5 nh5Var2 = this.f395880h;
            if (nh5Var2 != null) {
                aVar.i(6, nh5Var2.computeSize());
                this.f395880h.writeFields(aVar);
            }
            nh5 nh5Var3 = this.f395881i;
            if (nh5Var3 != null) {
                aVar.i(7, nh5Var3.computeSize());
                this.f395881i.writeFields(aVar);
            }
            nh5 nh5Var4 = this.f395882m;
            if (nh5Var4 != null) {
                aVar.i(8, nh5Var4.computeSize());
                this.f395882m.writeFields(aVar);
            }
            nh5 nh5Var5 = this.f395883n;
            if (nh5Var5 != null) {
                aVar.i(9, nh5Var5.computeSize());
                this.f395883n.writeFields(aVar);
            }
            nh5 nh5Var6 = this.f395884o;
            if (nh5Var6 != null) {
                aVar.i(10, nh5Var6.computeSize());
                this.f395884o.writeFields(aVar);
            }
            nh5 nh5Var7 = this.f395885p;
            if (nh5Var7 != null) {
                aVar.i(11, nh5Var7.computeSize());
                this.f395885p.writeFields(aVar);
            }
            nh5 nh5Var8 = this.f395886q;
            if (nh5Var8 != null) {
                aVar.i(12, nh5Var8.computeSize());
                this.f395886q.writeFields(aVar);
            }
            aVar.e(13, this.f395887r);
            aVar.e(14, this.f395888s);
            String str = this.f395889t;
            if (str != null) {
                aVar.j(15, str);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0) + gl5.a.e(2, this.f395876d) + gl5.a.e(3, this.f395877e) + gl5.a.d(4, this.f395878f);
            nh5 nh5Var9 = this.f395879g;
            if (nh5Var9 != null) {
                i17 += gl5.a.i(5, nh5Var9.computeSize());
            }
            nh5 nh5Var10 = this.f395880h;
            if (nh5Var10 != null) {
                i17 += gl5.a.i(6, nh5Var10.computeSize());
            }
            nh5 nh5Var11 = this.f395881i;
            if (nh5Var11 != null) {
                i17 += gl5.a.i(7, nh5Var11.computeSize());
            }
            nh5 nh5Var12 = this.f395882m;
            if (nh5Var12 != null) {
                i17 += gl5.a.i(8, nh5Var12.computeSize());
            }
            nh5 nh5Var13 = this.f395883n;
            if (nh5Var13 != null) {
                i17 += gl5.a.i(9, nh5Var13.computeSize());
            }
            nh5 nh5Var14 = this.f395884o;
            if (nh5Var14 != null) {
                i17 += gl5.a.i(10, nh5Var14.computeSize());
            }
            nh5 nh5Var15 = this.f395885p;
            if (nh5Var15 != null) {
                i17 += gl5.a.i(11, nh5Var15.computeSize());
            }
            nh5 nh5Var16 = this.f395886q;
            if (nh5Var16 != null) {
                i17 += gl5.a.i(12, nh5Var16.computeSize());
            }
            int iE = i17 + gl5.a.e(13, this.f395887r) + gl5.a.e(14, this.f395888s);
            String str2 = this.f395889t;
            return str2 != null ? iE + gl5.a.j(15, str2) : iE;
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
        br5 br5Var = (br5) objArr[1];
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
                    br5Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                br5Var.f395876d = aVar3.g(iIntValue);
                return 0;
            case 3:
                br5Var.f395877e = aVar3.g(iIntValue);
                return 0;
            case 4:
                br5Var.f395878f = aVar3.f(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    nh5 nh5Var17 = new nh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        nh5Var17.b(bArr2);
                    }
                    br5Var.f395879g = nh5Var17;
                }
                return 0;
            case 6:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    nh5 nh5Var18 = new nh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        nh5Var18.b(bArr3);
                    }
                    br5Var.f395880h = nh5Var18;
                }
                return 0;
            case 7:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    nh5 nh5Var19 = new nh5();
                    if (bArr4 != null && bArr4.length > 0) {
                        nh5Var19.b(bArr4);
                    }
                    br5Var.f395881i = nh5Var19;
                }
                return 0;
            case 8:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    nh5 nh5Var20 = new nh5();
                    if (bArr5 != null && bArr5.length > 0) {
                        nh5Var20.b(bArr5);
                    }
                    br5Var.f395882m = nh5Var20;
                }
                return 0;
            case 9:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i29);
                    nh5 nh5Var21 = new nh5();
                    if (bArr6 != null && bArr6.length > 0) {
                        nh5Var21.b(bArr6);
                    }
                    br5Var.f395883n = nh5Var21;
                }
                return 0;
            case 10:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i36);
                    nh5 nh5Var22 = new nh5();
                    if (bArr7 != null && bArr7.length > 0) {
                        nh5Var22.b(bArr7);
                    }
                    br5Var.f395884o = nh5Var22;
                }
                return 0;
            case 11:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i37 = 0; i37 < size8; i37++) {
                    byte[] bArr8 = (byte[]) linkedListJ8.get(i37);
                    nh5 nh5Var23 = new nh5();
                    if (bArr8 != null && bArr8.length > 0) {
                        nh5Var23.b(bArr8);
                    }
                    br5Var.f395885p = nh5Var23;
                }
                return 0;
            case 12:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i38 = 0; i38 < size9; i38++) {
                    byte[] bArr9 = (byte[]) linkedListJ9.get(i38);
                    nh5 nh5Var24 = new nh5();
                    if (bArr9 != null && bArr9.length > 0) {
                        nh5Var24.b(bArr9);
                    }
                    br5Var.f395886q = nh5Var24;
                }
                return 0;
            case 13:
                br5Var.f395887r = aVar3.g(iIntValue);
                return 0;
            case 14:
                br5Var.f395888s = aVar3.g(iIntValue);
                return 0;
            case 15:
                br5Var.f395889t = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
