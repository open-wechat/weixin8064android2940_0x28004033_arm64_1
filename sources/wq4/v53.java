package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class v53 extends yf5 {

    /* renamed from: d */
    public nh5 f412250d;

    /* renamed from: e */
    public int f412251e;

    /* renamed from: g */
    public of0 f412253g;

    /* renamed from: h */
    public int f412254h;

    /* renamed from: m */
    public int f412256m;

    /* renamed from: o */
    public int f412258o;

    /* renamed from: q */
    public int f412260q;

    /* renamed from: r */
    public int f412261r;

    /* renamed from: s */
    public int f412262s;

    /* renamed from: u */
    public String f412264u;

    /* renamed from: v */
    public nh5 f412265v;

    /* renamed from: x */
    public int f412267x;

    /* renamed from: y */
    public long f412268y;

    /* renamed from: f */
    public final LinkedList f412252f = new LinkedList();

    /* renamed from: i */
    public final LinkedList f412255i = new LinkedList();

    /* renamed from: n */
    public final LinkedList f412257n = new LinkedList();

    /* renamed from: p */
    public final LinkedList f412259p = new LinkedList();

    /* renamed from: t */
    public final LinkedList f412263t = new LinkedList();

    /* renamed from: w */
    public final LinkedList f412266w = new LinkedList();

    static {
        new v53();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public v53 parseFrom(byte[] bArr) {
        return (v53) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof v53)) {
            return false;
        }
        v53 v53Var = (v53) fVar;
        return oy0.f.a(this.BaseResponse, v53Var.BaseResponse) && oy0.f.a(this.f412250d, v53Var.f412250d) && oy0.f.a(Integer.valueOf(this.f412251e), Integer.valueOf(v53Var.f412251e)) && oy0.f.a(this.f412252f, v53Var.f412252f) && oy0.f.a(this.f412253g, v53Var.f412253g) && oy0.f.a(Integer.valueOf(this.f412254h), Integer.valueOf(v53Var.f412254h)) && oy0.f.a(this.f412255i, v53Var.f412255i) && oy0.f.a(Integer.valueOf(this.f412256m), Integer.valueOf(v53Var.f412256m)) && oy0.f.a(this.f412257n, v53Var.f412257n) && oy0.f.a(Integer.valueOf(this.f412258o), Integer.valueOf(v53Var.f412258o)) && oy0.f.a(this.f412259p, v53Var.f412259p) && oy0.f.a(Integer.valueOf(this.f412260q), Integer.valueOf(v53Var.f412260q)) && oy0.f.a(Integer.valueOf(this.f412261r), Integer.valueOf(v53Var.f412261r)) && oy0.f.a(Integer.valueOf(this.f412262s), Integer.valueOf(v53Var.f412262s)) && oy0.f.a(this.f412263t, v53Var.f412263t) && oy0.f.a(this.f412264u, v53Var.f412264u) && oy0.f.a(this.f412265v, v53Var.f412265v) && oy0.f.a(this.f412266w, v53Var.f412266w) && oy0.f.a(Integer.valueOf(this.f412267x), Integer.valueOf(v53Var.f412267x)) && oy0.f.a(Long.valueOf(this.f412268y), Long.valueOf(v53Var.f412268y));
    }

    @Override // wq4.yf5, wq4.mo3
    public kd getBaseResponse() {
        return this.BaseResponse;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new v53();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f412266w;
        LinkedList linkedList2 = this.f412263t;
        LinkedList linkedList3 = this.f412259p;
        LinkedList linkedList4 = this.f412257n;
        LinkedList linkedList5 = this.f412255i;
        LinkedList linkedList6 = this.f412252f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            nh5 nh5Var = this.f412250d;
            if (nh5Var != null) {
                aVar.i(2, nh5Var.computeSize());
                this.f412250d.writeFields(aVar);
            }
            aVar.e(3, this.f412251e);
            aVar.g(4, 8, linkedList6);
            of0 of0Var = this.f412253g;
            if (of0Var != null) {
                aVar.i(5, of0Var.computeSize());
                this.f412253g.writeFields(aVar);
            }
            aVar.e(6, this.f412254h);
            aVar.g(7, 8, linkedList5);
            aVar.e(8, this.f412256m);
            aVar.g(9, 8, linkedList4);
            aVar.e(10, this.f412258o);
            aVar.g(11, 8, linkedList3);
            aVar.e(12, this.f412260q);
            aVar.e(13, this.f412261r);
            aVar.e(14, this.f412262s);
            aVar.g(15, 8, linkedList2);
            String str = this.f412264u;
            if (str != null) {
                aVar.j(16, str);
            }
            nh5 nh5Var2 = this.f412265v;
            if (nh5Var2 != null) {
                aVar.i(17, nh5Var2.computeSize());
                this.f412265v.writeFields(aVar);
            }
            aVar.g(18, 8, linkedList);
            aVar.e(19, this.f412267x);
            aVar.h(20, this.f412268y);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0;
            nh5 nh5Var3 = this.f412250d;
            if (nh5Var3 != null) {
                i17 += gl5.a.i(2, nh5Var3.computeSize());
            }
            int iE = i17 + gl5.a.e(3, this.f412251e) + gl5.a.g(4, 8, linkedList6);
            of0 of0Var2 = this.f412253g;
            if (of0Var2 != null) {
                iE += gl5.a.i(5, of0Var2.computeSize());
            }
            int iE2 = iE + gl5.a.e(6, this.f412254h) + gl5.a.g(7, 8, linkedList5) + gl5.a.e(8, this.f412256m) + gl5.a.g(9, 8, linkedList4) + gl5.a.e(10, this.f412258o) + gl5.a.g(11, 8, linkedList3) + gl5.a.e(12, this.f412260q) + gl5.a.e(13, this.f412261r) + gl5.a.e(14, this.f412262s) + gl5.a.g(15, 8, linkedList2);
            String str2 = this.f412264u;
            if (str2 != null) {
                iE2 += gl5.a.j(16, str2);
            }
            nh5 nh5Var4 = this.f412265v;
            if (nh5Var4 != null) {
                iE2 += gl5.a.i(17, nh5Var4.computeSize());
            }
            return iE2 + gl5.a.g(18, 8, linkedList) + gl5.a.e(19, this.f412267x) + gl5.a.h(20, this.f412268y);
        }
        if (i16 == 2) {
            linkedList6.clear();
            linkedList5.clear();
            linkedList4.clear();
            linkedList3.clear();
            linkedList2.clear();
            linkedList.clear();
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
                    this.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    nh5 nh5Var5 = new nh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        nh5Var5.b(bArr2);
                    }
                    this.f412250d = nh5Var5;
                }
                return 0;
            case 3:
                this.f412251e = aVar3.g(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    gg0 gg0Var = new gg0();
                    if (bArr3 != null && bArr3.length > 0) {
                        gg0Var.parseFrom(bArr3);
                    }
                    linkedList6.add(gg0Var);
                }
                return 0;
            case 5:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    of0 of0Var3 = new of0();
                    if (bArr4 != null && bArr4.length > 0) {
                        of0Var3.parseFrom(bArr4);
                    }
                    this.f412253g = of0Var3;
                }
                return 0;
            case 6:
                this.f412254h = aVar3.g(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    of0 of0Var4 = new of0();
                    if (bArr5 != null && bArr5.length > 0) {
                        of0Var4.parseFrom(bArr5);
                    }
                    linkedList5.add(of0Var4);
                }
                return 0;
            case 8:
                this.f412256m = aVar3.g(iIntValue);
                return 0;
            case 9:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i29);
                    uf0 uf0Var = new uf0();
                    if (bArr6 != null && bArr6.length > 0) {
                        uf0Var.parseFrom(bArr6);
                    }
                    linkedList4.add(uf0Var);
                }
                return 0;
            case 10:
                this.f412258o = aVar3.g(iIntValue);
                return 0;
            case 11:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i36);
                    rf0 rf0Var = new rf0();
                    if (bArr7 != null && bArr7.length > 0) {
                        rf0Var.parseFrom(bArr7);
                    }
                    linkedList3.add(rf0Var);
                }
                return 0;
            case 12:
                this.f412260q = aVar3.g(iIntValue);
                return 0;
            case 13:
                this.f412261r = aVar3.g(iIntValue);
                return 0;
            case 14:
                this.f412262s = aVar3.g(iIntValue);
                return 0;
            case 15:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i37 = 0; i37 < size8; i37++) {
                    byte[] bArr8 = (byte[]) linkedListJ8.get(i37);
                    rf0 rf0Var2 = new rf0();
                    if (bArr8 != null && bArr8.length > 0) {
                        rf0Var2.parseFrom(bArr8);
                    }
                    linkedList2.add(rf0Var2);
                }
                return 0;
            case 16:
                this.f412264u = aVar3.k(iIntValue);
                return 0;
            case 17:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i38 = 0; i38 < size9; i38++) {
                    byte[] bArr9 = (byte[]) linkedListJ9.get(i38);
                    nh5 nh5Var6 = new nh5();
                    if (bArr9 != null && bArr9.length > 0) {
                        nh5Var6.b(bArr9);
                    }
                    this.f412265v = nh5Var6;
                }
                return 0;
            case 18:
                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i39 = 0; i39 < size10; i39++) {
                    byte[] bArr10 = (byte[]) linkedListJ10.get(i39);
                    dg0 dg0Var = new dg0();
                    if (bArr10 != null && bArr10.length > 0) {
                        dg0Var.parseFrom(bArr10);
                    }
                    linkedList.add(dg0Var);
                }
                return 0;
            case 19:
                this.f412267x = aVar3.g(iIntValue);
                return 0;
            case 20:
                this.f412268y = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // wq4.yf5, wq4.mo3
    public mo3 setBaseResponse(kd kdVar) {
        this.BaseResponse = kdVar;
        return this;
    }
}
