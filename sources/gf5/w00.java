package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class w00 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f245660d;

    /* renamed from: e */
    public int f245661e;

    /* renamed from: f */
    public v00 f245662f;

    /* renamed from: g */
    public jx f245663g;

    /* renamed from: h */
    public jx f245664h;

    /* renamed from: i */
    public int f245665i;

    /* renamed from: m */
    public oz f245666m;

    /* renamed from: n */
    public int f245667n;

    /* renamed from: o */
    public e30 f245668o;

    /* renamed from: p */
    public jx f245669p;

    /* renamed from: q */
    public jx f245670q;

    /* renamed from: r */
    public u00 f245671r;

    /* renamed from: s */
    public long f245672s;

    /* renamed from: t */
    public boolean f245673t;

    /* renamed from: u */
    public String f245674u;

    /* renamed from: v */
    public int f245675v;

    /* renamed from: w */
    public oz f245676w;

    /* renamed from: y */
    public int f245678y;

    /* renamed from: z */
    public v00 f245679z;

    /* renamed from: x */
    public final LinkedList f245677x = new LinkedList();
    public final boolean[] A = new boolean[21];

    static {
        new w00();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public w00 parseFrom(byte[] bArr) {
        return (w00) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof w00)) {
            return false;
        }
        w00 w00Var = (w00) fVar;
        return oy0.f.a(Integer.valueOf(this.f245660d), Integer.valueOf(w00Var.f245660d)) && oy0.f.a(Integer.valueOf(this.f245661e), Integer.valueOf(w00Var.f245661e)) && oy0.f.a(this.f245662f, w00Var.f245662f) && oy0.f.a(this.f245663g, w00Var.f245663g) && oy0.f.a(this.f245664h, w00Var.f245664h) && oy0.f.a(Integer.valueOf(this.f245665i), Integer.valueOf(w00Var.f245665i)) && oy0.f.a(this.f245666m, w00Var.f245666m) && oy0.f.a(Integer.valueOf(this.f245667n), Integer.valueOf(w00Var.f245667n)) && oy0.f.a(this.f245668o, w00Var.f245668o) && oy0.f.a(this.f245669p, w00Var.f245669p) && oy0.f.a(this.f245670q, w00Var.f245670q) && oy0.f.a(this.f245671r, w00Var.f245671r) && oy0.f.a(Long.valueOf(this.f245672s), Long.valueOf(w00Var.f245672s)) && oy0.f.a(Boolean.valueOf(this.f245673t), Boolean.valueOf(w00Var.f245673t)) && oy0.f.a(this.f245674u, w00Var.f245674u) && oy0.f.a(Integer.valueOf(this.f245675v), Integer.valueOf(w00Var.f245675v)) && oy0.f.a(this.f245676w, w00Var.f245676w) && oy0.f.a(this.f245677x, w00Var.f245677x) && oy0.f.a(Integer.valueOf(this.f245678y), Integer.valueOf(w00Var.f245678y)) && oy0.f.a(this.f245679z, w00Var.f245679z);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new w00();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f245677x;
        boolean[] zArr = this.A;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f245660d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f245661e);
            }
            v00 v00Var = this.f245662f;
            if (v00Var != null && zArr[3]) {
                aVar.i(3, v00Var.computeSize());
                this.f245662f.writeFields(aVar);
            }
            jx jxVar = this.f245663g;
            if (jxVar != null && zArr[4]) {
                aVar.i(4, jxVar.computeSize());
                this.f245663g.writeFields(aVar);
            }
            jx jxVar2 = this.f245664h;
            if (jxVar2 != null && zArr[5]) {
                aVar.i(5, jxVar2.computeSize());
                this.f245664h.writeFields(aVar);
            }
            if (zArr[6]) {
                aVar.e(6, this.f245665i);
            }
            oz ozVar = this.f245666m;
            if (ozVar != null && zArr[7]) {
                aVar.i(7, ozVar.computeSize());
                this.f245666m.writeFields(aVar);
            }
            if (zArr[8]) {
                aVar.e(8, this.f245667n);
            }
            e30 e30Var = this.f245668o;
            if (e30Var != null && zArr[9]) {
                aVar.i(9, e30Var.computeSize());
                this.f245668o.writeFields(aVar);
            }
            jx jxVar3 = this.f245669p;
            if (jxVar3 != null && zArr[10]) {
                aVar.i(10, jxVar3.computeSize());
                this.f245669p.writeFields(aVar);
            }
            jx jxVar4 = this.f245670q;
            if (jxVar4 != null && zArr[11]) {
                aVar.i(11, jxVar4.computeSize());
                this.f245670q.writeFields(aVar);
            }
            u00 u00Var = this.f245671r;
            if (u00Var != null && zArr[12]) {
                aVar.i(12, u00Var.computeSize());
                this.f245671r.writeFields(aVar);
            }
            if (zArr[13]) {
                aVar.h(13, this.f245672s);
            }
            if (zArr[14]) {
                aVar.a(14, this.f245673t);
            }
            String str = this.f245674u;
            if (str != null && zArr[15]) {
                aVar.j(15, str);
            }
            if (zArr[16]) {
                aVar.e(16, this.f245675v);
            }
            oz ozVar2 = this.f245676w;
            if (ozVar2 != null && zArr[17]) {
                aVar.i(17, ozVar2.computeSize());
                this.f245676w.writeFields(aVar);
            }
            aVar.g(18, 8, linkedList);
            if (zArr[19]) {
                aVar.e(19, this.f245678y);
            }
            v00 v00Var2 = this.f245679z;
            if (v00Var2 != null && zArr[20]) {
                aVar.i(20, v00Var2.computeSize());
                this.f245679z.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? gl5.a.e(1, this.f245660d) + 0 : 0;
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f245661e);
            }
            v00 v00Var3 = this.f245662f;
            if (v00Var3 != null && zArr[3]) {
                iE += gl5.a.i(3, v00Var3.computeSize());
            }
            jx jxVar5 = this.f245663g;
            if (jxVar5 != null && zArr[4]) {
                iE += gl5.a.i(4, jxVar5.computeSize());
            }
            jx jxVar6 = this.f245664h;
            if (jxVar6 != null && zArr[5]) {
                iE += gl5.a.i(5, jxVar6.computeSize());
            }
            if (zArr[6]) {
                iE += gl5.a.e(6, this.f245665i);
            }
            oz ozVar3 = this.f245666m;
            if (ozVar3 != null && zArr[7]) {
                iE += gl5.a.i(7, ozVar3.computeSize());
            }
            if (zArr[8]) {
                iE += gl5.a.e(8, this.f245667n);
            }
            e30 e30Var2 = this.f245668o;
            if (e30Var2 != null && zArr[9]) {
                iE += gl5.a.i(9, e30Var2.computeSize());
            }
            jx jxVar7 = this.f245669p;
            if (jxVar7 != null && zArr[10]) {
                iE += gl5.a.i(10, jxVar7.computeSize());
            }
            jx jxVar8 = this.f245670q;
            if (jxVar8 != null && zArr[11]) {
                iE += gl5.a.i(11, jxVar8.computeSize());
            }
            u00 u00Var2 = this.f245671r;
            if (u00Var2 != null && zArr[12]) {
                iE += gl5.a.i(12, u00Var2.computeSize());
            }
            if (zArr[13]) {
                iE += gl5.a.h(13, this.f245672s);
            }
            if (zArr[14]) {
                iE += gl5.a.a(14, this.f245673t);
            }
            String str2 = this.f245674u;
            if (str2 != null && zArr[15]) {
                iE += gl5.a.j(15, str2);
            }
            if (zArr[16]) {
                iE += gl5.a.e(16, this.f245675v);
            }
            oz ozVar4 = this.f245676w;
            if (ozVar4 != null && zArr[17]) {
                iE += gl5.a.i(17, ozVar4.computeSize());
            }
            int iG = iE + gl5.a.g(18, 8, linkedList);
            if (zArr[19]) {
                iG += gl5.a.e(19, this.f245678y);
            }
            v00 v00Var4 = this.f245679z;
            return (v00Var4 == null || !zArr[20]) ? iG : iG + gl5.a.i(20, v00Var4.computeSize());
        }
        if (i16 == 2) {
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
                this.f245660d = aVar3.g(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f245661e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    v00 v00Var5 = new v00();
                    if (bArr != null && bArr.length > 0) {
                        v00Var5.parseFrom(bArr);
                    }
                    this.f245662f = v00Var5;
                }
                zArr[3] = true;
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    jx jxVar9 = new jx();
                    if (bArr2 != null && bArr2.length > 0) {
                        jxVar9.parseFrom(bArr2);
                    }
                    this.f245663g = jxVar9;
                }
                zArr[4] = true;
                return 0;
            case 5:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    jx jxVar10 = new jx();
                    if (bArr3 != null && bArr3.length > 0) {
                        jxVar10.parseFrom(bArr3);
                    }
                    this.f245664h = jxVar10;
                }
                zArr[5] = true;
                return 0;
            case 6:
                this.f245665i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    oz ozVar5 = new oz();
                    if (bArr4 != null && bArr4.length > 0) {
                        ozVar5.parseFrom(bArr4);
                    }
                    this.f245666m = ozVar5;
                }
                zArr[7] = true;
                return 0;
            case 8:
                this.f245667n = aVar3.g(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                    e30 e30Var3 = new e30();
                    if (bArr5 != null && bArr5.length > 0) {
                        e30Var3.parseFrom(bArr5);
                    }
                    this.f245668o = e30Var3;
                }
                zArr[9] = true;
                return 0;
            case 10:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i28);
                    jx jxVar11 = new jx();
                    if (bArr6 != null && bArr6.length > 0) {
                        jxVar11.parseFrom(bArr6);
                    }
                    this.f245669p = jxVar11;
                }
                zArr[10] = true;
                return 0;
            case 11:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i29 = 0; i29 < size7; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i29);
                    jx jxVar12 = new jx();
                    if (bArr7 != null && bArr7.length > 0) {
                        jxVar12.parseFrom(bArr7);
                    }
                    this.f245670q = jxVar12;
                }
                zArr[11] = true;
                return 0;
            case 12:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i36 = 0; i36 < size8; i36++) {
                    byte[] bArr8 = (byte[]) linkedListJ8.get(i36);
                    u00 u00Var3 = new u00();
                    if (bArr8 != null && bArr8.length > 0) {
                        u00Var3.parseFrom(bArr8);
                    }
                    this.f245671r = u00Var3;
                }
                zArr[12] = true;
                return 0;
            case 13:
                this.f245672s = aVar3.i(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f245673t = aVar3.c(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                this.f245674u = aVar3.k(iIntValue);
                zArr[15] = true;
                return 0;
            case 16:
                this.f245675v = aVar3.g(iIntValue);
                zArr[16] = true;
                return 0;
            case 17:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i37 = 0; i37 < size9; i37++) {
                    byte[] bArr9 = (byte[]) linkedListJ9.get(i37);
                    oz ozVar6 = new oz();
                    if (bArr9 != null && bArr9.length > 0) {
                        ozVar6.parseFrom(bArr9);
                    }
                    this.f245676w = ozVar6;
                }
                zArr[17] = true;
                return 0;
            case 18:
                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i38 = 0; i38 < size10; i38++) {
                    byte[] bArr10 = (byte[]) linkedListJ10.get(i38);
                    u00 u00Var4 = new u00();
                    if (bArr10 != null && bArr10.length > 0) {
                        u00Var4.parseFrom(bArr10);
                    }
                    linkedList.add(u00Var4);
                }
                zArr[18] = true;
                return 0;
            case 19:
                this.f245678y = aVar3.g(iIntValue);
                zArr[19] = true;
                return 0;
            case 20:
                LinkedList linkedListJ11 = aVar3.j(iIntValue);
                int size11 = linkedListJ11.size();
                for (int i39 = 0; i39 < size11; i39++) {
                    byte[] bArr11 = (byte[]) linkedListJ11.get(i39);
                    v00 v00Var6 = new v00();
                    if (bArr11 != null && bArr11.length > 0) {
                        v00Var6.parseFrom(bArr11);
                    }
                    this.f245679z = v00Var6;
                }
                zArr[20] = true;
                return 0;
            default:
                return -1;
        }
    }
}
