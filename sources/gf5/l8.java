package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class l8 extends com.tencent.mm.protobuf.f {
    public int A;

    /* renamed from: d, reason: collision with root package name */
    public int f241903d;

    /* renamed from: e, reason: collision with root package name */
    public ca f241904e;

    /* renamed from: f, reason: collision with root package name */
    public float f241905f;

    /* renamed from: g, reason: collision with root package name */
    public u9 f241906g;

    /* renamed from: i, reason: collision with root package name */
    public int f241908i;

    /* renamed from: m, reason: collision with root package name */
    public long f241909m;

    /* renamed from: n, reason: collision with root package name */
    public String f241910n;

    /* renamed from: o, reason: collision with root package name */
    public String f241911o;

    /* renamed from: p, reason: collision with root package name */
    public int f241912p;

    /* renamed from: q, reason: collision with root package name */
    public mk f241913q;

    /* renamed from: r, reason: collision with root package name */
    public String f241914r;

    /* renamed from: s, reason: collision with root package name */
    public vj f241915s;

    /* renamed from: t, reason: collision with root package name */
    public int f241916t;

    /* renamed from: u, reason: collision with root package name */
    public String f241917u;

    /* renamed from: v, reason: collision with root package name */
    public float f241918v;

    /* renamed from: w, reason: collision with root package name */
    public float f241919w;

    /* renamed from: x, reason: collision with root package name */
    public int f241920x;

    /* renamed from: y, reason: collision with root package name */
    public dl f241921y;

    /* renamed from: z, reason: collision with root package name */
    public dl f241922z;

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f241907h = new LinkedList();
    public final boolean[] B = new boolean[22];

    static {
        new l8();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public l8 parseFrom(byte[] bArr) {
        return (l8) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l8)) {
            return false;
        }
        l8 l8Var = (l8) fVar;
        return oy0.f.a(Integer.valueOf(this.f241903d), Integer.valueOf(l8Var.f241903d)) && oy0.f.a(this.f241904e, l8Var.f241904e) && oy0.f.a(Float.valueOf(this.f241905f), Float.valueOf(l8Var.f241905f)) && oy0.f.a(this.f241906g, l8Var.f241906g) && oy0.f.a(this.f241907h, l8Var.f241907h) && oy0.f.a(Integer.valueOf(this.f241908i), Integer.valueOf(l8Var.f241908i)) && oy0.f.a(Long.valueOf(this.f241909m), Long.valueOf(l8Var.f241909m)) && oy0.f.a(this.f241910n, l8Var.f241910n) && oy0.f.a(this.f241911o, l8Var.f241911o) && oy0.f.a(Integer.valueOf(this.f241912p), Integer.valueOf(l8Var.f241912p)) && oy0.f.a(this.f241913q, l8Var.f241913q) && oy0.f.a(this.f241914r, l8Var.f241914r) && oy0.f.a(this.f241915s, l8Var.f241915s) && oy0.f.a(Integer.valueOf(this.f241916t), Integer.valueOf(l8Var.f241916t)) && oy0.f.a(this.f241917u, l8Var.f241917u) && oy0.f.a(Float.valueOf(this.f241918v), Float.valueOf(l8Var.f241918v)) && oy0.f.a(Float.valueOf(this.f241919w), Float.valueOf(l8Var.f241919w)) && oy0.f.a(Integer.valueOf(this.f241920x), Integer.valueOf(l8Var.f241920x)) && oy0.f.a(this.f241921y, l8Var.f241921y) && oy0.f.a(this.f241922z, l8Var.f241922z) && oy0.f.a(Integer.valueOf(this.A), Integer.valueOf(l8Var.A));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new l8();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.B;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f241903d);
            }
            ca caVar = this.f241904e;
            if (caVar != null && zArr[2]) {
                aVar.i(2, caVar.computeSize());
                this.f241904e.writeFields(aVar);
            }
            if (zArr[3]) {
                aVar.d(3, this.f241905f);
            }
            u9 u9Var = this.f241906g;
            if (u9Var != null && zArr[4]) {
                aVar.i(4, u9Var.computeSize());
                this.f241906g.writeFields(aVar);
            }
            aVar.g(5, 8, this.f241907h);
            if (zArr[6]) {
                aVar.e(6, this.f241908i);
            }
            if (zArr[7]) {
                aVar.h(7, this.f241909m);
            }
            String str = this.f241910n;
            if (str != null && zArr[8]) {
                aVar.j(8, str);
            }
            String str2 = this.f241911o;
            if (str2 != null && zArr[9]) {
                aVar.j(9, str2);
            }
            if (zArr[10]) {
                aVar.e(10, this.f241912p);
            }
            mk mkVar = this.f241913q;
            if (mkVar != null && zArr[11]) {
                aVar.i(11, mkVar.computeSize());
                this.f241913q.writeFields(aVar);
            }
            String str3 = this.f241914r;
            if (str3 != null && zArr[12]) {
                aVar.j(12, str3);
            }
            vj vjVar = this.f241915s;
            if (vjVar != null && zArr[13]) {
                aVar.i(13, vjVar.computeSize());
                this.f241915s.writeFields(aVar);
            }
            if (zArr[14]) {
                aVar.e(14, this.f241916t);
            }
            String str4 = this.f241917u;
            if (str4 != null && zArr[15]) {
                aVar.j(15, str4);
            }
            if (zArr[16]) {
                aVar.d(16, this.f241918v);
            }
            if (zArr[17]) {
                aVar.d(17, this.f241919w);
            }
            if (zArr[18]) {
                aVar.e(18, this.f241920x);
            }
            dl dlVar = this.f241921y;
            if (dlVar != null && zArr[19]) {
                aVar.i(19, dlVar.computeSize());
                this.f241921y.writeFields(aVar);
            }
            dl dlVar2 = this.f241922z;
            if (dlVar2 != null && zArr[20]) {
                aVar.i(20, dlVar2.computeSize());
                this.f241922z.writeFields(aVar);
            }
            if (zArr[21]) {
                aVar.e(21, this.A);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? gl5.a.e(1, this.f241903d) + 0 : 0;
            ca caVar2 = this.f241904e;
            if (caVar2 != null && zArr[2]) {
                iE += gl5.a.i(2, caVar2.computeSize());
            }
            if (zArr[3]) {
                iE += gl5.a.d(3, this.f241905f);
            }
            u9 u9Var2 = this.f241906g;
            if (u9Var2 != null && zArr[4]) {
                iE += gl5.a.i(4, u9Var2.computeSize());
            }
            int iG = iE + gl5.a.g(5, 8, this.f241907h);
            if (zArr[6]) {
                iG += gl5.a.e(6, this.f241908i);
            }
            if (zArr[7]) {
                iG += gl5.a.h(7, this.f241909m);
            }
            String str5 = this.f241910n;
            if (str5 != null && zArr[8]) {
                iG += gl5.a.j(8, str5);
            }
            String str6 = this.f241911o;
            if (str6 != null && zArr[9]) {
                iG += gl5.a.j(9, str6);
            }
            if (zArr[10]) {
                iG += gl5.a.e(10, this.f241912p);
            }
            mk mkVar2 = this.f241913q;
            if (mkVar2 != null && zArr[11]) {
                iG += gl5.a.i(11, mkVar2.computeSize());
            }
            String str7 = this.f241914r;
            if (str7 != null && zArr[12]) {
                iG += gl5.a.j(12, str7);
            }
            vj vjVar2 = this.f241915s;
            if (vjVar2 != null && zArr[13]) {
                iG += gl5.a.i(13, vjVar2.computeSize());
            }
            if (zArr[14]) {
                iG += gl5.a.e(14, this.f241916t);
            }
            String str8 = this.f241917u;
            if (str8 != null && zArr[15]) {
                iG += gl5.a.j(15, str8);
            }
            if (zArr[16]) {
                iG += gl5.a.d(16, this.f241918v);
            }
            if (zArr[17]) {
                iG += gl5.a.d(17, this.f241919w);
            }
            if (zArr[18]) {
                iG += gl5.a.e(18, this.f241920x);
            }
            dl dlVar3 = this.f241921y;
            if (dlVar3 != null && zArr[19]) {
                iG += gl5.a.i(19, dlVar3.computeSize());
            }
            dl dlVar4 = this.f241922z;
            if (dlVar4 != null && zArr[20]) {
                iG += gl5.a.i(20, dlVar4.computeSize());
            }
            return zArr[21] ? iG + gl5.a.e(21, this.A) : iG;
        }
        if (i16 == 2) {
            this.f241907h.clear();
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
                this.f241903d = aVar3.g(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    ca caVar3 = new ca();
                    if (bArr != null && bArr.length > 0) {
                        caVar3.parseFrom(bArr);
                    }
                    this.f241904e = caVar3;
                }
                zArr[2] = true;
                return 0;
            case 3:
                this.f241905f = aVar3.f(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    u9 u9Var3 = new u9();
                    if (bArr2 != null && bArr2.length > 0) {
                        u9Var3.parseFrom(bArr2);
                    }
                    this.f241906g = u9Var3;
                }
                zArr[4] = true;
                return 0;
            case 5:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    t9 t9Var = new t9();
                    if (bArr3 != null && bArr3.length > 0) {
                        t9Var.parseFrom(bArr3);
                    }
                    this.f241907h.add(t9Var);
                }
                zArr[5] = true;
                return 0;
            case 6:
                this.f241908i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f241909m = aVar3.i(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f241910n = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f241911o = aVar3.k(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f241912p = aVar3.g(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    mk mkVar3 = new mk();
                    if (bArr4 != null && bArr4.length > 0) {
                        mkVar3.parseFrom(bArr4);
                    }
                    this.f241913q = mkVar3;
                }
                zArr[11] = true;
                return 0;
            case 12:
                this.f241914r = aVar3.k(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                    vj vjVar3 = new vj();
                    if (bArr5 != null && bArr5.length > 0) {
                        vjVar3.parseFrom(bArr5);
                    }
                    this.f241915s = vjVar3;
                }
                zArr[13] = true;
                return 0;
            case 14:
                this.f241916t = aVar3.g(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                this.f241917u = aVar3.k(iIntValue);
                zArr[15] = true;
                return 0;
            case 16:
                this.f241918v = aVar3.f(iIntValue);
                zArr[16] = true;
                return 0;
            case 17:
                this.f241919w = aVar3.f(iIntValue);
                zArr[17] = true;
                return 0;
            case 18:
                this.f241920x = aVar3.g(iIntValue);
                zArr[18] = true;
                return 0;
            case 19:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i28);
                    dl dlVar5 = new dl();
                    if (bArr6 != null && bArr6.length > 0) {
                        dlVar5.parseFrom(bArr6);
                    }
                    this.f241921y = dlVar5;
                }
                zArr[19] = true;
                return 0;
            case 20:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i29 = 0; i29 < size7; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i29);
                    dl dlVar6 = new dl();
                    if (bArr7 != null && bArr7.length > 0) {
                        dlVar6.parseFrom(bArr7);
                    }
                    this.f241922z = dlVar6;
                }
                zArr[20] = true;
                return 0;
            case 21:
                this.A = aVar3.g(iIntValue);
                zArr[21] = true;
                return 0;
            default:
                return -1;
        }
    }
}
