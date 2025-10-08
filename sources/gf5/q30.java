package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class q30 extends com.tencent.mm.protobuf.f {
    public String A;
    public String B;
    public kb C;
    public String D;
    public i70 E;

    /* renamed from: d, reason: collision with root package name */
    public String f243548d;

    /* renamed from: e, reason: collision with root package name */
    public String f243549e;

    /* renamed from: f, reason: collision with root package name */
    public int f243550f;

    /* renamed from: g, reason: collision with root package name */
    public int f243551g;

    /* renamed from: h, reason: collision with root package name */
    public float f243552h;

    /* renamed from: i, reason: collision with root package name */
    public float f243553i;

    /* renamed from: m, reason: collision with root package name */
    public String f243554m;

    /* renamed from: n, reason: collision with root package name */
    public int f243555n;

    /* renamed from: o, reason: collision with root package name */
    public int f243556o;

    /* renamed from: p, reason: collision with root package name */
    public String f243557p;

    /* renamed from: q, reason: collision with root package name */
    public String f243558q;

    /* renamed from: r, reason: collision with root package name */
    public long f243559r;

    /* renamed from: s, reason: collision with root package name */
    public String f243560s;

    /* renamed from: t, reason: collision with root package name */
    public String f243561t;

    /* renamed from: u, reason: collision with root package name */
    public String f243562u;

    /* renamed from: w, reason: collision with root package name */
    public nb f243564w;

    /* renamed from: x, reason: collision with root package name */
    public lk f243565x;

    /* renamed from: y, reason: collision with root package name */
    public int f243566y;

    /* renamed from: z, reason: collision with root package name */
    public jb f243567z;

    /* renamed from: v, reason: collision with root package name */
    public final LinkedList f243563v = new LinkedList();
    public final boolean[] F = new boolean[26];

    static {
        new q30();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public q30 parseFrom(byte[] bArr) {
        return (q30) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof q30)) {
            return false;
        }
        q30 q30Var = (q30) fVar;
        return oy0.f.a(this.f243548d, q30Var.f243548d) && oy0.f.a(this.f243549e, q30Var.f243549e) && oy0.f.a(Integer.valueOf(this.f243550f), Integer.valueOf(q30Var.f243550f)) && oy0.f.a(Integer.valueOf(this.f243551g), Integer.valueOf(q30Var.f243551g)) && oy0.f.a(Float.valueOf(this.f243552h), Float.valueOf(q30Var.f243552h)) && oy0.f.a(Float.valueOf(this.f243553i), Float.valueOf(q30Var.f243553i)) && oy0.f.a(this.f243554m, q30Var.f243554m) && oy0.f.a(Integer.valueOf(this.f243555n), Integer.valueOf(q30Var.f243555n)) && oy0.f.a(Integer.valueOf(this.f243556o), Integer.valueOf(q30Var.f243556o)) && oy0.f.a(this.f243557p, q30Var.f243557p) && oy0.f.a(this.f243558q, q30Var.f243558q) && oy0.f.a(Long.valueOf(this.f243559r), Long.valueOf(q30Var.f243559r)) && oy0.f.a(this.f243560s, q30Var.f243560s) && oy0.f.a(this.f243561t, q30Var.f243561t) && oy0.f.a(this.f243562u, q30Var.f243562u) && oy0.f.a(this.f243563v, q30Var.f243563v) && oy0.f.a(this.f243564w, q30Var.f243564w) && oy0.f.a(this.f243565x, q30Var.f243565x) && oy0.f.a(Integer.valueOf(this.f243566y), Integer.valueOf(q30Var.f243566y)) && oy0.f.a(this.f243567z, q30Var.f243567z) && oy0.f.a(this.A, q30Var.A) && oy0.f.a(this.B, q30Var.B) && oy0.f.a(this.C, q30Var.C) && oy0.f.a(this.D, q30Var.D) && oy0.f.a(this.E, q30Var.E);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new q30();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iJ = 0;
        boolean[] zArr = this.F;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f243548d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f243549e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            if (zArr[3]) {
                aVar.e(3, this.f243550f);
            }
            if (zArr[4]) {
                aVar.e(4, this.f243551g);
            }
            if (zArr[5]) {
                aVar.d(5, this.f243552h);
            }
            if (zArr[6]) {
                aVar.d(6, this.f243553i);
            }
            String str3 = this.f243554m;
            if (str3 != null && zArr[7]) {
                aVar.j(7, str3);
            }
            if (zArr[8]) {
                aVar.e(8, this.f243555n);
            }
            if (zArr[9]) {
                aVar.e(9, this.f243556o);
            }
            String str4 = this.f243557p;
            if (str4 != null && zArr[10]) {
                aVar.j(10, str4);
            }
            String str5 = this.f243558q;
            if (str5 != null && zArr[11]) {
                aVar.j(11, str5);
            }
            if (zArr[12]) {
                aVar.h(12, this.f243559r);
            }
            String str6 = this.f243560s;
            if (str6 != null && zArr[13]) {
                aVar.j(13, str6);
            }
            String str7 = this.f243561t;
            if (str7 != null && zArr[14]) {
                aVar.j(14, str7);
            }
            String str8 = this.f243562u;
            if (str8 != null && zArr[15]) {
                aVar.j(15, str8);
            }
            aVar.g(16, 8, this.f243563v);
            nb nbVar = this.f243564w;
            if (nbVar != null && zArr[17]) {
                aVar.i(17, nbVar.computeSize());
                this.f243564w.writeFields(aVar);
            }
            lk lkVar = this.f243565x;
            if (lkVar != null && zArr[18]) {
                aVar.i(18, lkVar.computeSize());
                this.f243565x.writeFields(aVar);
            }
            if (zArr[19]) {
                aVar.e(19, this.f243566y);
            }
            jb jbVar = this.f243567z;
            if (jbVar != null && zArr[20]) {
                aVar.i(20, jbVar.computeSize());
                this.f243567z.writeFields(aVar);
            }
            String str9 = this.A;
            if (str9 != null && zArr[21]) {
                aVar.j(21, str9);
            }
            String str10 = this.B;
            if (str10 != null && zArr[22]) {
                aVar.j(22, str10);
            }
            kb kbVar = this.C;
            if (kbVar != null && zArr[23]) {
                aVar.i(23, kbVar.computeSize());
                this.C.writeFields(aVar);
            }
            String str11 = this.D;
            if (str11 != null && zArr[24]) {
                aVar.j(24, str11);
            }
            i70 i70Var = this.E;
            if (i70Var != null && zArr[25]) {
                aVar.i(25, i70Var.computeSize());
                this.E.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str12 = this.f243548d;
            if (str12 != null && zArr[1]) {
                iJ = gl5.a.j(1, str12) + 0;
            }
            String str13 = this.f243549e;
            if (str13 != null && zArr[2]) {
                iJ += gl5.a.j(2, str13);
            }
            if (zArr[3]) {
                iJ += gl5.a.e(3, this.f243550f);
            }
            if (zArr[4]) {
                iJ += gl5.a.e(4, this.f243551g);
            }
            if (zArr[5]) {
                iJ += gl5.a.d(5, this.f243552h);
            }
            if (zArr[6]) {
                iJ += gl5.a.d(6, this.f243553i);
            }
            String str14 = this.f243554m;
            if (str14 != null && zArr[7]) {
                iJ += gl5.a.j(7, str14);
            }
            if (zArr[8]) {
                iJ += gl5.a.e(8, this.f243555n);
            }
            if (zArr[9]) {
                iJ += gl5.a.e(9, this.f243556o);
            }
            String str15 = this.f243557p;
            if (str15 != null && zArr[10]) {
                iJ += gl5.a.j(10, str15);
            }
            String str16 = this.f243558q;
            if (str16 != null && zArr[11]) {
                iJ += gl5.a.j(11, str16);
            }
            if (zArr[12]) {
                iJ += gl5.a.h(12, this.f243559r);
            }
            String str17 = this.f243560s;
            if (str17 != null && zArr[13]) {
                iJ += gl5.a.j(13, str17);
            }
            String str18 = this.f243561t;
            if (str18 != null && zArr[14]) {
                iJ += gl5.a.j(14, str18);
            }
            String str19 = this.f243562u;
            if (str19 != null && zArr[15]) {
                iJ += gl5.a.j(15, str19);
            }
            int iG = iJ + gl5.a.g(16, 8, this.f243563v);
            nb nbVar2 = this.f243564w;
            if (nbVar2 != null && zArr[17]) {
                iG += gl5.a.i(17, nbVar2.computeSize());
            }
            lk lkVar2 = this.f243565x;
            if (lkVar2 != null && zArr[18]) {
                iG += gl5.a.i(18, lkVar2.computeSize());
            }
            if (zArr[19]) {
                iG += gl5.a.e(19, this.f243566y);
            }
            jb jbVar2 = this.f243567z;
            if (jbVar2 != null && zArr[20]) {
                iG += gl5.a.i(20, jbVar2.computeSize());
            }
            String str20 = this.A;
            if (str20 != null && zArr[21]) {
                iG += gl5.a.j(21, str20);
            }
            String str21 = this.B;
            if (str21 != null && zArr[22]) {
                iG += gl5.a.j(22, str21);
            }
            kb kbVar2 = this.C;
            if (kbVar2 != null && zArr[23]) {
                iG += gl5.a.i(23, kbVar2.computeSize());
            }
            String str22 = this.D;
            if (str22 != null && zArr[24]) {
                iG += gl5.a.j(24, str22);
            }
            i70 i70Var2 = this.E;
            return (i70Var2 == null || !zArr[25]) ? iG : iG + gl5.a.i(25, i70Var2.computeSize());
        }
        if (i16 == 2) {
            this.f243563v.clear();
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
                this.f243548d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f243549e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f243550f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f243551g = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f243552h = aVar3.f(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f243553i = aVar3.f(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f243554m = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f243555n = aVar3.g(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f243556o = aVar3.g(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f243557p = aVar3.k(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f243558q = aVar3.k(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f243559r = aVar3.i(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f243560s = aVar3.k(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f243561t = aVar3.k(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                this.f243562u = aVar3.k(iIntValue);
                zArr[15] = true;
                return 0;
            case 16:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    r30 r30Var = new r30();
                    if (bArr != null && bArr.length > 0) {
                        r30Var.parseFrom(bArr);
                    }
                    this.f243563v.add(r30Var);
                }
                zArr[16] = true;
                return 0;
            case 17:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    nb nbVar3 = new nb();
                    if (bArr2 != null && bArr2.length > 0) {
                        nbVar3.parseFrom(bArr2);
                    }
                    this.f243564w = nbVar3;
                }
                zArr[17] = true;
                return 0;
            case 18:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    lk lkVar3 = new lk();
                    if (bArr3 != null && bArr3.length > 0) {
                        lkVar3.parseFrom(bArr3);
                    }
                    this.f243565x = lkVar3;
                }
                zArr[18] = true;
                return 0;
            case 19:
                this.f243566y = aVar3.g(iIntValue);
                zArr[19] = true;
                return 0;
            case 20:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    jb jbVar3 = new jb();
                    if (bArr4 != null && bArr4.length > 0) {
                        jbVar3.parseFrom(bArr4);
                    }
                    this.f243567z = jbVar3;
                }
                zArr[20] = true;
                return 0;
            case 21:
                this.A = aVar3.k(iIntValue);
                zArr[21] = true;
                return 0;
            case 22:
                this.B = aVar3.k(iIntValue);
                zArr[22] = true;
                return 0;
            case 23:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                    kb kbVar3 = new kb();
                    if (bArr5 != null && bArr5.length > 0) {
                        kbVar3.parseFrom(bArr5);
                    }
                    this.C = kbVar3;
                }
                zArr[23] = true;
                return 0;
            case 24:
                this.D = aVar3.k(iIntValue);
                zArr[24] = true;
                return 0;
            case 25:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i28);
                    i70 i70Var3 = new i70();
                    if (bArr6 != null && bArr6.length > 0) {
                        i70Var3.parseFrom(bArr6);
                    }
                    this.E = i70Var3;
                }
                zArr[25] = true;
                return 0;
            default:
                return -1;
        }
    }
}
