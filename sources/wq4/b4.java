package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class b4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f395283d;

    /* renamed from: e */
    public oh5 f395284e;

    /* renamed from: f */
    public oh5 f395285f;

    /* renamed from: g */
    public int f395286g;

    /* renamed from: h */
    public oh5 f395287h;

    /* renamed from: i */
    public int f395288i;

    /* renamed from: m */
    public int f395289m;

    /* renamed from: n */
    public nh5 f395290n;

    /* renamed from: o */
    public int f395291o;

    /* renamed from: p */
    public String f395292p;

    /* renamed from: q */
    public String f395293q;

    /* renamed from: r */
    public long f395294r;

    /* renamed from: s */
    public int f395295s;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof b4)) {
            return false;
        }
        b4 b4Var = (b4) fVar;
        return oy0.f.a(Integer.valueOf(this.f395283d), Integer.valueOf(b4Var.f395283d)) && oy0.f.a(this.f395284e, b4Var.f395284e) && oy0.f.a(this.f395285f, b4Var.f395285f) && oy0.f.a(Integer.valueOf(this.f395286g), Integer.valueOf(b4Var.f395286g)) && oy0.f.a(this.f395287h, b4Var.f395287h) && oy0.f.a(Integer.valueOf(this.f395288i), Integer.valueOf(b4Var.f395288i)) && oy0.f.a(Integer.valueOf(this.f395289m), Integer.valueOf(b4Var.f395289m)) && oy0.f.a(this.f395290n, b4Var.f395290n) && oy0.f.a(Integer.valueOf(this.f395291o), Integer.valueOf(b4Var.f395291o)) && oy0.f.a(this.f395292p, b4Var.f395292p) && oy0.f.a(this.f395293q, b4Var.f395293q) && oy0.f.a(Long.valueOf(this.f395294r), Long.valueOf(b4Var.f395294r)) && oy0.f.a(Integer.valueOf(this.f395295s), Integer.valueOf(b4Var.f395295s));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f395283d);
            oh5 oh5Var = this.f395284e;
            if (oh5Var != null) {
                aVar.i(2, oh5Var.computeSize());
                this.f395284e.writeFields(aVar);
            }
            oh5 oh5Var2 = this.f395285f;
            if (oh5Var2 != null) {
                aVar.i(3, oh5Var2.computeSize());
                this.f395285f.writeFields(aVar);
            }
            aVar.e(4, this.f395286g);
            oh5 oh5Var3 = this.f395287h;
            if (oh5Var3 != null) {
                aVar.i(5, oh5Var3.computeSize());
                this.f395287h.writeFields(aVar);
            }
            aVar.e(6, this.f395288i);
            aVar.e(7, this.f395289m);
            nh5 nh5Var = this.f395290n;
            if (nh5Var != null) {
                aVar.i(8, nh5Var.computeSize());
                this.f395290n.writeFields(aVar);
            }
            aVar.e(9, this.f395291o);
            String str = this.f395292p;
            if (str != null) {
                aVar.j(10, str);
            }
            String str2 = this.f395293q;
            if (str2 != null) {
                aVar.j(11, str2);
            }
            aVar.h(12, this.f395294r);
            aVar.e(13, this.f395295s);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f395283d) + 0;
            oh5 oh5Var4 = this.f395284e;
            if (oh5Var4 != null) {
                iE += gl5.a.i(2, oh5Var4.computeSize());
            }
            oh5 oh5Var5 = this.f395285f;
            if (oh5Var5 != null) {
                iE += gl5.a.i(3, oh5Var5.computeSize());
            }
            int iE2 = iE + gl5.a.e(4, this.f395286g);
            oh5 oh5Var6 = this.f395287h;
            if (oh5Var6 != null) {
                iE2 += gl5.a.i(5, oh5Var6.computeSize());
            }
            int iE3 = iE2 + gl5.a.e(6, this.f395288i) + gl5.a.e(7, this.f395289m);
            nh5 nh5Var2 = this.f395290n;
            if (nh5Var2 != null) {
                iE3 += gl5.a.i(8, nh5Var2.computeSize());
            }
            int iE4 = iE3 + gl5.a.e(9, this.f395291o);
            String str3 = this.f395292p;
            if (str3 != null) {
                iE4 += gl5.a.j(10, str3);
            }
            String str4 = this.f395293q;
            if (str4 != null) {
                iE4 += gl5.a.j(11, str4);
            }
            return iE4 + gl5.a.h(12, this.f395294r) + gl5.a.e(13, this.f395295s);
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
        b4 b4Var = (b4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                b4Var.f395283d = aVar3.g(iIntValue);
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    oh5 oh5Var7 = new oh5();
                    if (bArr != null && bArr.length > 0) {
                        oh5Var7.b(bArr);
                    }
                    b4Var.f395284e = oh5Var7;
                }
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    oh5 oh5Var8 = new oh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        oh5Var8.b(bArr2);
                    }
                    b4Var.f395285f = oh5Var8;
                }
                return 0;
            case 4:
                b4Var.f395286g = aVar3.g(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    oh5 oh5Var9 = new oh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        oh5Var9.b(bArr3);
                    }
                    b4Var.f395287h = oh5Var9;
                }
                return 0;
            case 6:
                b4Var.f395288i = aVar3.g(iIntValue);
                return 0;
            case 7:
                b4Var.f395289m = aVar3.g(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    nh5 nh5Var3 = new nh5();
                    if (bArr4 != null && bArr4.length > 0) {
                        nh5Var3.b(bArr4);
                    }
                    b4Var.f395290n = nh5Var3;
                }
                return 0;
            case 9:
                b4Var.f395291o = aVar3.g(iIntValue);
                return 0;
            case 10:
                b4Var.f395292p = aVar3.k(iIntValue);
                return 0;
            case 11:
                b4Var.f395293q = aVar3.k(iIntValue);
                return 0;
            case 12:
                b4Var.f395294r = aVar3.i(iIntValue);
                return 0;
            case 13:
                b4Var.f395295s = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
