package gf5;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class n3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f242616d;

    /* renamed from: e, reason: collision with root package name */
    public long f242617e;

    /* renamed from: f, reason: collision with root package name */
    public String f242618f;

    /* renamed from: g, reason: collision with root package name */
    public long f242619g;

    /* renamed from: h, reason: collision with root package name */
    public String f242620h;

    /* renamed from: i, reason: collision with root package name */
    public long f242621i;

    /* renamed from: m, reason: collision with root package name */
    public l7 f242622m;

    /* renamed from: n, reason: collision with root package name */
    public l7 f242623n;

    /* renamed from: o, reason: collision with root package name */
    public long f242624o;

    /* renamed from: p, reason: collision with root package name */
    public j70 f242625p;

    /* renamed from: q, reason: collision with root package name */
    public String f242626q;

    /* renamed from: r, reason: collision with root package name */
    public long f242627r;

    /* renamed from: s, reason: collision with root package name */
    public int f242628s;

    /* renamed from: t, reason: collision with root package name */
    public String f242629t;

    /* renamed from: u, reason: collision with root package name */
    public int f242630u;

    /* renamed from: v, reason: collision with root package name */
    public int f242631v;

    /* renamed from: w, reason: collision with root package name */
    public int f242632w;

    /* renamed from: x, reason: collision with root package name */
    public int f242633x;

    /* renamed from: y, reason: collision with root package name */
    public int f242634y;

    /* renamed from: z, reason: collision with root package name */
    public final boolean[] f242635z = new boolean[20];

    static {
        new n3();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public n3 parseFrom(byte[] bArr) {
        return (n3) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof n3)) {
            return false;
        }
        n3 n3Var = (n3) fVar;
        return oy0.f.a(Long.valueOf(this.f242616d), Long.valueOf(n3Var.f242616d)) && oy0.f.a(Long.valueOf(this.f242617e), Long.valueOf(n3Var.f242617e)) && oy0.f.a(this.f242618f, n3Var.f242618f) && oy0.f.a(Long.valueOf(this.f242619g), Long.valueOf(n3Var.f242619g)) && oy0.f.a(this.f242620h, n3Var.f242620h) && oy0.f.a(Long.valueOf(this.f242621i), Long.valueOf(n3Var.f242621i)) && oy0.f.a(this.f242622m, n3Var.f242622m) && oy0.f.a(this.f242623n, n3Var.f242623n) && oy0.f.a(Long.valueOf(this.f242624o), Long.valueOf(n3Var.f242624o)) && oy0.f.a(this.f242625p, n3Var.f242625p) && oy0.f.a(this.f242626q, n3Var.f242626q) && oy0.f.a(Long.valueOf(this.f242627r), Long.valueOf(n3Var.f242627r)) && oy0.f.a(Integer.valueOf(this.f242628s), Integer.valueOf(n3Var.f242628s)) && oy0.f.a(this.f242629t, n3Var.f242629t) && oy0.f.a(Integer.valueOf(this.f242630u), Integer.valueOf(n3Var.f242630u)) && oy0.f.a(Integer.valueOf(this.f242631v), Integer.valueOf(n3Var.f242631v)) && oy0.f.a(Integer.valueOf(this.f242632w), Integer.valueOf(n3Var.f242632w)) && oy0.f.a(Integer.valueOf(this.f242633x), Integer.valueOf(n3Var.f242633x)) && oy0.f.a(Integer.valueOf(this.f242634y), Integer.valueOf(n3Var.f242634y));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new n3();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f242635z;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f242616d);
            }
            if (zArr[12]) {
                aVar.h(12, this.f242617e);
            }
            String str = this.f242618f;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            if (zArr[3]) {
                aVar.h(3, this.f242619g);
            }
            String str2 = this.f242620h;
            if (str2 != null && zArr[4]) {
                aVar.j(4, str2);
            }
            if (zArr[5]) {
                aVar.h(5, this.f242621i);
            }
            l7 l7Var = this.f242622m;
            if (l7Var != null && zArr[6]) {
                aVar.i(6, l7Var.computeSize());
                this.f242622m.writeFields(aVar);
            }
            l7 l7Var2 = this.f242623n;
            if (l7Var2 != null && zArr[7]) {
                aVar.i(7, l7Var2.computeSize());
                this.f242623n.writeFields(aVar);
            }
            if (zArr[8]) {
                aVar.h(8, this.f242624o);
            }
            j70 j70Var = this.f242625p;
            if (j70Var != null && zArr[9]) {
                aVar.i(9, j70Var.computeSize());
                this.f242625p.writeFields(aVar);
            }
            String str3 = this.f242626q;
            if (str3 != null && zArr[10]) {
                aVar.j(10, str3);
            }
            if (zArr[11]) {
                aVar.h(11, this.f242627r);
            }
            if (zArr[13]) {
                aVar.e(13, this.f242628s);
            }
            String str4 = this.f242629t;
            if (str4 != null && zArr[14]) {
                aVar.j(14, str4);
            }
            if (zArr[15]) {
                aVar.e(15, this.f242630u);
            }
            if (zArr[16]) {
                aVar.e(16, this.f242631v);
            }
            if (zArr[17]) {
                aVar.e(17, this.f242632w);
            }
            if (zArr[18]) {
                aVar.e(18, this.f242633x);
            }
            if (zArr[19]) {
                aVar.e(19, this.f242634y);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? gl5.a.h(1, this.f242616d) + 0 : 0;
            if (zArr[12]) {
                iH += gl5.a.h(12, this.f242617e);
            }
            String str5 = this.f242618f;
            if (str5 != null && zArr[2]) {
                iH += gl5.a.j(2, str5);
            }
            if (zArr[3]) {
                iH += gl5.a.h(3, this.f242619g);
            }
            String str6 = this.f242620h;
            if (str6 != null && zArr[4]) {
                iH += gl5.a.j(4, str6);
            }
            if (zArr[5]) {
                iH += gl5.a.h(5, this.f242621i);
            }
            l7 l7Var3 = this.f242622m;
            if (l7Var3 != null && zArr[6]) {
                iH += gl5.a.i(6, l7Var3.computeSize());
            }
            l7 l7Var4 = this.f242623n;
            if (l7Var4 != null && zArr[7]) {
                iH += gl5.a.i(7, l7Var4.computeSize());
            }
            if (zArr[8]) {
                iH += gl5.a.h(8, this.f242624o);
            }
            j70 j70Var2 = this.f242625p;
            if (j70Var2 != null && zArr[9]) {
                iH += gl5.a.i(9, j70Var2.computeSize());
            }
            String str7 = this.f242626q;
            if (str7 != null && zArr[10]) {
                iH += gl5.a.j(10, str7);
            }
            if (zArr[11]) {
                iH += gl5.a.h(11, this.f242627r);
            }
            if (zArr[13]) {
                iH += gl5.a.e(13, this.f242628s);
            }
            String str8 = this.f242629t;
            if (str8 != null && zArr[14]) {
                iH += gl5.a.j(14, str8);
            }
            if (zArr[15]) {
                iH += gl5.a.e(15, this.f242630u);
            }
            if (zArr[16]) {
                iH += gl5.a.e(16, this.f242631v);
            }
            if (zArr[17]) {
                iH += gl5.a.e(17, this.f242632w);
            }
            if (zArr[18]) {
                iH += gl5.a.e(18, this.f242633x);
            }
            return zArr[19] ? iH + gl5.a.e(19, this.f242634y) : iH;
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                this.f242616d = aVar3.i(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f242618f = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f242619g = aVar3.i(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f242620h = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f242621i = aVar3.i(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    l7 l7Var5 = new l7();
                    if (bArr != null && bArr.length > 0) {
                        l7Var5.parseFrom(bArr);
                    }
                    this.f242622m = l7Var5;
                }
                zArr[6] = true;
                return 0;
            case 7:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    l7 l7Var6 = new l7();
                    if (bArr2 != null && bArr2.length > 0) {
                        l7Var6.parseFrom(bArr2);
                    }
                    this.f242623n = l7Var6;
                }
                zArr[7] = true;
                return 0;
            case 8:
                this.f242624o = aVar3.i(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    j70 j70Var3 = new j70();
                    if (bArr3 != null && bArr3.length > 0) {
                        j70Var3.parseFrom(bArr3);
                    }
                    this.f242625p = j70Var3;
                }
                zArr[9] = true;
                return 0;
            case 10:
                this.f242626q = aVar3.k(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f242627r = aVar3.i(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f242617e = aVar3.i(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f242628s = aVar3.g(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f242629t = aVar3.k(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                this.f242630u = aVar3.g(iIntValue);
                zArr[15] = true;
                return 0;
            case 16:
                this.f242631v = aVar3.g(iIntValue);
                zArr[16] = true;
                return 0;
            case 17:
                this.f242632w = aVar3.g(iIntValue);
                zArr[17] = true;
                return 0;
            case 18:
                this.f242633x = aVar3.g(iIntValue);
                zArr[18] = true;
                return 0;
            case 19:
                this.f242634y = aVar3.g(iIntValue);
                zArr[19] = true;
                return 0;
            default:
                return -1;
        }
    }
}
