package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class sh extends com.tencent.mm.protobuf.f {
    public int A;
    public String C;
    public String D;

    /* renamed from: d, reason: collision with root package name */
    public int f244266d;

    /* renamed from: e, reason: collision with root package name */
    public int f244267e;

    /* renamed from: f, reason: collision with root package name */
    public String f244268f;

    /* renamed from: g, reason: collision with root package name */
    public String f244269g;

    /* renamed from: h, reason: collision with root package name */
    public String f244270h;

    /* renamed from: i, reason: collision with root package name */
    public int f244271i;

    /* renamed from: m, reason: collision with root package name */
    public int f244272m;

    /* renamed from: n, reason: collision with root package name */
    public int f244273n;

    /* renamed from: o, reason: collision with root package name */
    public String f244274o;

    /* renamed from: p, reason: collision with root package name */
    public int f244275p;

    /* renamed from: q, reason: collision with root package name */
    public qh f244276q;

    /* renamed from: s, reason: collision with root package name */
    public String f244278s;

    /* renamed from: t, reason: collision with root package name */
    public nh f244279t;

    /* renamed from: u, reason: collision with root package name */
    public int f244280u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f244281v;

    /* renamed from: w, reason: collision with root package name */
    public rh f244282w;

    /* renamed from: x, reason: collision with root package name */
    public int f244283x;

    /* renamed from: y, reason: collision with root package name */
    public ph f244284y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f244285z;

    /* renamed from: r, reason: collision with root package name */
    public final LinkedList f244277r = new LinkedList();
    public final LinkedList B = new LinkedList();
    public final boolean[] E = new boolean[27];

    static {
        new sh();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public sh parseFrom(byte[] bArr) {
        return (sh) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sh)) {
            return false;
        }
        sh shVar = (sh) fVar;
        return oy0.f.a(Integer.valueOf(this.f244266d), Integer.valueOf(shVar.f244266d)) && oy0.f.a(Integer.valueOf(this.f244267e), Integer.valueOf(shVar.f244267e)) && oy0.f.a(this.f244268f, shVar.f244268f) && oy0.f.a(this.f244269g, shVar.f244269g) && oy0.f.a(this.f244270h, shVar.f244270h) && oy0.f.a(Integer.valueOf(this.f244271i), Integer.valueOf(shVar.f244271i)) && oy0.f.a(Integer.valueOf(this.f244272m), Integer.valueOf(shVar.f244272m)) && oy0.f.a(Integer.valueOf(this.f244273n), Integer.valueOf(shVar.f244273n)) && oy0.f.a(this.f244274o, shVar.f244274o) && oy0.f.a(Integer.valueOf(this.f244275p), Integer.valueOf(shVar.f244275p)) && oy0.f.a(this.f244276q, shVar.f244276q) && oy0.f.a(this.f244277r, shVar.f244277r) && oy0.f.a(this.f244278s, shVar.f244278s) && oy0.f.a(this.f244279t, shVar.f244279t) && oy0.f.a(Integer.valueOf(this.f244280u), Integer.valueOf(shVar.f244280u)) && oy0.f.a(Boolean.valueOf(this.f244281v), Boolean.valueOf(shVar.f244281v)) && oy0.f.a(this.f244282w, shVar.f244282w) && oy0.f.a(Integer.valueOf(this.f244283x), Integer.valueOf(shVar.f244283x)) && oy0.f.a(this.f244284y, shVar.f244284y) && oy0.f.a(Boolean.valueOf(this.f244285z), Boolean.valueOf(shVar.f244285z)) && oy0.f.a(Integer.valueOf(this.A), Integer.valueOf(shVar.A)) && oy0.f.a(this.B, shVar.B) && oy0.f.a(this.C, shVar.C) && oy0.f.a(this.D, shVar.D);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new sh();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.E;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f244266d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f244267e);
            }
            String str = this.f244268f;
            if (str != null && zArr[3]) {
                aVar.j(3, str);
            }
            String str2 = this.f244269g;
            if (str2 != null && zArr[4]) {
                aVar.j(4, str2);
            }
            String str3 = this.f244270h;
            if (str3 != null && zArr[5]) {
                aVar.j(5, str3);
            }
            if (zArr[6]) {
                aVar.e(6, this.f244271i);
            }
            if (zArr[7]) {
                aVar.e(7, this.f244272m);
            }
            if (zArr[8]) {
                aVar.e(8, this.f244273n);
            }
            String str4 = this.f244274o;
            if (str4 != null && zArr[9]) {
                aVar.j(9, str4);
            }
            if (zArr[10]) {
                aVar.e(10, this.f244275p);
            }
            qh qhVar = this.f244276q;
            if (qhVar != null && zArr[11]) {
                aVar.i(11, qhVar.computeSize());
                this.f244276q.writeFields(aVar);
            }
            aVar.g(12, 8, this.f244277r);
            String str5 = this.f244278s;
            if (str5 != null && zArr[13]) {
                aVar.j(13, str5);
            }
            nh nhVar = this.f244279t;
            if (nhVar != null && zArr[14]) {
                aVar.i(14, nhVar.computeSize());
                this.f244279t.writeFields(aVar);
            }
            if (zArr[15]) {
                aVar.e(15, this.f244280u);
            }
            if (zArr[16]) {
                aVar.a(16, this.f244281v);
            }
            rh rhVar = this.f244282w;
            if (rhVar != null && zArr[17]) {
                aVar.i(17, rhVar.computeSize());
                this.f244282w.writeFields(aVar);
            }
            if (zArr[19]) {
                aVar.e(19, this.f244283x);
            }
            ph phVar = this.f244284y;
            if (phVar != null && zArr[20]) {
                aVar.i(20, phVar.computeSize());
                this.f244284y.writeFields(aVar);
            }
            if (zArr[23]) {
                aVar.a(23, this.f244285z);
            }
            if (zArr[21]) {
                aVar.e(21, this.A);
            }
            aVar.g(22, 1, this.B);
            String str6 = this.C;
            if (str6 != null && zArr[24]) {
                aVar.j(24, str6);
            }
            String str7 = this.D;
            if (str7 != null && zArr[26]) {
                aVar.j(26, str7);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? gl5.a.e(1, this.f244266d) + 0 : 0;
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f244267e);
            }
            String str8 = this.f244268f;
            if (str8 != null && zArr[3]) {
                iE += gl5.a.j(3, str8);
            }
            String str9 = this.f244269g;
            if (str9 != null && zArr[4]) {
                iE += gl5.a.j(4, str9);
            }
            String str10 = this.f244270h;
            if (str10 != null && zArr[5]) {
                iE += gl5.a.j(5, str10);
            }
            if (zArr[6]) {
                iE += gl5.a.e(6, this.f244271i);
            }
            if (zArr[7]) {
                iE += gl5.a.e(7, this.f244272m);
            }
            if (zArr[8]) {
                iE += gl5.a.e(8, this.f244273n);
            }
            String str11 = this.f244274o;
            if (str11 != null && zArr[9]) {
                iE += gl5.a.j(9, str11);
            }
            if (zArr[10]) {
                iE += gl5.a.e(10, this.f244275p);
            }
            qh qhVar2 = this.f244276q;
            if (qhVar2 != null && zArr[11]) {
                iE += gl5.a.i(11, qhVar2.computeSize());
            }
            int iG = iE + gl5.a.g(12, 8, this.f244277r);
            String str12 = this.f244278s;
            if (str12 != null && zArr[13]) {
                iG += gl5.a.j(13, str12);
            }
            nh nhVar2 = this.f244279t;
            if (nhVar2 != null && zArr[14]) {
                iG += gl5.a.i(14, nhVar2.computeSize());
            }
            if (zArr[15]) {
                iG += gl5.a.e(15, this.f244280u);
            }
            if (zArr[16]) {
                iG += gl5.a.a(16, this.f244281v);
            }
            rh rhVar2 = this.f244282w;
            if (rhVar2 != null && zArr[17]) {
                iG += gl5.a.i(17, rhVar2.computeSize());
            }
            if (zArr[19]) {
                iG += gl5.a.e(19, this.f244283x);
            }
            ph phVar2 = this.f244284y;
            if (phVar2 != null && zArr[20]) {
                iG += gl5.a.i(20, phVar2.computeSize());
            }
            if (zArr[23]) {
                iG += gl5.a.a(23, this.f244285z);
            }
            if (zArr[21]) {
                iG += gl5.a.e(21, this.A);
            }
            int iG2 = iG + gl5.a.g(22, 1, this.B);
            String str13 = this.C;
            if (str13 != null && zArr[24]) {
                iG2 += gl5.a.j(24, str13);
            }
            String str14 = this.D;
            return (str14 == null || !zArr[26]) ? iG2 : iG2 + gl5.a.j(26, str14);
        }
        if (i16 == 2) {
            this.f244277r.clear();
            this.B.clear();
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
                this.f244266d = aVar3.g(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f244267e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f244268f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f244269g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f244270h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f244271i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f244272m = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f244273n = aVar3.g(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f244274o = aVar3.k(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f244275p = aVar3.g(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    qh qhVar3 = new qh();
                    if (bArr != null && bArr.length > 0) {
                        qhVar3.parseFrom(bArr);
                    }
                    this.f244276q = qhVar3;
                }
                zArr[11] = true;
                return 0;
            case 12:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    oh ohVar = new oh();
                    if (bArr2 != null && bArr2.length > 0) {
                        ohVar.parseFrom(bArr2);
                    }
                    this.f244277r.add(ohVar);
                }
                zArr[12] = true;
                return 0;
            case 13:
                this.f244278s = aVar3.k(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    nh nhVar3 = new nh();
                    if (bArr3 != null && bArr3.length > 0) {
                        nhVar3.parseFrom(bArr3);
                    }
                    this.f244279t = nhVar3;
                }
                zArr[14] = true;
                return 0;
            case 15:
                this.f244280u = aVar3.g(iIntValue);
                zArr[15] = true;
                return 0;
            case 16:
                this.f244281v = aVar3.c(iIntValue);
                zArr[16] = true;
                return 0;
            case 17:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    rh rhVar3 = new rh();
                    if (bArr4 != null && bArr4.length > 0) {
                        rhVar3.parseFrom(bArr4);
                    }
                    this.f244282w = rhVar3;
                }
                zArr[17] = true;
                return 0;
            case 18:
            case 25:
            default:
                return -1;
            case 19:
                this.f244283x = aVar3.g(iIntValue);
                zArr[19] = true;
                return 0;
            case 20:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                    ph phVar3 = new ph();
                    if (bArr5 != null && bArr5.length > 0) {
                        phVar3.parseFrom(bArr5);
                    }
                    this.f244284y = phVar3;
                }
                zArr[20] = true;
                return 0;
            case 21:
                this.A = aVar3.g(iIntValue);
                zArr[21] = true;
                return 0;
            case 22:
                this.B.add(aVar3.k(iIntValue));
                zArr[22] = true;
                return 0;
            case 23:
                this.f244285z = aVar3.c(iIntValue);
                zArr[23] = true;
                return 0;
            case 24:
                this.C = aVar3.k(iIntValue);
                zArr[24] = true;
                return 0;
            case 26:
                this.D = aVar3.k(iIntValue);
                zArr[26] = true;
                return 0;
        }
    }
}
