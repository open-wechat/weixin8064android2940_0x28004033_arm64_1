package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class nc extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f242740d;

    /* renamed from: e, reason: collision with root package name */
    public int f242741e;

    /* renamed from: f, reason: collision with root package name */
    public String f242742f;

    /* renamed from: g, reason: collision with root package name */
    public String f242743g;

    /* renamed from: h, reason: collision with root package name */
    public String f242744h;

    /* renamed from: i, reason: collision with root package name */
    public String f242745i;

    /* renamed from: m, reason: collision with root package name */
    public String f242746m;

    /* renamed from: n, reason: collision with root package name */
    public String f242747n;

    /* renamed from: o, reason: collision with root package name */
    public ub f242748o;

    /* renamed from: p, reason: collision with root package name */
    public mc f242749p;

    /* renamed from: q, reason: collision with root package name */
    public int f242750q;

    /* renamed from: r, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f242751r;

    /* renamed from: s, reason: collision with root package name */
    public String f242752s;

    /* renamed from: t, reason: collision with root package name */
    public String f242753t;

    /* renamed from: u, reason: collision with root package name */
    public String f242754u;

    /* renamed from: v, reason: collision with root package name */
    public int f242755v;

    /* renamed from: w, reason: collision with root package name */
    public int f242756w;

    /* renamed from: x, reason: collision with root package name */
    public int f242757x;

    /* renamed from: y, reason: collision with root package name */
    public int f242758y;

    /* renamed from: z, reason: collision with root package name */
    public final boolean[] f242759z = new boolean[20];

    static {
        new nc();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public nc parseFrom(byte[] bArr) {
        return (nc) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof nc)) {
            return false;
        }
        nc ncVar = (nc) fVar;
        return oy0.f.a(Integer.valueOf(this.f242740d), Integer.valueOf(ncVar.f242740d)) && oy0.f.a(Integer.valueOf(this.f242741e), Integer.valueOf(ncVar.f242741e)) && oy0.f.a(this.f242742f, ncVar.f242742f) && oy0.f.a(this.f242743g, ncVar.f242743g) && oy0.f.a(this.f242744h, ncVar.f242744h) && oy0.f.a(this.f242745i, ncVar.f242745i) && oy0.f.a(this.f242746m, ncVar.f242746m) && oy0.f.a(this.f242747n, ncVar.f242747n) && oy0.f.a(this.f242748o, ncVar.f242748o) && oy0.f.a(this.f242749p, ncVar.f242749p) && oy0.f.a(Integer.valueOf(this.f242750q), Integer.valueOf(ncVar.f242750q)) && oy0.f.a(this.f242751r, ncVar.f242751r) && oy0.f.a(this.f242752s, ncVar.f242752s) && oy0.f.a(this.f242753t, ncVar.f242753t) && oy0.f.a(this.f242754u, ncVar.f242754u) && oy0.f.a(Integer.valueOf(this.f242755v), Integer.valueOf(ncVar.f242755v)) && oy0.f.a(Integer.valueOf(this.f242756w), Integer.valueOf(ncVar.f242756w)) && oy0.f.a(Integer.valueOf(this.f242757x), Integer.valueOf(ncVar.f242757x)) && oy0.f.a(Integer.valueOf(this.f242758y), Integer.valueOf(ncVar.f242758y));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new nc();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f242759z;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f242740d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f242741e);
            }
            String str = this.f242742f;
            if (str != null && zArr[3]) {
                aVar.j(3, str);
            }
            String str2 = this.f242743g;
            if (str2 != null && zArr[4]) {
                aVar.j(4, str2);
            }
            String str3 = this.f242744h;
            if (str3 != null && zArr[5]) {
                aVar.j(5, str3);
            }
            String str4 = this.f242745i;
            if (str4 != null && zArr[6]) {
                aVar.j(6, str4);
            }
            String str5 = this.f242746m;
            if (str5 != null && zArr[7]) {
                aVar.j(7, str5);
            }
            String str6 = this.f242747n;
            if (str6 != null && zArr[8]) {
                aVar.j(8, str6);
            }
            ub ubVar = this.f242748o;
            if (ubVar != null && zArr[9]) {
                aVar.i(9, ubVar.computeSize());
                this.f242748o.writeFields(aVar);
            }
            mc mcVar = this.f242749p;
            if (mcVar != null && zArr[10]) {
                aVar.i(10, mcVar.computeSize());
                this.f242749p.writeFields(aVar);
            }
            if (zArr[11]) {
                aVar.e(11, this.f242750q);
            }
            com.tencent.mm.protobuf.g gVar = this.f242751r;
            if (gVar != null && zArr[12]) {
                aVar.b(12, gVar);
            }
            String str7 = this.f242752s;
            if (str7 != null && zArr[13]) {
                aVar.j(13, str7);
            }
            String str8 = this.f242753t;
            if (str8 != null && zArr[14]) {
                aVar.j(14, str8);
            }
            String str9 = this.f242754u;
            if (str9 != null && zArr[15]) {
                aVar.j(15, str9);
            }
            if (zArr[16]) {
                aVar.e(16, this.f242755v);
            }
            if (zArr[17]) {
                aVar.e(17, this.f242756w);
            }
            if (zArr[18]) {
                aVar.e(18, this.f242757x);
            }
            if (zArr[19]) {
                aVar.e(19, this.f242758y);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? gl5.a.e(1, this.f242740d) + 0 : 0;
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f242741e);
            }
            String str10 = this.f242742f;
            if (str10 != null && zArr[3]) {
                iE += gl5.a.j(3, str10);
            }
            String str11 = this.f242743g;
            if (str11 != null && zArr[4]) {
                iE += gl5.a.j(4, str11);
            }
            String str12 = this.f242744h;
            if (str12 != null && zArr[5]) {
                iE += gl5.a.j(5, str12);
            }
            String str13 = this.f242745i;
            if (str13 != null && zArr[6]) {
                iE += gl5.a.j(6, str13);
            }
            String str14 = this.f242746m;
            if (str14 != null && zArr[7]) {
                iE += gl5.a.j(7, str14);
            }
            String str15 = this.f242747n;
            if (str15 != null && zArr[8]) {
                iE += gl5.a.j(8, str15);
            }
            ub ubVar2 = this.f242748o;
            if (ubVar2 != null && zArr[9]) {
                iE += gl5.a.i(9, ubVar2.computeSize());
            }
            mc mcVar2 = this.f242749p;
            if (mcVar2 != null && zArr[10]) {
                iE += gl5.a.i(10, mcVar2.computeSize());
            }
            if (zArr[11]) {
                iE += gl5.a.e(11, this.f242750q);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f242751r;
            if (gVar2 != null && zArr[12]) {
                iE += gl5.a.b(12, gVar2);
            }
            String str16 = this.f242752s;
            if (str16 != null && zArr[13]) {
                iE += gl5.a.j(13, str16);
            }
            String str17 = this.f242753t;
            if (str17 != null && zArr[14]) {
                iE += gl5.a.j(14, str17);
            }
            String str18 = this.f242754u;
            if (str18 != null && zArr[15]) {
                iE += gl5.a.j(15, str18);
            }
            if (zArr[16]) {
                iE += gl5.a.e(16, this.f242755v);
            }
            if (zArr[17]) {
                iE += gl5.a.e(17, this.f242756w);
            }
            if (zArr[18]) {
                iE += gl5.a.e(18, this.f242757x);
            }
            return zArr[19] ? iE + gl5.a.e(19, this.f242758y) : iE;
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
                this.f242740d = aVar3.g(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f242741e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f242742f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f242743g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f242744h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f242745i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f242746m = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f242747n = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    ub ubVar3 = new ub();
                    if (bArr != null && bArr.length > 0) {
                        ubVar3.parseFrom(bArr);
                    }
                    this.f242748o = ubVar3;
                }
                zArr[9] = true;
                return 0;
            case 10:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    mc mcVar3 = new mc();
                    if (bArr2 != null && bArr2.length > 0) {
                        mcVar3.parseFrom(bArr2);
                    }
                    this.f242749p = mcVar3;
                }
                zArr[10] = true;
                return 0;
            case 11:
                this.f242750q = aVar3.g(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f242751r = aVar3.d(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f242752s = aVar3.k(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f242753t = aVar3.k(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                this.f242754u = aVar3.k(iIntValue);
                zArr[15] = true;
                return 0;
            case 16:
                this.f242755v = aVar3.g(iIntValue);
                zArr[16] = true;
                return 0;
            case 17:
                this.f242756w = aVar3.g(iIntValue);
                zArr[17] = true;
                return 0;
            case 18:
                this.f242757x = aVar3.g(iIntValue);
                zArr[18] = true;
                return 0;
            case 19:
                this.f242758y = aVar3.g(iIntValue);
                zArr[19] = true;
                return 0;
            default:
                return -1;
        }
    }
}
