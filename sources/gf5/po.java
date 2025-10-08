package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class po extends com.tencent.mm.protobuf.f {
    public s2 A;
    public com.tencent.mm.protobuf.g B;

    /* renamed from: d, reason: collision with root package name */
    public int f243405d;

    /* renamed from: e, reason: collision with root package name */
    public int f243406e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f243407f;

    /* renamed from: h, reason: collision with root package name */
    public String f243409h;

    /* renamed from: i, reason: collision with root package name */
    public int f243410i;

    /* renamed from: m, reason: collision with root package name */
    public int f243411m;

    /* renamed from: n, reason: collision with root package name */
    public int f243412n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f243413o;

    /* renamed from: p, reason: collision with root package name */
    public String f243414p;

    /* renamed from: q, reason: collision with root package name */
    public String f243415q;

    /* renamed from: r, reason: collision with root package name */
    public int f243416r;

    /* renamed from: s, reason: collision with root package name */
    public int f243417s;

    /* renamed from: t, reason: collision with root package name */
    public String f243418t;

    /* renamed from: u, reason: collision with root package name */
    public String f243419u;

    /* renamed from: v, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f243420v;

    /* renamed from: w, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f243421w;

    /* renamed from: x, reason: collision with root package name */
    public String f243422x;

    /* renamed from: y, reason: collision with root package name */
    public int f243423y;

    /* renamed from: z, reason: collision with root package name */
    public int f243424z;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f243408g = new LinkedList();
    public final boolean[] C = new boolean[24];

    static {
        new po();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public po parseFrom(byte[] bArr) {
        return (po) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof po)) {
            return false;
        }
        po poVar = (po) fVar;
        return oy0.f.a(Integer.valueOf(this.f243405d), Integer.valueOf(poVar.f243405d)) && oy0.f.a(Integer.valueOf(this.f243406e), Integer.valueOf(poVar.f243406e)) && oy0.f.a(this.f243407f, poVar.f243407f) && oy0.f.a(this.f243408g, poVar.f243408g) && oy0.f.a(this.f243409h, poVar.f243409h) && oy0.f.a(Integer.valueOf(this.f243410i), Integer.valueOf(poVar.f243410i)) && oy0.f.a(Integer.valueOf(this.f243411m), Integer.valueOf(poVar.f243411m)) && oy0.f.a(Integer.valueOf(this.f243412n), Integer.valueOf(poVar.f243412n)) && oy0.f.a(Boolean.valueOf(this.f243413o), Boolean.valueOf(poVar.f243413o)) && oy0.f.a(this.f243414p, poVar.f243414p) && oy0.f.a(this.f243415q, poVar.f243415q) && oy0.f.a(Integer.valueOf(this.f243416r), Integer.valueOf(poVar.f243416r)) && oy0.f.a(Integer.valueOf(this.f243417s), Integer.valueOf(poVar.f243417s)) && oy0.f.a(this.f243418t, poVar.f243418t) && oy0.f.a(this.f243419u, poVar.f243419u) && oy0.f.a(this.f243420v, poVar.f243420v) && oy0.f.a(this.f243421w, poVar.f243421w) && oy0.f.a(this.f243422x, poVar.f243422x) && oy0.f.a(Integer.valueOf(this.f243423y), Integer.valueOf(poVar.f243423y)) && oy0.f.a(Integer.valueOf(this.f243424z), Integer.valueOf(poVar.f243424z)) && oy0.f.a(this.A, poVar.A) && oy0.f.a(this.B, poVar.B);
    }

    public String getTipsUuid() {
        return this.C[19] ? this.f243422x : "";
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new po();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.C;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f243405d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f243406e);
            }
            com.tencent.mm.protobuf.g gVar = this.f243407f;
            if (gVar != null && zArr[3]) {
                aVar.b(3, gVar);
            }
            aVar.g(4, 8, this.f243408g);
            String str = this.f243409h;
            if (str != null && zArr[5]) {
                aVar.j(5, str);
            }
            if (zArr[6]) {
                aVar.e(6, this.f243410i);
            }
            if (zArr[7]) {
                aVar.e(7, this.f243411m);
            }
            if (zArr[8]) {
                aVar.e(8, this.f243412n);
            }
            if (zArr[9]) {
                aVar.a(9, this.f243413o);
            }
            String str2 = this.f243414p;
            if (str2 != null && zArr[10]) {
                aVar.j(10, str2);
            }
            String str3 = this.f243415q;
            if (str3 != null && zArr[11]) {
                aVar.j(11, str3);
            }
            if (zArr[12]) {
                aVar.e(12, this.f243416r);
            }
            if (zArr[13]) {
                aVar.e(13, this.f243417s);
            }
            String str4 = this.f243418t;
            if (str4 != null && zArr[14]) {
                aVar.j(14, str4);
            }
            String str5 = this.f243419u;
            if (str5 != null && zArr[15]) {
                aVar.j(15, str5);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f243420v;
            if (gVar2 != null && zArr[16]) {
                aVar.b(16, gVar2);
            }
            com.tencent.mm.protobuf.g gVar3 = this.f243421w;
            if (gVar3 != null && zArr[18]) {
                aVar.b(18, gVar3);
            }
            String str6 = this.f243422x;
            if (str6 != null && zArr[19]) {
                aVar.j(19, str6);
            }
            if (zArr[20]) {
                aVar.e(20, this.f243423y);
            }
            if (zArr[21]) {
                aVar.e(21, this.f243424z);
            }
            s2 s2Var = this.A;
            if (s2Var != null && zArr[22]) {
                aVar.i(22, s2Var.computeSize());
                this.A.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar4 = this.B;
            if (gVar4 != null && zArr[23]) {
                aVar.b(23, gVar4);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? gl5.a.e(1, this.f243405d) + 0 : 0;
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f243406e);
            }
            com.tencent.mm.protobuf.g gVar5 = this.f243407f;
            if (gVar5 != null && zArr[3]) {
                iE += gl5.a.b(3, gVar5);
            }
            int iG = iE + gl5.a.g(4, 8, this.f243408g);
            String str7 = this.f243409h;
            if (str7 != null && zArr[5]) {
                iG += gl5.a.j(5, str7);
            }
            if (zArr[6]) {
                iG += gl5.a.e(6, this.f243410i);
            }
            if (zArr[7]) {
                iG += gl5.a.e(7, this.f243411m);
            }
            if (zArr[8]) {
                iG += gl5.a.e(8, this.f243412n);
            }
            if (zArr[9]) {
                iG += gl5.a.a(9, this.f243413o);
            }
            String str8 = this.f243414p;
            if (str8 != null && zArr[10]) {
                iG += gl5.a.j(10, str8);
            }
            String str9 = this.f243415q;
            if (str9 != null && zArr[11]) {
                iG += gl5.a.j(11, str9);
            }
            if (zArr[12]) {
                iG += gl5.a.e(12, this.f243416r);
            }
            if (zArr[13]) {
                iG += gl5.a.e(13, this.f243417s);
            }
            String str10 = this.f243418t;
            if (str10 != null && zArr[14]) {
                iG += gl5.a.j(14, str10);
            }
            String str11 = this.f243419u;
            if (str11 != null && zArr[15]) {
                iG += gl5.a.j(15, str11);
            }
            com.tencent.mm.protobuf.g gVar6 = this.f243420v;
            if (gVar6 != null && zArr[16]) {
                iG += gl5.a.b(16, gVar6);
            }
            com.tencent.mm.protobuf.g gVar7 = this.f243421w;
            if (gVar7 != null && zArr[18]) {
                iG += gl5.a.b(18, gVar7);
            }
            String str12 = this.f243422x;
            if (str12 != null && zArr[19]) {
                iG += gl5.a.j(19, str12);
            }
            if (zArr[20]) {
                iG += gl5.a.e(20, this.f243423y);
            }
            if (zArr[21]) {
                iG += gl5.a.e(21, this.f243424z);
            }
            s2 s2Var2 = this.A;
            if (s2Var2 != null && zArr[22]) {
                iG += gl5.a.i(22, s2Var2.computeSize());
            }
            com.tencent.mm.protobuf.g gVar8 = this.B;
            return (gVar8 == null || !zArr[23]) ? iG : iG + gl5.a.b(23, gVar8);
        }
        if (i16 == 2) {
            this.f243408g.clear();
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
                this.f243405d = aVar3.g(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f243406e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f243407f = aVar3.d(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    pr prVar = new pr();
                    if (bArr != null && bArr.length > 0) {
                        prVar.parseFrom(bArr);
                    }
                    this.f243408g.add(prVar);
                }
                zArr[4] = true;
                return 0;
            case 5:
                this.f243409h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f243410i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f243411m = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f243412n = aVar3.g(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f243413o = aVar3.c(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f243414p = aVar3.k(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f243415q = aVar3.k(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f243416r = aVar3.g(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f243417s = aVar3.g(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f243418t = aVar3.k(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                this.f243419u = aVar3.k(iIntValue);
                zArr[15] = true;
                return 0;
            case 16:
                this.f243420v = aVar3.d(iIntValue);
                zArr[16] = true;
                return 0;
            case 17:
            default:
                return -1;
            case 18:
                this.f243421w = aVar3.d(iIntValue);
                zArr[18] = true;
                return 0;
            case 19:
                this.f243422x = aVar3.k(iIntValue);
                zArr[19] = true;
                return 0;
            case 20:
                this.f243423y = aVar3.g(iIntValue);
                zArr[20] = true;
                return 0;
            case 21:
                this.f243424z = aVar3.g(iIntValue);
                zArr[21] = true;
                return 0;
            case 22:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    s2 s2Var3 = new s2();
                    if (bArr2 != null && bArr2.length > 0) {
                        s2Var3.parseFrom(bArr2);
                    }
                    this.A = s2Var3;
                }
                zArr[22] = true;
                return 0;
            case 23:
                this.B = aVar3.d(iIntValue);
                zArr[23] = true;
                return 0;
        }
    }
}
