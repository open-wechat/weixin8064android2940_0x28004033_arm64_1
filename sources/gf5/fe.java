package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class fe extends com.tencent.mm.protobuf.f {
    public sa A;

    /* renamed from: d, reason: collision with root package name */
    public String f239955d;

    /* renamed from: e, reason: collision with root package name */
    public String f239956e;

    /* renamed from: f, reason: collision with root package name */
    public long f239957f;

    /* renamed from: g, reason: collision with root package name */
    public int f239958g;

    /* renamed from: h, reason: collision with root package name */
    public int f239959h;

    /* renamed from: i, reason: collision with root package name */
    public String f239960i;

    /* renamed from: m, reason: collision with root package name */
    public long f239961m;

    /* renamed from: n, reason: collision with root package name */
    public int f239962n;

    /* renamed from: o, reason: collision with root package name */
    public j9 f239963o;

    /* renamed from: p, reason: collision with root package name */
    public int f239964p;

    /* renamed from: q, reason: collision with root package name */
    public int f239965q;

    /* renamed from: r, reason: collision with root package name */
    public String f239966r;

    /* renamed from: s, reason: collision with root package name */
    public int f239967s;

    /* renamed from: t, reason: collision with root package name */
    public int f239968t;

    /* renamed from: u, reason: collision with root package name */
    public int f239969u;

    /* renamed from: v, reason: collision with root package name */
    public int f239970v;

    /* renamed from: w, reason: collision with root package name */
    public int f239971w;

    /* renamed from: x, reason: collision with root package name */
    public sn f239972x;

    /* renamed from: z, reason: collision with root package name */
    public ob f239974z;

    /* renamed from: y, reason: collision with root package name */
    public final LinkedList f239973y = new LinkedList();
    public final boolean[] B = new boolean[23];

    static {
        new fe();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public fe parseFrom(byte[] bArr) {
        return (fe) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fe)) {
            return false;
        }
        fe feVar = (fe) fVar;
        return oy0.f.a(this.f239955d, feVar.f239955d) && oy0.f.a(this.f239956e, feVar.f239956e) && oy0.f.a(Long.valueOf(this.f239957f), Long.valueOf(feVar.f239957f)) && oy0.f.a(Integer.valueOf(this.f239958g), Integer.valueOf(feVar.f239958g)) && oy0.f.a(Integer.valueOf(this.f239959h), Integer.valueOf(feVar.f239959h)) && oy0.f.a(this.f239960i, feVar.f239960i) && oy0.f.a(Long.valueOf(this.f239961m), Long.valueOf(feVar.f239961m)) && oy0.f.a(Integer.valueOf(this.f239962n), Integer.valueOf(feVar.f239962n)) && oy0.f.a(this.f239963o, feVar.f239963o) && oy0.f.a(Integer.valueOf(this.f239964p), Integer.valueOf(feVar.f239964p)) && oy0.f.a(Integer.valueOf(this.f239965q), Integer.valueOf(feVar.f239965q)) && oy0.f.a(this.f239966r, feVar.f239966r) && oy0.f.a(Integer.valueOf(this.f239967s), Integer.valueOf(feVar.f239967s)) && oy0.f.a(Integer.valueOf(this.f239968t), Integer.valueOf(feVar.f239968t)) && oy0.f.a(Integer.valueOf(this.f239969u), Integer.valueOf(feVar.f239969u)) && oy0.f.a(Integer.valueOf(this.f239970v), Integer.valueOf(feVar.f239970v)) && oy0.f.a(Integer.valueOf(this.f239971w), Integer.valueOf(feVar.f239971w)) && oy0.f.a(this.f239972x, feVar.f239972x) && oy0.f.a(this.f239973y, feVar.f239973y) && oy0.f.a(this.f239974z, feVar.f239974z) && oy0.f.a(this.A, feVar.A);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new fe();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int i17 = 0;
        boolean[] zArr = this.B;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f239955d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f239956e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            if (zArr[3]) {
                aVar.h(3, this.f239957f);
            }
            if (zArr[4]) {
                aVar.e(4, this.f239958g);
            }
            if (zArr[5]) {
                aVar.e(5, this.f239959h);
            }
            String str3 = this.f239960i;
            if (str3 != null && zArr[6]) {
                aVar.j(6, str3);
            }
            if (zArr[7]) {
                aVar.h(7, this.f239961m);
            }
            if (zArr[8]) {
                aVar.e(8, this.f239962n);
            }
            j9 j9Var = this.f239963o;
            if (j9Var != null && zArr[9]) {
                aVar.i(9, j9Var.computeSize());
                this.f239963o.writeFields(aVar);
            }
            if (zArr[10]) {
                aVar.e(10, this.f239964p);
            }
            if (zArr[11]) {
                aVar.e(11, this.f239965q);
            }
            String str4 = this.f239966r;
            if (str4 != null && zArr[12]) {
                aVar.j(12, str4);
            }
            if (zArr[13]) {
                aVar.e(13, this.f239967s);
            }
            if (zArr[14]) {
                aVar.e(14, this.f239968t);
            }
            if (zArr[15]) {
                aVar.e(15, this.f239969u);
            }
            if (zArr[16]) {
                aVar.e(16, this.f239970v);
            }
            if (zArr[17]) {
                aVar.e(17, this.f239971w);
            }
            sn snVar = this.f239972x;
            if (snVar != null && zArr[18]) {
                aVar.i(18, snVar.computeSize());
                this.f239972x.writeFields(aVar);
            }
            aVar.g(20, 8, this.f239973y);
            ob obVar = this.f239974z;
            if (obVar != null && zArr[21]) {
                aVar.i(21, obVar.computeSize());
                this.f239974z.writeFields(aVar);
            }
            sa saVar = this.A;
            if (saVar != null && zArr[22]) {
                aVar.i(22, saVar.computeSize());
                this.A.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f239955d;
            if (str5 != null && zArr[1]) {
                i17 = gl5.a.j(1, str5) + 0;
            }
            String str6 = this.f239956e;
            if (str6 != null && zArr[2]) {
                i17 += gl5.a.j(2, str6);
            }
            if (zArr[3]) {
                i17 += gl5.a.h(3, this.f239957f);
            }
            if (zArr[4]) {
                i17 += gl5.a.e(4, this.f239958g);
            }
            if (zArr[5]) {
                i17 += gl5.a.e(5, this.f239959h);
            }
            String str7 = this.f239960i;
            if (str7 != null && zArr[6]) {
                i17 += gl5.a.j(6, str7);
            }
            if (zArr[7]) {
                i17 += gl5.a.h(7, this.f239961m);
            }
            if (zArr[8]) {
                i17 += gl5.a.e(8, this.f239962n);
            }
            j9 j9Var2 = this.f239963o;
            if (j9Var2 != null && zArr[9]) {
                i17 += gl5.a.i(9, j9Var2.computeSize());
            }
            if (zArr[10]) {
                i17 += gl5.a.e(10, this.f239964p);
            }
            if (zArr[11]) {
                i17 += gl5.a.e(11, this.f239965q);
            }
            String str8 = this.f239966r;
            if (str8 != null && zArr[12]) {
                i17 += gl5.a.j(12, str8);
            }
            if (zArr[13]) {
                i17 += gl5.a.e(13, this.f239967s);
            }
            if (zArr[14]) {
                i17 += gl5.a.e(14, this.f239968t);
            }
            if (zArr[15]) {
                i17 += gl5.a.e(15, this.f239969u);
            }
            if (zArr[16]) {
                i17 += gl5.a.e(16, this.f239970v);
            }
            if (zArr[17]) {
                i17 += gl5.a.e(17, this.f239971w);
            }
            sn snVar2 = this.f239972x;
            if (snVar2 != null && zArr[18]) {
                i17 += gl5.a.i(18, snVar2.computeSize());
            }
            int iG = i17 + gl5.a.g(20, 8, this.f239973y);
            ob obVar2 = this.f239974z;
            if (obVar2 != null && zArr[21]) {
                iG += gl5.a.i(21, obVar2.computeSize());
            }
            sa saVar2 = this.A;
            return (saVar2 == null || !zArr[22]) ? iG : iG + gl5.a.i(22, saVar2.computeSize());
        }
        if (i16 == 2) {
            this.f239973y.clear();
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
                this.f239955d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f239956e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f239957f = aVar3.i(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f239958g = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f239959h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f239960i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f239961m = aVar3.i(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f239962n = aVar3.g(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    j9 j9Var3 = new j9();
                    if (bArr != null && bArr.length > 0) {
                        j9Var3.parseFrom(bArr);
                    }
                    this.f239963o = j9Var3;
                }
                zArr[9] = true;
                return 0;
            case 10:
                this.f239964p = aVar3.g(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f239965q = aVar3.g(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f239966r = aVar3.k(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f239967s = aVar3.g(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f239968t = aVar3.g(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                this.f239969u = aVar3.g(iIntValue);
                zArr[15] = true;
                return 0;
            case 16:
                this.f239970v = aVar3.g(iIntValue);
                zArr[16] = true;
                return 0;
            case 17:
                this.f239971w = aVar3.g(iIntValue);
                zArr[17] = true;
                return 0;
            case 18:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    sn snVar3 = new sn();
                    if (bArr2 != null && bArr2.length > 0) {
                        snVar3.parseFrom(bArr2);
                    }
                    this.f239972x = snVar3;
                }
                zArr[18] = true;
                return 0;
            case 19:
            default:
                return -1;
            case 20:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    pb pbVar = new pb();
                    if (bArr3 != null && bArr3.length > 0) {
                        pbVar.parseFrom(bArr3);
                    }
                    this.f239973y.add(pbVar);
                }
                zArr[20] = true;
                return 0;
            case 21:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    ob obVar3 = new ob();
                    if (bArr4 != null && bArr4.length > 0) {
                        obVar3.parseFrom(bArr4);
                    }
                    this.f239974z = obVar3;
                }
                zArr[21] = true;
                return 0;
            case 22:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    sa saVar3 = new sa();
                    if (bArr5 != null && bArr5.length > 0) {
                        saVar3.parseFrom(bArr5);
                    }
                    this.A = saVar3;
                }
                zArr[22] = true;
                return 0;
        }
    }
}
