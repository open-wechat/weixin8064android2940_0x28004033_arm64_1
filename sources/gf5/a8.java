package gf5;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class a8 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f238176d;

    /* renamed from: e */
    public int f238177e;

    /* renamed from: f */
    public com.tencent.mm.protobuf.g f238178f;

    /* renamed from: g */
    public int f238179g;

    /* renamed from: h */
    public t2 f238180h;

    /* renamed from: i */
    public long f238181i;

    /* renamed from: m */
    public int f238182m;

    /* renamed from: o */
    public int f238184o;

    /* renamed from: p */
    public o7 f238185p;

    /* renamed from: q */
    public com.tencent.mm.protobuf.g f238186q;

    /* renamed from: r */
    public long f238187r;

    /* renamed from: s */
    public on f238188s;

    /* renamed from: u */
    public gv f238190u;

    /* renamed from: v */
    public String f238191v;

    /* renamed from: n */
    public final LinkedList f238183n = new LinkedList();

    /* renamed from: t */
    public final LinkedList f238189t = new LinkedList();

    /* renamed from: w */
    public final boolean[] f238192w = new boolean[19];

    static {
        new a8();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public a8 parseFrom(byte[] bArr) {
        return (a8) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a8)) {
            return false;
        }
        a8 a8Var = (a8) fVar;
        return oy0.f.a(Integer.valueOf(this.f238176d), Integer.valueOf(a8Var.f238176d)) && oy0.f.a(Integer.valueOf(this.f238177e), Integer.valueOf(a8Var.f238177e)) && oy0.f.a(this.f238178f, a8Var.f238178f) && oy0.f.a(Integer.valueOf(this.f238179g), Integer.valueOf(a8Var.f238179g)) && oy0.f.a(this.f238180h, a8Var.f238180h) && oy0.f.a(Long.valueOf(this.f238181i), Long.valueOf(a8Var.f238181i)) && oy0.f.a(Integer.valueOf(this.f238182m), Integer.valueOf(a8Var.f238182m)) && oy0.f.a(this.f238183n, a8Var.f238183n) && oy0.f.a(Integer.valueOf(this.f238184o), Integer.valueOf(a8Var.f238184o)) && oy0.f.a(this.f238185p, a8Var.f238185p) && oy0.f.a(this.f238186q, a8Var.f238186q) && oy0.f.a(Long.valueOf(this.f238187r), Long.valueOf(a8Var.f238187r)) && oy0.f.a(this.f238188s, a8Var.f238188s) && oy0.f.a(this.f238189t, a8Var.f238189t) && oy0.f.a(this.f238190u, a8Var.f238190u) && oy0.f.a(this.f238191v, a8Var.f238191v);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new a8();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f238189t;
        LinkedList linkedList2 = this.f238183n;
        boolean[] zArr = this.f238192w;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f238176d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f238177e);
            }
            com.tencent.mm.protobuf.g gVar = this.f238178f;
            if (gVar != null && zArr[3]) {
                aVar.b(3, gVar);
            }
            if (zArr[4]) {
                aVar.e(4, this.f238179g);
            }
            t2 t2Var = this.f238180h;
            if (t2Var != null && zArr[5]) {
                aVar.i(5, t2Var.computeSize());
                this.f238180h.writeFields(aVar);
            }
            if (zArr[6]) {
                aVar.h(6, this.f238181i);
            }
            if (zArr[7]) {
                aVar.e(7, this.f238182m);
            }
            aVar.g(8, 8, linkedList2);
            if (zArr[10]) {
                aVar.e(10, this.f238184o);
            }
            o7 o7Var = this.f238185p;
            if (o7Var != null && zArr[11]) {
                aVar.i(11, o7Var.computeSize());
                this.f238185p.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f238186q;
            if (gVar2 != null && zArr[12]) {
                aVar.b(12, gVar2);
            }
            if (zArr[13]) {
                aVar.h(13, this.f238187r);
            }
            on onVar = this.f238188s;
            if (onVar != null && zArr[14]) {
                aVar.i(14, onVar.computeSize());
                this.f238188s.writeFields(aVar);
            }
            aVar.g(15, 2, linkedList);
            gv gvVar = this.f238190u;
            if (gvVar != null && zArr[17]) {
                aVar.i(17, gvVar.computeSize());
                this.f238190u.writeFields(aVar);
            }
            String str = this.f238191v;
            if (str != null && zArr[18]) {
                aVar.j(18, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? gl5.a.e(1, this.f238176d) + 0 : 0;
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f238177e);
            }
            com.tencent.mm.protobuf.g gVar3 = this.f238178f;
            if (gVar3 != null && zArr[3]) {
                iE += gl5.a.b(3, gVar3);
            }
            if (zArr[4]) {
                iE += gl5.a.e(4, this.f238179g);
            }
            t2 t2Var2 = this.f238180h;
            if (t2Var2 != null && zArr[5]) {
                iE += gl5.a.i(5, t2Var2.computeSize());
            }
            if (zArr[6]) {
                iE += gl5.a.h(6, this.f238181i);
            }
            if (zArr[7]) {
                iE += gl5.a.e(7, this.f238182m);
            }
            int iG = iE + gl5.a.g(8, 8, linkedList2);
            if (zArr[10]) {
                iG += gl5.a.e(10, this.f238184o);
            }
            o7 o7Var2 = this.f238185p;
            if (o7Var2 != null && zArr[11]) {
                iG += gl5.a.i(11, o7Var2.computeSize());
            }
            com.tencent.mm.protobuf.g gVar4 = this.f238186q;
            if (gVar4 != null && zArr[12]) {
                iG += gl5.a.b(12, gVar4);
            }
            if (zArr[13]) {
                iG += gl5.a.h(13, this.f238187r);
            }
            on onVar2 = this.f238188s;
            if (onVar2 != null && zArr[14]) {
                iG += gl5.a.i(14, onVar2.computeSize());
            }
            int iG2 = iG + gl5.a.g(15, 2, linkedList);
            gv gvVar2 = this.f238190u;
            if (gvVar2 != null && zArr[17]) {
                iG2 += gl5.a.i(17, gvVar2.computeSize());
            }
            String str2 = this.f238191v;
            return (str2 == null || !zArr[18]) ? iG2 : iG2 + gl5.a.j(18, str2);
        }
        if (i16 == 2) {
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
                this.f238176d = aVar3.g(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f238177e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f238178f = aVar3.d(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f238179g = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    t2 t2Var3 = new t2();
                    if (bArr != null && bArr.length > 0) {
                        t2Var3.parseFrom(bArr);
                    }
                    this.f238180h = t2Var3;
                }
                zArr[5] = true;
                return 0;
            case 6:
                this.f238181i = aVar3.i(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f238182m = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    wl wlVar = new wl();
                    if (bArr2 != null && bArr2.length > 0) {
                        wlVar.parseFrom(bArr2);
                    }
                    linkedList2.add(wlVar);
                }
                zArr[8] = true;
                return 0;
            case 9:
            case 16:
            default:
                return -1;
            case 10:
                this.f238184o = aVar3.g(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    o7 o7Var3 = new o7();
                    if (bArr3 != null && bArr3.length > 0) {
                        o7Var3.parseFrom(bArr3);
                    }
                    this.f238185p = o7Var3;
                }
                zArr[11] = true;
                return 0;
            case 12:
                this.f238186q = aVar3.d(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f238187r = aVar3.i(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    on onVar3 = new on();
                    if (bArr4 != null && bArr4.length > 0) {
                        onVar3.parseFrom(bArr4);
                    }
                    this.f238188s = onVar3;
                }
                zArr[14] = true;
                return 0;
            case 15:
                linkedList.add(Integer.valueOf(aVar3.g(iIntValue)));
                zArr[15] = true;
                return 0;
            case 17:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                    gv gvVar3 = new gv();
                    if (bArr5 != null && bArr5.length > 0) {
                        gvVar3.parseFrom(bArr5);
                    }
                    this.f238190u = gvVar3;
                }
                zArr[17] = true;
                return 0;
            case 18:
                this.f238191v = aVar3.k(iIntValue);
                zArr[18] = true;
                return 0;
        }
    }
}
